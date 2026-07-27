package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class vr3 implements px {
    protected vr3() {
    }

    @Override // defpackage.px
    public long a() {
        return SystemClock.uptimeMillis();
    }

    @Override // defpackage.px
    public rc1 b(Looper looper, @Nullable Handler.Callback callback) {
        return new yr3(new Handler(looper, callback));
    }

    @Override // defpackage.px
    public long c() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.px
    public void d() {
    }
}
