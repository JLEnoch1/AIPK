package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class g83 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f21487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21488c;
    private q83[] d;
    private final BarcodeFormat e;
    private Map<ResultMetadataType, Object> f;
    private final long g;

    public g83(String str, byte[] bArr, q83[] q83VarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, q83VarArr, barcodeFormat, System.currentTimeMillis());
    }

    public void a(q83[] q83VarArr) {
        q83[] q83VarArr2 = this.d;
        if (q83VarArr2 == null) {
            this.d = q83VarArr;
            return;
        }
        if (q83VarArr == null || q83VarArr.length <= 0) {
            return;
        }
        q83[] q83VarArr3 = new q83[q83VarArr2.length + q83VarArr.length];
        System.arraycopy(q83VarArr2, 0, q83VarArr3, 0, q83VarArr2.length);
        System.arraycopy(q83VarArr, 0, q83VarArr3, q83VarArr2.length, q83VarArr.length);
        this.d = q83VarArr3;
    }

    public BarcodeFormat b() {
        return this.e;
    }

    public int c() {
        return this.f21488c;
    }

    public byte[] d() {
        return this.f21487b;
    }

    public Map<ResultMetadataType, Object> e() {
        return this.f;
    }

    public q83[] f() {
        return this.d;
    }

    public String g() {
        return this.f21486a;
    }

    public long h() {
        return this.g;
    }

    public void i(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.f;
            if (map2 == null) {
                this.f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void j(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f == null) {
            this.f = new EnumMap(ResultMetadataType.class);
        }
        this.f.put(resultMetadataType, obj);
    }

    public String toString() {
        return this.f21486a;
    }

    public g83(String str, byte[] bArr, q83[] q83VarArr, BarcodeFormat barcodeFormat, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, q83VarArr, barcodeFormat, j);
    }

    public g83(String str, byte[] bArr, int i, q83[] q83VarArr, BarcodeFormat barcodeFormat, long j) {
        this.f21486a = str;
        this.f21487b = bArr;
        this.f21488c = i;
        this.d = q83VarArr;
        this.e = barcodeFormat;
        this.f = null;
        this.g = j;
    }
}
