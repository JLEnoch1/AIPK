package com.bytedance.pangle.plugin;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.r.xt;
import com.bytedance.pangle.util.ae;
import com.bytedance.sdk.openadsdk.api.m;
import java.io.File;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class xt implements Runnable {
    private File j;
    private final String xt;

    xt(String str, File file) {
        this.j = file;
        this.xt = str;
    }

    private com.bytedance.pangle.ae.j.up cw() {
        com.bytedance.pangle.cw.j jVarJ;
        if (this.j == null) {
            return null;
        }
        try {
            File file = new File(this.j.getAbsolutePath() + "_unzip");
            if (file.exists()) {
                ae.j(file);
                file.mkdirs();
            }
            ae.xt(this.j.getAbsolutePath(), file.getAbsolutePath());
            File[] fileArrListFiles = file.listFiles();
            LinkedList linkedList = new LinkedList();
            File file2 = null;
            for (File file3 : fileArrListFiles) {
                if (file3.getName().equals("config.json")) {
                    file2 = file3;
                } else if (file3.getName().endsWith(".dex")) {
                    linkedList.add(file3);
                }
            }
            ae.j(this.j);
            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "PluginInstallRunnable Dex deleting downloadFile apkFile=" + this.j);
            this.j = file;
            if (linkedList.size() > 0 && file2 != null && file2.isFile() && (jVarJ = com.bytedance.pangle.cw.xt.j(file2, linkedList)) != null) {
                return new com.bytedance.pangle.ae.j.up(jVarJ);
            }
        } catch (Exception e) {
            m.j(e);
        }
        return null;
    }

    private File j(File file) {
        if (file.exists() || file.getParent() == null) {
            return file;
        }
        File[] fileArrListFiles = new File(file.getParent()).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.exists() && file2.getName().endsWith(".apk")) {
                return file2;
            }
        }
        return file;
    }

    private void xt() {
        int i = 3;
        while (i > 0) {
            i--;
            try {
                File file = new File(this.j.getAbsolutePath() + "_unzip");
                if (file.exists()) {
                    file.delete();
                    file.mkdirs();
                }
                ae.xt(this.j.getAbsolutePath(), file.getAbsolutePath());
                File[] fileArrListFiles = file.listFiles();
                File file2 = this.j;
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    file2 = fileArrListFiles[0];
                }
                File fileJ = j(file2);
                if (fileJ != null && fileJ.exists() && fileJ.isFile()) {
                    this.j = fileJ;
                    ZeusLogger.d("Plugin install : unZip count : " + (3 - i));
                    return;
                }
            } catch (Exception e) {
                ZeusLogger.errReport(ZeusLogger.TAG_INIT, "Plugin install : unZip file failed !!!", e);
                m.j(e);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        j();
    }

    private static void j(String str, int i, @NonNull String str2, int i2, long j, String str3) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt("status_code", com.bytedance.pangle.log.xt.j(Integer.valueOf(i)));
            jSONObject.putOpt("plugin_package_name", com.bytedance.pangle.log.xt.j(str2));
            jSONObject.putOpt("version_code", com.bytedance.pangle.log.xt.j(Integer.valueOf(i2)));
            jSONObject3.putOpt("duration", Integer.valueOf(com.bytedance.pangle.log.xt.xt(Long.valueOf(j))));
            jSONObject2.putOpt("message", com.bytedance.pangle.log.xt.j(str3));
        } catch (JSONException e) {
            m.j(e);
        }
        com.bytedance.pangle.r.xt.j().j(str, jSONObject, jSONObject3, jSONObject2);
    }

    boolean j() {
        com.bytedance.pangle.ae.j.up upVarJ;
        File file = this.j;
        if (file != null && file.getName().endsWith(".dex.zip")) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ZeusLogger.d("Plugin install : start unDexZip file ~~~~");
            upVarJ = cw();
            if (upVarJ != null) {
                j(com.bytedance.pangle.r.xt.ae, xt.j.mi, this.xt, 0, SystemClock.elapsedRealtime() - jElapsedRealtime, "");
                ZeusLogger.d("Plugin install : finish install from unDexZip success ~~~~");
            } else {
                ZeusLogger.d("Plugin install : finish install from unDexZip fail ~~~~");
            }
        } else {
            if (ae.xt(this.j)) {
                ZeusLogger.d("Plugin install : start unZip file ~~~~");
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                xt();
                j(com.bytedance.pangle.r.xt.ae, xt.j.rn, this.xt, 0, SystemClock.elapsedRealtime() - jElapsedRealtime2, "");
                ZeusLogger.d("Plugin install : start install from unZip ~~~~");
            } else {
                ZeusLogger.d("Plugin install : start install without unZip ~~~~");
            }
            upVarJ = com.bytedance.pangle.ae.j.r.j(this.j);
        }
        if (upVarJ == null) {
            ZeusPluginStateListener.postStateChange(this.xt, 7, " read local file package info failed !!! pluginPkg = " + this.xt + " mApkFile.exists = " + this.j.exists());
            StringBuilder sb = new StringBuilder("PluginInstallRunnable read local file package info failed !!! pluginPkg = ");
            sb.append(this.xt);
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, sb.toString());
            return false;
        }
        Plugin plugin = PluginManager.getInstance().getPlugin(upVarJ.j);
        if (plugin == null) {
            ZeusPluginStateListener.postStateChange(this.xt, 7, " plugin == null !!! pluginPkg = " + this.xt);
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "PluginInstallRunnable cannot query valid plugin !!! packageName = " + upVarJ.j);
            return false;
        }
        boolean zInstall = plugin.install(this.j, upVarJ);
        if (zInstall) {
            ZeusPluginStateListener.postStateChange(upVarJ.j, 6, new Object[0]);
        } else {
            ZeusPluginStateListener.postStateChange(upVarJ.j, 7, "Internal error.");
        }
        return zInstall;
    }
}
