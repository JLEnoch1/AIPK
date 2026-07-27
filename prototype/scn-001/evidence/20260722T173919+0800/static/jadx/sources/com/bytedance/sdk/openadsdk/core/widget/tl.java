package com.bytedance.sdk.openadsdk.core.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.widget.ae;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class tl extends AlertDialog {
    private com.bytedance.sdk.openadsdk.core.ugeno.ae.ae ae;
    private Context cw;
    private JSONObject j;
    private com.bytedance.sdk.openadsdk.core.ugeno.j m;
    private ae.j r;
    private boolean tl;
    private String up;
    private JSONObject xt;

    public tl(String str, Context context, JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.sdk.openadsdk.core.ugeno.ae.ae aeVar, n nVar) {
        super(context, kt.tl(context, "tt_dialog_full"));
        this.ae = aeVar;
        this.cw = context;
        this.j = jSONObject;
        this.up = str;
        this.xt = jSONObject2;
        this.m = new com.bytedance.sdk.openadsdk.core.ugeno.j(context, nVar);
    }

    private void xt() {
        if (this.j == null || this.xt == null || this.m == null) {
            return;
        }
        this.tl = false;
        final FrameLayout frameLayout = new FrameLayout(this.cw);
        this.m.j(this.j, this.xt, new com.bytedance.sdk.openadsdk.core.ugeno.ae.ae() { // from class: com.bytedance.sdk.openadsdk.core.widget.tl.1
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.ae
            public void j(int i, String str) {
                tl.this.tl = true;
                if (tl.this.ae != null) {
                    FrameLayout frameLayout2 = frameLayout;
                    if (frameLayout2 != null) {
                        frameLayout2.removeAllViews();
                    }
                    tl.this.ae.j(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.ae
            public void j(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
                tl.this.tl = false;
                if (tl.this.ae != null) {
                    tl.this.ae.j(null);
                }
                frameLayout.addView(cwVar.g(), new FrameLayout.LayoutParams(cwVar.rn(), cwVar.wq()));
                tl.this.setContentView(frameLayout);
            }
        });
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        ae.j jVar = this.r;
        if (jVar != null) {
            jVar.cw(this);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xt();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        if (this.tl) {
            hide();
            dismiss();
        }
    }

    public String j() {
        return this.up;
    }

    public void j(ae.j jVar) {
        this.r = jVar;
        com.bytedance.sdk.openadsdk.core.ugeno.j jVar2 = this.m;
        if (jVar2 != null) {
            jVar2.j(jVar);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.ugeno.ae.ae aeVar) {
        this.ae = aeVar;
    }
}
