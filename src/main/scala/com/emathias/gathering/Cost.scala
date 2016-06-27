package com.emathias.gathering

trait Cost {
  def convertedManaCost: Int
  def manaTypes: Set[ManaType]
}

trait SimpleManaCost extends Cost {
  def manaType: ManaType
  def count: Int
  
  override def convertedManaCost = count
  override def manaTypes = Set(manaType)
}

trait CombinationManaCost extends Cost {
  def manaCosts: Seq[Cost]

  override def convertedManaCost = manaCosts.map(_.convertedManaCost).sum
  override def manaTypes = manaCosts.foldLeft(Set[ManaType]()) { (l, c) => l ++ c.manaTypes }
}

case class BasicManaCost(manaType: ManaType, count: Int = 1) extends SimpleManaCost

case class SnowCoveredManaCost(manaType: ManaType, count: Int = 1) extends SimpleManaCost

case class PhyrexianManaCost(manaType: ManaType, count: Int = 1) extends SimpleManaCost

case class VariableManaCost(manaType: ManaType) extends Cost {
  override def convertedManaCost = 0
  override def manaTypes = Set(manaType)
}

case class MultiManaCost(manaCosts: Cost*) extends CombinationManaCost {
  override def convertedManaCost = manaCosts.map(_.convertedManaCost).sum
  override def manaTypes = manaCosts.foldLeft(Set[ManaType]()) { (l, c) => l ++ c.manaTypes }
}

case class HybridManaCost(manaCosts: Cost*) extends CombinationManaCost {
  override def convertedManaCost = manaCosts.map(_.convertedManaCost).max
}
