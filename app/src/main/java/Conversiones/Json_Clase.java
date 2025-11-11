package Conversiones;

import com.google.gson.Gson;
import DTO.DatosDTO;

public class Json_Clase {
    private Gson gson;

    public Json_Clase() {
        gson = new Gson();
    }

    public String toJson(DatosDTO datosDTO) {
        return gson.toJson(datosDTO);
    }

    public DatosDTO toClase(String json) {
        return gson.fromJson(json, DatosDTO.class);
    }
}