package org.example.modelo;

public class Maestro {
    private int numEmpleado;
    private String nombre;
    private int edad;
    private String puesto;
    private String cedulaProfesional;

    private static final String[] PUESTOS_VALIDOS = {"Maestro","Tutor","Asesor","Suplente"};

    public Maestro() {
    }

    public Maestro(int numEmpleado, String nombre, int edad, String puesto, String cedulaProfecional) {
        setNumEmpleado(numEmpleado);
        setNombre(nombre);
        setEdad(edad);
        setPuesto(puesto);
        setCedulaProfesional(cedulaProfecional);
    }

    public int getNumEmpleado() {
        return numEmpleado;
    }

    public void setNumEmpleado(int numEmpleado) {
        this.numEmpleado = numEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if(edad>23 && edad<100) {
            this.edad = edad;
        }
        else{
            System.out.println("El edad debe estarentre 24 y 99 años ");
        }
    }

    public String getPuesto() {
        return puesto.toUpperCase();
    }

    public void setPuesto(String puesto) {
        if(ValidarPuesto( puesto )){
            this.puesto = puesto;
        }
        else{
            System.out.println("Puesto no valida");
        }
    }

    public String getCedulaProfesional() {
        return cedulaProfesional.toUpperCase();
    }

    public void setCedulaProfesional(String cedulaProfesional) {
        this.cedulaProfesional = cedulaProfesional;
    }

    @Override
    public String toString() {
        return  "numExpediente:  " + getNumEmpleado() + '\n' +
                "nombre:         " + getNombre() + '\n' +
                "edad:           " + getEdad() + '\n' +
                "Puesto:        " + getPuesto() + '\n' +
                "Cedula profecional:   " + getCedulaProfesional() ;
    }

    public boolean ValidarPuesto(String puesto){
        boolean PuestoValido = false;
        for(String validar : PUESTOS_VALIDOS){
            if(puesto.equalsIgnoreCase(validar)){
                return true;
            }
        }

        return  PuestoValido;
    }
}
