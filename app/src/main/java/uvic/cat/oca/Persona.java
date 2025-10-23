package uvic.cat.oca;

public class Persona {
    private String nickname;
    private int edad;

    public Persona(String nickname, int edad) {
        this.nickname = nickname;
        this.edad = edad;
    }public String getNickname() {
        return nickname;
    }

    public int getEdad() {
        return edad;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
