package dominio;

import util.Validador;
import java.util.Arrays;

public class Actividad {
    private int idActividad;
    private String nombreActividad;
    private String fechaHora;
    private String tipoOcasion;
    private Outfit[] outfits = new Outfit[0];

    public Actividad() {
        this.idActividad = 0;
        this.nombreActividad = "Evento General";
        this.fechaHora = "00:00";
        this.tipoOcasion = "Casual";
    }

    public Actividad(int idActividad, String nombreActividad, String fechaHora, String tipoOcasion) {
        this.idActividad = idActividad;
        this.nombreActividad = nombreActividad;
        this.fechaHora = fechaHora;
        this.tipoOcasion = tipoOcasion;
    }

    //GETTERS Y SETTERS
    public int getIdActividad() {
        return idActividad;
    }
    public void setIdActividad(int idActividad) {
        this.idActividad = idActividad;
    }

    public String getNombreActividad() {
        return nombreActividad;
    }

    public void setNombreActividad(String nombreActividad) {
        if (nombreActividad != null && Validador.validarCaracteres(nombreActividad)) {
            this.nombreActividad = nombreActividad;
        }
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        /*Con el validador ya validamos que no se ingrese el formato correcto de tiempo,
        aqui solo validamos que no se ingrese un dato null
         */
        if (fechaHora != null && Validador.validarFechaHora(fechaHora)) {
            this.fechaHora = fechaHora;
        }
    }

    public String getTipoOcasion() {
        return tipoOcasion;
    }
    public void setTipoOcasion(String tipoOcasion) {
        if(tipoOcasion != null && Validador.validarOcasion(tipoOcasion)) {
            this.tipoOcasion = tipoOcasion;
        }
    }

    public Outfit[] getOutfits() {
        return outfits;
    }
    public void agregarOutfit(Outfit outfit) {
        if (outfit != null) { //Revisamos que exista  una prenda
            outfits = Arrays.copyOf(outfits, outfits.length + 1);//Pasamos todas las prendas existentes y agregamos un espacio mas.
            outfits[outfits.length - 1] = outfit; //Se guarda el outfit nuevo en el último espacio que se acaba de crear
        }
    }

    //METODOS
    public void registrarActividad() {
        System.out.println("[RESULTADO]: Actividad agregada a la agenda.");
    }
    public void modificarActividad() {
        System.out.println("[RESULTADO]: Datos de la actividad editados.");
    }
    public void eliminarActividad() {
        System.out.println("[RESULTADO]: Actividad removida de la agenda.");
    }

    @Override
    public String toString() {
        return "Actividad{" +
                "idActividad=" + idActividad +
                ", nombreActividad='" + nombreActividad + '\'' +
                ", fechaHora='" + fechaHora + '\'' +
                ", tipoOcasion='" + tipoOcasion + '\'' +
                '}';
    }
}
