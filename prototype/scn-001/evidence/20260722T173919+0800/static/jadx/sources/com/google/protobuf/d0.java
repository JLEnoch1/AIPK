package com.google.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class d0 implements x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j0 f11696b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0 f11697a;

    static class a implements j0 {
        a() {
        }

        @Override // com.google.protobuf.j0
        public i0 a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.protobuf.j0
        public boolean b(Class<?> cls) {
            return false;
        }
    }

    private static class b implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private j0[] f11698a;

        b(j0... j0VarArr) {
            this.f11698a = j0VarArr;
        }

        @Override // com.google.protobuf.j0
        public i0 a(Class<?> cls) {
            for (j0 j0Var : this.f11698a) {
                if (j0Var.b(cls)) {
                    return j0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.protobuf.j0
        public boolean b(Class<?> cls) {
            for (j0 j0Var : this.f11698a) {
                if (j0Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public d0() {
        this(b());
    }

    private static j0 b() {
        return new b(v.c(), c());
    }

    private static j0 c() {
        try {
            return (j0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f11696b;
        }
    }

    private static boolean d(i0 i0Var) {
        return i0Var.c() == ProtoSyntax.PROTO2;
    }

    private static <T> w0<T> e(Class<T> cls, i0 i0Var) {
        return GeneratedMessageLite.class.isAssignableFrom(cls) ? d(i0Var) ? m0.Q(cls, i0Var, q0.b(), b0.b(), y0.M(), r.b(), h0.b()) : m0.Q(cls, i0Var, q0.b(), b0.b(), y0.M(), null, h0.b()) : d(i0Var) ? m0.Q(cls, i0Var, q0.a(), b0.a(), y0.H(), r.a(), h0.a()) : m0.Q(cls, i0Var, q0.a(), b0.a(), y0.I(), null, h0.a());
    }

    @Override // com.google.protobuf.x0
    public <T> w0<T> a(Class<T> cls) {
        y0.J(cls);
        i0 i0VarA = this.f11697a.a(cls);
        return i0VarA.a() ? GeneratedMessageLite.class.isAssignableFrom(cls) ? n0.l(y0.M(), r.b(), i0VarA.b()) : n0.l(y0.H(), r.a(), i0VarA.b()) : e(cls, i0VarA);
    }

    private d0(j0 j0Var) {
        this.f11697a = (j0) x.b(j0Var, "messageInfoFactory");
    }
}
