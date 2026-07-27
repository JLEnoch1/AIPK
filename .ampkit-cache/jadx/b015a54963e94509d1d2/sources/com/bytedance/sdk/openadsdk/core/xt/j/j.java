package com.bytedance.sdk.openadsdk.core.xt.j;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    protected qv cw;
    protected n j;
    protected View r;
    protected Context xt;

    public abstract int j(Map<String, Object> map, cw cwVar);

    public void j(qv qvVar) {
        this.cw = qvVar;
    }

    public void j(View view) {
        this.r = view;
    }
}
