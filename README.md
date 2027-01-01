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