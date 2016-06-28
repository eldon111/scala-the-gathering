package com.emathias.gathering.creatures

import com.emathias.gathering._
import com.emathias.gathering.abilities.TriggeredAbility

object WingedSliver {
  def create = Creature(
    owner = Player("Eldon"),
    name = "Winged Sliver",
//    abilities = List(DEFENDER),
    abilities = Set(),
    cost = new CombinationManaCost(
      new BasicManaCost(Island()),
      new BasicManaCost(Colorless())),
    power = 1,
    toughness = 1)
}
