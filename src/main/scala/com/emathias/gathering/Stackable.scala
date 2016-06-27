package com.emathias.gathering

trait Stackable {
  def effect: Effect
  def target: DynamicEntity
}

case class SelectableStackable(stackables: Set[Stackable], effect: Effect, target: DynamicEntity) extends Stackable
case class Spell(effect: Effect, target: DynamicEntity) extends Stackable
