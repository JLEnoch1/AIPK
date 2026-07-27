package com.bytedance.pangle.plugin;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.ae;
import com.bytedance.pangle.util.jy;
import com.bytedance.sdk.openadsdk.api.m;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j extends Plugin {
    private com.bytedance.pangle.cw.j j;

    public j(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
    }

    private void cw() {
        String strQv = jy.j().qv(this.mPkgName);
        if (TextUtils.isEmpty(strQv)) {
            return;
        }
        String strJ = com.bytedance.pangle.up.cw.j(strQv);
        ae.j(strJ);
        jy.j().vl(this.mPkgName);
        ZeusLogger.w(ZeusLogger.TAG_INIT, "DexPlugin deleteA_PackageName dir=".concat(String.valueOf(strJ)));
    }

    private void xt() {
        List<String> listJy = jy.j().jy(this.mPkgName);
        if (listJy == null || listJy.size() <= 0) {
            return;
        }
        for (String str : listJy) {
            if (!TextUtils.isEmpty(str)) {
                int iJ = com.bytedance.pangle.cw.xt.j(str);
                if (iJ != -1) {
                    jy.j().xt(str, iJ, false);
                }
                ae.j(com.bytedance.pangle.up.cw.j(str));
            }
        }
        jy.j().ws(this.mPkgName);
        ZeusLogger.w(ZeusLogger.TAG_INIT, "DexPlugin deleteAliasLastTimePackageName list=".concat(String.valueOf(listJy)));
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    protected void deleteIfNeeded() {
        if (com.bytedance.pangle.up.r.xt(Zeus.getAppApplication()) && jy.j().g(this.mPkgName)) {
            jy.j().tl(this.mPkgName);
            String strJ = com.bytedance.pangle.up.cw.j(this.mPkgName);
            ae.j(strJ);
            ZeusLogger.w(ZeusLogger.TAG_INIT, "DexPlugin deleteIfNeeded " + this.mPkgName + " dir=" + strJ);
            xt();
            cw();
        }
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    public JSONObject getJsonConfig() {
        com.bytedance.pangle.cw.j jVar = this.j;
        if (jVar == null) {
            return null;
        }
        return jVar.m();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[Catch: Exception -> 0x005a, all -> 0x00d8, TRY_LEAVE, TryCatch #0 {Exception -> 0x005a, blocks: (B:20:0x0044, B:22:0x0047, B:23:0x0052), top: B:52:0x0044, outer: #1 }] */
    @Override // com.bytedance.pangle.plugin.Plugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void init() {
        com.bytedance.pangle.cw.j jVar;
        if (this.mInitialized) {
            return;
        }
        synchronized (this.initializeLock) {
            if (this.mInitialized) {
                return;
            }
            if (com.bytedance.pangle.up.r.xt(Zeus.getAppApplication())) {
                deleteIfNeeded();
                String strQv = jy.j().qv(this.mPkgName);
                if (TextUtils.isEmpty(strQv)) {
                    strQv = this.mPkgName;
                }
                int iJ = com.bytedance.pangle.cw.xt.j(strQv);
                if (iJ != -1) {
                    File[] fileArrQv = com.bytedance.pangle.up.cw.qv(strQv, iJ);
                    File file = new File(com.bytedance.pangle.up.cw.vl(strQv, iJ));
                    if (fileArrQv != null) {
                        try {
                            if (fileArrQv.length > 0) {
                                this.j = com.bytedance.pangle.cw.xt.j(file, (List<File>) Arrays.asList(fileArrQv));
                            } else {
                                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPlugin initDexPlugins unDexZip fail throw exception");
                            }
                        } catch (Exception e) {
                            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPlugin initDexPlugins fail throw exception ".concat(String.valueOf(e)));
                            m.j(e);
                        }
                        if (fileArrQv != null && fileArrQv.length > 0 && file.isFile() && (jVar = this.j) != null && jVar.j()) {
                            updateToInstalled(iJ);
                        } else {
                            iJ = 0;
                        }
                        j(iJ);
                        ZeusLogger.i(ZeusLogger.TAG_INIT, "DexPlugin initDexPlugins result=".concat(String.valueOf(this)));
                        jy.j().j(this.mPkgName);
                        jy.j().r(this.mPkgName);
                        jy.j().j(this.mPkgName, com.bytedance.pangle.util.xt.j(Zeus.getAppApplication()));
                        jy.j().j(this.mPkgName, this.mApiVersionCode);
                    }
                }
                j();
            } else {
                updateInstallStateFromMainProcess();
            }
            this.mInitialized = true;
        }
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    boolean install(File file, com.bytedance.pangle.ae.j.up upVar) {
        boolean zJ = false;
        if (upVar != null) {
            try {
                com.bytedance.pangle.cw.j jVar = upVar.cw;
                if (jVar != null) {
                    ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPlugin thread name=" + Thread.currentThread().getName() + " install dex from config " + jVar);
                    String strXt = jVar.xt();
                    int iCw = jVar.cw();
                    synchronized (this.installLock) {
                        ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPlugin synchronized begin, packageName=" + strXt + " plugin=" + this);
                        boolean zJ2 = jVar.j();
                        if (zJ2 && (zJ = com.bytedance.pangle.cw.xt.j(jVar, SystemClock.elapsedRealtime()))) {
                            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPlugin markPluginInstalled, packageName=" + strXt + " version=" + iCw);
                        }
                        synchronized (this) {
                            if (!zJ2) {
                                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPlugin Dex invalid " + strXt + Constants.COLON_SEPARATOR + iCw);
                            } else if (this.mLifeCycle == 3) {
                                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPlugin Dex LIFE_LOADED " + strXt + Constants.COLON_SEPARATOR + this.mVersionCode);
                            } else if (zJ) {
                                updateToInstalled(iCw);
                                ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPlugin Dex INSTALLED_SUCCESS " + strXt + Constants.COLON_SEPARATOR + iCw);
                            } else {
                                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPlugin Dex INSTALL_FAILED " + strXt + Constants.COLON_SEPARATOR + iCw);
                            }
                            ae.j(file);
                            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPlugin Dex deleting unDexZip pkgName=" + strXt + " version=" + iCw + " apkFile=" + file);
                        }
                    }
                }
            } catch (Throwable th) {
                ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "DexPlugin DEX ZIP IMPOSSIBLE!!!", th);
            }
        }
        return zJ;
    }

    public void j(com.bytedance.pangle.cw.j jVar) {
        this.j = jVar;
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    public String toString() {
        return "DexPlugin{pkg=" + this.mPkgName + ", ver=" + this.mVersionCode + ", life=" + this.mLifeCycle + '}';
    }

    private void j(int i) {
        if (com.bytedance.pangle.up.r.xt(Zeus.getAppApplication())) {
            xt();
            String strQv = jy.j().qv(this.mPkgName);
            if (TextUtils.isEmpty(strQv)) {
                com.bytedance.pangle.cw.xt.j(this.mPkgName, i);
            } else {
                com.bytedance.pangle.cw.xt.j(strQv, i);
            }
        }
    }

    public void j() {
        String strJ = com.bytedance.pangle.up.cw.j(this.mPkgName);
        if (TextUtils.isEmpty(strJ)) {
            return;
        }
        File[] fileArrListFiles = new File(strJ).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            ZeusLogger.d(ZeusLogger.TAG_LOAD, "DexPlugin clear install file, packageName=" + this.mPkgName + " no children files,need delete dir=" + strJ);
            ae.j(strJ);
        }
    }
}
