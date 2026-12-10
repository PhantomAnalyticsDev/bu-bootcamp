import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    @Test
    void getName_returnsCorrectName() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void getPhone_returnsCorrectPhone() {
        assertEquals("+1 617 555 0101", contact.getPhone());
    }

    @Test
    void toString_containsBothFields() {
        assertTrue(contact.toString().contains("Ada Lovelace"));
        assertTrue(contact.toString().contains("+1 617 555 0101"));
    }

    @Test
    void toString_usesPipeSeparatorFormat() {
        assertEquals("Ada Lovelace | +1 617 555 0101", contact.toString());
    }

    @Test
    void constructor_storesDifferentValuesCorrectly() {
        Contact other = new Contact("Alan Turing", "+1 617 555 0103");
        assertEquals("Alan Turing", other.getName());
        assertEquals("+1 617 555 0103", other.getPhone());
    }
    @Test
    void twoContacts_withSameName_areIndependentObjects() {
        Contact first = new Contact("Ada Lovelace", "+1 617 555 0101");
        Contact second = new Contact("Ada Lovelace", "+1 617 555 0199");

        assertNotSame(first, second);
        assertEquals("+1 617 555 0101", first.getPhone());
        assertEquals("+1 617 555 0199", second.getPhone());
    }
}