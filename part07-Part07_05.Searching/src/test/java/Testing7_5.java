
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import org.junit.*;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class Testing7_5 {

    @Test
    public void linearSearchCheck() throws Throwable {
        ArrayList<Book> books = generateBooks(5);
        for (int i = 0; i < books.size(); i++) {
            int index = Searching.linearSearch(books, books.get(i).getId());

            assertTrue("No books found despite book ID existing." + index, i == index);//condition after is the boolean statement
        }
    }

    public void linearBooksFoundFalse() throws Throwable {
        
        ArrayList<Book> books = generateBooks(0);
        for (int i = 0; i < books.size(); i++) {
            int index = Searching.linearSearch(books, books.get(i).getId());
            
            assertTrue("Books found despite being nonexistent. Linear should return -1." + i, index==-1);
        }
    }

    private static ArrayList<Book> generateBooks(int montako) {

        Set<Integer> ids = new TreeSet<>();
        Random rnd = new Random();
        while (ids.size() < montako) {
            ids.add(rnd.nextInt(1000000));
        }

        ArrayList<Book> books = new ArrayList<>();
        for (Integer id : ids) {
            books.add(new Book(id, "name " + id));
        }
        return books;
    }
}
