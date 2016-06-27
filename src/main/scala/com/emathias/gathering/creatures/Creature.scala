package com.emathias.gathering.creatures

import com.emathias.gathering._

case class Creature(override val owner: Player,
                    override val name: String,
                    override val abilities: Set[Ability],
                    override val cost: Cost,
                    power: Int,
                    toughness: Int)
    extends Card {

  def isFlying(): Boolean = {
    abilities
        .filter(typeFilter(StaticAbility.getClass))
  }

  def typeFilter(cls: Class[_]) = {
    (item: AnyRef) => {
      item match {
        case `cls` => true
        case _ => false
      }
    }
  }
}