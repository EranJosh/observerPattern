package softEng2;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete Subject
 * Maintains state (latest news) and list of subscribers
 * Similar to Stock in the PSE example
 */
public class NewsAgency implements NewsSubject {
    private String latestNews;
    private List<Subscriber> subscriberList;
    
    /**
     * Constructor initializes the subscriber list
     */
    public NewsAgency() {
        this.subscriberList = new ArrayList<>();
    }
    
    /**
     * Attaches a subscriber to the news agency
     * @param subscriber The subscriber to be added
     */
    @Override
    public void attach(Subscriber subscriber) {
        subscriberList.add(subscriber);
        System.out.println(subscriber.getSubscriberName() + " has subscribed to the news service.");
    }
    
    /**
     * Detaches a subscriber from the news agency
     * @param subscriber The subscriber to be removed
     */
    @Override
    public void detach(Subscriber subscriber) {
        subscriberList.remove(subscriber);
        System.out.println(subscriber.getSubscriberName() + " has unsubscribed from the news service.");
    }
    
    /**
     * Notifies all subscribers about the latest news
     */
    @Override
    public void notifySubscribers() {
        System.out.println("\n--- Notifying all subscribers ---");
        for (Subscriber subscriber : subscriberList) {
            subscriber.update(latestNews);
        }
        System.out.println("--- Notification complete ---\n");
    }
    
    /**
     * Publishes breaking news and notifies all subscribers
     * @param news The breaking news content
     */
    public void publishNews(String news) {
        System.out.println("\n[NEWS AGENCY] Breaking News Published: " + news);
        this.latestNews = news;
        notifySubscribers();
    }
    
    /**
     * Gets the latest news
     * @return The latest news content
     */
    public String getLatestNews() {
        return latestNews;
    }
}