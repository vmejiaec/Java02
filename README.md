# Java02
Curso de Java 02

Hola Mundo!

# Intro

## Repositorio git

### Crear el repositorio en Github

- - git config --global user.name "vmejiaec"
- - git config --global user.email "vmejiaec@gmail.com"

### Generar la clave ssh

- ssh-keygen -t ed25519 -C "vmejiaec@gmail.com"

- Mostrar la clave pública
- cat ~/.ssh/id_ed25519.pub
- Configurar github para trabajar con la clave ssh, en Settings/SSH and GPG Keys copiar la clave pública
- Probar que la clave funciona
- ssh -T git@github.com

## Acceder al repositorio
- git clone git@github.com:vmejiaec/Java02.git

- Prueba de que se puede hacer commit y push
- Modificar README.MD 
- git status
- git add .
- git commit -m "Prueba de repositorio"
- git push

## Prueba de Java

- Crear el archivo HolaMundo.java
```JAVA
  public class HolaMundo{
    public static void main(String[] args){
      System.out.println("Hola mundo!");
    }
  }
```
- Compilar con: javac HolaMundo.java
- Ejecutar con: java HolaMundo

## Prueba de Maven

- Crear el proyecto quick start de maven
```
mvn archetype:generate 
    -DgroupId=vic 
    -DartifactId=txtFarmacia 
    -DarchetypeArtifactId=maven-archetype-quickstart 
    -DinteractiveMode=false 
    -DarchetypeVersion=1.5
```

- Compilar el proyecto
- mvn compile
- Generar el archivo .jar
- mvn package
- Verificar que está generado el .jar
- ls -la target/

- Probar a ejecutar el .jar
- java -cp target/txtFarmacia-1.0-SNAPSHOT.jar vic.App

- Para probar el test crear un método
- Editar App.java

```JAVA
public class App
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
    }

    public int Cuadrado(int x){
        
        if (x==6) {
            return 25;
        }

        return x * x;
    }
}
```

- Editar AppTest.java
```JAVA
    public void testCuadrado_Caso1(){
        App app = new App();
        // Caso 1:  cuadrado 2 = 4
        int caso1Valor = 2;
        int caso1ResEsp = 4;
        int caso1Res = app.Cuadrado(caso1Valor);
        assertEquals("El cuadrado de 2 es 4",caso1ResEsp, caso1Res);
    }

    public void testCuadrado_Caso2(){
        App app = new App();
        // Caso 2:  cuadrado 6 = 36
        int caso2Valor = 6;
        int caso2ResEsp = 36;
        int caso2Res = app.Cuadrado(caso2Valor);
        assertEquals("El cuadrado de 6 es 36",caso2ResEsp,caso2Res);
    }
```

- ejecutar las pruebas
- mvn test | grep -E "AssertionFail"

# Docker
## Crear la imagen
- Crear acrchivo Dockerfile
```
    FROM eclipse-temurin:17-jre
    WORKDIR /app
    COPY target/txtFarmacia-1.0.jar app.jar
    CMD ["java","-cp","app.jar","vic.App"]
```

- Crear la imagen
    docker build -t txtfarmacia .
- Ejecutar imagen
    docker run txtfarmacia
- Publicar la imagen
    docker login
    docker tag txtfarmacia vmejiaec/txtfarmacia:1.0
    docker push vmejiaec/txtfarmacia:1.0

- Descargar desde otra máquina y ejecutar
    docker pull vmejiaec/txtfarmacia:1.0
    docker run txtfarmacia

# Nemotécnicos de la práctica
## Comando	Recordatorio

ssh-keygen	Key Generator
ssh -T	Conexión sin terminal interactiva
javac	Java Compiler
java -cp	Class Path
mvn compile	Compilar
mvn test	Probar
mvn package	Empaquetar
mvn clean	Limpiar

# Nemotécnicos:

Parámetro	Recordatorio
archetype:generate	Generar desde una plantilla
-D	Define
groupId	Grupo
artifactId	Artefacto
archetypeArtifactId	Artefacto de la plantilla
archetypeVersion	Versión de la plantilla
interactiveMode=false	No preguntar
java -cp	Class Path
SNAPSHOT	Versión en desarrollo

Para recordar el comando de generación: GAA — Grupo, Artefacto, Arquetipo.

assertEquals(mensaje, esperado, real);

# Nemotécnicos del Dockerfile

Instrucción	Pregunta
FROM	¿De dónde parto?
WORKDIR	¿Dónde trabajo?
COPY	¿Qué necesito copiar?
CMD	¿Qué ejecuto?

Nemotécnicos de publicación
LTP — Login, Tag, Push.

# Arquitectura

Nemotécnico de las capas: DAIP.
- Dominio: ¿Qué es?
- Aplicación: ¿Qué hace?
- Infraestructura: ¿Cómo accede a los recursos externos?
- Presentación: ¿Cómo interactúa con el usuario?

![Arquitectura](./img/Arquitectura.svg)

# Directorios

```TXT
txtFarmacia/
├── pom.xml
├── Dockerfile
├── data/
│   └── medicamentos.json
└── src/
    ├── main/
    │   └── java/
    │       └── vic/
    │           ├── domain/
    │           │   ├── Medicamento.java
    │           │   └── MedicamentoRepository.java
    │           ├── application/
    │           │   └── MedicamentoService.java
    │           ├── infrastructure/
    │           │   └── MedicamentoJsonRepository.java
    │           ├── presentation/
    │           │   └── MedicamentoConsole.java
    │           └── App.java
    └── test/
```

# Responsabilidad de cada clase
Clase	Responsabilidad
Medicamento	Representar un medicamento.
MedicamentoRepository	Interfaz que define las operaciones de acceso a datos.
MedicamentoService	Gestionar las operaciones de la aplicación.
MedicamentoJsonRepository	Leer y escribir el archivo JSON.
MedicamentoConsole	Mostrar información y solicitar datos al usuario.
App	Crear los objetos, conectarlos e iniciar la aplicación.

# Medicamento Service

![MedicamentoService](./img/MedicamentoService.svg)

# Medicamentos json 

```JSON
[
    {
        "codigo":"ACE-001",
        "nombre":"Acetaminofen",
        "unidad":"UND",
        "stock":3,
        "precio_unitario":0.95,
        "laboratorio":"Bayer",
        "fecha_vencimiento":"2027-07-25"
    },
    {
        "codigo":"ACE-002",
        "nombre":"Paracetamol",
        "unidad":"UND",
        "stock":12,
        "precio_unitario":0.53,
        "laboratorio":"Bayer",
        "fecha_vencimiento":"2028-03-16"
    }
]
```

# Modificar pom.xml para leer JSON


  ## PRINCIPALES COMANDOS MAVEN
  
  mvn clean
  - Eliminar los archivos generados en target.
  
  mvn compile
  - Compilar el código fuente.
  
  mvn exec:java
  - Ejecutar la aplicación compilada.

  mvn exec:java -Dexec.args="Juan 25 Quito"
  - Ejecutar pasando parámetros: 
  
  mvn test
  - Compilar y ejecutar las pruebas unitarias.
  
  mvn package
  - Compilar, ejecutar las pruebas y generar el JAR.
  
  mvn clean compile exec:java
  - Limpiar, compilar y ejecutar la aplicación.
  
  mvn clean test
  - Limpiar, compilar y ejecutar las pruebas unitarias.

```XML
<?xml version="1.0" encoding="UTF-8"?>

<project xmlns="http://maven.apache.org/POM/4.0.0">
  <modelVersion>4.0.0</modelVersion>

  <!-- Identificación del proyecto -->
  <groupId>vic</groupId>
  <artifactId>farmacia</artifactId>
  <version>1.0-SNAPSHOT</version>

  <properties>
    <maven.compiler.release>17</maven.compiler.release>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <exec.mainClass>vic.App</exec.mainClass>
  </properties>

  <!-- Bibliotecas externas que necesita el proyecto -->
  <dependencies>
    <!-- Gson: convertir objetos Java a JSON y viceversa -->
    <dependency>
      <groupId>com.google.code.gson</groupId>
      <artifactId>gson</artifactId>
      <version>2.15.0</version>
    </dependency>

    <!-- JUnit 5: creación de pruebas unitarias -->
    <dependency>
      <groupId>org.junit.jupiter</groupId>
      <artifactId>junit-jupiter</artifactId>
      <version>5.11.0</version>
      <scope>test</scope>
    </dependency>
  </dependencies>

  <build>
    <plugins>
      <!-- Plugin encargado de compilar el código Java -->
      <plugin>
        <artifactId>maven-compiler-plugin</artifactId>
        <version>3.13.0</version>
      </plugin>
      <!-- Plugin encargado de ejecutar las pruebas unitarias -->
      <plugin>
        <artifactId>maven-surefire-plugin</artifactId>
        <version>3.3.0</version>
      </plugin>
    </plugins>
  </build>

</project>
  
```

# Organización por capas de Medicamentos

![MedicamentoCapas](./img/MedicamentosCapas.png)
