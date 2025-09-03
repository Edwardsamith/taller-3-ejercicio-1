public class Main {
    public static void main(String[] args) {
        System.out.println();
        Persona persona1 = new Persona();

        persona1.setName("Edward Ramírez");
        persona1.setCorreo("edward@gmail.com");
        persona1.setEdad((short)18);

        System.out.println(" Formato Texto:\n");
        System.out.println(persona1.FormatoTextoPlano());

        System.out.println(" Formato JSON:");
        System.out.println(persona1.FormatoJSON());

        System.out.println();

        if(persona1.EsMayorDeEdad() == true) {
            System.out.println(persona1.getName()+" Es mayor de edad.");
        } else {
            System.out.println(persona1.getName()+" Es menor de edad.");
        }

        if(persona1.EsValidoElCorreo() == true) {
            System.out.println("El correo "+persona1.getCorreo()+" es Valido.");
        } else {
            System.out.println("El correo "+persona1.getCorreo()+" es Invalido.");
        }
    }
}