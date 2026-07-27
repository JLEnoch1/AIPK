package com.bytedance.sdk.openadsdk.core.i.j;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.beizi.fusion.widget.ScrollClickView;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class jy extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.openadsdk.core.rn> j;
    private n xt;

    public jy(com.bytedance.sdk.openadsdk.core.rn rnVar, n nVar) {
        this.j = new WeakReference<>(rnVar);
        this.xt = nVar;
    }

    private JSONObject cw() {
        com.bytedance.sdk.openadsdk.core.rn rnVar;
        Context context;
        Window window;
        View decorView;
        WindowInsets rootWindowInsets;
        WeakReference<com.bytedance.sdk.openadsdk.core.rn> weakReference = this.j;
        if (weakReference == null || (rnVar = weakReference.get()) == null || (context = rnVar.getContext()) == null || !(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null || (decorView = window.getDecorView()) == null || Build.VERSION.SDK_INT < 28 || (rootWindowInsets = decorView.getRootWindowInsets()) == null) {
            return null;
        }
        DisplayCutout displayCutout = rootWindowInsets.getDisplayCutout();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("top", displayCutout.getSafeInsetTop());
            jSONObject.put("bottom", displayCutout.getSafeInsetBottom());
            jSONObject.put(ScrollClickView.DIR_LEFT, displayCutout.getSafeInsetLeft());
            jSONObject.put(ScrollClickView.DIR_RIGHT, displayCutout.getSafeInsetRight());
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, n nVar, com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("getDeviceInfo", (com.bytedance.sdk.component.j.up<?, ?>) new jy(rnVar, nVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("safeArea", cw());
        n nVar = this.xt;
        if (nVar != null) {
            jSONObject2.put("disableSafeArea", nVar.r());
        }
        return jSONObject2;
    }
}
