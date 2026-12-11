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

		modeloLaptops = new DefaultTableModel();
		modeloLaptops.addColumn("Código");
		modeloLaptops.addColumn("Marca");
		modeloLaptops.addColumn("Modelo");
		modeloLaptops.addColumn("Procesador");
		modeloLaptops.addColumn("RAM");
		modeloLaptops.addColumn("Almacenamiento");
		modeloLaptops.addColumn("Pantalla");
		modeloLaptops.addColumn("Sistema");
		modeloLaptops.addColumn("Precio S/.");
		modeloLaptops.addColumn("Descuento");
		modeloLaptops.addColumn("Precio final S/.");
		modeloLaptops.addColumn("Stock");

		modeloVentas = new DefaultTableModel();
		modeloVentas.addColumn("N° venta");
		modeloVentas.addColumn("Código");
		modeloVentas.addColumn("Producto");
		modeloVentas.addColumn("Cód. cliente");
		modeloVentas.addColumn("Cliente");
		modeloVentas.addColumn("DNI / RUC");
		modeloVentas.addColumn("Cantidad");
		modeloVentas.addColumn("Precio unit. S/.");
		modeloVentas.addColumn("Importe total S/.");
		
		modeloClientes = new DefaultTableModel();
		modeloClientes.addColumn("Código");
		modeloClientes.addColumn("Tipo");
		modeloClientes.addColumn("Nombre / Razón social");
		modeloClientes.addColumn("RUC / DNI");
		modeloClientes.addColumn("Contacto");
		modeloClientes.addColumn("Teléfono");
		modeloClientes.addColumn("Correo");
		modeloClientes.addColumn("Dirección");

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
	//Calcula el precio final de la laptop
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
	
	//Clientes: Registra un nuevo cliente y genera su código automáticamente
	
	public void registrarCliente(String tip, String nom, String doc, String con,
	        String tel, String cor, String dir) {

	    numeroCliente++;
	    modeloClientes.addRow(new Object[] {
	        String.format("C%03d", numeroCliente),
	        tip, nom, doc, con, tel, cor, dir });
	}
	
	//Clientes: Actualiza los datos del cliente sin modificar su código
	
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
	
	//Clientes: Obtiene datos específico del cliente seleccionado
	public String getDatoCliente(int fila, int columna) {
	    return modeloClientes.getValueAt(fila, columna).toString();
	}
	
	// Clientes: Comprueba si el cliente coincide con el texto de búsqueda
	public boolean coincideBusquedaCliente(int fila, String busqueda) {

	    busqueda = busqueda.trim().toLowerCase(Locale.ROOT);

	    String codigo = getDatoCliente(fila, 0).toLowerCase(Locale.ROOT);
	    String nombre = getDatoCliente(fila, 2).toLowerCase(Locale.ROOT);
	    String documento = getDatoCliente(fila, 3).toLowerCase(Locale.ROOT);

	    return codigo.contains(busqueda)
	            || nombre.contains(busqueda)
	            || documento.contains(busqueda);
	}

	// Clientes: Comprueba si el DNI/RUC ya está registrado en otro cliente.
	// filaExcluida es la fila que se está actualizando (-1 al registrar).
	public boolean existeDocumentoCliente(String documento, int filaExcluida) {
	    for (int i = 0; i < modeloClientes.getRowCount(); i++) {
	        if (i != filaExcluida && getDatoCliente(i, 3).equals(documento.trim())) {
	            return true;
	        }
	    }
	    return false;
	}
	
	//Laptop: Registro

	public void registrarLaptop(String mar, String mod, String pro, String ram, String alm,
			String pan, String sis, double pre, int sto) {
		numeroLaptop++;
		modeloLaptops.addRow(new Object[] { String.format("L%03d", numeroLaptop),
				mar, mod, pro, ram, alm, pan, sis, formatear(pre), calcularDescuento(pre) + "%", formatear(calcularPrecioFinal(pre)), sto });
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

	public double getPrecio(int fila) {
		return Double.parseDouble(getDatoLaptop(fila, 8));
	}

	public int getStock(int fila) {
		return Integer.parseInt(getDatoLaptop(fila, 11));
	}

	public double calcularImporte(int can, double pre) {
		return can * pre;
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
	// Indica si la laptop de la fila coincide con el código y, si se filtra por
	// precio, si está dentro del presupuesto y tiene stock disponible
	public boolean coincideBusqueda(int fila, String codigo, double minimo, double maximo,
			boolean filtrarPrecio) {
		boolean coincideCodigo, coincidePrecio;
		double precio;

		coincideCodigo = codigo.isEmpty() || getDatoLaptop(fila, 0).equalsIgnoreCase(codigo);
		precio = getPrecio(fila);
		coincidePrecio = !filtrarPrecio
				|| (precio >= minimo && precio <= maximo && getStock(fila) > 0);
		return coincideCodigo && coincidePrecio;
	}

	// Locale.US asegura el punto decimal en cualquier computadora
	public String formatear(double monto) {
		return String.format(Locale.US, "%.2f", monto);
	}
}
