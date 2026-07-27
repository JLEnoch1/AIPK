package com.google.gson;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.h f5897a = new com.google.gson.internal.h();

    public Set entrySet() {
        return this.f5897a.entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof i) && ((i) obj).f5897a.equals(this.f5897a));
    }

    public void h(String str, f fVar) {
        com.google.gson.internal.h hVar = this.f5897a;
        if (fVar == null) {
            fVar = h.f5896a;
        }
        hVar.put(str, fVar);
    }

    public int hashCode() {
        return this.f5897a.hashCode();
    }
}
