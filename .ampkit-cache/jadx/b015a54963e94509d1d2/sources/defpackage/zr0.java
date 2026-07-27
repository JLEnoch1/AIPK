package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zr0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f28760a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f28761b = "goog.exo.core";

    public static synchronized void a(String str) {
        if (f28760a.add(str)) {
            f28761b += ", " + str;
        }
    }

    public static synchronized String b() {
        return f28761b;
    }
}
