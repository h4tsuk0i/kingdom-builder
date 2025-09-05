package ups.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class tileTypeHandlingTest {

    @Test
    public void TestCorrectReturnHandling() {
        Throwable IllegalArgumentException =
                assertThrows(IllegalArgumentException.class, () -> {
                    FieldTile test = new FieldTile(TileType.GRASS);
                }   );
    }

    @Test
    public void TestCorrectReturnHandlingConstructible() {
        Throwable IllegalArgumentException = assertThrows(IllegalArgumentException.class, () -> {
                FieldTileConstructible test2 =
                        new FieldTileConstructible(TileType.MOUNTAIN);
            }   );
    }


}
