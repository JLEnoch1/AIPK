package defpackage;

import android.os.Debug;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public class j8 implements ag1 {
    @Override // defpackage.ag1
    public void c() {
    }

    @Override // defpackage.ag1
    public void d(tr2 tr2Var) {
        tr2Var.b(new x62(System.currentTimeMillis(), Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory(), Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize()));
    }
}
