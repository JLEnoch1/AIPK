package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<k> f9228a;

    d(List<k> list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f9228a = list;
    }

    @Override // com.google.android.datatransport.cct.internal.i
    @NonNull
    public List<k> c() {
        return this.f9228a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return this.f9228a.equals(((i) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f9228a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f9228a + "}";
    }
}
