ECOMMERCE JWT + LOMBOK - JAVA 21

REQUISITOS:
- Java 21
- Maven
- MySQL o XAMPP
- Lombok plugin instalado en IntelliJ IDEA
- Annotation Processing activado

PASOS:
1. Ejecuta database.sql en MySQL.
2. Abre el proyecto en IntelliJ IDEA.
3. Verifica application.properties.
4. Si tu MySQL tiene contraseña, agrégala en spring.datasource.password.
5. Ejecuta EcommerceApplication.
6. Entra a http://localhost:8080

USUARIOS INICIALES:
ADMIN:
usuario: admin
contraseña: 123456

VENDEDOR:
usuario: vendedor
contraseña: 123456

CLIENTE:
usuario: cliente
contraseña: 123456

FUNCIONES:
- Login con JWT.
- Registro de clientes.
- Roles: ADMIN, VENDEDOR y CLIENTE.
- CRUD de categorías.
- CRUD de productos con imagen.
- Control de stock.
- Carrito de compras.
- Cálculo automático de total.
- Generación de pedidos.
- Detalle de pedidos.
- Estados de pedido.
- Dashboard por rol.
