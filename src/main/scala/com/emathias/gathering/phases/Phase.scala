package com.emathias.gathering.phases

sealed trait Phase
case object UNTAP extends Phase
case object UPKEEP extends Phase
case object DRAW extends Phase
case object MAIN_PRE extends Phase
case object COMBAT_ATTACK extends Phase
case object COMBAT_DEFEND extends Phase
case object COMBAT_RESOLVE extends Phase
case object MAIN_POST extends Phase
case object END extends Phase
case object ANY extends Phase