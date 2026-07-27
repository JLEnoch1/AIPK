package com.bytedance.sdk.openadsdk.core.mi;

import android.content.Context;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.az.tl;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    private tl j;
    private com.bytedance.sdk.openadsdk.az.j xt;

    public tl j(Context context, SSWebView sSWebView, com.bytedance.sdk.openadsdk.az.cw cwVar, com.bytedance.sdk.openadsdk.az.j jVar, Set<String> set, tl.j jVar2) {
        if (this.j == null) {
            tl tlVarJ = tl.j(context, sSWebView, cwVar, jVar, set, jVar2, true);
            this.j = tlVarJ;
            tlVarJ.r(false);
        }
        this.xt = jVar;
        return this.j;
    }
}
