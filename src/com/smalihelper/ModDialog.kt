package com.smalihelper

import android.app.Activity
import android.app.AlertDialog

object ModDialog {
    @JvmStatic
    fun prepareDialog1(activity: Activity) {
        AlertDialog.Builder(activity)
            .setTitle("أهلاً بك في التطبيق")
            .setMessage("تطوير أبي المقداد الخوخي")
            .setPositiveButton("حسناً", null)
            .show()
    }
}
