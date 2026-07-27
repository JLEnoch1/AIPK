package com.bytedance.j.xt.up;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private Map<String, Object> cw;
    private Context j;
    private com.bytedance.j.xt.up xt;

    public j(@NonNull Context context, @NonNull com.bytedance.j.xt.up upVar) {
        this.j = context;
        this.xt = upVar;
    }

    @NonNull
    public com.bytedance.j.xt.up cw() {
        return this.xt;
    }

    @Nullable
    public Map<String, Object> j() {
        Map<String, Object> mapJ = this.xt.j();
        if (mapJ == null) {
            mapJ = new HashMap<>(4);
        }
        if (j(mapJ)) {
            try {
                PackageInfo packageInfo = this.j.getPackageManager().getPackageInfo(this.j.getPackageName(), 128);
                mapJ.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, packageInfo.versionName);
                mapJ.put("version_code", Integer.valueOf(packageInfo.versionCode));
                if (mapJ.get("update_version_code") == null) {
                    Bundle bundle = packageInfo.applicationInfo.metaData;
                    Object obj = bundle != null ? bundle.get("UPDATE_VERSION_CODE") : null;
                    if (obj == null) {
                        obj = mapJ.get("version_code");
                    }
                    mapJ.put("update_version_code", obj);
                }
            } catch (Throwable unused) {
                mapJ.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, com.bytedance.j.xt.tl.j.up(this.j));
                mapJ.put("version_code", Integer.valueOf(com.bytedance.j.xt.tl.j.m(this.j)));
                if (mapJ.get("update_version_code") == null) {
                    mapJ.put("update_version_code", mapJ.get("version_code"));
                }
            }
        }
        return mapJ;
    }

    public String r() {
        return com.bytedance.j.xt.tl.j.r(this.j);
    }

    public String up() {
        return this.xt.xt();
    }

    @Nullable
    public Map<String, Object> xt() {
        if (this.cw == null) {
            this.cw = this.xt.ae();
        }
        return this.cw;
    }

    public static boolean j(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return true;
        }
        return ((map.containsKey("app_version") || map.containsKey(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME)) && map.containsKey("version_code") && map.containsKey("update_version_code")) ? false : true;
    }
}
