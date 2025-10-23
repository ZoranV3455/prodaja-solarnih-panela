package njt.mavenproject2.dto.impl;

public class AuthResponse {
    private String token;
    private KorisnikDto user;

    public AuthResponse() {}
    public AuthResponse(String token, KorisnikDto user){
        this.token = token; this.user = user;
    }
    public String getToken(){ return token; }
    public void setToken(String token){ this.token = token; }
    public KorisnikDto getUser(){ return user; }
    public void setUser(KorisnikDto user){ this.user = user; }
}
