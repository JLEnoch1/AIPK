package defpackage;

import com.google.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes5.dex */
public final class c23 extends GeneratedMessageLite<c23, a> implements b82 {
    public static final int ASPECTTOLERANCE_FIELD_NUMBER = 1;
    private static final c23 DEFAULT_INSTANCE;
    private static volatile eq2<c23> PARSER = null;
    public static final int USEAUTOFOCUS_FIELD_NUMBER = 2;
    private double aspectTolerance_;
    private boolean useAutoFocus_;

    public static final class a extends GeneratedMessageLite.a<c23, a> implements b82 {
        /* synthetic */ a(b23 b23Var) {
            this();
        }

        public a A(double d) {
            s();
            ((c23) this.f11656b).P(d);
            return this;
        }

        public a B(boolean z) {
            s();
            ((c23) this.f11656b).Q(z);
            return this;
        }

        private a() {
            super(c23.DEFAULT_INSTANCE);
        }
    }

    static {
        c23 c23Var = new c23();
        DEFAULT_INSTANCE = c23Var;
        GeneratedMessageLite.G(c23.class, c23Var);
    }

    private c23() {
    }

    public static c23 M() {
        return DEFAULT_INSTANCE;
    }

    public static a O() {
        return DEFAULT_INSTANCE.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(double d) {
        this.aspectTolerance_ = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(boolean z) {
        this.useAutoFocus_ = z;
    }

    public double L() {
        return this.aspectTolerance_;
    }

    public boolean N() {
        return this.useAutoFocus_;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object t(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        b23 b23Var = null;
        switch (b23.f1993a[methodToInvoke.ordinal()]) {
            case 1:
                return new c23();
            case 2:
                return new a(b23Var);
            case 3:
                return GeneratedMessageLite.C(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0007", new Object[]{"aspectTolerance_", "useAutoFocus_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                eq2<c23> bVar = PARSER;
                if (bVar == null) {
                    synchronized (c23.class) {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b<>(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                        break;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
