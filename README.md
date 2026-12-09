# Mi PC Lista

Sistema de escritorio en Java (Swing) para que los vendedores administren laptops y clientes, y registren ventas.

## Qué hace

- **Productos:** tabla con las características, el precio y el stock de cada laptop. Permite consultar por código, registrar, actualizar y eliminar.
- **Clientes:** personas naturales (DNI de 8 dígitos) y empresas (RUC de 11 dígitos). Permite buscar por código, nombre o DNI/RUC, registrar, actualizar y eliminar. No admite dos clientes con el mismo DNI/RUC.
- **Ventas:** se elige una laptop de la tabla, un cliente registrado y la cantidad, y se vende. Cada venta guarda el producto, el código, nombre y DNI/RUC del cliente, el precio unitario con descuento y el importe total, y descuenta el stock. Si luego se modifica o elimina el cliente, la venta conserva los datos del momento. Permite consultar por número y eliminar; al eliminar una venta, las unidades vuelven al stock si la laptop sigue en el catálogo.

Los datos están en memoria y se pierden al cerrar el programa. Al iniciar hay cuatro laptops y dos clientes de ejemplo. Los códigos (`L001`, `C001`, `V001`) se generan automáticamente.

## Cómo importarlo y ejecutarlo en Eclipse

Requiere Java 15 o superior.

1. Elija **File > Import > General > Existing Projects into Workspace**.
2. En **Select root directory**, elija la carpeta del proyecto.
3. Marque `mi-pc-lista-java` y pulse **Finish**.
4. Abra `src/app/MenuPrincipal.java`, haga clic derecho y elija **Run As > Java Application**.

## Clases

| Clase | Función |
|---|---|
| `MenuPrincipal` | Inicia el programa y abre las demás ventanas. |
| `VentanaProductos` | Muestra y administra las laptops. |
| `VentanaClientes` | Muestra y administra los clientes. |
| `VentanaVentas` | Registra, muestra y elimina ventas. |
| `Tienda` | Guarda las filas de laptops, clientes y ventas en tres `DefaultTableModel`, que las tablas (`JTable`) muestran. |

Las ventanas de productos y ventas usan `JDialog` modal: hay que cerrar una para abrir la otra.

Las imágenes están en `src/imagenes`.
