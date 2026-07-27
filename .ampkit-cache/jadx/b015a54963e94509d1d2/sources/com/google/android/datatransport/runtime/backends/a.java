package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.BackendResponse;

/* JADX INFO: loaded from: classes3.dex */
final class a extends BackendResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BackendResponse.Status f9249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9250b;

    a(BackendResponse.Status status, long j) {
        if (status == null) {
            throw new NullPointerException("Null status");
        }
        this.f9249a = status;
        this.f9250b = j;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public long b() {
        return this.f9250b;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public BackendResponse.Status c() {
        return this.f9249a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendResponse)) {
            return false;
        }
        BackendResponse backendResponse = (BackendResponse) obj;
        return this.f9249a.equals(backendResponse.c()) && this.f9250b == backendResponse.b();
    }

    public int hashCode() {
        int iHashCode = (this.f9249a.hashCode() ^ 1000003) * 1000003;
        long j = this.f9250b;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f9249a + ", nextRequestWaitMillis=" + this.f9250b + "}";
    }
}
