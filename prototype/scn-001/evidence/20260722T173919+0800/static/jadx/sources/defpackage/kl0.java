package defpackage;

import android.annotation.SuppressLint;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes3.dex */
public class kl0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23395a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23396b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorFilter f23397c = null;
    private int d = -1;
    private int e = -1;

    @SuppressLint({Headers.KEY_RANGE})
    public void a(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        int i = this.f23395a;
        if (i != -1) {
            drawable.setAlpha(i);
        }
        if (this.f23396b) {
            drawable.setColorFilter(this.f23397c);
        }
        int i2 = this.d;
        if (i2 != -1) {
            drawable.setDither(i2 != 0);
        }
        int i3 = this.e;
        if (i3 != -1) {
            drawable.setFilterBitmap(i3 != 0);
        }
    }

    public void b(int i) {
        this.f23395a = i;
    }

    public void c(ColorFilter colorFilter) {
        this.f23397c = colorFilter;
        this.f23396b = true;
    }

    public void d(boolean z) {
        this.d = z ? 1 : 0;
    }

    public void e(boolean z) {
        this.e = z ? 1 : 0;
    }
}
