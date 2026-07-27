package com.bytedance.sdk.openadsdk.core.ugeno.express;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class UGTimerContainer extends FrameLayout {
    private com.bytedance.sdk.openadsdk.core.ugeno.oq.j j;

    public UGTimerContainer(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        com.bytedance.sdk.openadsdk.core.ugeno.oq.j jVar = this.j;
        if (jVar != null) {
            if (i == 0) {
                jVar.j();
            } else {
                jVar.xt();
            }
        }
    }

    void setTimerHolder(com.bytedance.sdk.openadsdk.core.ugeno.oq.j jVar) {
        this.j = jVar;
    }
}
