package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.os.Looper;
import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;

/* JADX INFO: loaded from: classes3.dex */
public class mi extends com.bytedance.sdk.component.adexpress.xt.j<BackupView> {
    private ThemeStatusBroadcastReceiver cw;
    private BackupView j;
    private com.bytedance.sdk.component.adexpress.xt.jy m;
    private com.bytedance.sdk.component.adexpress.xt.cw r;
    private com.bytedance.sdk.component.adexpress.xt.ae up;
    private View xt;

    public mi(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.component.adexpress.xt.jy jyVar) {
        this.xt = view;
        this.cw = themeStatusBroadcastReceiver;
        this.m = jyVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt() {
        com.bytedance.sdk.component.adexpress.xt.cw cwVar = this.r;
        boolean z = false;
        if (cwVar != null && cwVar.j((NativeExpressView) this.xt, 0)) {
            z = true;
        }
        if (!z) {
            this.up.j(107, (String) null);
            return;
        }
        this.m.ae().oq();
        BackupView backupView = (BackupView) this.xt.findViewWithTag("tt_express_backup_fl_tag_26");
        this.j = backupView;
        if (backupView == null) {
            this.up.j(107, (String) null);
            return;
        }
        backupView.setThemeChangeReceiver(this.cw);
        com.bytedance.sdk.component.adexpress.xt.ws wsVar = new com.bytedance.sdk.component.adexpress.xt.ws();
        BackupView backupView2 = this.j;
        float realWidth = backupView2 == null ? 0.0f : backupView2.getRealWidth();
        BackupView backupView3 = this.j;
        float realHeight = backupView3 != null ? backupView3.getRealHeight() : 0.0f;
        wsVar.j(true);
        wsVar.j(realWidth);
        wsVar.xt(realHeight);
        this.up.j(this.j, wsVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.r
    public void j(com.bytedance.sdk.component.adexpress.xt.ae aeVar) {
        this.up = aeVar;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            xt();
        } else {
            com.bytedance.sdk.openadsdk.core.tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.mi.1
                @Override // java.lang.Runnable
                public void run() {
                    mi.this.xt();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.r
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public BackupView ae() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.j
    public void j(com.bytedance.sdk.component.adexpress.xt.cw cwVar) {
        this.r = cwVar;
    }
}
