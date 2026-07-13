package org.example.modelo;

public class Alumno {
    private int numExpediente;
    private String nombre;
    private int edad;
    private String carrera;
    private int cuatrimestre;

    private boolean registroCorecto=false;

    private static final String[] CARRERAS_VALIDAS = {"ti","qui","tec","Mkt","IA"};

    public Alumno(){}

    public Alumno(int numExpediente, String nombre, int edad, String carrera, int cuatrimestre) {
        setNumExpediente(numExpediente);
        setNombre(nombre);
        setEdad(edad);
        setCarrera(carrera);
        setCuatrimestre(cuatrimestre);
    }

    public int getNumExpediente() {
        return numExpediente;
    }

    public void setNumExpediente(int numExpediente) {
        this.numExpediente = numExpediente;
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
        if(edad>15 && edad<100) {
            this.edad = edad;
        }
        else{
            System.out.println("El edad debe estarentre 16 y 109 años ");
        }
    }

    public String getCarrera() {
        return carrera.toUpperCase();
    }

    public void setCarrera(String carrera) {
        if(ValidarCarrera( carrera )){
            this.carrera = carrera;
        }
        else{
            System.out.println("Carrera no valida");
        }
    }

    public int getCuatrimestre() {
        return cuatrimestre;
    }

    public void setCuatrimestre(int cuatrimestre) {
        if(cuatrimestre>0 && cuatrimestre<12) {
            this.cuatrimestre = cuatrimestre;
        }
        else{
            System.out.println("Cuatrimestre no valido");
        }
    }


    @Override
    public String toString() {
        return  "numExpediente:  " + numExpediente + '\n' +
                "nombre:         " + nombre + '\n' +
                "edad:           " + edad + '\n' +
                "carrera:        " + carrera + '\n' +
                "cuatrimestre:   " + cuatrimestre + '\n' +
                "----------------------------------------------";
    }

    public boolean ValidarCarrera(String carrera){
        boolean CarreraValida = false;
        for(String validar : CARRERAS_VALIDAS){
            if(carrera.equalsIgnoreCase(validar)){
                return true;
            }
        }

        return  CarreraValida;
    }
}

