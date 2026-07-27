package defpackage;

import com.google.protobuf.GeneratedMessageLite;
import de.mintware.barcode_scan.Protos$BarcodeFormat;
import de.mintware.barcode_scan.Protos$ResultType;

/* JADX INFO: loaded from: classes5.dex */
public final class e23 extends GeneratedMessageLite<e23, a> implements f23 {
    private static final e23 DEFAULT_INSTANCE;
    public static final int FORMATNOTE_FIELD_NUMBER = 4;
    public static final int FORMAT_FIELD_NUMBER = 3;
    private static volatile eq2<e23> PARSER = null;
    public static final int RAWCONTENT_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int format_;
    private int type_;
    private String rawContent_ = "";
    private String formatNote_ = "";

    public static final class a extends GeneratedMessageLite.a<e23, a> implements f23 {
        /* synthetic */ a(b23 b23Var) {
            this();
        }

        public a A(Protos$BarcodeFormat protos$BarcodeFormat) {
            s();
            ((e23) this.f11656b).O(protos$BarcodeFormat);
            return this;
        }

        public a B(String str) {
            s();
            ((e23) this.f11656b).P(str);
            return this;
        }

        public a C(String str) {
            s();
            ((e23) this.f11656b).Q(str);
            return this;
        }

        public a D(Protos$ResultType protos$ResultType) {
            s();
            ((e23) this.f11656b).R(protos$ResultType);
            return this;
        }

        @Override // defpackage.f23
        public Protos$ResultType getType() {
            return ((e23) this.f11656b).getType();
        }

        private a() {
            super(e23.DEFAULT_INSTANCE);
        }
    }

    static {
        e23 e23Var = new e23();
        DEFAULT_INSTANCE = e23Var;
        GeneratedMessageLite.G(e23.class, e23Var);
    }

    private e23() {
    }

    public static a N() {
        return DEFAULT_INSTANCE.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(Protos$BarcodeFormat protos$BarcodeFormat) {
        this.format_ = protos$BarcodeFormat.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(String str) {
        str.getClass();
        this.formatNote_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(String str) {
        str.getClass();
        this.rawContent_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(Protos$ResultType protos$ResultType) {
        this.type_ = protos$ResultType.getNumber();
    }

    @Override // defpackage.f23
    public Protos$ResultType getType() {
        Protos$ResultType protos$ResultTypeForNumber = Protos$ResultType.forNumber(this.type_);
        return protos$ResultTypeForNumber == null ? Protos$ResultType.UNRECOGNIZED : protos$ResultTypeForNumber;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object t(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        b23 b23Var = null;
        switch (b23.f1993a[methodToInvoke.ordinal()]) {
            case 1:
                return new e23();
            case 2:
                return new a(b23Var);
            case 3:
                return GeneratedMessageLite.C(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\f\u0004Ȉ", new Object[]{"type_", "rawContent_", "format_", "formatNote_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                eq2<e23> bVar = PARSER;
                if (bVar == null) {
                    synchronized (e23.class) {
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
