package thread.singleton;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class SingletonDoubleCheckedLocking {

    private static volatile SingletonDoubleCheckedLocking instance;

    private SingletonDoubleCheckedLocking() {
    }

    public static SingletonDoubleCheckedLocking getInstance() {
        if (instance == null) {
            synchronized (SingletonDoubleCheckedLocking.class) {
                if (instance == null) {
                    instance = new SingletonDoubleCheckedLocking();
                }
            }
        }

        return instance;
    }
}
