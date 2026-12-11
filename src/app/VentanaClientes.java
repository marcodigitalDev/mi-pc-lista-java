package app;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class VentanaClientes extends JDialog implements ActionListener, ListSelectionListener {
	private static final long serialVersionUID = 1L;

	private JLabel lblTitulo;
	private JLabel lblLogo;
	private JPanel pnlLinea;
	private JLabel lblBuscar;
	private JTextField txtBuscar;
	private JButton btnConsultar;
	private JScrollPane scpClientes;
	private JTable tblClientes;
	private JLabel lblInformacion;
	private JLabel lblTipo;
	private JLabel lblNombre;
	private JLabel lblDocumento;
	private JLabel lblContacto;
	private JLabel lblTelefono;
	private JLabel lblCorreo;
	private JLabel lblDireccion;
	private JComboBox<String> cboTipoCliente;
	private JTextField txtNombre;
	private JTextField txtDocumento;
	private JTextField txtContacto;
	private JTextField txtTelefono;
	private JTextField txtCorreo;
	private JTextField txtDireccion;
	private JButton btnNuevo;
	private JButton btnRegistrar;
	private JButton btnActualizar;
	private JButton btnEliminar;
	private Tienda tienda;

	public VentanaClientes(Tienda tie) {
		tienda = tie;

		setTitle("Clientes");
		setModal(true);
		setResizable(false);
		setBounds(100, 60, 936, 600);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(null);
		getContentPane().setBackground(Color.WHITE);

		lblTitulo = new JLabel("Clientes");
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 22));
		lblTitulo.setBounds(15, 14, 400, 28);
		getContentPane().add(lblTitulo);

		lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon("src/imagenes/logo_pequeno.png"));
		lblLogo.setBounds(779, 5, 126, 44);
		getContentPane().add(lblLogo);

		pnlLinea = new JPanel();
		pnlLinea.setBackground(new Color(225, 0, 0));
		pnlLinea.setBounds(0, 54, 936, 3);
		getContentPane().add(pnlLinea);

		lblBuscar = new JLabel("Código, nombre o DNI/RUC");
		lblBuscar.setBounds(15, 74, 170, 16);
		getContentPane().add(lblBuscar);

		txtBuscar = new JTextField();
		txtBuscar.setBounds(185, 70, 380, 25);
		getContentPane().add(txtBuscar);
		txtBuscar.setColumns(10);

		btnConsultar = new JButton("Consultar");
		btnConsultar.setIcon(new ImageIcon("src/imagenes/buscar.png"));
		btnConsultar.addActionListener(this);
		btnConsultar.setBounds(580, 66, 125, 32);
		getContentPane().add(btnConsultar);

		scpClientes = new JScrollPane();
		scpClientes.setBounds(15, 108, 890, 220);
		getContentPane().add(scpClientes);

		tblClientes = new JTable();
		tblClientes.setModel(tienda.getModeloClientes());
		tblClientes.setRowHeight(24);
		tblClientes.setSelectionBackground(new Color(255, 215, 215));
		tblClientes.setSelectionForeground(Color.BLACK);
		tblClientes.setShowGrid(true);
		tblClientes.setGridColor(new Color(225, 225, 225));
		tblClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tblClientes.getTableHeader().setReorderingAllowed(false);
		// Las celdas no se editan directamente en la tabla
		tblClientes.setDefaultEditor(Object.class, null);
		// Al seleccionar una fila se ejecuta valueChanged
		tblClientes.getSelectionModel().addListSelectionListener(this);
		scpClientes.setViewportView(tblClientes);

		lblInformacion = new JLabel("Información del cliente");
		lblInformacion.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblInformacion.setBounds(15, 342, 600, 18);
		getContentPane().add(lblInformacion);

		lblTipo = new JLabel("Tipo de cliente");
		lblTipo.setBounds(15, 378, 120, 16);
		getContentPane().add(lblTipo);

		cboTipoCliente = new JComboBox<String>();
		cboTipoCliente.addItem("Persona natural");
		cboTipoCliente.addItem("Empresa");
		cboTipoCliente.setBounds(135, 374, 160, 25);
		getContentPane().add(cboTipoCliente);

		lblNombre = new JLabel("Nombre / Razón social");
		lblNombre.setBounds(320, 378, 120, 16);
		getContentPane().add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setBounds(440, 374, 160, 25);
		getContentPane().add(txtNombre);
		txtNombre.setColumns(10);

		lblDocumento = new JLabel("DNI / RUC");
		lblDocumento.setBounds(625, 378, 120, 16);
		getContentPane().add(lblDocumento);

		txtDocumento = new JTextField();
		txtDocumento.setBounds(745, 374, 160, 25);
		getContentPane().add(txtDocumento);
		txtDocumento.setColumns(10);

		lblContacto = new JLabel("Contacto");
		lblContacto.setBounds(15, 416, 120, 16);
		getContentPane().add(lblContacto);

		txtContacto = new JTextField();
		txtContacto.setBounds(135, 412, 160, 25);
		getContentPane().add(txtContacto);
		txtContacto.setColumns(10);

		lblTelefono = new JLabel("Teléfono");
		lblTelefono.setBounds(320, 416, 120, 16);
		getContentPane().add(lblTelefono);

		txtTelefono = new JTextField();
		txtTelefono.setBounds(440, 412, 160, 25);
		getContentPane().add(txtTelefono);
		txtTelefono.setColumns(10);

		lblCorreo = new JLabel("Correo");
		lblCorreo.setBounds(625, 416, 120, 16);
		getContentPane().add(lblCorreo);

		txtCorreo = new JTextField();
		txtCorreo.setBounds(745, 412, 160, 25);
		getContentPane().add(txtCorreo);
		txtCorreo.setColumns(10);

		lblDireccion = new JLabel("Dirección");
		lblDireccion.setBounds(15, 454, 120, 16);
		getContentPane().add(lblDireccion);

		txtDireccion = new JTextField();
		txtDireccion.setBounds(135, 450, 465, 25);
		getContentPane().add(txtDireccion);
		txtDireccion.setColumns(10);

		btnNuevo = new JButton("Nuevo");
		btnNuevo.setIcon(new ImageIcon("src/imagenes/nuevo.png"));
		btnNuevo.addActionListener(this);
		btnNuevo.setBounds(15, 502, 125, 32);
		getContentPane().add(btnNuevo);

		btnRegistrar = new JButton("Registrar");
		btnRegistrar.setIcon(new ImageIcon("src/imagenes/guardar.png"));
		btnRegistrar.addActionListener(this);
		btnRegistrar.setBounds(155, 502, 125, 32);
		getContentPane().add(btnRegistrar);

		btnActualizar = new JButton("Actualizar");
		btnActualizar.setIcon(new ImageIcon("src/imagenes/editar.png"));
		btnActualizar.addActionListener(this);
		btnActualizar.setBounds(295, 502, 125, 32);
		getContentPane().add(btnActualizar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setIcon(new ImageIcon("src/imagenes/eliminar.png"));
		btnEliminar.addActionListener(this);
		btnEliminar.setBounds(435, 502, 125, 32);
		getContentPane().add(btnEliminar);

		limpiarCampos();
	}

	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnConsultar) {
			actionPerformedBtnConsultar(arg0);
		}
		if (arg0.getSource() == btnNuevo) {
			actionPerformedBtnNuevo(arg0);
		}
		if (arg0.getSource() == btnRegistrar) {
			actionPerformedBtnRegistrar(arg0);
		}
		if (arg0.getSource() == btnActualizar) {
			actionPerformedBtnActualizar(arg0);
		}
		if (arg0.getSource() == btnEliminar) {
			actionPerformedBtnEliminar(arg0);
		}
	}

	// Se ejecuta al cambiar la fila seleccionada en la tabla
	public void valueChanged(ListSelectionEvent arg0) {
		if (tblClientes.getSelectedRow() == -1) {
			limpiarCampos();
		}
		else {
			mostrarCliente(tblClientes.getSelectedRow());
		}
	}

	// Selecciona el primer cliente que contiene el texto buscado
	protected void actionPerformedBtnConsultar(ActionEvent arg0) {
		String busqueda;
		int fila;

		busqueda = getTexto(txtBuscar);

		if (busqueda.equals("")) {
			mensaje("Ingrese un código, nombre o DNI/RUC");
			return;
		}

		fila = tienda.buscarCliente(busqueda);
		if (fila == -1) {
			mensaje("No se encontró ningún cliente");
		}
		else {
			seleccionar(fila);
		}
	}

	protected void actionPerformedBtnNuevo(ActionEvent arg0) {
		tblClientes.clearSelection();
		limpiarCampos();
		txtNombre.requestFocus();
	}

	protected void actionPerformedBtnRegistrar(ActionEvent arg0) {
		if (datosValidos()) {
			tienda.registrarCliente(
					cboTipoCliente.getSelectedItem().toString(), getTexto(txtNombre),
					getTexto(txtDocumento), getTexto(txtContacto), getTexto(txtTelefono),
					getTexto(txtCorreo), getTexto(txtDireccion));
			// El cliente nuevo queda en la última fila
			seleccionar(tienda.getModeloClientes().getRowCount() - 1);
			mensaje("Cliente registrado");
		}
	}

	protected void actionPerformedBtnActualizar(ActionEvent arg0) {
		int fila;

		fila = tblClientes.getSelectedRow();

		if (datosValidos()) {
			tienda.actualizarCliente(fila,
					cboTipoCliente.getSelectedItem().toString(), getTexto(txtNombre),
					getTexto(txtDocumento), getTexto(txtContacto), getTexto(txtTelefono),
					getTexto(txtCorreo), getTexto(txtDireccion));
			mostrarCliente(fila);
			mensaje("Cliente actualizado");
		}
	}

	protected void actionPerformedBtnEliminar(ActionEvent arg0) {
		int fila, respuesta;

		fila = tblClientes.getSelectedRow();
		respuesta = JOptionPane.showConfirmDialog(this,
				"¿Eliminar al cliente " + tienda.getDatoCliente(fila, 0) + "?",
				"Confirmar", JOptionPane.YES_NO_OPTION);

		if (respuesta == JOptionPane.YES_OPTION) {
			tblClientes.clearSelection();
			tienda.eliminarCliente(fila);
		}
	}

	String getTexto(JTextField txt) {
		return txt.getText().trim();
	}

	// Si hay un error, muestra un mensaje y retorna false
	boolean datosValidos() {
		String documento;

		if (getTexto(txtNombre).equals("") || getTexto(txtDocumento).equals("")) {
			mensaje("Ingrese el nombre y el DNI/RUC del cliente");
			return false;
		}

		documento = getTexto(txtDocumento);

		// Revisa letra por letra que el documento tenga solo números
		for (int i = 0; i < documento.length(); i++) {
			if (!Character.isDigit(documento.charAt(i))) {
				mensaje("El DNI/RUC debe tener solo números");
				return false;
			}
		}
		// Índice 1 del combo: "Empresa"
		if (cboTipoCliente.getSelectedIndex() == 1 && documento.length() != 11) {
			mensaje("El RUC debe tener 11 dígitos");
			return false;
		}
		// Índice 0 del combo: "Persona natural"
		if (cboTipoCliente.getSelectedIndex() == 0 && documento.length() != 8) {
			mensaje("El DNI debe tener 8 dígitos");
			return false;
		}
		// Al registrar no hay fila seleccionada (-1); al actualizar, se excluye
		// la fila del propio cliente
		if (tienda.existeDocumentoCliente(documento, tblClientes.getSelectedRow())) {
			mensaje("Ya existe un cliente con el DNI/RUC " + documento);
			return false;
		}
		return true;
	}

	void mostrarCliente(int fila) {
		lblInformacion.setText("Cliente seleccionado: " + tienda.getDatoCliente(fila, 0));
		cboTipoCliente.setSelectedItem(tienda.getDatoCliente(fila, 1));
		txtNombre.setText(tienda.getDatoCliente(fila, 2));
		txtDocumento.setText(tienda.getDatoCliente(fila, 3));
		txtContacto.setText(tienda.getDatoCliente(fila, 4));
		txtTelefono.setText(tienda.getDatoCliente(fila, 5));
		txtCorreo.setText(tienda.getDatoCliente(fila, 6));
		txtDireccion.setText(tienda.getDatoCliente(fila, 7));
		habilitarBotones(true);
	}

	void limpiarCampos() {
		lblInformacion.setText("Nuevo cliente (el código se genera al registrar)");
		cboTipoCliente.setSelectedIndex(0);
		txtNombre.setText("");
		txtDocumento.setText("");
		txtContacto.setText("");
		txtTelefono.setText("");
		txtCorreo.setText("");
		txtDireccion.setText("");
		habilitarBotones(false);
	}

	// Con un cliente seleccionado se puede actualizar o eliminar; si no, registrar
	void habilitarBotones(boolean seleccionado) {
		btnRegistrar.setEnabled(!seleccionado);
		btnActualizar.setEnabled(seleccionado);
		btnEliminar.setEnabled(seleccionado);
	}

	// Selecciona la fila y desplaza la tabla hasta que se vea
	void seleccionar(int fila) {
		tblClientes.setRowSelectionInterval(fila, fila);
		tblClientes.scrollRectToVisible(tblClientes.getCellRect(fila, 0, true));
	}

	void mensaje(String cad) {
		JOptionPane.showMessageDialog(this, cad);
	}
}
