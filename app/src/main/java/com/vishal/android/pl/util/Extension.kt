package com.vishal.android.pl.util

import android.util.Log

fun Any?.vlog(){
    Log.d("vlog",( this?:"null").toString())
}