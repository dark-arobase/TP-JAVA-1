import java.util.ArrayList;
import java.util.List;

public class InMemoryDatabase implements Database{

  private final List<String> storage = new ArrayList<>();

    @Override
    public void save(String data) {
        storage.add(data);
        System.out.println("InMemoryDB saved: " + data);
    }

    // Méthode utilitaire pour consulter l’état interne
    public List<String> getStorage() {
        return storage;
    }
    
}
