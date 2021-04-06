package edu.uga.miage.wheaterapp.back.tools.http;

public enum HttpCode {
    CONTINUE(100, "Continue", ""),
    OK(200, "Ok", ""),
    CREATED(201, "Created", ""),
    ACCEPTED(202, "Accepted", ""),
    NAINFO(203, "Non-Authoritative Information", ""),
    BADREQUEST(400, "Bad Request", ""),
    UNAUTHORIZED(401, "Unhautorized", ""),
    FORBIDDEN(403, "Forbidden", ""),
    NOTFOUND(404, "Not Found", ""),
    INTERRORSERVER(500, "Internal Server Error", ""),
    BADGATEWAY(502, "Bad Gateway", "");

    private int codeNumber;
    private String code;
    private String label;

    HttpCode(int codeNumber, String code, String label){
        this.codeNumber = codeNumber;
        this.code = code; this.label = label;
    }

    public int getCodeNumber(){ return codeNumber; }

    public String getCode(){ return code; }

    public String getLabel(){ return label; }

    public static HttpCode getHttpCode(int codeNumber){
        HttpCode result = null;
        for(HttpCode http: HttpCode.values()){
            if(http.getCodeNumber() == codeNumber){ result = http; }
        }
        return result;
    }

    public boolean equals(HttpCode http){
        boolean result = false;
        if(codeNumber == http.getCodeNumber()){
            if(code.equals(http.getCode())){ result = true; }
        }
        return result;
    }
}
