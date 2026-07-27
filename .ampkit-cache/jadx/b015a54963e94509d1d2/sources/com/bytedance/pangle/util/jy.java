package com.bytedance.pangle.util;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class jy {
    private static volatile jy j;
    private SharedPreferences xt = Zeus.getAppApplication().getSharedPreferences("pangle_meta_data_sp", 0);

    private jy() {
    }

    public static jy j() {
        if (j == null) {
            synchronized (jy.class) {
                if (j == null) {
                    j = new jy();
                }
            }
        }
        return j;
    }

    public void ae(String str) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putBoolean("UNINSTALL__".concat(String.valueOf(str)), true);
        editorEdit.apply();
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils markUnInstallFlag packageName=".concat(String.valueOf(str)));
    }

    public boolean cw(String str) {
        boolean z = !TextUtils.equals(this.xt.getString("HOST_ABI_".concat(String.valueOf(str)), ""), Zeus.getHostAbi());
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils isHostAbiUpdate HOST_ABI=" + this.xt.getString("HOST_ABI_".concat(String.valueOf(str)), "") + ", " + Zeus.getHostAbi() + ", result=" + z);
        return z;
    }

    public boolean g(String str) {
        return this.xt.getBoolean("UNINSTALL__".concat(String.valueOf(str)), false);
    }

    public List<String> jy(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String string = this.xt.getString("ALIAS_LAST_TIME_".concat(String.valueOf(m.j(str))), "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return Arrays.asList(string.split(HXBridgeUtil.UNDERLINE_STR));
    }

    public String m(String str) {
        String string = this.xt.getString("HOST_IDENTITY_".concat(String.valueOf(str)), "");
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils getHostIdentity pluginPKg = " + str + ", hostIdentity = " + string);
        return string;
    }

    public String oq(String str) {
        return this.xt.getString("IDENTITY_".concat(String.valueOf(str)), "");
    }

    public String qv(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.xt.getString("ALIAS_".concat(String.valueOf(m.j(str))), "");
    }

    public void r(String str) {
        String string = this.xt.getString("HOST_ABI_".concat(String.valueOf(str)), "");
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putString("HOST_ABI_".concat(String.valueOf(str)), Zeus.getHostAbi());
        editorEdit.apply();
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils setHostAbiUpdated HOST_ABI=" + string + " --> " + Zeus.getHostAbi());
    }

    public void tl(String str) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.remove("UNINSTALL__".concat(String.valueOf(str)));
        editorEdit.apply();
    }

    public int up(String str) {
        int i = this.xt.getInt("PLUGIN_API_VERSION_".concat(String.valueOf(str)), 0);
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils getPluginApiVersion pluginPKg = " + str + ", pluginApiVersion = " + i);
        return i;
    }

    public void vl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strJ = m.j(str);
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.remove("ALIAS_".concat(String.valueOf(strJ)));
        editorEdit.apply();
    }

    public void ws(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strJ = m.j(str);
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.remove("ALIAS_LAST_TIME_".concat(String.valueOf(strJ)));
        editorEdit.apply();
    }

    public boolean xt(String str) {
        return !TextUtils.isEmpty(this.xt.getString("HOST_ABI_".concat(String.valueOf(str)), ""));
    }

    public int g(String str, int i) {
        return this.xt.getInt("remove_entry_flag_" + str + HXBridgeUtil.UNDERLINE_STR + i, 0);
    }

    public int xt(String str, int i) {
        return this.xt.getInt("API_MIN_" + str + HXBridgeUtil.UNDERLINE_STR + i, 0);
    }

    public int cw(String str, int i) {
        int i2 = this.xt.getInt("API_MAX_" + str + HXBridgeUtil.UNDERLINE_STR + i, Integer.MAX_VALUE);
        if (i2 == 0) {
            return Integer.MAX_VALUE;
        }
        return i2;
    }

    public boolean m(String str, int i) {
        return this.xt.getInt(String.format(Locale.getDefault(), "OFFLINE_INTERNAL_%s", str), -1) == i;
    }

    public void up(String str, int i) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putInt("OFFLINE_INTERNAL_".concat(String.valueOf(str)), i);
        editorEdit.apply();
    }

    public void xt(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putString("IDENTITY_".concat(String.valueOf(str)), str2);
        editorEdit.apply();
    }

    public void cw(String str, int i, boolean z) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putBoolean("dex_opt_state_" + str + HXBridgeUtil.UNDERLINE_STR + i, z);
        editorEdit.apply();
    }

    public boolean tl(String str, int i) {
        return this.xt.getBoolean("dex_remove_state_" + str + HXBridgeUtil.UNDERLINE_STR + i, false);
    }

    public boolean ae(String str, int i) {
        return this.xt.getBoolean("dex_opt_state_" + str + HXBridgeUtil.UNDERLINE_STR + i, false);
    }

    public boolean r(String str, int i) {
        return this.xt.getBoolean(String.format(Locale.getDefault(), "INSTALLED_%s-%d", str, Integer.valueOf(i)), false);
    }

    public void xt(String str, int i, boolean z) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        String str2 = "INSTALLED_" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i;
        if (z) {
            editorEdit.putBoolean(str2, true);
        } else {
            editorEdit.remove(str2);
        }
        editorEdit.apply();
    }

    public void j(String str) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putString("ROM_LAST_".concat(String.valueOf(str)), Build.VERSION.INCREMENTAL);
        editorEdit.apply();
    }

    public void r(String str, int i, boolean z) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putBoolean("dex_remove_state_" + str + HXBridgeUtil.UNDERLINE_STR + i, z);
        editorEdit.apply();
    }

    public void cw(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strJ = m.j(str);
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putString("ALIAS_".concat(String.valueOf(strJ)), str2);
        editorEdit.apply();
    }

    public void j(String str, int i) {
        int iUp = up(str);
        if (iUp != i) {
            SharedPreferences.Editor editorEdit = this.xt.edit();
            editorEdit.putInt("PLUGIN_API_VERSION_".concat(String.valueOf(str)), i);
            editorEdit.apply();
        }
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils setPluginApiVersion " + iUp + " --> " + i);
    }

    public void r(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strJ = m.j(str);
        String string = this.xt.getString("ALIAS_LAST_TIME_".concat(String.valueOf(strJ)), "");
        if (TextUtils.isEmpty(string)) {
            editorEdit.putString("ALIAS_LAST_TIME_".concat(String.valueOf(strJ)), str2);
        } else {
            editorEdit.putString("ALIAS_LAST_TIME_".concat(String.valueOf(strJ)), string + HXBridgeUtil.UNDERLINE_STR + str2);
        }
        editorEdit.apply();
    }

    public int xt(String str, int i, String str2) {
        return this.xt.getInt(str2 + "_failed_count_when_rm_entry_" + str + HXBridgeUtil.UNDERLINE_STR + i, 0);
    }

    public void j(String str, String str2) {
        String strM = m(str);
        if (!TextUtils.equals(strM, str2)) {
            SharedPreferences.Editor editorEdit = this.xt.edit();
            editorEdit.putString("HOST_IDENTITY_".concat(String.valueOf(str)), str2);
            editorEdit.apply();
        }
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils setHostIdentity(" + str + ") " + strM + " --> " + str2);
    }

    public void j(String str, int i, int i2, int i3) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putInt("API_MIN_" + str + HXBridgeUtil.UNDERLINE_STR + i, i2);
        editorEdit.putInt("API_MAX_" + str + HXBridgeUtil.UNDERLINE_STR + i, i3);
        editorEdit.apply();
    }

    public void j(String str, int i, boolean z) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        String str2 = "DISABLE_DOWNLOAD_" + str + HXBridgeUtil.UNDERLINE_STR + i;
        if (z) {
            editorEdit.putInt(str2, 0);
        } else {
            editorEdit.remove(str2);
        }
        editorEdit.apply();
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils markAllowDownloadFlag packageName=" + str + " version=" + i + " disable=" + z);
    }

    public void j(String str, int i, int i2) {
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putInt("remove_entry_flag_" + str + HXBridgeUtil.UNDERLINE_STR + i, i2);
        editorEdit.apply();
    }

    public void j(String str, int i, String str2) {
        int iXt = xt(str, i, str2);
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putInt(str2 + "_failed_count_when_rm_entry_" + str + HXBridgeUtil.UNDERLINE_STR + i, iXt + 1);
        editorEdit.apply();
    }
}
