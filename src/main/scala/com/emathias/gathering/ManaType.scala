package com.emathias.gathering

sealed trait ManaType //{ def name: String }
case object COLORLESS extends ManaType //{ val name = "Colorless" }
case object FOREST extends ManaType //{ val name = "Forest" }
case object ISLAND extends ManaType //{ val name = "Island" }
case object MOUNTAIN extends ManaType //{ val name = "Mountain" }
case object PLAINS extends ManaType //{ val name = "Plains" }
case object SWAMP extends ManaType //{ val name = "Swamp" }
