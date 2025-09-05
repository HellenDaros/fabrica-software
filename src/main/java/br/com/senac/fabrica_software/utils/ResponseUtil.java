package br.com.senac.fabrica_software.utils;

import java.util.HashMap;
import java.util.Map;

public class ResponseUtil {
    public static Map<String, String> response (String mensagem){
        Map<String, String> response = new HashMap<>();
        response.put("mensage", mensagem);

        return response;
    }
}
