# Microsoft Azure · 음성 인식

![서비스 활성화, 인증 정보 입력, KIGTTS에서 동작 확인](setup-flow)

## 서비스 활성화 및 인증 정보 발급

Azure Portal에 로그인하고 구독에서 Speech 리소스를 만듭니다. **키 및 엔드포인트**에서 `Key 1` 또는 `Key 2`와 리전 ID를 확인합니다. 키 하나를 `Speech Key`로 입력합니다.

[서비스 콘솔](https://portal.azure.com/) · [공식 설정 가이드](https://learn.microsoft.com/azure/ai-services/speech-service/regions)

## KIGTTS에 연결

클라우드 음성 인식 플러그인 설정에서 이 서비스의 계정을 추가합니다. 연결 정보를 입력한 뒤 계정을 활성화하고 선택합니다.

**입력할 인증 정보** · `Speech Key`

기본 주소의 `eastasia`를 리소스의 리전 ID로 바꿉니다. 주소 형식은 `https://<region>.stt.speech.microsoft.com/speech/recognition/conversation/cognitiveservices/v1`입니다. 언어 코드는 `zh-CN`, `en-US` 같은 로캘을 사용합니다.

[API 문서](https://learn.microsoft.com/azure/ai-services/speech-service/rest-speech-to-text-short)

## 동작 확인

KIGTTS의 음성 인식 설정에서 클라우드 음성 인식을 선택합니다. 실시간 자막을 열고 선택한 언어로 짧은 문장을 말합니다.

## 연결 문제 해결

인증이 실패하면 키의 계정과 서비스 권한, 서비스 주소 및 리전을 확인합니다. 호출 한도는 서비스 콘솔에서 확인합니다. 스크린샷, 공유 파일, 문의 메시지에 키를 포함하지 마세요.
