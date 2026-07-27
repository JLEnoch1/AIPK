package com.google.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f11725a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0 f11726b = new g0();

    static f0 a() {
        return f11725a;
    }

    static f0 b() {
        return f11726b;
    }

    private static f0 c() {
        try {
            return (f0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
