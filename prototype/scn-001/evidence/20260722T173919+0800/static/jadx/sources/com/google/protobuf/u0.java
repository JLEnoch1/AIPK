package com.google.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class u0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f11770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f11772c;
    private final int d;

    u0(k0 k0Var, String str, Object[] objArr) {
        this.f11770a = k0Var;
        this.f11771b = str;
        this.f11772c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    @Override // com.google.protobuf.i0
    public boolean a() {
        return (this.d & 2) == 2;
    }

    @Override // com.google.protobuf.i0
    public k0 b() {
        return this.f11770a;
    }

    @Override // com.google.protobuf.i0
    public ProtoSyntax c() {
        return (this.d & 1) == 1 ? ProtoSyntax.PROTO2 : ProtoSyntax.PROTO3;
    }

    Object[] d() {
        return this.f11772c;
    }

    String e() {
        return this.f11771b;
    }
}
