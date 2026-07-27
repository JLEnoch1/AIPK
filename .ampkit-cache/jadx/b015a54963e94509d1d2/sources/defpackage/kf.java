package defpackage;

import android.annotation.TargetApi;
import android.graphics.BitmapFactory;
import androidx.core.util.Pools;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
@TargetApi(21)
public class kf extends je0 {
    public kf(yn ynVar, int i, Pools.SynchronizedPool synchronizedPool) {
        super(ynVar, i, synchronizedPool);
    }

    @Override // defpackage.je0
    public int d(int i, int i2, BitmapFactory.Options options) {
        return go.d(i, i2, options.inPreferredConfig);
    }
}
