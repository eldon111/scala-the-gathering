package com.emathias.gathering

sealed trait Event
case object DAMAGE_DEALT extends Event
case object COMBAT_DAMAGE_DEALT extends Event
case object DAMAGE_RECEIVED extends Event
case object COMBAT_DAMAGE_RECEIVED extends Event
