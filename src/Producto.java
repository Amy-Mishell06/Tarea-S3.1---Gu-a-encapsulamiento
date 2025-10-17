class Producto {
    private double precio;
    private String nombre;

    public void setPrecio(double precio) {
        if(precio > 0) this.precio = precio;
    }
    public double getPrecio() { return precio; }

    public void setNombre(String nombre) {
        if(nombre != null && !nombre.isEmpty()) this.nombre = nombre;
    }
    public String getNombre() { return nombre; }
}