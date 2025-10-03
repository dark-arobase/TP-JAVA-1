import out.audit;
import src.AuditService;
import src.FileLogger;  
import src.Logger;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("exercise 1");
        // Use MySQL implementation
        UserService mysqlService = new UserService(new MySQLDatabase());
        mysqlService.register("alice");
        // Swap to in-memory implementation without changing UserService
        UserService memoryService = new UserService(new InMemoryDatabase());
        memoryService.register("bob");
        System.out.println("exercise 1 end");
        
        System.out.println("exercise 2");
        
        Logger logger = new FileLogger(); // ou new ConsoleLogger();
        AuditService service = new AuditService(logger);
        service.audit("USER_LOGIN");
        service.audit("USER_DOWNLOAD");

        String content = service.dumpLog();
        System.out.println("---- LOG CONTENT ----");
        System.out.println(content);
        System.out.println("---------------------");
        
        service.audit("USER_LOGIN");

        System.out.println("exercise 2 end");

        System.out.println("exercise 3");

        System.out.println("exercise 3 end");
    }
}
