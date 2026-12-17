
package furthercollections;

/**
 * Simple Driver to test the EmailStore and WordCounter classes.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class Driver {

    public static void main(String[] args) {

        // =====================================
        // Test the EmailStore
        // =====================================

        EmailStore store = new EmailStore();

        // Add email addresses
        store.addEmail("test@test.com");
        store.addEmail("test2@test.com");
        store.addEmail("test3@test.com");
        store.addEmail("test4@test.com");

        // Display unique emails
        System.out.println("Email Store:");
        store.displayEmails();

        // Attempt to add duplicate email
        if (!store.addEmail("test@test.com")) {
            System.out.println("Duplicate not added");
        }

        // Display emails again
        store.displayEmails();

        // Search for existing email
        if (store.hasEmail("test2@test.com")) {
            System.out.println(
                    "Found existing email : test2@test.com"
            );
        }

        // =====================================
        // Test the WordCounter
        // =====================================

        WordCounter wc = new WordCounter();

        // Add sentence
        wc.addSentence(
                "The simplest pancake sorting algorithm requires at most 2n-3 flips. "
                        + "In this algorithm, a variation of selection sort, we bring the largest pancake "
                        + "not yet sorted to the top with one flip, and then take it down to its final position."
        );

        // Display word frequencies
        System.out.println("\nWord Counter Results:");
        wc.outputResults();
    }
}
