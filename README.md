# 🏗️ Sistema de Gestión de Proyectos de Construcción

Aplicación de escritorio en Java y MySQL diseñada para administrar obras civiles, controlar presupuestos por etapa y generar reportes financieros detallados.

## 📸 Vista previa y arquitectura

### 1. Inicio de sesión y seguridad
<img width="613" height="500" alt="Captura de pantalla 2026-12-10 210559" src="https://github.com/user-attachments/assets/c13145fb-3896-4004-9776-1fded5ef5ef2" />


*Acceso controlado mediante autenticación de usuarios con contraseñas encriptadas en la base de datos.*

### 2. Gestión de obras, clientes y contratistas
<img width="667" height="452" alt="Captura de pantalla 2026-12-10 210653" src="https://github.com/user-attachments/assets/02383024-2a8f-42be-96bf-07796888d7b3" />
<img width="1366" height="768" alt="JCalendar" src="https://github.com/user-attachments/assets/04f432f6-1cf7-4801-9606-7b22d84ed859" />


*Operaciones completas de registro, consulta, edición y eliminación (CRUD), utilizando `JComboBox` dinámicos vinculados a llaves foráneas y selectores de fecha con `JCalendar`.*

### 3. Reportes financieros por etapa
<img width="816" height="570" alt="Reportes" src="https://github.com/user-attachments/assets/9e9bc118-13f7-43b3-ab29-f5858a162598" />

*Cálculo automático de inversión por etapa y costo total de obra, discriminando mano de obra, IVA (19%) e impuesto a materiales importados (20%).*

### 4. Base de datos y diagramas (Workbench y Astah)
<img width="741" height="562" alt="Captura de pantalla 2026-12-10 171454" src="https://github.com/user-attachments/assets/1bc1b3fc-1e87-4090-89ef-f07b9ad199c5" />
<img width="963" height="535" alt="Captura de pantalla 2026-12-10 172003" src="https://github.com/user-attachments/assets/9b5a20c9-c48a-45a3-943d-9e53e6f14629" />

*Modelo relacional normalizado compuesto por 8 tablas interconectadas y arquitectura separada por capas (Modelos/POJOs, clases Admin/DAO, Vistas y Conexión JDBC).*

---

## 🛠️ Tecnologías utilizadas
* **Lenguaje e interfaz:** Java (Swing), NetBeans IDE
* **Base de datos:** MySQL, MySQL Workbench, JDBC
* **Librerías y modelado:** JCalendar, Astah UML

## 🚀 Cómo ejecutar el proyecto
1. **Importar base de datos:** Abre MySQL Workbench, ejecuta el archivo `.sql` incluido en la carpeta del proyecto para crear las 8 tablas y los datos de prueba.
2. **Configurar conexión:** Abre el proyecto en NetBeans, entra a la clase de conexión (`Conexion.java`) y coloca el usuario y contraseña de tu servidor MySQL local.
3. **Ejecutar:** Verifica que las librerías `.jar` (conector MySQL y JCalendar) estén cargadas en *Libraries* y ejecuta la ventana principal de inicio de sesión.
