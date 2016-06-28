package com.emathias.gathering.game

import com.emathias.gathering._
import com.emathias.gathering.action._
import com.emathias.gathering.phases._

import scala.collection.mutable

class Game(p: Seq[Player]) {

  val players = mutable.Queue(p:_*)
  var priority = players.clone()
  var priorityPassCount = 0
//  var currentPlayer = None

  val phases = mutable.Queue(UNTAP, UPKEEP, DRAW, MAIN_PRE, COMBAT_ATTACK, COMBAT_DEFEND, COMBAT_RESOLVE, MAIN_POST, END)
//  var currentPhase = 1

  val stack: mutable.Stack[Spell] = mutable.Stack()

  def currentPlayer = players.head
  def currentPhase = phases.head
  def prioritizedPlayer = priority.head

  def takeAction(action: Action): Unit = {
    action match {
      case PassPriority() =>
        priority.enqueue(priority.dequeue())
        priorityPassCount += 1
        if (priorityPassCount == players.size) {
          if (stack.nonEmpty) {
            resolveSpell()
          }
          resetPriority()
        }
      case EndPhase() =>
        if (stack.isEmpty) {
          advancePhase()
        }
      case CastSpell(spell) =>
        stack.push(spell)
        priorityPassCount = 0
      case ActivateAbility(ability) => priorityPassCount = 0
    }
  }

  def resolveSpell(): Unit = {
    stack.pop() // TODO: resolve spell
  }

  def resetPriority() = priority = players.clone()

  def advancePhase(): Unit = {
    phases.enqueue(phases.dequeue())
    if (phases.last == END) {
      // advance turn
      players.enqueue(players.dequeue())
    }
    resetPriority()
  }
}
