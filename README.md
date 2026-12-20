# ms-patua-notify

Consumidor Kafka stateless para envio de e-mails (Mailpit em desenvolvimento), push notifications (porta desacoplada), lembretes de vacina e alertas de vencimento documental, com persistência de notificações no MongoDB (`patua.notifications`, índice TTL em `expiresAt`).

## Execução local

1. Suba a infraestrutura na raiz do workspace (`docker compose up -d`).
2. Copie `.env.example` para `.env` se precisar sobrescrever valores locais.
3. Rode `mvn spring-boot:run`.

Mailpit UI: `http://localhost:8025`
Health: `http://localhost:8082/actuator/health`
