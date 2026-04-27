package com.example.taskflowpro.ui.home

import android.os.Bundle
import androidx.navigation.NavDirections
import com.example.taskflowpro.R
import kotlin.Int

public class HomeFragmentDirections private constructor() {
  private data class ActionHomeToDetail(
    public val taskId: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_home_to_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("taskId", this.taskId)
        return result
      }
  }

  private data class ActionHomeToAddedit(
    public val taskId: Int = -1,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_home_to_addedit

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("taskId", this.taskId)
        return result
      }
  }

  public companion object {
    public fun actionHomeToDetail(taskId: Int): NavDirections = ActionHomeToDetail(taskId)

    public fun actionHomeToAddedit(taskId: Int = -1): NavDirections = ActionHomeToAddedit(taskId)
  }
}
