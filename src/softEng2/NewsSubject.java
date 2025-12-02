package softEng2;

public interface NewsSubject {
    /**
     * Attaches a subscriber to receive news updates
     * @param subscriber The subscriber to be added
     */
    void attach(Subscriber subscriber);
    
    /**
     * Detaches a subscriber from receiving news updates
     * @param subscriber The subscriber to be removed
     */
    void detach(Subscriber subscriber);
    
    /**
     * Notifies all attached subscribers about new news
     */
    void notifySubscribers();
}