package com.emathias.gathering.action

import com.emathias.gathering.Spell
import com.emathias.gathering.abilities.ActivatedAbility

trait Action
case class PassPriority() extends Action
case class EndPhase() extends Action
case class CastSpell(spell: Spell) extends Action
case class ActivateAbility(ability: ActivatedAbility) extends Action
