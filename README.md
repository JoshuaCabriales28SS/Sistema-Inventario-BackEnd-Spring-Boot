<!-- Crear build de Angular  -->
# README para pasos para conectar con BackEnd

## Compilar

Construccion del build

~~~bash
ng build

~~~

<!-- Esos archivos que se encuentran en la carpeta browser se suben a la carpeta public, dentro de resources de Springboot -->
## Reconstruccion

El archivo de SNAPSHOT es el que reconstruye

~~~bash
mvn package

~~~

<!-- Se ejecuta el archivo SNAPSHOT para desplegar el proyecto -->
## Eejecucion

Ejecutar el archivo de SNAPSHOT que se encuentra en target

~~~bash
java -jar nombre_del_archivo.jar

~~~
