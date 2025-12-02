package softEng2;

public class NewsSubscriptionService {
    public static void main(String[] args) {
        // Create the NewsAgency (Subject)
        NewsAgency newsAgency = new NewsAgency();
        
        // Create Subscribers (Observers)
        Subscriber alice = new Subscriber("Alice");
        Subscriber bob = new Subscriber("Bob");
        Subscriber charlie = new Subscriber("Charlie");
        
        System.out.println("=== News Subscription Service Demo ===\n");
        
        // Subscribe users to the news service
        newsAgency.attach(alice);
        newsAgency.attach(bob);
        newsAgency.attach(charlie);
        
        // Publish breaking news - all subscribers will be notified
        newsAgency.publishNews("Major tech company announces breakthrough in AI technology!");
        
        // Bob unsubscribes from the service
        newsAgency.detach(bob);
        
        // Publish another news - only Alice and Charlie will be notified
        newsAgency.publishNews("Stock market reaches all-time high!");
        
        // Add a new subscriber
        Subscriber diana = new Subscriber("Diana");
        newsAgency.attach(diana);
        
        // Publish more news - Alice, Charlie, and Diana will be notified
        newsAgency.publishNews("Government announces new environmental policy!");
        
        // Demonstrate that subscribers can leave without affecting others
        newsAgency.detach(alice);
        newsAgency.detach(charlie);
        
        // Final news - only Diana will receive it
        newsAgency.publishNews("Sports team wins championship!");
        
        System.out.println("\n=== Demo Complete ===");
    }
}