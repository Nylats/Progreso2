import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel principal;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JSpinner spnId;
    private JButton btnAgregar;
    private JList lstProductos2;
    private JButton btnOrdenarId;
    private JButton btnBuscarNombre;
    private JList lstProductos1;
    private JButton btnMostrar;
    private JButton btnBuscarId;
    private JTextField txtBuscarNombre;
    private JTextField txtBuscarId;
    private JButton btnOrdenarPrecio;

    InventarioProductos inventario = new InventarioProductos();


    public Ventana() {
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre= txtNombre.getText();
                double precio = Double.parseDouble(txtPrecio.getText());
                int id = Integer.parseInt(spnId.getValue().toString());

                if (inventario.encontrarId(id)){
                    JOptionPane.showMessageDialog(null, "El ID ya se encuentra en la lista");
                } else {
                    inventario.agregarProducto(new Producto(nombre, id, precio));
                    JOptionPane.showMessageDialog(null, "El producto se agregó correctamente");
                }

                txtNombre.setText("");
                txtPrecio.setText("");
                spnId.setValue(0);
            }
        });
        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DefaultListModel<Producto> dlm = new DefaultListModel<>();

                for (Producto v : inventario.retornarInventario()) {
                    dlm.addElement(v);
                }
                lstProductos1.setModel(dlm);
            }
        });
        btnOrdenarId.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.ordenarPorId();

                DefaultListModel<Producto> dlm = new DefaultListModel<>();

                for (Producto v : inventario.retornarInventario()) {
                    dlm.addElement(v);
                }
                lstProductos2.setModel(dlm);
            }
        });
        btnBuscarNombre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DefaultListModel<Producto> dlm = new DefaultListModel<>();

                for (Producto v : inventario.retornarInventario()) {
                    dlm.addElement(v);
                }
                lstProductos2.setModel(dlm);

                Producto encontrado = inventario.buscarProductoNombre(txtBuscarNombre.getText());
                int index = dlm.indexOf((encontrado));

                if(encontrado == null){
                    JOptionPane.showMessageDialog(null, "Producto no encontrado");
                }

                if (index != -1){
                    lstProductos2.setSelectedIndex(index);
                }

            }
        });
        btnBuscarId.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DefaultListModel<Producto> dlm = new DefaultListModel<>();

                for (Producto v : inventario.retornarInventario()) {
                    dlm.addElement(v);
                }
                lstProductos2.setModel(dlm);

                Producto encontrado = inventario.buscarProductoId(Integer.parseInt(txtBuscarId.getText()));

                if(encontrado == null){
                    JOptionPane.showMessageDialog(null, "Producto no encontrado");
                }

                int index = dlm.indexOf((encontrado));

                if (index != -1){
                    lstProductos2.setSelectedIndex(index);
                }
            }
        });
        btnOrdenarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.ordenarPrecioDescendente();

                DefaultListModel<Producto> dlm = new DefaultListModel<>();

                for (Producto v : inventario.retornarInventario()) {
                    dlm.addElement(v);
                }
                lstProductos2.setModel(dlm);
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
