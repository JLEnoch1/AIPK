package com.bytedance.sdk.openadsdk.core.multipro.aidl.xt;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.core.mi;

/* JADX INFO: loaded from: classes3.dex */
public class m extends mi.j {
    private volatile com.bytedance.sdk.openadsdk.core.qv.xt.j j;
    private Handler xt = new Handler(Looper.getMainLooper());

    public m(com.bytedance.sdk.openadsdk.core.qv.xt.j jVar) {
        this.j = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(com.bytedance.sdk.openadsdk.core.qv.xt.j jVar) {
        return jVar != null;
    }

    private Handler r() {
        Handler handler = this.xt;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.xt = handler2;
        return handler2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.mi
    public void cw(final long j, final long j2, final String str, final String str2) throws RemoteException {
        if (this.j != null) {
            r().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.m.4
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.core.qv.xt.j jVar = m.this.j;
                    if (m.this.j(jVar)) {
                        jVar.cw(j, j2, str, str2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.mi
    public void xt(final long j, final long j2, final String str, final String str2) throws RemoteException {
        if (this.j != null) {
            r().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.m.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.core.qv.xt.j jVar = m.this.j;
                    if (m.this.j(jVar)) {
                        jVar.xt(j, j2, str, str2);
                    }
                }
            });
        }
    }

    public void cw() {
        this.j = null;
        this.xt = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.mi
    public void j() throws RemoteException {
        if (this.j != null) {
            r().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.m.1
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.core.qv.xt.j jVar = m.this.j;
                    if (m.this.j(jVar)) {
                        jVar.j();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.mi
    public void j(final long j, final long j2, final String str, final String str2) throws RemoteException {
        if (this.j != null) {
            r().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.m.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.core.qv.xt.j jVar = m.this.j;
                    if (m.this.j(jVar)) {
                        jVar.j(j, j2, str, str2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.mi
    public void j(final long j, final String str, final String str2) throws RemoteException {
        if (this.j != null) {
            r().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.m.5
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.core.qv.xt.j jVar = m.this.j;
                    if (m.this.j(jVar)) {
                        jVar.j(j, str, str2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.mi
    public void j(final String str, final String str2) throws RemoteException {
        if (this.j != null) {
            r().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.m.6
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.core.qv.xt.j jVar = m.this.j;
                    if (m.this.j(jVar)) {
                        String str3 = str;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = str2;
                        jVar.j(str3, str4 != null ? str4 : "");
                    }
                }
            });
        }
    }
}
