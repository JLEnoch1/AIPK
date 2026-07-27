package defpackage;

import android.app.Activity;
import es.dmoral.toasty.a;

/* JADX INFO: loaded from: classes.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f26702a = false;

    public static final void a(Activity activity, CharSequence charSequence) {
        pn1.f(activity, "<this>");
        pn1.f(charSequence, "msg");
        c(activity, charSequence, 0, 4, 2, null);
    }

    public static final void b(Activity activity, CharSequence charSequence, int i, int i2) {
        pn1.f(activity, "<this>");
        pn1.f(charSequence, "msg");
        if (i2 == 1) {
            a.v(activity, charSequence, i).show();
            return;
        }
        if (i2 == 2) {
            a.t(activity, charSequence, i).show();
            return;
        }
        if (i2 == 3) {
            a.x(activity, charSequence, i).show();
        } else if (i2 == 4) {
            a.r(activity, charSequence, i).show();
        } else {
            if (i2 != 5) {
                return;
            }
            a.z(activity, charSequence, i).show();
        }
    }

    public static /* synthetic */ void c(Activity activity, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 2;
        }
        b(activity, charSequence, i, i2);
    }

    public static final void d(Activity activity, CharSequence charSequence) {
        pn1.f(activity, "<this>");
        pn1.f(charSequence, "msg");
        c(activity, charSequence, 0, 5, 2, null);
    }
}
