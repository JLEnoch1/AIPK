package defpackage;

import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.mlkit_vision_common.zziv;

/* JADX INFO: loaded from: classes3.dex */
public final class bj6 {
    @WorkerThread
    public static void a(fi6 fi6Var, int i, int i2, long j, int i3, int i4, int i5, int i6) {
        fi6Var.c(b(i, i2, j, i3, i4, i5, i6), zziv.INPUT_IMAGE_CONSTRUCTION);
    }

    private static zi6 b(int i, int i2, long j, int i3, int i4, int i5, int i6) {
        return new zi6(i, i2, i5, i3, i4, SystemClock.elapsedRealtime() - j, i6);
    }
}
