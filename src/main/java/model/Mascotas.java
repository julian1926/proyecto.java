
package model;
import java.time.LocalDate;
import java.time.LocalDateTime;
import model.enums.Sexo;

/**
 *
 * @author USUARIO
 */
public class Mascotas {
     //Atributos
    private int id;
    private int dueno_id;
    private String nombre;
    private int raza;
    private LocalDate fecha_nacimiento;
    private Sexo sexo;
    private double peso_actual;
    private String microchip;
    private String tatuaje;
    private String url_foto;
    private String alergias;
    private String condiciones_preexistentes;
    private LocalDateTime fecha_registro;
    private boolean activo;
    
    private String dueno;
    private String razaNombre;
    
    //Constructor...
    public Mascotas(int id, int dueno_id, String nombre, int raza, LocalDate fecha_nacimiento, Sexo sexo,
        double peso_actual, String microchip, String tatuaje, String url_foto, String alergias,
        String condiciones_preexistentes, LocalDateTime fecha_registro, boolean activo){
        
        this.id = id;
        this.dueno_id = dueno_id;
        this.nombre = nombre;
        this.raza = raza;
        this.fecha_nacimiento = fecha_nacimiento;
        this.sexo = sexo;
        this.peso_actual = peso_actual;
        this.microchip = microchip;
        this.tatuaje = tatuaje;
        this.url_foto = url_foto;
        this.alergias = alergias;
        this.condiciones_preexistentes = condiciones_preexistentes;
        this.fecha_registro = fecha_registro;
        this.activo = activo;
    }
    
    //constructor
     public Mascotas(int dueno_id, String nombre, int raza, LocalDate fecha_nacimiento, Sexo sexo,
        double peso_actual, String microchip, String tatuaje, String url_foto, String alergias,
        String condiciones_preexistentes, LocalDateTime fecha_registro, boolean activo){
        
        this.dueno_id = dueno_id;
        this.nombre = nombre;
        this.raza = raza;
        this.fecha_nacimiento = fecha_nacimiento;
        this.sexo = sexo;
        this.peso_actual = peso_actual;
        this.microchip = microchip;
        this.tatuaje = tatuaje;
        this.url_foto = url_foto;
        this.alergias = alergias;
        this.condiciones_preexistentes = condiciones_preexistentes;
        this.fecha_registro = fecha_registro;
        this.activo = activo;
    }
    
    
    
    //constructor vacio
    public Mascotas(){}
    
    //getters...
    public int getId() {
        return id; 
    }
    
    public int getDueno_id() {
        return dueno_id; 
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getRaza_id() {
        return raza; 
    }
    
    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento; 
    }
    
    public Sexo getSexo() { 
        return sexo;
    }
    
    public double getPeso_actual() {
        return peso_actual;
    }
    
    public String getMicrochip() {
        return microchip; 
    }
    
    public String getTatuaje() {
        return tatuaje;
    }
    
    public String getUrl_foto() {
        return url_foto;
    }
    
    public String getAlergias() {
        return alergias;
    }
    
    public String getCondiciones_preexistentes() { 
        return condiciones_preexistentes; 
    }
    
    public LocalDateTime getFecha_registro() {
        return fecha_registro; 
    }
    
    public boolean isActivo() {
        return activo; 
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDueno_id(int dueno_id) {
        this.dueno_id = dueno_id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setRaza_id(int raza) {
        this.raza = raza;
    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public void setPeso_actual(double peso_actual) {
        this.peso_actual = peso_actual;
    }

    public void setMicrochip(String microchip) {
        this.microchip = microchip;
    }

    public void setTatuaje(String tatuaje) {
        this.tatuaje = tatuaje;
    }

    public void setUrl_foto(String url_foto) {
        this.url_foto = url_foto;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public void setCondiciones_preexistentes(String condiciones_preexistentes) {
        this.condiciones_preexistentes = condiciones_preexistentes;
    }

    public void setFecha_registro(LocalDateTime fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    

    public String getDueno() { return dueno; }
    public void setDueno(String dueno) { this.dueno = dueno; }

    public String getRaza() { return razaNombre; }
    public void setRaza(String razaNombre) { this.razaNombre = razaNombre; }

    @Override
    public String toString() {
        return "Mascotas{" +
                "id=" + id +
                ", dueno_id=" + dueno_id +
                ", nombre='" + nombre + '\'' +
                ", raza_id=" + raza +
                ", fecha_nacimiento=" + fecha_nacimiento +
                ", sexo=" + sexo +
                ", peso_actual=" + peso_actual +
                ", microchip='" + microchip + '\'' +
                ", tatuaje='" + tatuaje + '\'' +
                ", url_foto='" + url_foto + '\'' +
                ", alergias='" + alergias + '\'' +
                ", condiciones_preexistentes='" + condiciones_preexistentes + '\'' +
                ", fecha_registro=" + fecha_registro +
                ", activo=" + activo +
                ", dueno='" + dueno + '\'' +
                ", raza='" + razaNombre + '\'' +
                '}';
    }
    
}
