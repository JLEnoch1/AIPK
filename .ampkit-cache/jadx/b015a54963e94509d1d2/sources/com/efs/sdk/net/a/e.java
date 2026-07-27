package com.efs.sdk.net.a;

import java.util.WeakHashMap;
import okhttp3.Call;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final WeakHashMap<Call, f> f8902a = new WeakHashMap<>();

    public static void a(Call call, f fVar) {
        f8902a.put(call, fVar);
    }

    public static void b(Call call) {
        f8902a.remove(call);
    }

    public static f a(Call call) {
        return f8902a.get(call);
    }
}
