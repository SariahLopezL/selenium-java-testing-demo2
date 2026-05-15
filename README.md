# selenium-java-testing-demo

# Setup del Proyecto Selenium WebDriver con Java, TestNG y Maven

Este documento describe los pasos realizados para configurar el ambiente de automatización con Selenium WebDriver, Java, TestNG, Maven e IntelliJ IDEA.

## 1. Verificación de Java instalado

Primero ejecutando los siguientes comandos en PowerShell:

```powershell
java -version
javac -version
```

Recomendable para automatización con Selenium:  JDK 17

## 2. Descarga de JDK 17

Se descargó JDK 17 desde la página de Adoptium / Eclipse Temurin.

La versión seleccionada fue:

```text
Temurin JDK 17 para Windows x64
```

El archivo correcto utilizado fue el instalador con extensión `.msi`.

## 3. Instalación de JDK 17

Durante la instalación de JDK 17 se activaron las siguientes opciones:

```text
Add to PATH
Set JAVA_HOME variable
```

La opción más importante fue:

```text
Set JAVA_HOME variable
```

Esto permitió configurar automáticamente la variable de entorno `JAVA_HOME`.

## 4. Verificación de la configuración de JDK 17

Después de instalar JDK 17, abrir PowerShell y se ejecutaron los siguientes comandos:

```powershell
java -version
javac -version
echo $env:JAVA_HOME
```

El resultado:

```text
openjdk version "17.0.19"
javac 17.0.19
JAVA_HOME = C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\
```

Con esto se confirmó que JDK 17 y `JAVA_HOME` quedaron correctamente configurados.

## 5. Verificación de Maven

Verificó si Maven estaba instalado ejecutando:

```powershell
mvn -version
```

Maven no estaba instalado:

```text
mvn : El término 'mvn' no se reconoce...
```

## 6. Descarga de Maven

Se descargó Maven desde la página oficial de Apache Maven.

El archivo descargado fue:

```text
apache-maven-3.9.15-bin.zip
```

Es importante descargar el archivo `.bin.zip`, no el archivo `.src.zip`, ya que el primero contiene la versión binaria lista para usar.

## 7. Extracción de Maven

El archivo de Maven se extrajo directamente en la siguiente ruta:

```text
C:\Program Files\Apache\Maven\apache-maven-3.9.15
```

Se verificó que esta fuera la ruta correcta de instalación.

## 8. Configuración de MAVEN_HOME

En las variables de entorno de Windows se creó la variable `MAVEN_HOME` con el siguiente valor:

```text
Nombre: MAVEN_HOME
Valor: C:\Program Files\Apache\Maven\apache-maven-3.9.15
```

## 9. Configuración de Maven en el Path

En la variable de entorno `Path` se agregó la siguiente entrada:

```text
%MAVEN_HOME%\bin
```

Esto permite ejecutar comandos de Maven desde PowerShell o desde cualquier terminal.

## 10. Verificación de Maven

Después de configurar Maven, se abrió una nueva ventana de PowerShell y se ejecutó:

```powershell
mvn -version
```

El resultado fue:

```text
Apache Maven 3.9.15
Maven home: C:\Program Files\Apache\Maven\apache-maven-3.9.15
Java version: 17.0.19
```

Con esto se confirmó que Maven quedó correctamente instalado y que estaba utilizando Java 17.

## 11. Instalación de IntelliJ IDEA

Se instaló IntelliJ IDEA desde JetBrains Toolbox.

Luego se abrió IntelliJ IDEA para crear el proyecto de automatización.

## 12. Configuración de JDK 17 en IntelliJ IDEA

Al crear el proyecto, IntelliJ IDEA no mostraba automáticamente el JDK 17.

Por ese motivo, se agregó manualmente desde la opción:

```text
Add JDK from Disk...
```

La ruta seleccionada fue:

```text
C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot
```

Después de agregarlo, IntelliJ IDEA reconoció el JDK como:

```text
Eclipse Temurin 17.0.19
```

## 13. Creación del proyecto Maven

En IntelliJ IDEA se creó un nuevo proyecto con la siguiente configuración:

```text
Build system: Maven
JDK: Eclipse Temurin 17.0.19
Name: selenium-java-testing-demo
```

También se desmarcó la opción:

```text
Add sample code
```

Esto permitió crear un proyecto limpio.

## 14. Revisión del archivo pom.xml

IntelliJ IDEA creó un archivo `pom.xml` base con la siguiente información:

```xml
<groupId>org.example</groupId>
<artifactId>selenium-java-testing-demo</artifactId>
<version>1.0-SNAPSHOT</version>
```

Luego se modificó el `groupId` para personalizar el proyecto:

```xml
<groupId>com.sariah.qa</groupId>
```

## 15. Agregado de dependencias de Selenium y TestNG

En el archivo `pom.xml` se agregaron las dependencias necesarias para Selenium WebDriver y TestNG:

```xml
<dependencies>
    <!-- Selenium WebDriver -->
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.33.0</version>
    </dependency>

    <!-- TestNG -->
    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>7.11.0</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

Estas dependencias permiten utilizar Selenium WebDriver para automatizar el navegador y TestNG para organizar y ejecutar las pruebas.

## 16. Sincronización de Maven en IntelliJ IDEA

Después de modificar el archivo `pom.xml`, se sincronizó Maven desde el panel lateral de IntelliJ IDEA usando la opción:

```text
Maven > Reload All Maven Projects
```

Al inicio algunas dependencias aparecían en rojo porque Maven todavía no había sincronizado el proyecto.

Después de ejecutar el reload, las dependencias de Selenium y TestNG aparecieron correctamente en:

```text
External Libraries
```

Con esto se confirmó que Selenium y TestNG quedaron correctamente instalados en el proyecto.

## Estado final del setup

Al finalizar la configuración, el ambiente quedó preparado con las siguientes herramientas:

```text
JDK 17 configurado
JAVA_HOME configurado
Maven configurado
Maven usando Java 17
IntelliJ IDEA configurado
Proyecto Maven creado
Selenium WebDriver instalado
TestNG instalado
Dependencias sincronizadas correctamente
```
