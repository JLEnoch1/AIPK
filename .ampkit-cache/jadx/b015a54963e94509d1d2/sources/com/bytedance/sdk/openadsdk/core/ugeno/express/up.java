package com.bytedance.sdk.openadsdk.core.ugeno.express;

import android.content.Context;
import android.view.View;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.adsdk.ugeno.cw.tj;
import com.bytedance.sdk.component.adexpress.xt.az;
import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.adexpress.xt.oq;
import com.bytedance.sdk.component.adexpress.xt.tl;
import com.bytedance.sdk.component.adexpress.xt.ws;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.utils.vl;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class up implements oq {
    private jy cw;
    private Context j;
    private ScheduledFuture<?> r;
    private AtomicBoolean up = new AtomicBoolean(false);
    private r xt;

    private class j implements Runnable {
        private int cw;
        oq.j j;

        j(int i, oq.j jVar) {
            this.cw = i;
            this.j = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.cw == 1) {
                up.this.xt.j(true);
                up.this.j(this.j, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
            }
        }
    }

    public up(Context context, r rVar, tl tlVar, jy jyVar) {
        this.j = context;
        this.xt = rVar;
        this.cw = jyVar;
        this.xt.j(tlVar);
    }

    private void xt() {
        try {
            ScheduledFuture<?> scheduledFuture = this.r;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.r.cancel(false);
            this.r = null;
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq
    public boolean j(final oq.j jVar) {
        int iTl = this.cw.tl();
        if (iTl < 0) {
            j(jVar, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
        } else {
            this.r = ae.r().schedule(new j(1, jVar), iTl, TimeUnit.MILLISECONDS);
            this.xt.j(new com.bytedance.sdk.component.adexpress.xt.ae() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.express.up.1
                @Override // com.bytedance.sdk.component.adexpress.xt.ae
                public void j(View view, ws wsVar) {
                    if (jVar.cw()) {
                        return;
                    }
                    tj tjVar = new tj();
                    tjVar.j(0);
                    ((xt) up.this.cw).rn().j(tjVar);
                    up.this.cw.ae().jy();
                    az azVarXt = jVar.xt();
                    if (azVarXt == null) {
                        return;
                    }
                    azVarXt.j(up.this.xt, wsVar);
                    jVar.j(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.xt.ae
                public void j(int i, String str) {
                    az azVarXt;
                    tj tjVar = new tj();
                    tjVar.j(i);
                    tjVar.j(str);
                    ((xt) up.this.cw).rn().j(tjVar);
                    if (jVar.xt(up.this)) {
                        jVar.j(up.this);
                    } else {
                        if (jVar.cw() || (azVarXt = jVar.xt()) == null) {
                            return;
                        }
                        azVarXt.a_(i);
                    }
                }
            });
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq
    public void j() {
        r rVar = this.xt;
        if (rVar != null) {
            rVar.qv();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(oq.j jVar, int i) {
        az azVarXt;
        if (jVar.cw() || this.up.get()) {
            return;
        }
        xt();
        tj tjVar = new tj();
        tjVar.j(i);
        ((xt) this.cw).rn().j(tjVar);
        if (jVar.xt(this)) {
            jVar.j(this);
        } else {
            if (jVar.cw() || (azVarXt = jVar.xt()) == null) {
                return;
            }
            jVar.j(true);
            azVarXt.a_(i);
        }
        this.up.getAndSet(true);
    }
}
