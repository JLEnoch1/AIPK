package b3;

import android.content.Context;
import android.graphics.Color;
import e3.b;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f3148d;

    public a(Context context) {
        this.f3145a = b.b(context, u2.a.f13712o, false);
        this.f3146b = y2.a.a(context, u2.a.f13711n, 0);
        this.f3147c = y2.a.a(context, u2.a.f13709l, 0);
        this.f3148d = context.getResources().getDisplayMetrics().density;
    }

    private boolean e(int i6) {
        return w.a.h(i6, 255) == this.f3147c;
    }

    public float a(float f6) {
        if (this.f3148d <= 0.0f || f6 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f6 / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i6, float f6) {
        float fA = a(f6);
        return w.a.h(y2.a.g(w.a.h(i6, 255), this.f3146b, fA), Color.alpha(i6));
    }

    public int c(int i6, float f6) {
        return (this.f3145a && e(i6)) ? b(i6, f6) : i6;
    }

    public boolean d() {
        return this.f3145a;
    }
}
