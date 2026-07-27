package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class be extends bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bx f8602a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(bx bxVar) {
        super((byte) 0);
        pn1.f(bxVar, "pattern");
        this.f8602a = bxVar;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.bw
    public bx a() {
        return this.f8602a;
    }

    public String toString() {
        return "ignored ref: " + a();
    }
}
