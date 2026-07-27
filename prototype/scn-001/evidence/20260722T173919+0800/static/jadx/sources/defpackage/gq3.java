package defpackage;

import android.util.Patterns;

/* JADX INFO: loaded from: classes.dex */
public final class gq3 {
    public static final boolean a(String str) {
        pn1.f(str, "<this>");
        return Patterns.WEB_URL.matcher(str).find();
    }
}
