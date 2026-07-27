package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import com.umeng.analytics.pro.f;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"StaticFieldLeak"})
public final class en0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f20522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final en0 f20523b = new en0();

    private en0() {
    }

    public static final Context a() {
        Context context = f20522a;
        if (context == null) {
            throw new RuntimeException("Please call [EasyAndroid.init(context)] first");
        }
        if (context != null) {
            return context;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.content.Context");
    }

    public static final void b(Context context) {
        pn1.g(context, f.X);
        if (f20522a != null) {
            return;
        }
        f20522a = context.getApplicationContext();
    }
}
