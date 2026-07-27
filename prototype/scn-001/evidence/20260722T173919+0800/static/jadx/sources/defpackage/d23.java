package defpackage;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.e0;
import com.google.protobuf.x;
import de.mintware.barcode_scan.Protos$BarcodeFormat;
import defpackage.c23;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class d23 extends GeneratedMessageLite<d23, b> implements b82 {
    public static final int ANDROID_FIELD_NUMBER = 4;
    public static final int AUTOENABLEFLASH_FIELD_NUMBER = 5;
    private static final d23 DEFAULT_INSTANCE;
    private static volatile eq2<d23> PARSER = null;
    public static final int RESTRICTFORMAT_FIELD_NUMBER = 2;
    public static final int STRINGS_FIELD_NUMBER = 1;
    public static final int USECAMERA_FIELD_NUMBER = 3;
    private static final x.h.a<Integer, Protos$BarcodeFormat> restrictFormat_converter_ = new a();
    private c23 android_;
    private boolean autoEnableFlash_;
    private int restrictFormatMemoizedSerializedSize;
    private int useCamera_;
    private MapFieldLite<String, String> strings_ = MapFieldLite.emptyMapField();
    private x.g restrictFormat_ = GeneratedMessageLite.u();

    class a implements x.h.a<Integer, Protos$BarcodeFormat> {
        a() {
        }

        @Override // com.google.protobuf.x.h.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Protos$BarcodeFormat convert(Integer num) {
            Protos$BarcodeFormat protos$BarcodeFormatForNumber = Protos$BarcodeFormat.forNumber(num.intValue());
            return protos$BarcodeFormatForNumber == null ? Protos$BarcodeFormat.UNRECOGNIZED : protos$BarcodeFormatForNumber;
        }
    }

    public static final class b extends GeneratedMessageLite.a<d23, b> implements b82 {
        /* synthetic */ b(b23 b23Var) {
            this();
        }

        public b A(Iterable<? extends Protos$BarcodeFormat> iterable) {
            s();
            ((d23) this.f11656b).N(iterable);
            return this;
        }

        public b B(Map<String, String> map) {
            s();
            ((d23) this.f11656b).R().putAll(map);
            return this;
        }

        public b C(c23.a aVar) {
            s();
            ((d23) this.f11656b).a0(aVar.build());
            return this;
        }

        public b D(int i) {
            s();
            ((d23) this.f11656b).c0(i);
            return this;
        }

        private b() {
            super(d23.DEFAULT_INSTANCE);
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e0<String, String> f20001a;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            f20001a = e0.d(fieldType, "", fieldType, "");
        }
    }

    static {
        d23 d23Var = new d23();
        DEFAULT_INSTANCE = d23Var;
        GeneratedMessageLite.G(d23.class, d23Var);
    }

    private d23() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(Iterable<? extends Protos$BarcodeFormat> iterable) {
        O();
        Iterator<? extends Protos$BarcodeFormat> it = iterable.iterator();
        while (it.hasNext()) {
            this.restrictFormat_.H(it.next().getNumber());
        }
    }

    private void O() {
        if (this.restrictFormat_.F()) {
            return;
        }
        this.restrictFormat_ = GeneratedMessageLite.A(this.restrictFormat_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> R() {
        return W();
    }

    private MapFieldLite<String, String> W() {
        if (!this.strings_.isMutable()) {
            this.strings_ = this.strings_.mutableCopy();
        }
        return this.strings_;
    }

    private MapFieldLite<String, String> X() {
        return this.strings_;
    }

    public static b Y() {
        return DEFAULT_INSTANCE.q();
    }

    public static d23 Z(byte[] bArr) throws InvalidProtocolBufferException {
        return (d23) GeneratedMessageLite.D(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(c23 c23Var) {
        c23Var.getClass();
        this.android_ = c23Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(int i) {
        this.useCamera_ = i;
    }

    public c23 P() {
        c23 c23Var = this.android_;
        return c23Var == null ? c23.M() : c23Var;
    }

    public boolean Q() {
        return this.autoEnableFlash_;
    }

    public List<Protos$BarcodeFormat> S() {
        return new x.h(this.restrictFormat_, restrictFormat_converter_);
    }

    public Map<String, String> U() {
        return Collections.unmodifiableMap(X());
    }

    public int V() {
        return this.useCamera_;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object t(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        b23 b23Var = null;
        switch (b23.f1993a[methodToInvoke.ordinal()]) {
            case 1:
                return new d23();
            case 2:
                return new b(b23Var);
            case 3:
                return GeneratedMessageLite.C(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0001\u0001\u0000\u00012\u0002,\u0003\u0004\u0004\t\u0005\u0007", new Object[]{"strings_", c.f20001a, "restrictFormat_", "useCamera_", "android_", "autoEnableFlash_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                eq2<d23> bVar = PARSER;
                if (bVar == null) {
                    synchronized (d23.class) {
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
