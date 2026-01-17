package com.victormugo.connector;

import android.os.StrictMode;
import android.util.Log;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Created by Victor on 26/09/2015.
 */
public class Connector {

    public static RespuestaServidor executeRequest(String targetURL, String type, String params) throws Exception {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

        int status = 500;
        String respuesta = "";
        RespuestaServidor respuestaServidor;

        BufferedReader in;

        StringBuffer response = new StringBuffer();
        URL obj;
        HttpURLConnection con = null;

        try {
            //Log.d(Core.TAG, "targetURL: " + targetURL);

            obj = new URL(targetURL);
            con = (HttpURLConnection) obj.openConnection();

            // optional default is GET
            con.setRequestProperty("Content-Type", "application/json");
            con.setRequestMethod(type);

            //add request header
            con.setRequestProperty("X-Mashape-Key", "9WFdyzAwKrmshRwpqajs70KPmSEcp1avUBxjsnoIQmeoU5sYT5");
            con.setRequestProperty("Accept", "application/json");

            if (type.equals("POST")) { // Send post request

                con.setDoOutput(true);
                DataOutputStream wr = new DataOutputStream(con.getOutputStream());
                wr.writeBytes(params);
                wr.flush();
                wr.close();
            }

            //Respuesta del servidor
            try {
                status = con.getResponseCode();
            } catch (Exception e) {
                status = con.getResponseCode();
            }

            //Log.d(Core.TAG, "-------------->: " + con.getResponseCode());
            respuesta = "";

            if (status == 200) {
                in = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));

            } else {
                in = new BufferedReader(new InputStreamReader(con.getErrorStream(), "UTF-8"));
            }

            String inputLine;

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            respuesta = response.toString();

        } catch (FileNotFoundException fnfe) {
            fnfe.printStackTrace();

        } catch (Exception e) {
            e.printStackTrace();
            //Log.d(Core.TAG, "-------------->: " + con.getResponseMessage() );

        } finally {
            if (con != null) {
                con.disconnect();
            }
        }

        //respuestaServidor = Core.verificarConexion(status, respuesta); //Verificar si respuesta del servidor isSuccess
        Log.d("victor", "respuesta: " + respuesta);
        return null;
    }
}
