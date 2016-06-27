package com.emathias.gathering

sealed class ManaType(val snowCovered: Boolean)
final case class Phyrexian() extends ManaType(false)
final case class Colorless() extends ManaType(false)
final case class Forest(override val snowCovered: Boolean = false) extends ManaType(snowCovered)
final case class Island(override val snowCovered: Boolean = false) extends ManaType(snowCovered)
final case class Mountain(override val snowCovered: Boolean = false) extends ManaType(snowCovered)
final case class Plains(override val snowCovered: Boolean = false) extends ManaType(snowCovered)
final case class Swamp(override val snowCovered: Boolean = false) extends ManaType(snowCovered)
