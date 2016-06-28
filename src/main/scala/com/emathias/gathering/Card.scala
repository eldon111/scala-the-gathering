package com.emathias.gathering

import com.emathias.gathering.abilities.Ability

trait Card extends Entity {
  def owner: Player
  def name: String
  def abilities: Set[Ability]
  def cost: Cost

  def colors = {
    if (cost.manaTypes.size > 1) {
      cost.manaTypes - Colorless()
    } else {
      cost.manaTypes
    }
  }
}
