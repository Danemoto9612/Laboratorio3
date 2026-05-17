# Laboratorio 3 - Aplicación Web JSF + JPA + MySQL
## Profesor: Diego Botia | Tecnologías: NetBeans, GlassFish, JSF, JPA, MySQL

---

## ESTRUCTURA DEL PROYECTO GENERADA

```
empresatdea/
├── src/
│   └── com/
│       ├── tdea/
│       │   ├── modelo/               ← Entidades JPA (mapeadas a tablas MySQL)
│       │   │   ├── Customer.java
│       │   │   ├── DiscountCode.java
│       │   │   ├── Manufacturer.java
│       │   │   ├── MicroMarket.java
│       │   │   ├── Product.java
│       │   │   ├── ProductCode.java
│       │   │   └── PurchaseOrder.java
│       │   ├── ejb/                  ← Session Beans (lógica de negocio)
│       │   │   ├── AbstractFacade.java
│       │   │   ├── CustomerFacade.java
│       │   │   ├── DiscountCodeFacade.java
│       │   │   ├── ManufacturerFacade.java
│       │   │   ├── MicroMarketFacade.java
│       │   │   ├── ProductFacade.java
│       │   │   ├── ProductCodeFacade.java
│       │   │   └── PurchaseOrderFacade.java
│       │   ├── controller/           ← Managed Beans JSF (controladores)
│       │   │   ├── CustomerController.java
│       │   │   ├── DiscountCodeController.java
│       │   │   ├── ManufacturerController.java
│       │   │   ├── MicroMarketController.java
│       │   │   ├── ProductController.java
│       │   │   ├── ProductCodeController.java
│       │   │   ├── PurchaseOrderController.java
│       │   │   └── util/
│       │   │       ├── JsfUtil.java
│       │   │       └── PaginationHelper.java
└── web/
    ├── index.xhtml                   ← Página principal con menú
    ├── resources/
    │   └── css/
    │       └── jsfcrud.css           ← Estilos
    ├── ui/                           ← Vistas CRUD (4 por entidad)
    │   ├── customer/
    │   │   ├── List.xhtml
    │   │   ├── Create.xhtml
    │   │   ├── Edit.xhtml
    │   │   └── View.xhtml
    │   ├── discountCode/ ...
    │   ├── manufacturer/ ...
    │   ├── microMarket/ ...
    │   ├── product/ ...
    │   ├── productCode/ ...
    │   └── purchaseOrder/ ...
    └── WEB-INF/
        ├── web.xml
        ├── persistence.xml
        └── Bundle.properties
```

---

## CÓMO IMPORTAR EN NETBEANS (pasos del laboratorio)

### Prerequisito: Configurar el Pool de Conexión en GlassFish
Antes de ejecutar, configure el DataSource en GlassFish Admin Console (puerto 4848):
1. Resources → JDBC → Connection Pools → New
   - Pool Name: `myPool`
   - Resource Type: `javax.sql.DataSource`
   - Driver: `com.mysql.jdbc.Driver`
   - URL: `jdbc:mysql://localhost:3306/sample`
   - User: `root` | Password: (su contraseña)
2. Resources → JDBC → JDBC Resources → New
   - JNDI Name: `jdbc/myPool`
   - Pool Name: `myPool`

### Pasos seguidos en el laboratorio:
1. **Paso 1-2:** Conectar base de datos `sample` desde pestaña Services de NetBeans
2. **Paso 3-6:** Crear proyecto `empresatdea` → Java Web → GlassFish → JSF
3. **Paso 7-9:** New File → Persistence → Persistence Unit → `miempresatdeaPU`
4. **Paso 10-13:** New File → Persistence → Entity Classes from Database → seleccionar todas las tablas → package `com.tdea.modelo`
5. **Paso 15-17:** New File → JavaServer Faces → JSF Pages from Entity Classes → package EJB: `com.tdea.ejb`, Controller: `com.tdea.controller`, Folder: `ui`
6. **Paso 19:** Click derecho en proyecto → Run

---

## ARQUITECTURA MVC GENERADA

```
Browser → JSF Views (XHTML)
             ↓
        Managed Beans (Controllers) → @ManagedBean @SessionScoped
             ↓
        EJB Session Beans (Facades) → @Stateless
             ↓
        JPA Entities               → @Entity
             ↓
        MySQL Database (sample)
```

### Anotaciones Java EE clave utilizadas:
| Anotación | Ubicación | Función |
|-----------|-----------|---------|
| `@Entity` | Modelos | Marca la clase como entidad JPA |
| `@Table(name=...)` | Modelos | Mapea a tabla específica de BD |
| `@Id` | Modelos | Define la clave primaria |
| `@Column(name=...)` | Modelos | Mapea a columna de BD |
| `@ManyToOne` | Modelos | Relación muchos-a-uno |
| `@OneToMany` | Modelos | Relación uno-a-muchos |
| `@NamedQuery` | Modelos | Consultas JPQL predefinidas |
| `@Stateless` | EJBs | Session bean sin estado |
| `@PersistenceContext` | EJBs | Inyecta el EntityManager |
| `@ManagedBean` | Controllers | Registra el bean en JSF |
| `@SessionScoped` | Controllers | Ciclo de vida de sesión |
| `@EJB` | Controllers | Inyecta el Session Bean |
| `@FacesConverter` | Controllers | Convierte entidades en formularios |

---

## ACTIVIDADES DEL LABORATORIO

1. **Crear nueva BD para su PPI:** Diseñar tablas relacionadas con su proyecto integrador
2. **Generar entidades:** Repetir pasos 10-13 con las nuevas tablas
3. **Modificar páginas JSF:** Personalizar las vistas generadas con estilos y campos adicionales
4. **Ejecutar en GlassFish:** Desplegar y probar todas las operaciones CRUD
