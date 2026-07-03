package com.cz.active;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.XposedBridge;

public class MainHook implements IXposedHookLoadPackage {
    private static final String UI_ACTIVE_PKG = "com.tw.service";

    @Override
    public void handleLoadPackage(final XC_LoadPackage.LoadPackageParam lpparam) {

        // ===== 统一日志：先看清自己在什么环境 =====
        XposedBridge.log(
                "[CleanerHook] load pkg=" + lpparam.packageName +
                        " process=" + lpparam.processName +
                        " cl=" + lpparam.classLoader
        );

        /*
         * 情况一：
         * 1. com.tw.service 自己的进程（system UID 也算）
         * 2. com.tw.service 的子进程
         */
        if (UI_ACTIVE_PKG.equals(lpparam.packageName)) {
            UiActiveHook uiActiveHook = new UiActiveHook();
            uiActiveHook.hookInClassLoader(
                    "ACTIVE_WINDOW",
                    lpparam.classLoader
            );
        }
    }
}