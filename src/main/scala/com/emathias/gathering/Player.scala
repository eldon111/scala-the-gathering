package com.emathias.gathering

class Player(name: String) extends Entity {
  val library: Seq[Card] = Seq()
  val hand: Seq[Card] = Seq()
  val inPlay: Seq[Card] = Seq()
  val graveyard: Seq[Card] = Seq()
  val exile: Seq[Card] = Seq()


}
