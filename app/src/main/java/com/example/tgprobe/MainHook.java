package com.example.tgprobe;

import android.app.Application;
import android.content.Context;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class MainHook implements IXposedHookLoadPackage {

    private static final String TARGET =
            "org.telegram.messenger";

    @Override
    public void handleLoadPackage(
            XC_LoadPackage.LoadPackageParam lpparam) {

        if (!TARGET.equals(lpparam.packageName)) {
            return;
        }

        XposedBridge.log(
                "TGDownloadProbe: Telegram detected"
        );

        XposedHelpers.findAndHookMethod(
                Application.class,
                "attach",
                Context.class,
                new XC_MethodHook() {

                    @Override
                    protected void afterHookedMethod(
                            MethodHookParam param) {

                        XposedBridge.log(
                                "TGDownloadProbe: Hook loaded successfully"
                        );
                    }
                }
        );
    }
}
