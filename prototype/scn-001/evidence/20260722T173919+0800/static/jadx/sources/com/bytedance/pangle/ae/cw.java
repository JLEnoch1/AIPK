package com.bytedance.pangle.ae;

import android.os.RemoteException;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.r;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends ZeusPluginStateListener {
    private final r j;
    private final int xt;

    public cw(r rVar, int i) {
        this.j = rVar;
        this.xt = i;
    }

    public int j() {
        return this.xt;
    }

    @Override // com.bytedance.pangle.ZeusPluginStateListener
    public void onStateChangeOnCurThread(String str, int i, Object... objArr) {
        if (i == 5 || i == 7 || i == 6) {
            String strValueOf = "";
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        strValueOf = String.valueOf(objArr[0]);
                    }
                } catch (RemoteException unused) {
                    return;
                }
            }
            this.j.j(str, i, strValueOf);
        }
    }
}
