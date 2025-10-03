class AuditService {
    private Logger logger; // interface

    public AuditService(Logger logger) {
        this.logger = logger;
    }

    public void audit(String event) {
        logger.write("out/audit.log", "AUDIT :: " + event);
    }
}
