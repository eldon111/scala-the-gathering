package com.emathias.gathering.mana

import com.emathias.gathering.abilities.Ability
import com.emathias.gathering._

case class Mana(override val owner: Player,
                override val abilities: Set[Ability],
                override val name: String,
                manaType: ManaType) extends Card {
  override def cost: Cost = new BasicManaCost(Colorless(), 0)
}

