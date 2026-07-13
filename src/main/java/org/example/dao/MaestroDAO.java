package org.example.dao;
import org.example.config.Conexion;
import org.example.modelo.Maestro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MaestroDAO {

    public boolean nuevoMaestro(Maestro maestro){
        boolean registrado = false;
        String sql = "INSERT INTO maestros VALUES (?,?,?,?,?)";
        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql);){
            stm.setInt(1,maestro.getNumEmpleado());
            stm.setString(2,maestro.getNombre());
            stm.setInt(3,maestro.getEdad());
            stm.setString(4,maestro.getPuesto());
            stm.setString(5,maestro.getCedulaProfesional());
            stm.executeUpdate();
            System.out.println("Profesor insertado correctamente");
            registrado = true;
        }
        catch(SQLException err){
            System.err.println("Error al insertar profesor " +err.getMessage());
        }
        return registrado;
    }

    public ArrayList<Maestro> extraerMaestros(){
        ArrayList<Maestro> maestrosBD = new ArrayList<Maestro>();
        String sql = "SELECT * FROM maestros";
        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql);
            ResultSet rs = stm.executeQuery()){
            while (rs.next()){
                Maestro maestro = new Maestro();
                maestro.setNumEmpleado(rs.getInt("numEmpleado"));
                maestro.setNombre(rs.getString("nombre"));
                maestro.setEdad(rs.getInt("edad"));
                maestro.setPuesto(rs.getString("puesto"));
                maestro.setCedulaProfesional(rs.getString("cedulaProfesional"));
                maestrosBD.add(maestro);
            }

        }
        catch(SQLException err){
            System.err.println("Error al extraer los datos "+err.getMessage());
        }
        return maestrosBD;
    }

    public boolean actualizarMaestro(Maestro maestro){
        boolean actualizado = false;
        String sql = "UPDATE maestros SET nombre = ?, edad = ?, puesto = ?, cedulaProfesional = ? WHERE numEmpleado = ?";
        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql);){
            stm.setString(1,maestro.getNombre());
            stm.setInt(2,maestro.getEdad());
            stm.setString(3,maestro.getPuesto());
            stm.setString(4,maestro.getCedulaProfesional());
            stm.setInt(5,maestro.getNumEmpleado());
            int registrosAfectados = stm.executeUpdate();
            if (registrosAfectados > 0) {
                System.out.println("Profesor actualizado correctamente");
                actualizado = true;
            } else {
                System.out.println("No se encontro el numero de empleado");
            }
        }
        catch(SQLException err){
            System.out.println("Error al actualizar al profesor "+err.getMessage());
        }
        return actualizado;
    }

    public boolean borrarMaestro(Maestro maestro){
        boolean borrado = false;
        String sql = "DELETE FROM maestros WHERE numEmpleado = ?";
        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql);){
            stm.setInt(1,maestro.getNumEmpleado());
            int registrosAfectados = stm.executeUpdate();
            if (registrosAfectados > 0) {
                System.out.println("Profesor borrado correctamente");
                borrado = true;
            } else {
                System.out.println("No se encontro el numero de empleado");
            }
        }
        catch(SQLException err){
            System.out.println("Error al borrar al profesor "+err.getMessage());
        }
        return borrado;
    }

    public ArrayList<Maestro> buscarMaestro(Maestro maestroex){
        ArrayList<Maestro> maestrosBD = new ArrayList<Maestro>();
        String sql = "SELECT * FROM maestros WHERE numEmpleado = ?";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, maestroex.getNumEmpleado());

            try (ResultSet rs = stm.executeQuery()) {
                while (rs.next()){
                    Maestro maestro = new Maestro();
                    maestro.setNumEmpleado(rs.getInt("numEmpleado"));
                    maestro.setNombre(rs.getString("nombre"));
                    maestro.setEdad(rs.getInt("edad"));
                    maestro.setPuesto(rs.getString("puesto"));
                    maestro.setCedulaProfesional(rs.getString("cedulaProfesional"));
                    maestrosBD.add(maestro);
                }
            }

        }
        catch(SQLException err){
            System.err.println("Error al extraer los datos " + err.getMessage());
        }
        return maestrosBD;
    }
}
