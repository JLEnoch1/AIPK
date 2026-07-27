package com.google.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o0 f11752a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o0 f11753b = new p0();

    static o0 a() {
        return f11752a;
    }

    static o0 b() {
        return f11753b;
    }

    private static o0 c() {
        try {
            return (o0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
