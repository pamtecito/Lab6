import java.util.ArrayList;

public class RegistroDisquera {
    private static RegistroDisquera instance;
    private ArrayList<String> artistName;

    private RegistroDisquera(){
        artistName = new ArrayList<>();
    }

    public static RegistroDisquera getInstance(){
        if(instance == null){
            return instance = new RegistroDisquera();
        }
        return instance;
    }

    public void registrarArtista(String nombre){
        artistName.add(nombre);
    }

    public void mostrarArtistas(){
        for (String a : artistName){
            System.out.println(a);
        }
    }

}
