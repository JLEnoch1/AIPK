package com.bytedance.sdk.component.oq.xt;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.l;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends l implements cw {
    private final HandlerThread xt;

    xt(HandlerThread handlerThread, l.j jVar) {
        super(handlerThread.getLooper(), jVar);
        this.xt = handlerThread;
    }

    @Override // com.bytedance.sdk.component.oq.xt.cw
    public void j() {
        removeCallbacksAndMessages(null);
        WeakReference<l.j> weakReference = this.j;
        if (weakReference != null) {
            weakReference.clear();
            this.j = null;
        }
    }

    public void xt() {
        HandlerThread handlerThread = this.xt;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    public void j(l.j jVar) {
        this.j = new WeakReference<>(jVar);
    }
}
