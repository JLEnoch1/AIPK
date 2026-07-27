package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class e40 {
    public static final Context a(Context context) {
        pn1.f(context, "<this>");
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }
}
