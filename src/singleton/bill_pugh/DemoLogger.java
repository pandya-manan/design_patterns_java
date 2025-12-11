package singleton.bill_pugh;

public class DemoLogger {
    
    private static DemoLogger instance;
    
    // Private constructor to prevent external instantiation
    private DemoLogger() {
        System.out.println("Logger is initialised");
    }
    
    // Static inner class - Bill Pugh Singleton implementation
    // This class is not loaded until getInstance() is called
    private static class SingletonHelper {
        // The instance is created when the inner class is loaded
        private static final DemoLogger INSTANCE = new DemoLogger();
    }
    
    // Public method to return the single instance - thread-safe by design
    public static DemoLogger getInstance() {
        return SingletonHelper.INSTANCE;
    }
    
    // Simple log method
    public void log(String message) {
        System.out.println("LOG: " + message);
    }
    
    // Optional: Other logger methods
    public void error(String message) {
        System.out.println("ERROR: " + message);
    }
    
    public void info(String message) {
        System.out.println("INFO: " + message);
    }
    
    public void debug(String message) {
        System.out.println("DEBUG: " + message);
    }
}