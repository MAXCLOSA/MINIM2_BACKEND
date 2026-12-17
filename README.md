# MINIM2 Backend - Vídeos de soporte (EJ5)

Implementado:

- GET /media: devuelve la lista de vídeos (video, description)
- Los datos son dummies, no usa base de datos
- Modelo `Video`, método `getVideos` en `GameManagerImpl` y servicio `MediaService`

Funciona:

- La ruta responde 200 con el JSON de los vídeos
- Un vídeo no tiene descripción (null), como en el ejemplo del enunciado

Pendiente:

- Guardar los vídeos en la base de datos (no se pide)

Cómo ejecutarlo:

- Ejecutar `Main` y abrir http://localhost:8080/dsaApp/media

Proyecto del grupo (versión de la que parto, iteración 2): https://github.com/Ensucho7/EETAC-Escape-Backend/tree/v2.0-iteracio2

Cambios del mínimo: https://github.com/MAXCLOSA/MINIM2_BACKEND/compare/4fd66ed...main

App Android: https://github.com/MAXCLOSA/MINIM2_ANDROID

Evidencias:

![Consola](captures/1_backend_consola.png)

![JSON](captures/2_backend_json.png)

![Swagger](captures/3_backend_swagger.png)

![Swagger 200](captures/4_backend_swagger_200.png)
