package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ca0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f2440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2442c;
    private final List<byte[]> d;
    private final String e;
    private Integer f;
    private Integer g;
    private Object h;
    private final int i;
    private final int j;

    public ca0(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public List<byte[]> a() {
        return this.d;
    }

    public String b() {
        return this.e;
    }

    public int c() {
        return this.f2441b;
    }

    public Object d() {
        return this.h;
    }

    public byte[] e() {
        return this.f2440a;
    }

    public int f() {
        return this.i;
    }

    public int g() {
        return this.j;
    }

    public String h() {
        return this.f2442c;
    }

    public boolean i() {
        return this.i >= 0 && this.j >= 0;
    }

    public void j(Integer num) {
        this.g = num;
    }

    public void k(Integer num) {
        this.f = num;
    }

    public void l(int i) {
        this.f2441b = i;
    }

    public void m(Object obj) {
        this.h = obj;
    }

    public ca0(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2) {
        this.f2440a = bArr;
        this.f2441b = bArr == null ? 0 : bArr.length * 8;
        this.f2442c = str;
        this.d = list;
        this.e = str2;
        this.i = i2;
        this.j = i;
    }
}
