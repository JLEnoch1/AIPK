package com.google.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p<?> f11754a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p<?> f11755b = c();

    static p<?> a() {
        p<?> pVar = f11755b;
        if (pVar != null) {
            return pVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static p<?> b() {
        return f11754a;
    }

    private static p<?> c() {
        try {
            return (p) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
