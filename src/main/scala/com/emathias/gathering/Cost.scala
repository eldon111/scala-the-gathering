package com.emathias.gathering

sealed trait Cost {
  def manaTypes: Set[ManaType]
  def convertedManaCost: Int
  def isResolvedBy(manaTypes: Seq[ManaType]): Boolean
}

sealed class SimpleManaCost(manaType: ManaType, count: Int) extends Cost {
  override def manaTypes = Set(manaType)
  override def convertedManaCost = count
  override def isResolvedBy(manaTypes: Seq[ManaType]) =
    manaTypes.collect { case c: manaType.type => c }.size >= count
}

final class CombinationManaCost(manaCosts: Cost*) extends Cost {
  override def convertedManaCost = manaCosts.map(_.convertedManaCost).sum
  override def manaTypes = manaCosts.flatMap(_.manaTypes).toSet
  override def isResolvedBy(manaTypes: Seq[ManaType]) =
    manaCosts.forall(_.isResolvedBy(manaTypes)) // TODO: fix this to check all costs as an aggregate
}

final class BasicManaCost(manaType: ManaType, count: Int = 1) extends SimpleManaCost(manaType, count)

final class SnowCoveredManaCost(manaType: ManaType, count: Int = 1) extends SimpleManaCost(manaType, count) {
  override def isResolvedBy(manaTypes: Seq[ManaType]) =
    manaTypes.collect { case c: manaType.type if c.snowCovered => c }.size >= count
}

final class PhyrexianManaCost(manaType: ManaType, count: Int = 1) extends SimpleManaCost(manaType, count) {
  override def isResolvedBy(manaTypes: Seq[ManaType]) =
    manaTypes.collect { case c: Phyrexian => c }.size >= count
}

final class VariableManaCost(manaType: ManaType) extends Cost {
  override def manaTypes = Set(manaType)
  override def convertedManaCost = 0
  override def isResolvedBy(manaTypes: Seq[ManaType]) = true
}

final class HybridManaCost(manaType1: ManaType, manaType2: ManaType, count: Int) extends Cost {
  override def manaTypes = Set(manaType1, manaType2)
  override def convertedManaCost = count
  override def isResolvedBy(manaTypes: Seq[ManaType]) =
    manaTypes.collect { case c@(_: manaType1.type | _: manaType2.type) => c }.size >= count
}
