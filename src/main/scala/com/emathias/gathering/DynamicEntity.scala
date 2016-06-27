package com.emathias.gathering

sealed trait DynamicEntity extends Entity
case object CONTROLLER extends DynamicEntity
case object SELF extends DynamicEntity