package defpackage;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.core.util.Pools;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
@TargetApi(26)
public class wo2 extends je0 {
    public wo2(yn ynVar, int i, Pools.SynchronizedPool synchronizedPool) {
        super(ynVar, i, synchronizedPool);
    }

    private static boolean f(BitmapFactory.Options options) {
        return (options.outColorSpace == null || !options.outColorSpace.isWideGamut() || options.inPreferredConfig == Bitmap.Config.RGBA_F16) ? false : true;
    }

    @Override // defpackage.je0
    public int d(int i, int i2, BitmapFactory.Options options) {
        return f(options) ? i * i2 * 8 : go.d(i, i2, options.inPreferredConfig);
    }
}
