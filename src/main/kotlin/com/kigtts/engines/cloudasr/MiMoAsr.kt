package com.kigtts.engines.cloudasr

import com.kigtts.plugin.api.EngineError
import com.kigtts.plugin.api.EngineException
import com.kigtts.plugin.api.PcmAudio
import org.json.JSONArray
import org.json.JSONObject
import java.util.Base64

internal suspend fun mimoAsr(transport: SpeechTransport, account: CloudAsrConfig, audio: PcmAudio): String {
    val wavEncodedLength = (audio.bytes.size.toLong() + 44 + 2) / 3 * 4
    if (wavEncodedLength + "data:audio/wav;base64,".length > 10_000_000L)
        throw EngineException(EngineError.UNSUPPORTED_FORMAT, "MiMo 识别音频超过接口大小限制")
    val wave = Base64.getEncoder().encodeToString(SpeechPcm.wav(audio))
    val part = JSONObject().put("type", "input_audio")
        .put("input_audio", JSONObject().put("data", "data:audio/wav;base64,$wave"))
    val message = JSONObject().put("role", "user").put("content", JSONArray().put(part))
    val body = JSONObject().put("model", "mimo-v2.5-asr").put("messages", JSONArray().put(message))
        .put("asr_options", JSONObject().put("language", account.language)).put("stream", false)
    val request = SpeechHttpRequest(account.endpoint, body.toString().toByteArray(Charsets.UTF_8),
        headers = mapOf("api-key" to account.apiKey, "Accept" to "application/json"))
    val reply = transport.http(request)
    if (reply.status == 401 || reply.status == 403)
        throw EngineException(EngineError.NOT_CONFIGURED, "请检查 MiMo API Key 和语音识别权限")
    val response = speechJson(reply, listOf(account.apiKey))
    val choice = response.optJSONArray("choices")?.optJSONObject(0)
    val reason = choice?.optString("finish_reason").orEmpty()
    if (reason.isNotBlank() && reason != "stop")
        throw EngineException(EngineError.INFERENCE, "MiMo 未完成本段识别")
    return choice?.optJSONObject("message")?.opt("content") as? String
        ?: throw EngineException(EngineError.INFERENCE, "MiMo 未返回识别文本")
}
