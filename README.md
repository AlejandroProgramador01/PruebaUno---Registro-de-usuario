# ProyectoUno

## 📄 Descripción
Proyecto de ejemplo con **Spring Boot 3.5.6** para registrar usuarios y sus teléfonos.  
Permite:

- Registrar usuarios con nombre, email, contraseña y teléfonos.
- Validar formato de email y contraseña.
- Gestionar fechas de creación, modificación y último login.
- Generar un token único por usuario.
- Probar endpoints vía **Swagger**.

---

## 🛠 Tecnologías utilizadas

- **Java 21**
- **Spring Boot 3.5.6**
- **H2 Database** (en memoria)
- **JPA / Hibernate**
- **Lombok** (getters, setters, constructores automáticos)
- **MapStruct** (mapeo DTO ↔ Entity)
- **Jakarta Validation** (validaciones @Pattern, @ValidPassword)
- **JUnit 5 + Mockito** (pruebas unitarias)
- **Swagger** (documentación de endpoints)
- **Maven** (gestión de dependencias)

---

## 📦 Estructura del proyecto

ProyectoUno/
│
├─ src/main/java/com/bhrk/ProyectoUno/
│ ├─ controller/ # Endpoints REST
│ ├─ dto/ # Clases DTO (UserRequestDTO, UserResponseDTO, PhoneDTO)
│ ├─ exception/ # Excepciones personalizadas
│ ├─ handler/ # Manejo global de excepciones
│ ├─ mapper/ # MapStruct (UserMapper, PhoneMapper)
│ ├─ model/ # Entidades JPA (UserModel, PhoneModel)
│ ├─ repository/ # Repositorios JPA
│ └─ service/ # Lógica de negocio (UserService, UserServiceImpl)
│
├─ src/main/resources/
│ └─ application.properties
│
├─ src/test/java/com/bhrk/ProyectoUno/service/
│ └─ UserServiceImplTest.java # Pruebas unitarias
│
├─ pom.xml
└─ README.md


---

## 🚀 Endpoints

| Método | Ruta | Descripción |
|--------|------|------------|
| POST   | /api/users/register | Registrar un usuario |

**Ejemplo JSON de request:**
```json
{
  "name": "Juan Pérez",
  "email": "juan@example.com",
  "password": "Abc12345",
  "phones": [
    {
      "number": "1234567",
      "cityCode": "1",
      "countryCode": "57"
    }
  ]
}
```

**Ejemplo JSON de response:**
```json
{
"id": "uuid-generado",
"creationDate": "2025-10-19T15:00:00",
"modifiedDate": "2025-10-19T15:00:00",
"lastLoginDate": "2025-10-19T15:00:00",
"token": "uuid-generado",
"isActive": true
}
```

🧪 Pruebas unitarias

Ubicadas en src/test/java/com/bhrk/ProyectoUno/service/UserServiceImplTest.java.
Se testean principalmente:

Crear usuario correctamente.

Lanzar DuplicateEmailException si el email ya existe.

Verificar que los métodos del repositorio y mappers son llamados correctamente con Mockito.

📖 Diagrama de la solución (modelo de datos)
UserModel
+ id: UUID
+ name: String
+ email: String
+ password: String
+ creationDate: Date
+ modifiedDate: Date
+ lastLoginDate: Date
+ token: UUID
+ isActive: boolean
+ phones: List<PhoneModel>
  |
  | 1..*
  v
  PhoneModel
+ id: Long
+ number: String
+ cityCode: String
+ countryCode: String
+ user: UserModel

📌 Notas

Swagger disponible en http://localhost:8080/swagger-ui/index.html una vez que la app esté corriendo.

Base de datos H2 en memoria para pruebas, configurable en application.properties.

DTOs y entidades se mapean automáticamente con MapStruct.

Validaciones de email y password activas mediante Jakarta Validation.

🛠 Cómo correr el proyecto

Clonar el repositorio.

Abrir en IntelliJ IDEA o tu IDE preferido.

Ejecutar Maven → mvn clean install.

Ejecutar la aplicación (SpringBootApplication).

Probar endpoints con Postman o Swagger UI.


