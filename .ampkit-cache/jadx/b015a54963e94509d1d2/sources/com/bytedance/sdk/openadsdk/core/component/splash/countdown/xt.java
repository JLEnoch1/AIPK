package com.bytedance.sdk.openadsdk.core.component.splash.countdown;

import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.l;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements l.j {
    private AtomicBoolean cw = new AtomicBoolean(true);
    protected final l j = new l(Looper.getMainLooper(), this);
    private int r = 5;
    private int up = 1;
    private j xt;

    public interface j {
        void j();

        void j(int i);
    }

    private void cw() {
        this.j.removeMessages(1);
        this.up = 1;
    }

    private void m() {
        try {
            int i = this.up;
            if (i >= this.r + 1) {
                j jVar = this.xt;
                if (jVar != null) {
                    jVar.j();
                    return;
                }
                return;
            }
            int i2 = i + 1;
            this.up = i2;
            j jVar2 = this.xt;
            if (jVar2 != null) {
                jVar2.j(i2);
            }
            this.j.sendEmptyMessageDelayed(1, 1000L);
        } catch (Exception unused) {
        }
    }

    private void r() {
        try {
            this.j.removeMessages(1);
        } catch (Throwable unused) {
        }
    }

    private void up() {
        try {
            this.j.sendEmptyMessage(1);
        } catch (Throwable unused) {
        }
    }

    public void j() {
        cw();
    }

    public void xt() {
        cw();
        this.j.sendEmptyMessage(1);
    }

    public void j(boolean z) {
        this.cw.set(z);
        if (this.cw.get()) {
            up();
        } else {
            r();
        }
    }

    public void j(j jVar) {
        this.xt = jVar;
    }

    public void j(int i) {
        this.r = i;
        cw();
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message.what == 1) {
            m();
        }
    }
}
