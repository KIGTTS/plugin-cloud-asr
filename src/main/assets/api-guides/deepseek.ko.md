# DeepSeek · 음성 인식

![서비스 활성화, 인증 정보 입력, KIGTTS에서 동작 확인](setup-flow)

## 서비스 활성화 및 인증 정보 발급

DeepSeek API 플랫폼에 로그인하고 **API Keys**에서 키를 생성합니다. 계정에서 음성 인식을 호출할 수 있는지 확인한 뒤 플러그인의 `API Key`에 입력합니다.

[서비스 콘솔](https://platform.deepseek.com/api_keys) · [공식 설정 가이드](https://api-docs.deepseek.com/zh-cn/api/deepseek-api/)

## KIGTTS에 연결

클라우드 음성 인식 플러그인 설정에서 이 서비스의 계정을 추가합니다. 연결 정보를 입력한 뒤 계정을 활성화하고 선택합니다.

**입력할 인증 정보** · `API Key`

서비스 주소는 `https://api.deepseek.com/v1/tools/asr`입니다. 언어는 자동으로 감지하며, 음성 구간이 끝나면 전사 결과가 표시됩니다.

[API 문서](https://api-docs.deepseek.com/zh-cn/api/asr/)

## 동작 확인

KIGTTS의 음성 인식 설정에서 클라우드 음성 인식을 선택합니다. 실시간 자막을 열고 선택한 언어로 짧은 문장을 말합니다.

## 연결 문제 해결

인증이 실패하면 키의 계정과 서비스 권한, 서비스 주소 및 리전을 확인합니다. 호출 한도는 서비스 콘솔에서 확인합니다. 스크린샷, 공유 파일, 문의 메시지에 키를 포함하지 마세요.
