public class UserService {
    private final Database db;

    // Constructor injection - accept any Database implementation
    public UserService(Database db) {
        this.db = db;
    }

    public void register(String user) {
        db.save(user);
    }
}