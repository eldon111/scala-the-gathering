package com.emathias.gathering.creatures

import com.emathias.gathering.{Ability, Card, Cost, Player}

case class Creature(override val owner: Player,
                    override val name: String,
                    override val abilities: Set[Ability],
                    override val cost: Cost,
                    power: Int,
                    toughness: Int)
    extends Card {

  def isFlying(): Boolean = false
}