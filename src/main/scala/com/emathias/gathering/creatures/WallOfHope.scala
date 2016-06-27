package com.emathias.gathering.creatures

import com.emathias.gathering._

class WallOfHope {
  def wallOfHope = Creature(
    owner = Player("Eldon"),
    name = "Wall of Hope",
//    abilities = List(DEFENDER),
    abilities = Set(
      StaticAbility(SELF),
      TriggeredAbility(DAMAGE_RECEIVED, Spell(GAIN_LIFE, CONTROLLER))
    ),
    cost = BasicManaCost(PLAINS, 1),
    power = 0,
    toughness = 3)
}
