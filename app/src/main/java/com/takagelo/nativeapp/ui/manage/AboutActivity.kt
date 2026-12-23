package com.takagelo.nativeapp.ui.manage

import android.app.Activity
import android.content.pm.PackageManager
import android.os.Bundle
import com.takagelo.framework.Ui

/**
 * About স্ক্রিন — ভার্সন ও লাইসেন্স তথ্য।
 */
class AboutActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        Ui.apply(this)
        super.onCreate(savedInstanceState)
        Ui.installTopBar(this, "About")

        val root = Ui.screenRoot(this)

        val versionName = try {
            packageManager.getPackageInfo(packageName, 0).versionName ?: "0.1.5"
        } catch (e: PackageManager.NameNotFoundException) {
            "0.1.5"
        }

        root.addView(Ui.label(this, "অ্যাপ"))
        root.addView(Ui.bodyText(this, "TakaGelo Native"))

        root.addView(Ui.label(this, "ভার্সন"))
        root.addView(Ui.bodyText(this, versionName))

        root.addView(Ui.label(this, "লাইসেন্স"))
        root.addView(Ui.bodyText(this, "GNU General Public License v3.0 (GPLv3)"))

        root.addView(Ui.label(this, "টাকাগেলো ওয়েব"))
        root.addView(Ui.bodyText(this, "https://github.com/mahamudulhasaankhan/TakaGelo"))

        root.addView(Ui.label(this, "ডেভেলপার"))
        root.addView(Ui.bodyText(this, "মাহমুদুল হাসান খান"))

        root.addView(Ui.button(this, "বন্ধ") { finish() })
    }
}
