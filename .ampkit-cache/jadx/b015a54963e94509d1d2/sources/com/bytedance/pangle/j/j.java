package com.bytedance.pangle.j;

import com.bytedance.pangle.up.up;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    Throwable j;
    private final CountDownLatch xt;

    /* JADX INFO: renamed from: com.bytedance.pangle.j.j$j, reason: collision with other inner class name */
    public interface InterfaceC0263j {
        void j() throws Throwable;
    }

    private j(boolean z, InterfaceC0263j[] interfaceC0263jArr) {
        this.xt = new CountDownLatch(interfaceC0263jArr.length);
        for (final InterfaceC0263j interfaceC0263j : interfaceC0263jArr) {
            up.j(new Runnable() { // from class: com.bytedance.pangle.j.j.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        interfaceC0263j.j();
                    } catch (Throwable th) {
                        j.this.j = th;
                    }
                    j.this.xt.countDown();
                }
            }, z);
        }
    }

    public static void j(boolean z, InterfaceC0263j... interfaceC0263jArr) throws Throwable {
        new j(z, interfaceC0263jArr).j();
    }

    private void j() throws Throwable {
        try {
            this.xt.await();
            Throwable th = this.j;
            if (th != null) {
                throw th;
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
