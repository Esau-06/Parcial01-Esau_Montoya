public class Producto {
    private String Nombre;
    private double Precio;
    private double Oferta;
    private String ToNoferta;
    private int NPO;
    public Producto(String nombre, double precio, double oferta, String toNoferta, int nPO) {
        Nombre = nombre;
        Precio = precio;
        Oferta = oferta;
        ToNoferta = toNoferta;
        NPO = nPO;
    }
    public Producto() {
    }
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public double getPrecio() {
        return Precio;
    }
    public void setPrecio(double precio) {
        Precio = precio;
    }
    public double getOferta() {
        return Oferta;
    }
    public void setOferta(double oferta) {
        Oferta = oferta;
    }
    public String getToNoferta() {
        return ToNoferta;
    }
    public void setToNoferta(String toNoferta) {
        ToNoferta = toNoferta;
    }
    public int getNPO() {
        return NPO;
    }
    public void setNPO(int nPO) {
        NPO = nPO;
    }







    
}
