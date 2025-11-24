import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.example.InventoryManager;

class InventoryManagerTest {
    
    // Caso 1: Agregar ítem nuevo
    @Test
    void AgregarItemNuevo() {
        InventoryManager manager = new InventoryManager();
        manager.addItem("Laptop", 5);
        assertEquals(5, manager.getStock("Laptop"));
        assertTrue(manager.hasItem("Laptop"));
    }

    // Caso 2: Agregar cantidad negativa
    @Test
    void AgregarCantidadNegativa() {
        InventoryManager manager = new InventoryManager();
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> manager.addItem("Mouse", -1)
        );
        assertEquals("La cantidad debe ser mayor que 0", exception.getMessage());
    }

    // Caso 3: Agregar ítem con nombre vacío
    @Test
    void AgregarItemConNombreVacio() {
        InventoryManager manager = new InventoryManager();
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> manager.addItem("", 5)
        );
        assertEquals("El nombre del producto no puede estar vacío", exception.getMessage());
    }

    // Caso 4: Nombre demasiado corto
    @Test
    void AgregarItemConNombreDemasiadoCorto() {
        InventoryManager manager = new InventoryManager();
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> manager.addItem("A", 5)
        );
        assertEquals("El nombre del producto debe tener entre 2 y 50 caracteres", exception.getMessage());
    }

    // Caso 5: Nombre demasiado largo
    @Test
    void AgregarItemConNombreDemasiadoLargo() {
        InventoryManager manager = new InventoryManager();
        String longName = "A".repeat(51);
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> manager.addItem(longName, 5)
        );
        assertEquals("El nombre del producto debe tener entre 2 y 50 caracteres", exception.getMessage());
    }

    // Caso 6: Cantidad mayor al máximo permitido
    @Test
    void AgregarCantidadMayorAlPermitido() {
        InventoryManager manager = new InventoryManager();
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> manager.addItem("Monitor", 2001)
        );
        assertEquals("La cantidad máxima permitida es 1000", exception.getMessage());
    }

    @Test
    void AgregarItemOtraVez() {
        InventoryManager manager = new InventoryManager();
        manager.addItem("Teclado", 3);
        manager.addItem("Teclado", 2);
        assertEquals(5, manager.getStock("Teclado"));
    }

    @Test
    void InventarioVacioNoTieneItem() {
        InventoryManager manager = new InventoryManager();
        assertFalse(manager.hasItem("Tablet"));
        assertEquals(0, manager.getStock("Tablet"));
    }

    @Test
    void AgregarItemConCantidadMinimaValida() {
        InventoryManager manager = new InventoryManager();
        manager.addItem("Mouse", 1);
        assertEquals(1, manager.getStock("Mouse"));
    }

    @Test
    void AgregarItemConCantidadMaximaValida() {
        InventoryManager manager = new InventoryManager();
        manager.addItem("Monitor", 1000);
        assertEquals(1000, manager.getStock("Monitor"));
    }

    @Test
    void AgregarItemConLimitesDeLongitudDeNombreValidos() {
        InventoryManager manager = new InventoryManager();
        String minName = "AB"; // 2 caracteres
        String maxName = "A".repeat(50); // 50 caracteres
        assertAll(
            () -> {
                manager.addItem(minName, 5);
                assertEquals(5, manager.getStock(minName));
            },
            () -> {
                manager.addItem(maxName, 10);
                assertEquals(10, manager.getStock(maxName));
            }
        );
    }
}
