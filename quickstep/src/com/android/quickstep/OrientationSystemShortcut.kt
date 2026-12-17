/*
 * Copyright (C) 2026 AxionOS
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.quickstep

import android.content.Intent
import android.view.View
import com.android.launcher3.AbstractFloatingViewHelper
import com.android.launcher3.R
import com.android.launcher3.popup.SystemShortcut
import com.android.quickstep.views.RecentsViewContainer
import com.android.quickstep.views.TaskContainer

class OrientationSystemShortcut(
    viewContainer: RecentsViewContainer,
    taskContainer: TaskContainer,
    abstractFloatingViewHelper: AbstractFloatingViewHelper,
) :
    SystemShortcut<RecentsViewContainer>(
        R.drawable.ic_screen_rotation,
        R.string.recent_task_option_orientation,
        viewContainer,
        taskContainer.itemInfo,
        taskContainer.taskView,
        abstractFloatingViewHelper,
    ) {
    override fun onClick(view: View) {
        dismissTaskMenuView()

        val intent =
            Intent(ACTION_APP_ORIENTATION)
                .setPackage(AXION_PARTS_PACKAGE)
                .putExtra(Intent.EXTRA_PACKAGE_NAME, mItemInfo.targetPackage)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        mTarget.startActivitySafely(view, intent, mItemInfo)
    }

    companion object {
        private const val AXION_PARTS_PACKAGE = "com.android.axion.axionparts"
        private const val ACTION_APP_ORIENTATION =
            "com.android.axion.axionparts.action.APP_ORIENTATION"

        @JvmOverloads
        fun createFactory(
            abstractFloatingViewHelper: AbstractFloatingViewHelper = AbstractFloatingViewHelper()
        ): TaskShortcutFactory =
            object : TaskShortcutFactory {
                override fun getShortcuts(
                    viewContainer: RecentsViewContainer,
                    taskContainer: TaskContainer,
                ): List<OrientationSystemShortcut>? =
                    if (taskContainer.itemInfo.targetPackage == null) null
                    else
                        listOf(
                            OrientationSystemShortcut(
                                viewContainer,
                                taskContainer,
                                abstractFloatingViewHelper,
                            )
                        )
            }
    }
}
