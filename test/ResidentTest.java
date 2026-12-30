import com.friendlyNeighbors.data.models.Resident;
import com.friendlyNeighbors.data.repositories.ResidentRepository;
import com.friendlyNeighbors.data.repositories.ResidentRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ResidentTest {
    private ResidentRepository repository;
    private Resident resident;

    @BeforeEach
    public void setUp() {
        repository = new ResidentRepositoryImpl();
        resident = new Resident("1", "Magdalene", "A1");
    }
    @Test
    public void residentOneCanBeCountedTest() {
        Resident savedResident = repository.save(resident);

        assertNotNull(savedResident.getId());
        assertEquals("1", savedResident.getId());
        assertEquals("Magdalene", savedResident.getName());
        assertEquals("A1", savedResident.getApartmentNumber());
    }
}
