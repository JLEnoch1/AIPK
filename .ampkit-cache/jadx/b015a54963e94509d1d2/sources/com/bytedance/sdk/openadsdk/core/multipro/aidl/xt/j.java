package com.bytedance.sdk.openadsdk.core.multipro.aidl.xt;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.core.jy;
import com.bytedance.sdk.openadsdk.core.rn.m;

/* JADX INFO: loaded from: classes3.dex */
public class j extends jy.j {
    private Handler j = new Handler(Looper.getMainLooper());
    private m.j xt;

    public j(m.j jVar) {
        this.xt = jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jy
    public void cw() throws RemoteException {
        j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.j.3
            @Override // java.lang.Runnable
            public void run() {
                if (j.this.xt != null) {
                    j.this.xt.onDialogCancel();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jy
    public void xt() throws RemoteException {
        j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.j.2
            @Override // java.lang.Runnable
            public void run() {
                if (j.this.xt != null) {
                    j.this.xt.onDialogBtnNo();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jy
    public void j() throws RemoteException {
        j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.j.1
            @Override // java.lang.Runnable
            public void run() {
                if (j.this.xt != null) {
                    j.this.xt.onDialogBtnYes();
                }
            }
        });
    }

    private void j(Runnable runnable) {
        this.j.post(runnable);
    }
}
