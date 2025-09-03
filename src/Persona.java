public class Persona {
    private String nombre, correo;
    private short edad;

    public Persona(){
        this.nombre = "";
        this.correo = "";
        this.edad = 0;
    }

    public String getName(){
        return this.nombre;
    }
    public String getCorreo(){
        return this.correo;
    }
    public short getEdad(){
        return this.edad;
    }
    public void setName(String nombre){
        this.nombre = nombre;
    }
    public void setCorreo(String correo){
        this.correo = correo;
    }
    public void setEdad(short edad){
        this.edad = edad;
    }


    public boolean EsMayorDeEdad(){
        return this.edad >= 18;
    }

    public boolean EsValidoElCorreo(){
        return correo.contains("@");
    }


    public String FormatoTextoPlano() {
        return "Nombre: " + nombre + "\n" +
                "Correo: " + correo + "\n" +
                "edad: " + edad + "\n";
    }

    public String FormatoJSON() {
        return "{\n" +
                "  Nombre : " +nombre+ ".\n" +
                "  edad   : " +edad+ ".\n" +
                "  Correo : " +correo+ ".\n" +
                "}";
    }
}
