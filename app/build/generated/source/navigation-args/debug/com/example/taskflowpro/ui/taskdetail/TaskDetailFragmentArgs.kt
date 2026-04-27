package com.example.taskflowpro.ui.taskdetail

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Int
import kotlin.jvm.JvmStatic

public data class TaskDetailFragmentArgs(
  public val taskId: Int,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putInt("taskId", this.taskId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("taskId", this.taskId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): TaskDetailFragmentArgs {
      bundle.setClassLoader(TaskDetailFragmentArgs::class.java.classLoader)
      val __taskId : Int
      if (bundle.containsKey("taskId")) {
        __taskId = bundle.getInt("taskId")
      } else {
        throw IllegalArgumentException("Required argument \"taskId\" is missing and does not have an android:defaultValue")
      }
      return TaskDetailFragmentArgs(__taskId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): TaskDetailFragmentArgs {
      val __taskId : Int?
      if (savedStateHandle.contains("taskId")) {
        __taskId = savedStateHandle["taskId"]
        if (__taskId == null) {
          throw IllegalArgumentException("Argument \"taskId\" of type integer does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"taskId\" is missing and does not have an android:defaultValue")
      }
      return TaskDetailFragmentArgs(__taskId)
    }
  }
}
