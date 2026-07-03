package com.cz.active;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.XposedBridge;

public class UiActiveHook {
    private static final String TARGET_CLASS = "com.tw.service.B";
    private static final String TARGET_METHOD = "c";

    /**
     * 在指定 ClassLoader 中尝试 Hook
     */
    public void hookInClassLoader(String tag, ClassLoader cl) {
        try {
            Class<?> cls = XposedHelpers.findClass(TARGET_CLASS, cl);

            XposedHelpers.findAndHookMethod(
                    cls,
                    TARGET_METHOD,
                    new XC_MethodHook() {

                        @Override
                        protected void beforeHookedMethod(MethodHookParam param) {
                            try {
                                XposedBridge.log(
                                        "[CleanerHook][" + tag + "] intercept B.c()"
                                );
                                // 直接短路原方法
                                param.setResult(null);
                            } catch (Throwable t) {
                                // 兜底，防 system_server 崩
                                XposedBridge.log(t);
                            }
                        }
                    }
            );

            XposedBridge.log(
                    "[CleanerHook][" + tag + "] hook success in " + cl
            );

        } catch (Throwable t) {
            // 类不存在 / ClassLoader 不对 / 尚未加载
            XposedBridge.log(
                    "[CleanerHook][" + tag + "] hook failed"
            );
            XposedBridge.log(t);
        }
    }
}