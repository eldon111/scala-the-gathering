import com.emathias.gathering._
import org.junit.{Assert, Test}

class CostTest {

  @Test
  def testGetConvertedManaCost() = {

    val c = TestCard(
      new Player("Test Player"),
      "card name",
      Set.empty,
      MultiManaCost(
        BasicManaCost(FOREST, 4),
        BasicManaCost(SWAMP, 3),
        HybridManaCost(
          BasicManaCost(COLORLESS, 2),
          PhyrexianManaCost(PLAINS)
        )
      ))

    Assert.assertEquals(Set(FOREST, SWAMP, PLAINS, COLORLESS), c.cost.manaTypes)
    Assert.assertEquals(Set(FOREST, SWAMP, PLAINS), c.colors)
    Assert.assertEquals(9, c.cost.convertedManaCost)
  }
}
