package com.bytedance.sdk.openadsdk.core.qv.r;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import defpackage.dz4;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface r {
    boolean cw();

    AlertDialog j(Activity activity, boolean z, j jVar);

    String j(boolean z);

    JSONObject j();

    void j(int i, String str, Map<String, Object> map, up upVar);

    void j(Activity activity, String[] strArr, m mVar);

    void j(tl tlVar, boolean z);

    void j(String str, byte[] bArr, String str2, up upVar);

    void j(WeakReference<Context> weakReference, boolean z, j jVar);

    void j(JSONObject jSONObject, String str);

    boolean j(Context context, String str);

    boolean j(dz4 dz4Var);

    boolean j(dz4 dz4Var, com.ss.android.socialbase.downloader.ae.cw cwVar);

    boolean j(String str);

    ae xt();

    void xt(String str);

    boolean xt(dz4 dz4Var, com.ss.android.socialbase.downloader.ae.cw cwVar);
}
