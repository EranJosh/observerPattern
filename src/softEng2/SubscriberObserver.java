package softEng2;

public interface SubscriberObserver {
    /**
     * Updates the subscriber with the latest news
     * @param news The breaking news content
     */
    void update(String news);
}
