package com.victormugo.connector;

/**
 * Created by Victor on 26/09/2015.
 */
public class RespuestaServidor {
    public boolean  success;
    public String   errorCode;
    public String   errorMessage;
    public String   data;
    public String   status;

    public RespuestaServidor () {
        this.success        = false;
        this.errorCode      = "";
        this.errorMessage   = "";
        this.data           = "";
        this.status         = "";
    }

    public RespuestaServidor(boolean success, String errorCode, String errorMessage, String data, String status) {
        this.success        = success;
        this.errorCode      = errorCode;
        this.errorMessage   = errorMessage;
        this.data           = data;
        this.status         = status;
    }
}
