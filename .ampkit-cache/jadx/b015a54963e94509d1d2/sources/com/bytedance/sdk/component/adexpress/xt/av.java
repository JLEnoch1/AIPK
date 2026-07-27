package com.bytedance.sdk.component.adexpress.xt;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.xt.oq;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class av implements oq {
    private tl cw;
    private Context j;
    private AtomicBoolean m = new AtomicBoolean(false);
    private jy r;
    private ScheduledFuture<?> up;
    private com.bytedance.sdk.component.adexpress.up.j xt;

    private class j implements Runnable {
        private int cw;
        oq.j j;

        public j(int i, oq.j jVar) {
            this.cw = i;
            this.j = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.cw == 1) {
                av.this.xt.j(true);
                av.this.j(this.j, 107, null);
            }
        }
    }

    public av(Context context, jy jyVar, com.bytedance.sdk.component.adexpress.up.j jVar, tl tlVar) {
        this.j = context;
        this.r = jyVar;
        this.cw = tlVar;
        this.xt = jVar;
        jVar.j(this.cw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw() {
        try {
            ScheduledFuture<?> scheduledFuture = this.up;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.up.cancel(false);
            this.up = null;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public com.bytedance.sdk.component.adexpress.up.j xt() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq
    public boolean j(final oq.j jVar) {
        int iTl = this.r.tl();
        if (iTl < 0) {
            j(jVar, 107, "time is ".concat(String.valueOf(iTl)));
        } else {
            this.up = com.bytedance.sdk.component.adexpress.r.up.j(new j(1, jVar), iTl, TimeUnit.MILLISECONDS);
            this.xt.j(new ae() { // from class: com.bytedance.sdk.component.adexpress.xt.av.1
                @Override // com.bytedance.sdk.component.adexpress.xt.ae
                public void j(View view, ws wsVar) {
                    az azVarXt;
                    av.this.cw();
                    if (jVar.cw() || (azVarXt = jVar.xt()) == null) {
                        return;
                    }
                    azVarXt.j(av.this.xt, wsVar);
                    jVar.j(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.xt.ae
                public void j(int i, String str) {
                    av.this.j(jVar, i, str);
                }
            });
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq
    public void j() {
        this.xt.r();
        cw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(oq.j jVar, int i, String str) {
        az azVarXt;
        if (jVar.cw() || this.m.get()) {
            return;
        }
        cw();
        this.r.ae().j(i, str);
        if (jVar.xt(this)) {
            jVar.j(this);
        } else {
            if (jVar.cw() || (azVarXt = jVar.xt()) == null) {
                return;
            }
            jVar.j(true);
            azVarXt.a_(i);
        }
        this.m.getAndSet(true);
    }
}
