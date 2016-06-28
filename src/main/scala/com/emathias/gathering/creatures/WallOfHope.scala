package com.emathias.gathering.creatures

import com.emathias.gathering._
import com.emathias.gathering.abilities.TriggeredAbility

object WallOfHope {
  def create = Creature(
    owner = Player("Eldon"),
    name = "Wall of Hope",
//    abilities = List(DEFENDER),
    abilities = Set(
//      StaticAbility(SELF),
      TriggeredAbility(DAMAGE_RECEIVED, Spell(GAIN_LIFE, CONTROLLER))
    ),
    cost = new BasicManaCost(Plains()),
    power = 0,
    toughness = 3)
}
