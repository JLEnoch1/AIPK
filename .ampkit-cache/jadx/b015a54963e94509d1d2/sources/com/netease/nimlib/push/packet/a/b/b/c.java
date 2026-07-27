package com.netease.nimlib.push.packet.a.b.b;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final BigInteger f16129a;

    c(BigInteger bigInteger) {
        this.f16129a = bigInteger;
    }

    @Override // com.netease.nimlib.push.packet.a.b.b.a
    public int a() {
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f16129a.equals(((c) obj).f16129a);
        }
        return false;
    }

    public int hashCode() {
        return this.f16129a.hashCode();
    }
}
