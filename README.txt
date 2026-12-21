MI BOT TRADER PRO — PROYECTO ANDROID DEMO

CONFIGURACIÓN
- Capital virtual: USD 10,000
- Análisis objetivo: velas de 1 minuto (M1)
- Expiración binaria simulada: 1 minuto
- Plataforma objetivo: Pocket Option
- Operación: DEMO / simulación solamente

QUÉ INCLUYE ESTA ENTREGA
- Proyecto Android nativo (Java/Gradle).
- Pantalla de análisis demostrativo de velas.
- Clasificación educativa de doji e impulsos.
- Salidas CALL/PUT/SIN SEÑAL solo como ejemplo simulado.
- Reinicio del saldo virtual.
- Flujo de GitHub Actions para compilar un APK debug en la nube.

LIMITACIONES IMPORTANTES
Esta versión no contiene un feed de precios en vivo, no analiza realmente todos los mercados del mundo,
no se conecta a la cuenta de Pocket Option y no ejecuta operaciones. Las velas del botón ANALIZAR son
sintéticas. No introduzcas tu contraseña, cookies ni códigos de acceso de Pocket Option en esta app.

Pocket Option indica en su Acuerdo de Oferta Pública que puede anular o revisar operaciones realizadas
con software bot no autorizado. Por eso este proyecto se limita a análisis/educación y simulación; no
incluye automatización de clics ni acceso privado a la cuenta. Consulta siempre las condiciones vigentes
de tu cuenta y región.

COMPILAR EL APK DESDE UN TELÉFONO ANDROID (USANDO GITHUB)
Necesitarás una cuenta gratuita de GitHub y conexión a Internet.
1. Entra en https://github.com y crea un repositorio nuevo llamado MI-BOT-TRADER-PRO.
2. Sube el contenido COMPLETO de este proyecto ZIP descomprimido al repositorio (incluida la carpeta .github).
3. Abre la pestaña Actions del repositorio.
4. Selecciona “Build Android APK” y pulsa “Run workflow”.
5. Cuando termine correctamente, abre la ejecución y baja el artefacto “MI-BOT-TRADER-PRO-demo-apk”.
6. Descomprime el artefacto descargado: contiene app-debug.apk.
7. En Android, abre el APK e instala. Android puede pedir permiso para instalar desde el navegador/archivos.

COMPILAR CON ANDROID STUDIO
1. Abre la carpeta del proyecto en Android Studio.
2. Espera la sincronización de Gradle.
3. Build > Build Bundle(s) / APK(s) > Build APK(s).
4. El APK debug estará en app/build/outputs/apk/debug/app-debug.apk.

PRÓXIMAS INTEGRACIONES REALES (NO INCLUIDAS)
Para analizar precios reales se requiere una fuente de datos con licencia/API, símbolos, límites de uso y
conexión estable. Los precios de otra fuente pueden diferir de las cotizaciones de Pocket Option, por lo
que las señales externas no deben tratarse como cotización contractual de esa plataforma. La integración
con Pocket Option debe limitarse a métodos expresamente autorizados por Pocket Option.
