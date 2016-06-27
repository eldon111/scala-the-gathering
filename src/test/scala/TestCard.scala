import com.emathias.gathering._

case class TestCard(override val owner: Player,
                    override val name: String,
                    override val abilities: Set[Ability],
                    override val cost: Cost)
    extends Card
