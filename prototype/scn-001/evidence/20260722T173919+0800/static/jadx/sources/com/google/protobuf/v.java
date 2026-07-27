package com.google.protobuf;

/* JADX INFO: loaded from: classes4.dex */
class v implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v f11773a = new v();

    private v() {
    }

    public static v c() {
        return f11773a;
    }

    @Override // com.google.protobuf.j0
    public i0 a(Class<?> cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (i0) GeneratedMessageLite.v(cls.asSubclass(GeneratedMessageLite.class)).o();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e);
        }
    }

    @Override // com.google.protobuf.j0
    public boolean b(Class<?> cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }
}
