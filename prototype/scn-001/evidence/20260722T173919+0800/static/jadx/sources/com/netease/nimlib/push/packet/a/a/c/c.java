package com.netease.nimlib.push.packet.a.a.c;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f16068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16069b;

    public c(byte[] bArr, int i) {
        this.f16068a = com.netease.nimlib.push.packet.a.c.a.b(bArr);
        this.f16069b = i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (cVar.f16069b != this.f16069b) {
            return false;
        }
        return com.netease.nimlib.push.packet.a.c.a.a(this.f16068a, cVar.f16068a);
    }

    public int hashCode() {
        return this.f16069b ^ com.netease.nimlib.push.packet.a.c.a.a(this.f16068a);
    }
}
