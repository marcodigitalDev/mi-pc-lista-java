package app;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class VentanaClientes extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;

    private Tienda tienda;

    // Componentes de la ventana
    private JTextField txtBuscar;
    private JTextField txtNombre;
    private JTextField txtDocumento;
    private JTextField txtCorreo;
    private JTextField txtTelefono;
    private JTextField txtContacto;
    private JTextField txtDireccion;
    private JComboBox<String> cboTipoCliente;
    private JTable tblClientes;
    private JScrollPane scpClientes;
    private JButton btnConsultar;
    private JButton btnMostrarTodos;
    private JButton btnNuevo;
    private JButton btnRegistrar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JLabel lblLogo;

    private TableRowSorter<DefaultTableModel> ordenador;

    private int filaSeleccionada = -1;

    public VentanaClientes(Tienda tie) {

        tienda = tie;

        setTitle("Gestión de Clientes");
        setBounds(100, 100, 936, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        setModal(false);

        getContentPane().setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // Línea roja superior
        JPanel pnlLinea = new JPanel();
        pnlLinea.setBackground(new Color(225, 0, 0));
        pnlLinea.setBounds(0, 53, 936, 3);
        getContentPane().add(pnlLinea);

        // Título
        JLabel lblClientes = new JLabel("Clientes");
        lblClientes.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblClientes.setBounds(22, 14, 400, 28);
        getContentPane().add(lblClientes);
        
        //Logo
        lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon("src/imagenes/logo_pequeno.png"));
		lblLogo.setBounds(779, 5, 126, 44);
		getContentPane().add(lblLogo);

        // Búsqueda
        JLabel lblBuscarClientes = new JLabel("Buscar Clientes:");
        lblBuscarClientes.setBounds(22, 75, 100, 16);
        getContentPane().add(lblBuscarClientes);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(105, 71, 540, 25);
        getContentPane().add(txtBuscar);

        btnConsultar = new JButton("Consultar");
        btnConsultar.setBounds(667, 67, 110, 32);
        getContentPane().add(btnConsultar);
        btnConsultar.setIcon(new ImageIcon("src/imagenes/buscar.png"));

        btnMostrarTodos = new JButton("Mostrar todos");
        btnMostrarTodos.setBounds(782, 67, 120, 32);
        getContentPane().add(btnMostrarTodos);

        // Tabla de clientes
        scpClientes = new JScrollPane();
        scpClientes.setBounds(22, 123, 880, 220);
        getContentPane().add(scpClientes);

        tblClientes = new JTable();
        tblClientes.setModel(tienda.getModeloClientes());
        // Las celdas no se editan directamente en la tabla
        tblClientes.setDefaultEditor(Object.class, null);
        scpClientes.setViewportView(tblClientes);

        ordenador = new TableRowSorter<DefaultTableModel>(
                tienda.getModeloClientes());

        tblClientes.setRowSorter(ordenador);

        // Información del cliente
        JLabel lblInformacion = new JLabel("Información del Cliente");
        lblInformacion.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblInformacion.setBounds(23, 360, 600, 18);
        getContentPane().add(lblInformacion);

        JLabel lblTipo = new JLabel("Tipo de Cliente");
        lblTipo.setBounds(23, 396, 120, 16);
        getContentPane().add(lblTipo);

        cboTipoCliente = new JComboBox<String>();
        cboTipoCliente.addItem("Persona natural");
        cboTipoCliente.addItem("Empresa");
        cboTipoCliente.setBounds(122, 393, 160, 25);
        getContentPane().add(cboTipoCliente);

        JLabel lblNombre = new JLabel("Nombre / Razón Social");
        lblNombre.setBounds(314, 396, 120, 16);
        getContentPane().add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(434, 392, 160, 25);
        getContentPane().add(txtNombre);

        JLabel lblDocumento = new JLabel("DNI / RUC");
        lblDocumento.setBounds(632, 395, 120, 16);
        getContentPane().add(lblDocumento);

        txtDocumento = new JTextField();
        txtDocumento.setBounds(736, 391, 160, 25);
        getContentPane().add(txtDocumento);

        JLabel lblContacto = new JLabel("Contacto");
        lblContacto.setBounds(23, 434, 120, 16);
        getContentPane().add(lblContacto);

        txtContacto = new JTextField();
        txtContacto.setBounds(123, 430, 160, 25);
        getContentPane().add(txtContacto);

        JLabel lblTelefono = new JLabel("Teléfono");
        lblTelefono.setBounds(314, 434, 120, 16);
        getContentPane().add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(434, 430, 160, 25);
        getContentPane().add(txtTelefono);

        JLabel lblCorreo = new JLabel("Correo");
        lblCorreo.setBounds(632, 433, 120, 16);
        getContentPane().add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(736, 429, 160, 25);
        getContentPane().add(txtCorreo);

        JLabel lblDireccion = new JLabel("Dirección");
        lblDireccion.setBounds(23, 472, 120, 16);
        getContentPane().add(lblDireccion);

        txtDireccion = new JTextField();
        txtDireccion.setBounds(123, 468, 160, 25);
        getContentPane().add(txtDireccion);

        // Botones
        btnNuevo = new JButton("Nuevo");
        btnNuevo.setBounds(22, 511, 125, 32);
        getContentPane().add(btnNuevo);
        btnNuevo.setIcon(new ImageIcon("src/imagenes/nuevo.png"));

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(162, 511, 125, 32);
        getContentPane().add(btnRegistrar);
        btnRegistrar.setIcon(new ImageIcon("src/imagenes/guardar.png"));

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setEnabled(false);
        btnActualizar.setBounds(302, 511, 125, 32);
        getContentPane().add(btnActualizar);
        btnActualizar.setIcon(new ImageIcon("src/imagenes/editar.png"));

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setEnabled(false);
        btnEliminar.setBounds(442, 511, 125, 32);
        getContentPane().add(btnEliminar);
        btnEliminar.setIcon(new ImageIcon("src/imagenes/eliminar.png"));

        // Eventos de los botones
        btnConsultar.addActionListener(this);
        btnMostrarTodos.addActionListener(this);
        btnNuevo.addActionListener(this);
        btnRegistrar.addActionListener(this);
        btnActualizar.addActionListener(this);
        btnEliminar.addActionListener(this);

        // Seleccionar una fila de la tabla
        tblClientes.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int filaVista = tblClientes.getSelectedRow();
                if (filaVista >= 0) {

                filaSeleccionada = tblClientes.convertRowIndexToModel(filaVista);

                cargarDatosCliente(filaSeleccionada);

                btnActualizar.setEnabled(true);
                btnEliminar.setEnabled(true);
                btnRegistrar.setEnabled(false);
                }
            }
        });
    }

    private void cargarDatosCliente(int fila) {

        cboTipoCliente.setSelectedItem(tienda.getDatoCliente(fila, 1));
        txtNombre.setText(tienda.getDatoCliente(fila, 2));
        txtDocumento.setText(tienda.getDatoCliente(fila, 3));
        txtContacto.setText(tienda.getDatoCliente(fila, 4));
        txtTelefono.setText(tienda.getDatoCliente(fila, 5));
        txtCorreo.setText(tienda.getDatoCliente(fila, 6));
        txtDireccion.setText(tienda.getDatoCliente(fila, 7));
    }

    private void limpiarCampos() {

        cboTipoCliente.setSelectedIndex(0);
        txtNombre.setText("");
        txtDocumento.setText("");
        txtContacto.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");

        tblClientes.clearSelection();

        filaSeleccionada = -1;

        btnRegistrar.setEnabled(true);
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);
    }

    private boolean validarCampos() {

        if (txtNombre.getText().trim().isEmpty()
                || txtDocumento.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Debe ingresar el nombre y el DNI/RUC del cliente.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE);

            return false;
        }

        String documento = txtDocumento.getText().trim();
        boolean esEmpresa = "Empresa".equals(cboTipoCliente.getSelectedItem());

        if (esEmpresa && !documento.matches("\\d{11}")) {
            advertir("El RUC debe tener 11 dígitos.");
            return false;
        }

        if (!esEmpresa && !documento.matches("\\d{8}")) {
            advertir("El DNI debe tener 8 dígitos.");
            return false;
        }

        if (tienda.existeDocumentoCliente(documento, filaSeleccionada)) {
            advertir("Ya existe un cliente con el DNI/RUC " + documento + ".");
            return false;
        }

        return true;
    }

    private void advertir(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Datos no válidos",
                JOptionPane.WARNING_MESSAGE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object boton = e.getSource();

        // Consultar
        if (boton == btnConsultar) {

            String busqueda = txtBuscar.getText().trim();

            if (busqueda.isEmpty()) {
                ordenador.setRowFilter(null);
            } else {
                ordenador.setRowFilter(new RowFilter<DefaultTableModel, Integer>() {
                    @Override
                    public boolean include(Entry<? extends DefaultTableModel, ? extends Integer> fila) {
                        return tienda.coincideBusquedaCliente(fila.getIdentifier(), busqueda);
                    }
                });
            }
        }

        // Mostrar todos
        else if (boton == btnMostrarTodos) {

            txtBuscar.setText("");
            ordenador.setRowFilter(null);
        }

        // Nuevo
        else if (boton == btnNuevo) {

            limpiarCampos();
        }

        // Registrar
        else if (boton == btnRegistrar) {

            if (validarCampos()) {

                tienda.registrarCliente(
                        cboTipoCliente.getSelectedItem().toString(),
                        txtNombre.getText().trim(),
                        txtDocumento.getText().trim(),
                        txtContacto.getText().trim(),
                        txtTelefono.getText().trim(),
                        txtCorreo.getText().trim(),
                        txtDireccion.getText().trim());

                JOptionPane.showMessageDialog(this,
                        "Cliente registrado correctamente.");

                limpiarCampos();
            }
        }

        // Actualizar
        else if (boton == btnActualizar) {

            if (filaSeleccionada >= 0 && validarCampos()) {

                tienda.actualizarCliente(
                        filaSeleccionada,
                        cboTipoCliente.getSelectedItem().toString(),
                        txtNombre.getText().trim(),
                        txtDocumento.getText().trim(),
                        txtContacto.getText().trim(),
                        txtTelefono.getText().trim(),
                        txtCorreo.getText().trim(),
                        txtDireccion.getText().trim());

                JOptionPane.showMessageDialog(this,
                        "Cliente actualizado correctamente.");

                limpiarCampos();
            }
        }

        // Eliminar
        else if (boton == btnEliminar) {

            if (filaSeleccionada >= 0) {

                int respuesta = JOptionPane.showConfirmDialog(this,
                        "¿Está seguro de eliminar este cliente?",
                        "Confirmar eliminación",
                        JOptionPane.YES_NO_OPTION);

                if (respuesta == JOptionPane.YES_OPTION) {

                    tienda.eliminarCliente(filaSeleccionada);

                    JOptionPane.showMessageDialog(this,
                            "Cliente eliminado correctamente.");

                    limpiarCampos();
                }
            }
        }
    }
}