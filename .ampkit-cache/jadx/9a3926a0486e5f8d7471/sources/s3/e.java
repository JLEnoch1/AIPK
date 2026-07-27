package s3;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f13541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f13543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f13544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f13545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f13546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f13547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f13548h;

    public e(byte[] bArr, String str, List list, String str2, int i6, int i7) {
        this.f13541a = bArr;
        this.f13542b = bArr == null ? 0 : bArr.length * 8;
        this.f13543c = str;
        this.f13544d = list;
        this.f13545e = str2;
        this.f13547g = i7;
        this.f13548h = i6;
    }

    public List a() {
        return this.f13544d;
    }

    public String b() {
        return this.f13545e;
    }

    public Object c() {
        return this.f13546f;
    }

    public byte[] d() {
        return this.f13541a;
    }

    public int e() {
        return this.f13547g;
    }

    public int f() {
        return this.f13548h;
    }

    public String g() {
        return this.f13543c;
    }

    public boolean h() {
        return this.f13547g >= 0 && this.f13548h >= 0;
    }

    public void i(Object obj) {
        this.f13546f = obj;
    }
}
