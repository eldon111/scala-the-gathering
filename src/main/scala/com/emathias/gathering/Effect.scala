package com.emathias.gathering

sealed trait Effect
case object DEFENDER extends Effect
case object FLYING extends Effect
case object GAIN_LIFE extends Effect
