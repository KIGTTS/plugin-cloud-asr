# Xiaomi MiMo · 음성 인식

![서비스 활성화, 인증 정보 입력, KIGTTS에서 동작 확인](setup-flow)

## 서비스 활성화 및 인증 정보 발급

샤오미 계정으로 **MiMo API 오픈 플랫폼**에 로그인합니다. 종량제 API 키를 만들고 해당 음성 모델을 사용할 수 있는지 확인한 뒤 `API Key`에 입력합니다.

[서비스 콘솔](https://platform.xiaomimimo.com/) · [공식 설정 가이드](https://mimo.mi.com/docs/zh-CN/quick-start/summary/first-api-call)

## KIGTTS에 연결

클라우드 음성 인식 플러그인 설정에서 이 서비스의 계정을 추가합니다. 연결 정보를 입력한 뒤 계정을 활성화하고 선택합니다.

**입력할 인증 정보** · `API Key`

기본 주소는 `https://api.xiaomimimo.com/v1/chat/completions`, 모델은 `mimo-v2.5-asr`입니다. `auto`(자동), `zh`(중국어), `en`(영어)을 선택할 수 있습니다. 발화 구간이 끝나면 전사 결과가 표시됩니다.

[API 문서](https://mimo.mi.com/docs/zh-CN/quick-start/usage-guide/audio/Speech-Recognition)

플러그인은 각 발화 구간이 완료될 때까지 기다리고 Base64 인코딩 후 MiMo의 10 MB 한도를 확인합니다. 잘린 결과는 실패로 표시합니다.

## 동작 확인

KIGTTS의 음성 인식 설정에서 클라우드 음성 인식을 선택합니다. 실시간 자막을 열고 선택한 언어로 짧은 문장을 말합니다.

## 연결 문제 해결

인증이 실패하면 키의 계정과 서비스 권한, 서비스 주소 및 리전을 확인합니다. 호출 한도는 서비스 콘솔에서 확인합니다. 스크린샷, 공유 파일, 문의 메시지에 키를 포함하지 마세요.
