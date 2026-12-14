/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Controlador.InscripcionControlador;
import Controlador.PlanControlador;
import Controlador.SocioControlador;
import Modelo.Inscripcion;
import Modelo.PlanEntrenamiento;
import Modelo.PlanPersonalizado;
import Modelo.Socio;
import Modelo.ValidacionException;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;


public class VentanaPrincipal extends JFrame {
    private final SocioControlador socioControlador;
    private final PlanControlador planControlador;
    private final InscripcionControlador inscripcionControlador;

    // Componentes Pestaña Socios
    private JTextField txtRut, txtNombre, txtApellido, txtTelefono, txtCorreo;
    private DefaultTableModel modeloTablaSocios;
    private JTable tablaSocios;

    // Componentes Pestaña Planes
    private JTextField txtIdPlan, txtNombrePlan, txtPrecioBase, txtSesiones;
    private JComboBox<String> cmbTipoPlan;
    private JCheckBox chkPiscina;
    private DefaultTableModel modeloTablaPlanes;
    private JTable tablaPlanes;

    // Componentes Pestaña Inscripciones
    private JTextField txtIdInscripcion, txtFechaInicio, txtFechaFin, txtFiltroRut;
    private JComboBox<Socio> cmbSocios;
    private JComboBox<PlanEntrenamiento> cmbPlanes;
    private JComboBox<String> cmbEstadoInscripcion;
    private JLabel lblTotalIngresos;
    private DefaultTableModel modeloTablaInscripciones;
    private JTable tablaInscripciones;

    public VentanaPrincipal() {
        this.socioControlador = new SocioControlador();
        this.planControlador = new PlanControlador();
        this.inscripcionControlador = new InscripcionControlador();

        configurarVentana();
        inicializarComponentes();
        cargarDatosIniciales();
    }

    private void configurarVentana() {
        setTitle("Sistema de Gestión - Centro Deportivo (EFT)");
        setSize(980, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Gestión de Socios", crearPanelSocios());
        pestanas.addTab("Planes de Entrenamiento", crearPanelPlanes());
        pestanas.addTab("Inscripciones y Reportes", crearPanelInscripciones());

        pestanas.addChangeListener(e -> {
            if (pestanas.getSelectedIndex() == 2) {
                recargarCombosInscripcion();
            }
        });

        add(pestanas, BorderLayout.CENTER);
    }

    // ==================== PESTAÑA 1: SOCIOS ====================
    private JPanel crearPanelSocios() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(3, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Datos del Socio"));

        txtRut = new JTextField();
        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtTelefono = new JTextField();
        txtCorreo = new JTextField();

        form.add(new JLabel("RUT (ej. 12345678-9):"));
        form.add(txtRut);
        form.add(new JLabel("Nombre:"));
        form.add(txtNombre);
        form.add(new JLabel("Apellido:"));
        form.add(txtApellido);
        form.add(new JLabel("Teléfono:"));
        form.add(txtTelefono);
        form.add(new JLabel("Correo:"));
        form.add(txtCorreo);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnGuardar = new JButton("Registrar");
        JButton btnBuscar = new JButton("Buscar por RUT");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        btnGuardar.addActionListener(e -> registrarSocio());
        btnBuscar.addActionListener(e -> buscarSocio());
        btnActualizar.addActionListener(e -> actualizarSocio());
        btnEliminar.addActionListener(e -> eliminarSocio());
        btnLimpiar.addActionListener(e -> limpiarFormularioSocio());

        botones.add(btnGuardar);
        botones.add(btnBuscar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.add(form, BorderLayout.CENTER);
        panelSuperior.add(botones, BorderLayout.SOUTH);

        modeloTablaSocios = new DefaultTableModel(new String[]{"RUT", "Nombre", "Apellido", "Teléfono", "Correo"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaSocios = new JTable(modeloTablaSocios);
        tablaSocios.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaSocios.getSelectedRow() != -1) {
                int fila = tablaSocios.getSelectedRow();
                txtRut.setText(modeloTablaSocios.getValueAt(fila, 0).toString());
                txtNombre.setText(modeloTablaSocios.getValueAt(fila, 1).toString());
                txtApellido.setText(modeloTablaSocios.getValueAt(fila, 2).toString());
                txtTelefono.setText(String.valueOf(modeloTablaSocios.getValueAt(fila, 3)));
                txtCorreo.setText(String.valueOf(modeloTablaSocios.getValueAt(fila, 4)));
            }
        });

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaSocios), BorderLayout.CENTER);
        return panel;
    }

    // ==================== PESTAÑA 2: PLANES ====================
    private JPanel crearPanelPlanes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(3, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Configuración del Plan de Entrenamiento"));

        txtIdPlan = new JTextField();
        txtIdPlan.setEditable(false);
        txtNombrePlan = new JTextField();
        cmbTipoPlan = new JComboBox<>(new String[]{"ESTANDAR", "PERSONALIZADO"});
        txtPrecioBase = new JTextField();
        chkPiscina = new JCheckBox("Incluye Acceso a Piscina");
        txtSesiones = new JTextField("0");
        txtSesiones.setEnabled(false);

        cmbTipoPlan.addActionListener(e -> {
            boolean esPersonalizado = "PERSONALIZADO".equals(cmbTipoPlan.getSelectedItem());
            txtSesiones.setEnabled(esPersonalizado);
            if (!esPersonalizado) {
                txtSesiones.setText("0");
            }
        });

        form.add(new JLabel("ID Plan (Auto):"));
        form.add(txtIdPlan);
        form.add(new JLabel("Nombre del Plan:"));
        form.add(txtNombrePlan);
        form.add(new JLabel("Tipo de Plan:"));
        form.add(cmbTipoPlan);
        form.add(new JLabel("Precio Base ($):"));
        form.add(txtPrecioBase);
        form.add(new JLabel("Sesiones Entrenador:"));
        form.add(txtSesiones);
        form.add(new JLabel("Extra:"));
        form.add(chkPiscina);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnGuardar = new JButton("Crear Plan");
        JButton btnActualizar = new JButton("Actualizar Plan");
        JButton btnEliminar = new JButton("Eliminar Plan");
        JButton btnLimpiar = new JButton("Limpiar");

        btnGuardar.addActionListener(e -> registrarPlan());
        btnActualizar.addActionListener(e -> actualizarPlan());
        btnEliminar.addActionListener(e -> eliminarPlan());
        btnLimpiar.addActionListener(e -> limpiarFormularioPlan());

        botones.add(btnGuardar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.add(form, BorderLayout.CENTER);
        panelSuperior.add(botones, BorderLayout.SOUTH);

        modeloTablaPlanes = new DefaultTableModel(
                new String[]{"ID", "Nombre", "Tipo", "Precio Base", "Piscina", "Sesiones", "Mensualidad Final"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaPlanes = new JTable(modeloTablaPlanes);
        tablaPlanes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaPlanes.getSelectedRow() != -1) {
                int fila = tablaPlanes.getSelectedRow();
                txtIdPlan.setText(modeloTablaPlanes.getValueAt(fila, 0).toString());
                txtNombrePlan.setText(modeloTablaPlanes.getValueAt(fila, 1).toString());
                cmbTipoPlan.setSelectedItem(modeloTablaPlanes.getValueAt(fila, 2).toString());
                txtPrecioBase.setText(modeloTablaPlanes.getValueAt(fila, 3).toString());
                chkPiscina.setSelected("Sí".equals(modeloTablaPlanes.getValueAt(fila, 4).toString()));
                txtSesiones.setText(modeloTablaPlanes.getValueAt(fila, 5).toString());
            }
        });

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaPlanes), BorderLayout.CENTER);
        return panel;
    }

    // ==================== PESTAÑA 3: INSCRIPCIONES ====================
    private JPanel crearPanelInscripciones() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(3, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Registro de Matrícula / Inscripción"));

        txtIdInscripcion = new JTextField();
        txtIdInscripcion.setEditable(false);
        cmbSocios = new JComboBox<>();
        cmbPlanes = new JComboBox<>();
        txtFechaInicio = new JTextField(LocalDate.now().toString());
        txtFechaFin = new JTextField(LocalDate.now().plusMonths(1).toString());
        cmbEstadoInscripcion = new JComboBox<>(new String[]{"ACTIVA", "VENCIDA", "CANCELADA"});

        form.add(new JLabel("ID Inscripción (Auto):"));
        form.add(txtIdInscripcion);
        form.add(new JLabel("Socio:"));
        form.add(cmbSocios);
        form.add(new JLabel("Plan Entrenamiento:"));
        form.add(cmbPlanes);
        form.add(new JLabel("Fecha Inicio (AAAA-MM-DD):"));
        form.add(txtFechaInicio);
        form.add(new JLabel("Fecha Término (AAAA-MM-DD):"));
        form.add(txtFechaFin);
        form.add(new JLabel("Estado:"));
        form.add(cmbEstadoInscripcion);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnInscribir = new JButton("Registrar Inscripción");
        JButton btnActualizar = new JButton("Actualizar Estado/Fechas");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        btnInscribir.addActionListener(e -> registrarInscripcion());
        btnActualizar.addActionListener(e -> actualizarInscripcion());
        btnEliminar.addActionListener(e -> eliminarInscripcion());
        btnLimpiar.addActionListener(e -> limpiarFormularioInscripcion());

        botones.add(btnInscribir);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelFiltro.setBorder(BorderFactory.createTitledBorder("Consulta y Reporte"));
        txtFiltroRut = new JTextField(14);
        JButton btnFiltrar = new JButton("Filtrar por RUT");
        JButton btnVerTodas = new JButton("Ver Todas");
        lblTotalIngresos = new JLabel("Ingresos Activos: $0");
        lblTotalIngresos.setFont(new Font("SansSerif", Font.BOLD, 13));

        btnFiltrar.addActionListener(e -> filtrarInscripcionesPorRut());
        btnVerTodas.addActionListener(e -> cargarTablaInscripciones());

        panelFiltro.add(new JLabel("RUT Socio:"));
        panelFiltro.add(txtFiltroRut);
        panelFiltro.add(btnFiltrar);
        panelFiltro.add(btnVerTodas);
        panelFiltro.add(lblTotalIngresos);

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.add(form, BorderLayout.NORTH);
        panelSuperior.add(botones, BorderLayout.CENTER);
        panelSuperior.add(panelFiltro, BorderLayout.SOUTH);

        modeloTablaInscripciones = new DefaultTableModel(
                new String[]{"ID", "RUT Socio", "Nombre Socio", "Plan", "Inicio", "Término", "Monto Total", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaInscripciones = new JTable(modeloTablaInscripciones);
        tablaInscripciones.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaInscripciones.getSelectedRow() != -1) {
                int fila = tablaInscripciones.getSelectedRow();
                txtIdInscripcion.setText(modeloTablaInscripciones.getValueAt(fila, 0).toString());
                txtFechaInicio.setText(modeloTablaInscripciones.getValueAt(fila, 4).toString());
                txtFechaFin.setText(modeloTablaInscripciones.getValueAt(fila, 5).toString());
                cmbEstadoInscripcion.setSelectedItem(modeloTablaInscripciones.getValueAt(fila, 7).toString());
            }
        });

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaInscripciones), BorderLayout.CENTER);
        return panel;
    }

    // ==================== ACCIONES SOCIOS ====================
    private void registrarSocio() {
        try {
            socioControlador.guardarSocio(
                    txtRut.getText(), txtNombre.getText(), txtApellido.getText(),
                    txtTelefono.getText(), txtCorreo.getText());
            JOptionPane.showMessageDialog(this, "Socio registrado correctamente.");
            limpiarFormularioSocio();
            cargarTablaSocios();
        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void buscarSocio() {
        try {
            Socio s = socioControlador.buscarSocio(txtRut.getText());
            if (s != null) {
                txtRut.setText(s.getRut());
                txtNombre.setText(s.getNombre());
                txtApellido.setText(s.getApellido());
                txtTelefono.setText(s.getTelefono());
                txtCorreo.setText(s.getCorreo());
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró ningún socio con ese RUT.");
            }
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void actualizarSocio() {
        try {
            socioControlador.actualizarSocio(
                    txtRut.getText(), txtNombre.getText(), txtApellido.getText(),
                    txtTelefono.getText(), txtCorreo.getText());
            JOptionPane.showMessageDialog(this, "Socio actualizado correctamente.");
            limpiarFormularioSocio();
            cargarTablaSocios();
        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void eliminarSocio() {
        try {
            socioControlador.eliminarSocio(txtRut.getText());
            JOptionPane.showMessageDialog(this, "Socio eliminado correctamente.");
            limpiarFormularioSocio();
            cargarTablaSocios();
        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void limpiarFormularioSocio() {
        txtRut.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        tablaSocios.clearSelection();
    }

    private void cargarTablaSocios() {
        try {
            modeloTablaSocios.setRowCount(0);
            for (Socio s : socioControlador.listarSocios()) {
                modeloTablaSocios.addRow(new Object[]{
                    s.getRut(), s.getNombre(), s.getApellido(), s.getTelefono(), s.getCorreo()
                });
            }
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    // ==================== ACCIONES PLANES ====================
    private void registrarPlan() {
        try {
            double precio = Double.parseDouble(txtPrecioBase.getText().trim());
            int sesiones = Integer.parseInt(txtSesiones.getText().trim());
            planControlador.guardarPlan(
                    txtNombrePlan.getText(), cmbTipoPlan.getSelectedItem().toString(),
                    precio, chkPiscina.isSelected(), sesiones);
            JOptionPane.showMessageDialog(this, "Plan creado correctamente.");
            limpiarFormularioPlan();
            cargarTablaPlanes();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Precio base y sesiones deben ser valores numéricos.", "Error de formato", JOptionPane.WARNING_MESSAGE);
        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void actualizarPlan() {
        try {
            if (txtIdPlan.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione un plan de la tabla para actualizar.");
                return;
            }
            int id = Integer.parseInt(txtIdPlan.getText().trim());
            double precio = Double.parseDouble(txtPrecioBase.getText().trim());
            int sesiones = Integer.parseInt(txtSesiones.getText().trim());
            planControlador.actualizarPlan(
                    id, txtNombrePlan.getText(), cmbTipoPlan.getSelectedItem().toString(),
                    precio, chkPiscina.isSelected(), sesiones);
            JOptionPane.showMessageDialog(this, "Plan actualizado correctamente.");
            limpiarFormularioPlan();
            cargarTablaPlanes();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verifique los valores numéricos ingresados.", "Error de formato", JOptionPane.WARNING_MESSAGE);
        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void eliminarPlan() {
        try {
            if (txtIdPlan.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione un plan de la tabla para eliminar.");
                return;
            }
            int id = Integer.parseInt(txtIdPlan.getText().trim());
            planControlador.eliminarPlan(id);
            JOptionPane.showMessageDialog(this, "Plan eliminado correctamente.");
            limpiarFormularioPlan();
            cargarTablaPlanes();
        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void limpiarFormularioPlan() {
        txtIdPlan.setText("");
        txtNombrePlan.setText("");
        cmbTipoPlan.setSelectedIndex(0);
        txtPrecioBase.setText("");
        chkPiscina.setSelected(false);
        txtSesiones.setText("0");
        tablaPlanes.clearSelection();
    }

    private void cargarTablaPlanes() {
        try {
            modeloTablaPlanes.setRowCount(0);
            for (PlanEntrenamiento p : planControlador.listarPlanes()) {
                int sesiones = (p instanceof PlanPersonalizado)
                        ? ((PlanPersonalizado) p).getSesionesEntrenador()
                        : 0;
                modeloTablaPlanes.addRow(new Object[]{
                    p.getIdPlan(), p.getNombrePlan(), p.getTipoPlan(), p.getPrecioBase(),
                    p.isAccesoPiscina() ? "Sí" : "No", sesiones, p.calcularMensualidadFinal()
                });
            }
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    // ==================== ACCIONES INSCRIPCIONES ====================
    private void registrarInscripcion() {
        try {
            Socio socio = (Socio) cmbSocios.getSelectedItem();
            PlanEntrenamiento plan = (PlanEntrenamiento) cmbPlanes.getSelectedItem();
            inscripcionControlador.registrarInscripcion(
                    socio, plan, txtFechaInicio.getText(), txtFechaFin.getText(),
                    cmbEstadoInscripcion.getSelectedItem().toString());
            JOptionPane.showMessageDialog(this, "Inscripción registrada con éxito.");
            limpiarFormularioInscripcion();
            cargarTablaInscripciones();
        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void actualizarInscripcion() {
        try {
            if (txtIdInscripcion.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione una inscripción de la tabla.");
                return;
            }
            int id = Integer.parseInt(txtIdInscripcion.getText().trim());
            Socio socio = (Socio) cmbSocios.getSelectedItem();
            PlanEntrenamiento plan = (PlanEntrenamiento) cmbPlanes.getSelectedItem();
            inscripcionControlador.actualizarInscripcion(
                    id, socio, plan, txtFechaInicio.getText(), txtFechaFin.getText(),
                    cmbEstadoInscripcion.getSelectedItem().toString());
            JOptionPane.showMessageDialog(this, "Inscripción actualizada correctamente.");
            limpiarFormularioInscripcion();
            cargarTablaInscripciones();
        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void eliminarInscripcion() {
        try {
            if (txtIdInscripcion.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione una inscripción de la tabla para eliminar.");
                return;
            }
            int id = Integer.parseInt(txtIdInscripcion.getText().trim());
            inscripcionControlador.eliminarInscripcion(id);
            JOptionPane.showMessageDialog(this, "Inscripción eliminada correctamente.");
            limpiarFormularioInscripcion();
            cargarTablaInscripciones();
        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void filtrarInscripcionesPorRut() {
        try {
            List<Inscripcion> filtradas = inscripcionControlador.filtrarPorRutSocio(txtFiltroRut.getText());
            llenarTablaInscripciones(filtradas);
        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void limpiarFormularioInscripcion() {
        txtIdInscripcion.setText("");
        txtFechaInicio.setText(LocalDate.now().toString());
        txtFechaFin.setText(LocalDate.now().plusMonths(1).toString());
        cmbEstadoInscripcion.setSelectedIndex(0);
        tablaInscripciones.clearSelection();
    }

    private void recargarCombosInscripcion() {
        try {
            cmbSocios.removeAllItems();
            for (Socio s : socioControlador.listarSocios()) {
                cmbSocios.addItem(s);
            }
            cmbPlanes.removeAllItems();
            for (PlanEntrenamiento p : planControlador.listarPlanes()) {
                cmbPlanes.addItem(p);
            }
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void cargarTablaInscripciones() {
        try {
            llenarTablaInscripciones(inscripcionControlador.listarInscripciones());
            double ingresos = inscripcionControlador.obtenerTotalIngresosActivos();
            lblTotalIngresos.setText(String.format("Ingresos Activos: $%.0f", ingresos));
        } catch (SQLException ex) {
            mostrarErrorSQL(ex);
        }
    }

    private void llenarTablaInscripciones(List<Inscripcion> lista) {
        modeloTablaInscripciones.setRowCount(0);
        for (Inscripcion i : lista) {
            modeloTablaInscripciones.addRow(new Object[]{
                i.getIdInscripcion(),
                i.getSocio().getRut(),
                i.getSocio().getNombre() + " " + i.getSocio().getApellido(),
                i.getPlan().getNombrePlan(),
                i.getFechaInicio(),
                i.getFechaFin(),
                i.getMontoTotal(),
                i.getEstado()
            });
        }
    }

    private void cargarDatosIniciales() {
        cargarTablaSocios();
        cargarTablaPlanes();
        recargarCombosInscripcion();
        cargarTablaInscripciones();
    }

    private void mostrarErrorSQL(SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Error de Base de Datos: " + ex.getMessage(),
                "Error SQL", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
    
}
