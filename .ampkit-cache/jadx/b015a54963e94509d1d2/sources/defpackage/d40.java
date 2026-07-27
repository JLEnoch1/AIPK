package defpackage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import com.umeng.analytics.pro.f;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"StaticFieldLeak"})
public final class d40 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d40 f20014a = new d40();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f20015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Activity f20016c;

    private d40() {
    }

    public final void a(Context context) {
        pn1.f(context, f.X);
        f20015b = context;
    }

    public final void b(Activity activity) {
        f20016c = activity;
    }

    public final Activity getActivity() {
        return f20016c;
    }

    public final Context getContext() {
        Context context = f20015b;
        if (context != null) {
            return context;
        }
        pn1.x(f.X);
        return null;
    }
}
