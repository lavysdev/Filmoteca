# Filmoteca

Aplicación Android desarrollada con Kotlin y Jetpack Compose para la práctica de PMDM, Unidad 2.

## Ejercicio 1. Aplicaciones y servicios

He consultado el apartado Running services del emulador Android 15, desde las opciones de desarrollador.

Este apartado permite consultar las aplicaciones y servicios en ejecución, los procesos asociados y su consumo de memoria RAM.
También muestra la memoria utilizada por el sistema y las aplicaciones, así como la memoria disponible.

## Ejercicio 2. Versión de Android

He consultado la información del dispositivo desde los ajustes del emulador.

El sistema operativo instalado es Android 15, correspondiente a API 35, cuyo nombre en clave es Vanilla Ice Cream.

También he comprobado información técnica como la versión del kernel, las actualizaciones de seguridad y el número de compilación.

## Ejercicio 3. Guia de estilo
Referencia consultada:
https://developer.android.com/design/ui/mobile?hl=es-419

La guía oficial de Android Developers recoge recomendaciones sobre accesibilidad, estilos, diseño, componentes y navegación para el diseño de interfaces.

## Ejercicio 4. Creación del proyecto Filmoteca

He creado el proyecto Filmoteca en Android Studio utilizando Kotlin y Jetpack Compose, con un SDK mínimo de API 26 y compilación con API 35.

He ajustado las versiones de las dependencias para conseguir una compilación correcta y he configurado el emulador Android 15 (API 35).

El proyecto lo he registrado mediante Git y lo he publicado en un repositorio público de GitHub.

## Ejercicio 5. Pruebas de la aplicación

He creado un dispositivo virtual Medium Phone con Android 15 (API 35), utilizando una imagen del sistema x86_64.

He ejecutado la aplicación Filmoteca en el emulador y comprobado que se inicia correctamente.

No ha sido necesario instalar HAXM ni modificar su configuración. La prueba la he realizado únicamente en el emulador.

## Ejercicio 6. Añadiendo contenido a la pantalla

He creado la función AboutScreen con Jetpack Compose para mostrar el nombre de la autora, una imagen y tres botones.

He utilizado Column y Row para organizar los componentes y centrar el contenido de la pantalla.

He implementado la función showToast() y la he asociado a los tres botones mediante onClick para mostrar el mensaje "Funcionalidad sin implementar".

He ejecutado la aplicación en el emulador y comprobado que los tres botones funcionan correctamente.

## Ejercicio 7. Internacionalización

Implemento la internacionalización de la aplicación para que los textos de la pantalla AboutScreen se adapten al idioma del dispositivo.

- defino las cadenas de texto en `res/values/strings.xml`
- modifico la función `AboutScreen()` para utilizar `stringResource()` en lugar de textos escritos directamente
- creo la carpeta `res/values-en` con el archivo `strings.xml` y las traducciones al inglés
- compruebo la compilación correcta del proyecto
- pruebo la aplicación en el emulador con los idiomas inglés y español, verificando que los textos se muestran correctamente

La aplicación puede mostrar los textos de la interfaz en ambos idiomas sin necesidad de modificar el código Kotlin.

## Ejercicio 8. Intents implícitos

He añadido funcionalidad a los botones de la pantalla AboutScreen mediante intents implícitos.

- creo la función `abrirPaginaWeb()`, que utiliza `Intent.ACTION_VIEW` para abrir una página web en el navegador
- asocio el botón "Ir al sitio web" a esta función, utilizando la dirección https://www.google.es
- creo la función `mandarEmail()`, que utiliza `Intent.ACTION_SENDTO` para solicitar la apertura de una aplicación de correo electrónico
- configuro el botón "Obtener soporte" con un destinatario y un asunto definidos en la tarea
- mantengo el botón "Volver" con el mensaje Toast del ejercicio anterior
- compilo correctamente el proyecto y realizo pruebas de funcionamiento en el emulador

## Ejercicio 9. Navegación entre pantallas

He implementado la navegación entre las diferentes pantallas de la aplicación Filmoteca utilizando Navigation Compose.

- añado la dependencia `navigation-compose` al proyecto
- creo las pantallas `FilmListScreen()`, `FilmDataScreen()` y `FilmEditScreen()`, manteniendo la pantalla `AboutScreen()` de los ejercicios anteriores
- creo la función `FilmotecaNavigation()` utilizando `NavController` y `NavHost` para definir las rutas de navegación
- establezco `FilmListScreen()` como pantalla principal
- configuro las transiciones entre las pantallas mediante `navController.navigate()`
- utilizo `popBackStack()` para regresar a la pantalla anterior desde los botones "Guardar", "Cancelar" y "Volver"
- implemento `popUpTo()` para regresar a la pantalla principal eliminando las pantallas acumuladas en el historial
- compruebo la compilación correcta del proyecto y el funcionamiento de las transiciones en el emulador, incluido el comportamiento del botón BACK



