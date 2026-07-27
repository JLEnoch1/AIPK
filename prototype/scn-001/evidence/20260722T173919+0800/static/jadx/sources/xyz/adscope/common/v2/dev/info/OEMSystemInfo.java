package xyz.adscope.common.v2.dev.info;

import android.os.Build;
import android.text.TextUtils;
import xyz.adscope.common.v2.log.SDKLog;

/* JADX INFO: loaded from: classes6.dex */
public class OEMSystemInfo {
    private OEMInfo mInfo;

    private static class InstanceHolder {
        private static OEMSystemInfo instance = new OEMSystemInfo();

        private InstanceHolder() {
        }
    }

    private enum OEM {
        REALME("ColorOS", "ro.build.version.oplusrom"),
        OPPO("ColorOS", "ro.build.version.oplusrom"),
        MIUI("MIUI", "ro.miui.ui.version.name"),
        HYPER("HyperOS", "ro.mi.os.version.incremental"),
        REDMI("MIUI", "ro.miui.ui.version.name"),
        HARMONY("HarmonyOS", "hw_sc.build.platform.version"),
        MAGICUI("MagicUI", "ro.build.version.magic"),
        EMUI("EMUI", "ro.build.version.emui"),
        MEIZU("Flyme", "ro.build.display.id"),
        ONEPLUS("HydrogenOS", "ro.rom.version"),
        VIVO("Funtouch", "ro.vivo.os.version"),
        NUBIA("ro.build.nubia.rom.name", "ro.build.nubia.rom.code");

        private final String ROM;
        private final String propVersion;

        OEM(String str, String str2) {
            this.ROM = str;
            this.propVersion = str2;
        }
    }

    private static class OEMInfo {
        private final String ROM;
        private final String VER;

        private OEMInfo(String str, String str2) {
            this.ROM = str;
            this.VER = str2;
        }
    }

    public static OEMSystemInfo getInstance() {
        return InstanceHolder.instance;
    }

    private String getSystemPropValue(String str) {
        return SystemPropertiesUtil.get(str, "");
    }

    private void initByOEM(String str, OEM oem) {
        if (TextUtils.isEmpty(oem.ROM)) {
            return;
        }
        this.mInfo = new OEMInfo(oem.ROM.contains(".") ? getSystemPropValue(oem.ROM) : oem.ROM, getSystemPropValue(oem.propVersion));
    }

    private void initHonorSeries(String str) {
        if (isHarmonyOS()) {
            initByOEM(str, OEM.HARMONY);
            return;
        }
        OEM oem = OEM.MAGICUI;
        if (TextUtils.isEmpty(getSystemPropValue(oem.propVersion))) {
            initByOEM(str, OEM.EMUI);
        } else {
            initByOEM(str, oem);
        }
    }

    private void initHuaweiSeries(String str) {
        if (isHarmonyOS()) {
            initByOEM(str, OEM.HARMONY);
        } else {
            initByOEM(str, OEM.EMUI);
        }
    }

    private void initXiaoMiSeries(String str) {
        try {
            if (Integer.parseInt(SystemPropertiesUtil.get("ro.miui.ui.version.code", "0")) >= 816) {
                initByOEM(str, OEM.HYPER);
                return;
            }
        } catch (NumberFormatException unused) {
        }
        initByOEM(str, OEM.MIUI);
    }

    private boolean isHarmonyOS() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]));
        } catch (Exception e) {
            SDKLog.stack(e);
            return false;
        }
    }

    private String shrinkBoard(String str) {
        return !TextUtils.isEmpty(str) ? str.replaceAll(" ", "").toUpperCase() : "";
    }

    public String getROM() {
        OEMInfo oEMInfo = this.mInfo;
        return oEMInfo != null ? oEMInfo.ROM : "";
    }

    public String getRomVersion() {
        OEMInfo oEMInfo = this.mInfo;
        return oEMInfo != null ? oEMInfo.VER : "";
    }

    public void initializeOEMInfo() {
        OEM oemValueOf;
        if (this.mInfo != null) {
        }
        String strShrinkBoard = shrinkBoard(Build.BRAND);
        if (TextUtils.isEmpty(strShrinkBoard)) {
            return;
        }
        try {
            oemValueOf = OEM.valueOf(strShrinkBoard);
        } catch (IllegalArgumentException unused) {
            oemValueOf = null;
        }
        if (oemValueOf != null) {
            initByOEM(strShrinkBoard, oemValueOf);
            return;
        }
        strShrinkBoard.hashCode();
        switch (strShrinkBoard) {
            case "XIAOMI":
                initXiaoMiSeries(strShrinkBoard);
                break;
            case "HONOR":
                initHonorSeries(strShrinkBoard);
                break;
            case "HUAWEI":
                initHuaweiSeries(strShrinkBoard);
                break;
        }
    }

    private OEMSystemInfo() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }
}
