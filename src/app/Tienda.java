package app;

import java.util.Locale;
import javax.swing.table.DefaultTableModel;

// Cada modelo contiene las filas y columnas que muestra una tabla (JTable)
public class Tienda {

	private DefaultTableModel modeloLaptops;
	private DefaultTableModel modeloVentas;
	private DefaultTableModel modeloClientes;
	private int numeroLaptop;
	private int numeroVenta;
	private int numeroCliente;

	public Tienda() {
		numeroLaptop = 0;
		numeroVenta = 0;
		numeroCliente = 0;

		// El número de cada columna se usa en getDatoLaptop(fila, columna)
		modeloLaptops = new DefaultTableModel();
		modeloLaptops.addColumn("Código");           // 0
		modeloLaptops.addColumn("Marca");            // 1
		modeloLaptops.addColumn("Modelo");           // 2
		modeloLaptops.addColumn("Procesador");       // 3
		modeloLaptops.addColumn("RAM");              // 4
		modeloLaptops.addColumn("Almacenamiento");   // 5
		modeloLaptops.addColumn("Pantalla");         // 6
		modeloLaptops.addColumn("Sistema");          // 7
		modeloLaptops.addColumn("Precio S/.");       // 8
		modeloLaptops.addColumn("Descuento");        // 9
		modeloLaptops.addColumn("Precio final S/."); // 10
		modeloLaptops.addColumn("Stock");            // 11

		modeloVentas = new DefaultTableModel();
		modeloVentas.addColumn("N° venta");          // 0
		modeloVentas.addColumn("Código");            // 1
		modeloVentas.addColumn("Producto");          // 2
		modeloVentas.addColumn("Cód. cliente");      // 3
		modeloVentas.addColumn("Cliente");           // 4
		modeloVentas.addColumn("DNI / RUC");         // 5
		modeloVentas.addColumn("Cantidad");          // 6
		modeloVentas.addColumn("Precio unit. S/.");  // 7
		modeloVentas.addColumn("Importe total S/."); // 8

		// El número de cada columna se usa en getDatoCliente(fila, columna)
		modeloClientes = new DefaultTableModel();
		modeloClientes.addColumn("Código");                // 0
		modeloClientes.addColumn("Tipo");                  // 1
		modeloClientes.addColumn("Nombre / Razón social"); // 2
		modeloClientes.addColumn("RUC / DNI");             // 3
		modeloClientes.addColumn("Contacto");              // 4
		modeloClientes.addColumn("Teléfono");              // 5
		modeloClientes.addColumn("Correo");                // 6
		modeloClientes.addColumn("Dirección");             // 7

		registrarLaptop("Lenovo", "IdeaPad 3", "Intel Core i5", "8 GB", "512 GB SSD",
				"15.6\"", "Windows 11", 2199.90, 8);
		registrarLaptop("HP", "ProBook 440", "Intel Core i7", "16 GB", "512 GB SSD",
				"14\"", "Windows 11 Pro", 3899.00, 5);
		registrarLaptop("Asus", "VivoBook 15", "AMD Ryzen 5", "8 GB", "256 GB SSD",
				"15.6\"", "Windows 11", 1899.50, 3);
		registrarLaptop("Dell", "Latitude 3440", "Intel Core i5", "16 GB", "512 GB SSD",
				"14\"", "Windows 11 Pro", 3299.00, 4);

		registrarCliente("Persona natural", "Rosa Quispe Mamani", "45678912", "",
				"987654321", "rquispe@gmail.com", "Av. Arequipa 1450, Lima");
		registrarCliente("Empresa", "Soluciones Andinas SAC", "20512345678", "Jorge Salas",
				"014567890", "compras@solucionesandinas.pe", "Jr. Huallaga 320, Lima");
	}

	// Calcula el porcentaje de descuento según el precio de la laptop
	public int calcularDescuento(double precio) {
		if (precio <= 2000) {
			return 10;
		}
		else if (precio <= 3000) {
			return 15;
		}
		else {
			return 20;
		}
	}

	// Calcula el precio final de la laptop
	// después de aplicar el descuento correspondiente.
	public double calcularPrecioFinal(double precio) {
		double descuento;
		double precioFinal;

		descuento = calcularDescuento(precio);
		precioFinal = precio - (precio * descuento / 100);
		return Math.round(precioFinal * 100) / 100.0;
	}

	public DefaultTableModel getModeloLaptops() {
		return modeloLaptops;
	}

	public DefaultTableModel getModeloVentas() {
		return modeloVentas;
	}

	public DefaultTableModel getModeloClientes() {
		return modeloClientes;
	}

	// Clientes: Registra un nuevo cliente y genera su código automáticamente
	public void registrarCliente(String tip, String nom, String doc, String con,
			String tel, String cor, String dir) {
		numeroCliente++;
		modeloClientes.addRow(new Object[] { String.format("C%03d", numeroCliente),
				tip, nom, doc, con, tel, cor, dir });
	}

	// Clientes: Actualiza los datos del cliente sin modificar su código
	public void actualizarCliente(int fila, String tip, String nom, String doc,
			String con, String tel, String cor, String dir) {
		modeloClientes.setValueAt(tip, fila, 1);
		modeloClientes.setValueAt(nom, fila, 2);
		modeloClientes.setValueAt(doc, fila, 3);
		modeloClientes.setValueAt(con, fila, 4);
		modeloClientes.setValueAt(tel, fila, 5);
		modeloClientes.setValueAt(cor, fila, 6);
		modeloClientes.setValueAt(dir, fila, 7);
	}

	// Clientes: Elimina el cliente seleccionado
	public void eliminarCliente(int fila) {
		modeloClientes.removeRow(fila);
	}

	// Clientes: Obtiene datos específico del cliente seleccionado
	public String getDatoCliente(int fila, int columna) {
		return modeloClientes.getValueAt(fila, columna).toString();
	}

	// Clientes: Retorna la fila del primer cliente cuyo código, nombre o DNI/RUC
	// contiene el texto buscado, o -1 si ninguno coincide
	public int buscarCliente(String busqueda) {
		busqueda = busqueda.toLowerCase();
		for (int i = 0; i < modeloClientes.getRowCount(); i++) {
			if (getDatoCliente(i, 0).toLowerCase().contains(busqueda)
					|| getDatoCliente(i, 2).toLowerCase().contains(busqueda)
					|| getDatoCliente(i, 3).toLowerCase().contains(busqueda)) {
				return i;
			}
		}
		return -1;
	}

	// Clientes: Comprueba si el DNI/RUC ya está registrado en otro cliente.
	// filaExcluida es la fila que se está actualizando (-1 al registrar).
	public boolean existeDocumentoCliente(String documento, int filaExcluida) {
		for (int i = 0; i < modeloClientes.getRowCount(); i++) {
			if (i != filaExcluida && getDatoCliente(i, 3).equals(documento)) {
				return true;
			}
		}
		return false;
	}

	// Laptop: Registro
	public void registrarLaptop(String mar, String mod, String pro, String ram, String alm,
			String pan, String sis, double pre, int sto) {
		numeroLaptop++;
		modeloLaptops.addRow(new Object[] { String.format("L%03d", numeroLaptop),
				mar, mod, pro, ram, alm, pan, sis, formatear(pre), calcularDescuento(pre) + "%",
				formatear(calcularPrecioFinal(pre)), sto });
	}

	// El código no cambia al actualizar
	public void actualizarLaptop(int fila, String mar, String mod, String pro, String ram,
			String alm, String pan, String sis, double pre, int sto) {
		modeloLaptops.setValueAt(mar, fila, 1);
		modeloLaptops.setValueAt(mod, fila, 2);
		modeloLaptops.setValueAt(pro, fila, 3);
		modeloLaptops.setValueAt(ram, fila, 4);
		modeloLaptops.setValueAt(alm, fila, 5);
		modeloLaptops.setValueAt(pan, fila, 6);
		modeloLaptops.setValueAt(sis, fila, 7);
		modeloLaptops.setValueAt(formatear(pre), fila, 8);
		modeloLaptops.setValueAt(calcularDescuento(pre) + "%", fila, 9);
		modeloLaptops.setValueAt(formatear(calcularPrecioFinal(pre)), fila, 10);
		modeloLaptops.setValueAt(sto, fila, 11);
	}

	// Las ventas realizadas se conservan
	public void eliminarLaptop(int fila) {
		modeloLaptops.removeRow(fila);
	}

	public String getDatoLaptop(int fila, int columna) {
		return modeloLaptops.getValueAt(fila, columna).toString();
	}

	// El precio se guarda como texto con punto decimal (ver formatear),
	// por eso se puede volver a convertir a número con parseDouble
	public double getPrecio(int fila) {
		return Double.parseDouble(getDatoLaptop(fila, 8));
	}

	public int getStock(int fila) {
		return Integer.parseInt(getDatoLaptop(fila, 11));
	}

	public double calcularImporte(int can, double pre) {
		return can * pre;
	}

	// Laptop: Retorna un texto con una línea por cada laptop con stock cuyo
	// precio está entre minimo y maximo, o un texto vacío si no hay ninguna
	public String buscarPorPrecio(double minimo, double maximo) {
		String lista = "";
		for (int i = 0; i < modeloLaptops.getRowCount(); i++) {
			if (getPrecio(i) >= minimo && getPrecio(i) <= maximo && getStock(i) > 0) {
				lista = lista + getDatoLaptop(i, 0) + " - " + getDatoLaptop(i, 1) + " "
						+ getDatoLaptop(i, 2) + " (S/. " + getDatoLaptop(i, 8) + ")\n";
			}
		}
		return lista;
	}

	// Clientes: Texto con el que se muestra el cliente en la ventana de ventas
	public String describirCliente(int fila) {
		return getDatoCliente(fila, 0) + " - " + getDatoCliente(fila, 2)
				+ " (" + getDatoCliente(fila, 3) + ")";
	}

	// La venta guarda una copia del producto, del cliente y del precio del momento
	public void registrarVenta(int fila, int filaCliente, int can) {
		double precio, importe;
		precio = calcularPrecioFinal(getPrecio(fila));
		importe = calcularImporte(can, precio);
		numeroVenta++;
		modeloVentas.addRow(new Object[] { String.format("V%03d", numeroVenta),
				getDatoLaptop(fila, 0),
				getDatoLaptop(fila, 1) + " " + getDatoLaptop(fila, 2),
				getDatoCliente(filaCliente, 0), getDatoCliente(filaCliente, 2),
				getDatoCliente(filaCliente, 3), can, formatear(precio), formatear(importe) });
		modeloLaptops.setValueAt(getStock(fila) - can, fila, 11);
	}

	// Si la laptop ya no existe en el catálogo, no hay stock que devolver
	public void eliminarVenta(int fila) {
		String codigo;
		int cantidad, filaLaptop;
		codigo = modeloVentas.getValueAt(fila, 1).toString();
		cantidad = Integer.parseInt(modeloVentas.getValueAt(fila, 6).toString());
		filaLaptop = buscarFila(modeloLaptops, codigo);
		if (filaLaptop != -1) {
			modeloLaptops.setValueAt(getStock(filaLaptop) + cantidad, filaLaptop, 11);
		}
		modeloVentas.removeRow(fila);
	}

	// Busca un código en la primera columna y retorna su fila, o -1 si no existe
	public int buscarFila(DefaultTableModel modelo, String codigo) {
		for (int i = 0; i < modelo.getRowCount(); i++) {
			if (modelo.getValueAt(i, 0).toString().equalsIgnoreCase(codigo)) {
				return i;
			}
		}
		return -1;
	}

	// Locale.US asegura el punto decimal en cualquier computadora
	public String formatear(double monto) {
		return String.format(Locale.US, "%.2f", monto);
	}
}
