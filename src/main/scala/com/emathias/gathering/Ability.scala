package com.emathias.gathering

sealed trait Ability {
  def phases: Set[Phase]
  // def chainedAbility?
}

case class StaticAbility(effect: Trait, target: Entity, phases: Set[Phase] = Set(ANY)) extends Ability
case class TriggeredAbility(trigger: Event, stackable: Stackable, phases: Set[Phase] = Set(ANY)) extends Ability
case class ActivatedAbility(manaCost: Cost, stackable: Stackable, phases: Set[Phase] = Set(ANY)) extends Ability
//case class SelectableAbility(stackables: Set[Stackable], phases: Set[Phase] = Set(ANY)) extends Ability
