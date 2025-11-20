# Sistema de Gestión de Veterinaria

Sistema de gestión para veterinaria desarrollado en Java con base de datos MySQL usando XAMPP.

## Requisitos Previos

- Java JDK 24 o superior
- Maven
- XAMPP (con MySQL y phpMyAdmin)

## Configuración de la Base de Datos

### Paso 1: Iniciar XAMPP

1. Abre XAMPP Control Panel
2. Inicia el servicio **Apache** (opcional, solo si quieres usar phpMyAdmin)
3. Inicia el servicio **MySQL**

### Paso 2: Crear la Base de Datos

1. Abre phpMyAdmin en tu navegador: `http://localhost/phpmyadmin`
2. Ve a la pestaña "SQL"
3. Copia y pega el contenido del archivo `database/veterinaria.sql`
4. Haz clic en "Continuar" o presiona F5

**O alternativamente desde la línea de comandos:**

```bash
mysql -u root -p < database/veterinaria.sql
```

### Paso 3: Verificar la Configuración

El archivo `src/main/resources/database.properties` contiene la configuración de conexión:

```properties
db.url=jdbc:mysql://localhost:3306/veterinaria?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
db.user=root
db.password=
```

**Nota:** Si tu contraseña de MySQL no está vacía, edita el archivo `database.properties` y cambia `db.password=` por tu contraseña.

## Compilación y Ejecución

### Compilar el proyecto

```bash
mvn clean compile
```

### Ejecutar el proyecto

```bash
mvn exec:java
```

O si prefieres compilar y ejecutar manualmente:

```bash
mvn clean package
java -cp target/pryVeterinaria-1.0-SNAPSHOT.jar com.mycompany.pryveterinaria.PryVeterinaria
```

## Estructura del Proyecto

```
pryVeterinaria/
├── database/
│   └── veterinaria.sql          # Script SQL para crear la base de datos
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       ├── mycompany/
│       │       │   └── pryveterinaria/
│       │       │       └── PryVeterinaria.java    # Clase principal
│       │       └── veterinaria/
│       │           ├── database/                  # Conexión a BD (Singleton)
│       │           ├── repository/                # Repositorios para persistencia
│       │           ├── builder/                   # Patrón Builder
│       │           ├── observer/                  # Patrón Observer
│       │           ├── singleton/                 # Patrón Singleton
│       │           └── strategy/                  # Patrón Strategy
│       └── resources/
│           └── database.properties                # Configuración de BD
└── pom.xml
```

## Patrones de Diseño Implementados

1. **Singleton**: `ConexionBD` y `ScannerSingleton`
2. **Builder**: `ClienteBuilder`, `VeterinarioBuilder`, `ProductoBuilder`
3. **Observer**: Sistema de notificaciones para eventos (ventas, citas, stock bajo)
4. **Strategy**: Estrategias de cálculo de descuentos en ventas

## Funcionalidades

- Gestión de Clientes
- Gestión de Veterinarios
- Gestión de Productos
- Registro de Ventas (con estrategias de descuento)
- Registro de Citas/Turnos
- Reportes:
  - Stock (mínimo, máximo, promedio)
  - Turnos por especialidad
  - Productos más/menos vendidos

## Solución de Problemas

### Error de conexión a la base de datos

- Verifica que MySQL esté ejecutándose en XAMPP
- Verifica que la base de datos `veterinaria` exista
- Verifica las credenciales en `database.properties`

### Error al compilar

- Verifica que Maven esté instalado: `mvn --version`
- Verifica que Java JDK 24 esté instalado: `java -version`
- Ejecuta `mvn clean install` para descargar dependencias

## Notas

- El proyecto usa MySQL 8.0.33
- La base de datos se crea automáticamente si no existe al ejecutar el script SQL
- Los datos se persisten en la base de datos MySQL


