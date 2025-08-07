# IBM MQ
> 신뢰성, 보안, 트랜잭션이 중요한 대기업, 금융, 항공 등 미션 크리티컬 시스템에서는 IBM MQ가 적합
>

## 🧾 IBM MQ vs RabbitMQ 비교

### 📌 기본 정보

| 항목       | IBM MQ                                     | RabbitMQ                                         |
|------------|---------------------------------------------|--------------------------------------------------|
| **개발사** | IBM                                         | Erlang 기반, 오픈소스 (Pivotal/VMware)           |
| **라이선스** | 상용 (유료)                                 | 오픈소스 (무료), 상용 옵션 있음                   |
| **설치 환경** | 대기업용, 메인프레임, 분산 시스템 등        | 클라우드/웹 기반 애플리케이션 등                 |
| **주요 프로토콜** | MQI, JMS, MQTT 등                        | AMQP, STOMP, MQTT 등                             |

---

### ⚖️ 주요 차이점

| 항목             | IBM MQ                                               | RabbitMQ                                             |
|------------------|------------------------------------------------------|------------------------------------------------------|
| **신뢰성**        | 매우 높음 (금융, 항공 등 미션 크리티컬 환경에 적합) | 높지만 IBM MQ만큼 강력하진 않음                     |
| **전송 보장 방식** | Once-only delivery (중복 없이 정확히 한 번) 지원     | 기본적으로 at-least-once, 정확히 한 번은 직접 구현 필요 |
| **성능**          | 고신뢰성 중심이라 성능보다 안정성 우선               | 경량, 빠른 메시징에 적합                             |
| **관리 도구**     | IBM MQ Explorer 등 강력한 GUI 도구                   | 웹 기반 관리 콘솔, CLI 도구                          |
| **메시지 모델**   | 큐 중심 (Point-to-Point), Pub/Sub 모두 지원          | Pub/Sub, Routing, Topic 기반 등 다양하게 구성 가능  |
| **표준 지원**     | JMS, MQTT, REST API 등 다양한 표준 지원              | AMQP 기본, 플러그인으로 다양한 표준 가능            |

---

### 📝 요약: 어떤 환경에 적합한가?

| 구분        | 적합한 환경                                                       |
|-------------|--------------------------------------------------------------------|
| **IBM MQ**   | 신뢰성, 보안, 트랜잭션이 중요한 **대기업, 금융, 항공 등 미션 크리티컬 시스템** |
| **RabbitMQ** | 성능, 확장성, 간편한 설정이 중요한 **웹, 클라우드 기반 마이크로서비스 환경**   |


## IBM MQ 구성 요소

| 구성 요소 | 설명 |
| --- | --- |
| **Queue Manager (QMGR)** | 메시지 큐를 관리하는 핵심 프로세스 |
| **Queue** | 메시지가 저장되는 공간 (대기열) |
| **Message** | 송수신되는 데이터 단위 (텍스트, JSON, XML 등 가능) |
| **Channel** | 네트워크를 통해 메시지를 주고받는 통로 |
| **Listener** | 네트워크 포트에서 연결 요청을 대기 |
| **Client** | MQ 서버에 연결하여 메시지를 주고받는 외부 애플리케이션 |

# 동작 방식

> 💬 MQ는 기본적으로 *비동기 방식*으로 동작하기 때문에, 송신자와 수신자가 동시에 실행되고 있지 않아도 메시지가 유실되지 않고 전송된다
>
1. 프로듀서가 메시지를 큐에 보냄
2. 큐 매니저가 메시지를 저장하고 관리
3. 컨슈머가 큐에서 메시지를 꺼내 사용
4. 처리 완료 시 메시지 삭제(또는 보관)

## IBM MQ를 사용하는 이유

- 동기/비동기 처리 구분 없이 안정적 데이터 전송 가능
- 신뢰성 매우 높음 (금융, 항공 등 미션 크리티컬 환경에 적합)
- Once-only delivery (중복없이 정확히 한번) 전송 보장
- 장애 복구 시에도 메시지 유실 방지

##  MQ 설치 및 서버 구축

### **설치 전 준비**

- IBM 공식 홈페이지(https://www.ibm.com/kr-ko/products/mq)에서 MQ 설치 파일 다운로드
- Windows용 MQ 설치 버전 선택 (주로 IBM MQ for Developers 사용)
 
## MQ 서버 구축 명령어 요약  (runmqsc 명령어)
```shell
# 시스템에 있는 큐 관리자의 이름 및 세부사항 표시
dspmqver

# Queue Manager 생성
crtmqm '큐매니저 명'
strmqm '큐매니저 명'

# Listener 시작
DEFINE LISTENER('TCP.LISTENER') TRPTYPE(TCP) PORT(1414) // Default Port : 1414
START LISTENER('TCP.LISTENER')

# 서버-클라이언트 연결 채널 생성
DEFINE CHANNEL('DEV.APP.SVRCONN') CHLTYPE(SVRCONN) TRPTYPE(TCP)

# 큐 생성
DEFINE QLOCAL('MY.QUEUE')

# 인증 사용자 접근 허용 (권한 부여)
SET AUTHREC OBJTYPE(QMGR) PRINCIPAL('app') AUTHADD(CONNECT)
SET AUTHREC PROFILE('MY.QUEUE') OBJTYPE(QUEUE) PRINCIPAL('app') AUTHADD(ALL)
```

## 서버-클라이언트 테스트 (Local)
![img.png](img.png)
