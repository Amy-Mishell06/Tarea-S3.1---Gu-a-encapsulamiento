class Vehiculo {
    public String marca; // atributo público
    private String modelo;
    private double velocidadMax; // solo lectura
    private String codigoSeguridad; // solo escritura
    private String color;

    public Vehiculo(String marca, double velMax) {
        this.marca = marca;
        this.velocidadMax = velMax;
        this.modelo = "";
        this.codigoSeguridad = "";
        this.color = "";
    }

    public void setModelo(String modelo) { if(!modelo.isEmpty()) this.modelo = modelo; }
    public String getModelo() { return modelo; }

    public double getVelocidadMax() { return velocidadMax; } // solo lectura

    public void setCodigoSeguridad(String codigo) { if(!codigo.isEmpty()) this.codigoSeguridad = codigo; } // solo escritura
    public String getCodigoSeguridad() { return "No puedes ver el código"; }

    public void setColor(String color) {
        color = color.toLowerCase();
        if(color.equals("rojo") || color.equals("azul") || color.equals("blanco")) this.color = color;
    }
    public String getColor() { return color; }
}