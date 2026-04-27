package com.example.taskflowpro.ui.taskdetail

import android.os.Bundle
import androidx.navigation.NavDirections
import com.example.taskflowpro.R
import kotlin.Int

public class TaskDetailFragmentDirections private constructor() {
  private data class ActionDetailToAddedit(
    public val taskId: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_detail_to_addedit

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("taskId", this.taskId)
        return result
      }
  }

  public companion object {
    public fun actionDetailToAddedit(taskId: Int): NavDirections = ActionDetailToAddedit(taskId)
  }
}
