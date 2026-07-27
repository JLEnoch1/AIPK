package defpackage;

import android.content.Context;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class yx3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final yx3 f28549a = new yx3();

    private yx3() {
    }

    public final File a(Context context) {
        pn1.f(context, f.X);
        String string = UUID.randomUUID().toString();
        pn1.e(string, "randomUUID().toString()");
        return new File(context.getCacheDir(), string);
    }
}
