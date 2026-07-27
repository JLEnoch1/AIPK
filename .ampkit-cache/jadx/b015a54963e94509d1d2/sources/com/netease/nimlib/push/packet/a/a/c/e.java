package com.netease.nimlib.push.packet.a.a.c;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f16074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16075c;

    public e(byte[] bArr, int i) {
        this(bArr, i, -1);
    }

    public int a() {
        return this.f16075c;
    }

    public byte[] b() {
        return com.netease.nimlib.push.packet.a.c.a.b(this.f16074b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (eVar.f16075c != this.f16075c) {
            return false;
        }
        return com.netease.nimlib.push.packet.a.c.a.a(this.f16074b, eVar.f16074b);
    }

    public int hashCode() {
        return this.f16075c ^ com.netease.nimlib.push.packet.a.c.a.a(this.f16074b);
    }

    public e(byte[] bArr, int i, int i2) {
        this.f16074b = com.netease.nimlib.push.packet.a.c.a.b(bArr);
        this.f16075c = i;
        this.f16073a = i2;
    }
}
