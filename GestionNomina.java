import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class GestionNomina extends JFrame {

    private ArrayList<Empleado> listaEmpleados;

    private JTextField txtCedula, txtNombre, txtSalarioBase, txtDatoVariable;
    private JComboBox<String> cbTipoEmpleado;
    private JLabel lblDatoVariable, lblSalarioBase;

    private DefaultTableModel modeloTabla;
    private JTable tablaEmpleados;

    public GestionNomina() {

        listaEmpleados = new ArrayList<>();

        setTitle("Sistema de Gestión de Nómina");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(5, 2));

        cbTipoEmpleado = new JComboBox<>(new String[]{"Tiempo Completo", "Por Horas"});
        txtCedula = new JTextField();
        txtNombre = new JTextField();
        txtSalarioBase = new JTextField();
        txtDatoVariable = new JTextField();

        panel.add(new JLabel("Tipo de Contrato:"));
        panel.add(cbTipoEmpleado);

        panel.add(new JLabel("Cédula:"));
        panel.add(txtCedula);

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);

        lblSalarioBase = new JLabel("Salario Base:");
        panel.add(lblSalarioBase);
        panel.add(txtSalarioBase);

        lblDatoVariable = new JLabel("Dato Variable:");
        panel.add(lblDatoVariable);
        panel.add(txtDatoVariable);

        add(panel, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(
                new String[]{"Cédula", "Nombre", "Tipo", "Salario Neto"}, 0);

        tablaEmpleados = new JTable(modeloTabla);
        add(new JScrollPane(tablaEmpleados), BorderLayout.CENTER);

        JButton btnRegistrar = new JButton("Registrar");
        add(btnRegistrar, BorderLayout.SOUTH);

        btnRegistrar.addActionListener(e -> registrarEmpleado());

        cbTipoEmpleado.addActionListener(e -> actualizarFormulario());
    }

    private void actualizarFormulario() {

        if (cbTipoEmpleado.getSelectedIndex() == 0) {

            lblSalarioBase.setVisible(true);
            txtSalarioBase.setVisible(true);
            lblDatoVariable.setText("Bono Prestaciones:");

        } else {

            lblSalarioBase.setVisible(false);
            txtSalarioBase.setVisible(false);
            lblDatoVariable.setText("Horas,ValorHora");
        }
    }

    private void registrarEmpleado() {

        try {

            Empleado empleado;

            String cedula = txtCedula.getText();
            String nombre = txtNombre.getText();

            if (cbTipoEmpleado.getSelectedIndex() == 0) {

                double salarioBase = Double.parseDouble(txtSalarioBase.getText());
                double bono = Double.parseDouble(txtDatoVariable.getText());

                empleado = new EmpleadoTiempoCompleto(
                        cedula,
                        nombre,
                        salarioBase,
                        bono
                );

            } else {

                String[] datos = txtDatoVariable.getText().split(",");

                int horas = Integer.parseInt(datos[0].trim());
                double valorHora = Double.parseDouble(datos[1].trim());

                empleado = new EmpleadoPorHoras(
                        cedula,
                        nombre,
                        horas,
                        valorHora
                );
            }

            listaEmpleados.add(empleado);

            modeloTabla.addRow(new Object[]{
                    empleado.getCedula(),
                    empleado.getNombre(),
                    empleado.getTipo(),
                    empleado.calcularSalarioNeto()
            });

            limpiarCampos();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error en los datos ingresados"
            );
        }
    }

    private void limpiarCampos() {

        txtCedula.setText("");
        txtNombre.setText("");
        txtSalarioBase.setText("");
        txtDatoVariable.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new GestionNomina().setVisible(true);
        });
    }
}