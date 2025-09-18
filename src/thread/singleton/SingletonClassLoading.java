package thread.singleton;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class SingletonClassLoading {

    private SingletonClassLoading() {
    }

    private static class SingletonHolder {
        private static final SingletonClassLoading instance = new SingletonClassLoading();
    }

    public static SingletonClassLoading getInstance() {
        return SingletonHolder.instance;
    }
}
