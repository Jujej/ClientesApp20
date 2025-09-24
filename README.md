# ClientesApp (minimal)

Projeto Android minimal com:
- Kotlin + Jetpack Compose
- Room (pré-populado com 20 clientes)
- Retrofit placeholder (ApiService.kt) — não necessário para rodar

Como abrir:
1. Baixe o ZIP e extraia.
2. Abra a pasta `ClientesApp` no Android Studio.
3. Aguarde o Gradle sincronizar (Android Studio fará o download das dependências).
4. Rode no emulador ou dispositivo.

Observações:
- O banco é pré-populado ao criar a base (20 clientes) para funcionar offline.
- Se quiser integrar uma API real, use `data.remote.ApiService` e chame `repository.syncClientes()`.
