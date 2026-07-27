package com.netease.nimlib.qchat.model;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f16588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16589b;

    public p(long j, long j2) {
        this.f16588a = j;
        this.f16589b = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f16588a == pVar.f16588a && this.f16589b == pVar.f16589b;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.f16588a), Long.valueOf(this.f16589b));
    }
}
