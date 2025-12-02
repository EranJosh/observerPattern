package softEng2;

public class Subscriber implements SubscriberObserver {
    private String subscriberName;
    
    /**
     * Constructor to create a subscriber with a name
     * @param subscriberName The name of the subscriber
     */
    public Subscriber(String subscriberName) {
        this.subscriberName = subscriberName;
    }
    
    /**
     * Updates the subscriber with the latest news
     * @param news The breaking news content
     */
    @Override
    public void update(String news) {
        System.out.println("[" + subscriberName + "] Received update: " + news);
    }
    
    /**
     * Gets the subscriber's name
     * @return The subscriber name
     */
    public String getSubscriberName() {
        return subscriberName;
    }
    
    /**
     * Sets the subscriber's name
     * @param subscriberName The new subscriber name
     */
    public void setSubscriberName(String subscriberName) {
        this.subscriberName = subscriberName;
    }
}