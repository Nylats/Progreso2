import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.List;

public class InventarioProductos {

    private List<Producto> inventario;

    public void llenar(){
        inventario.add(new Producto("Galleta", 1, 0.50));
        inventario.add(new Producto("Yogurt", 2, 1));
        inventario.add(new Producto("Gaseosa", 3, 0.70));
        inventario.add(new Producto("Chocolate", 4, 0.35));
        inventario.add(new Producto("Pan", 5,0.15));
    }

    public InventarioProductos() {
        inventario = new ArrayList<Producto>();
        llenar();
    }

    public void agregarProducto(Producto producto){
        inventario.add(producto);
    }

    public List<Producto> retornarInventario(){
        return inventario;
    }

    public Producto buscarProductoNombre(String nombre){
        String nombreBuscado = nombre.trim().toLowerCase();

        for(Producto p: inventario){
            if(p.getNombre().toLowerCase().contains(nombreBuscado)){
                return p;
            }
        }
        return null;
    }

    public boolean encontrarId(int id){
        for(Producto p: inventario){
            if(p.getId() == id){
                return true;
            }
        }
        return false;
    }

    public void ordenarPorId(){
        int n = inventario.size();
        if (n<=1) return;

        for(int i = 0; i < n -1; i++){
            for(int j=0; j<n - 1 - i; j++){
                if(inventario.get(j).getId() < inventario.get(j+1).getId()){
                        Producto aux = inventario.get(j);
                        inventario.set(j, inventario.get(j+1));
                        inventario.set(j+1, aux);
                }
            }
        }

    }






    public Producto buscarProductoId(int id){

        int i=0;
        int s=inventario.size()-1;
        int c;

        while (i<=s){

            c=(i+s)/2;
            if(inventario.get(c).getId()==id){
                return inventario.get(c);
            } else if (id<inventario.get(c).getId()) {
                s = c - 1;
            }else{
                i=c+1;
            }
        }
        return null;
    }

    public void ordenarPrecioDescendente(){
        int n = inventario.size();
        if (n<=1) return;

        for(int i = 0; i < n -1; i++){
            for(int j=0; j<n - 1 - i; j++){
                if(inventario.get(j).getPrecio() < inventario.get(j+1).getPrecio()){
                    Producto aux = inventario.get(j);
                    inventario.set(j, inventario.get(j+1));
                    inventario.set(j+1, aux);
                }
            }
        }
    }
}
