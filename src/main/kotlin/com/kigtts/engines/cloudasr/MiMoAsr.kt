package com.kigtts.engines.cloudasr

import com.kigtts.plugin.api.EngineError
import com.kigtts.plugin.api.EngineException
import com.kigtts.plugin.api.PcmAudio
import org.json.JSONArray
import org.json.JSONObject
import java.util.Base64

internal suspend fun mimoAsr(transport: SpeechTransport, account: CloudAsrConfig, audio: PcmAudio): String {
    val wave = Base64.getEncoder().encodeToString(SpeechPcm.wav(audio))
    val part = JSONObject().put("type", "input_audio")
        .put("input_audio", JSONObject().put("data", "data:audio/wav;base64,$wave"))
    val message = JSONObject().put("role", "user").put("content", JSONArray().put(part))
    val body = JSONObject().put("model", "mimo-v2.5-asr").put("messages", JSONArray().put(message))
        .put("asr_options", JSONObject().put("language", account.language)).put("stream", false)
    val request = SpeechHttpRequest(account.endpoint, body.toString().toByteArray(Charsets.UTF_8),
        headers = mapOf("api-key" to account.apiKey, "Accept" to "application/json"))
    val response = speechJson(transport.http(request), listOf(account.apiKey))
    return response.optJSONArray("choices")?.optJSONObject(0)?.optJSONObject("message")?.opt("content") as? String
        ?: throw EngineException(EngineError.INFERENCE, "MiMo 未返回识别文本")
}
