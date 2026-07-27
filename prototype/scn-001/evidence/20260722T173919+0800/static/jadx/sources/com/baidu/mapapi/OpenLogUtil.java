package com.baidu.mapapi;

/* JADX INFO: loaded from: classes.dex */
public class OpenLogUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ModuleName f4567a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f4568b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f4569c = false;
    private static String d;

    public static String getMapLogFilePath() {
        return d;
    }

    public static boolean isMapLogEnable() {
        return f4569c;
    }

    public static boolean isNativeLogAnalysisEnable() {
        return f4568b;
    }

    public static void setMapLogEnable(boolean z) {
        f4569c = z;
    }

    public static void setMapLogFilePath(String str) {
        d = str;
    }

    public static void setModuleLogEnable(ModuleName moduleName, boolean z) {
        f4567a = moduleName;
        com.baidu.mapsdkplatform.comjni.tools.a.a(z, moduleName.ordinal());
    }

    public static void setNativeLogAnalysisEnable(boolean z) {
        f4568b = z;
    }
}
