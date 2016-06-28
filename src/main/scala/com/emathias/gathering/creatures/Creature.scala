package com.emathias.gathering.creatures

import com.emathias.gathering.abilities.Ability
import com.emathias.gathering.{Card, Cost, Player}

case class Creature(override val owner: Player,
                    override val name: String,
                    override val abilities: Set[Ability],
                    override val cost: Cost,
                    power: Int,
                    toughness: Int)
    extends Card {
}