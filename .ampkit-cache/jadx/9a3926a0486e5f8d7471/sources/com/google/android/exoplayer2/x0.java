package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4888a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4889a;

        public x0 a() {
            return new x0(this.f4889a);
        }
    }

    private x0(String str) {
        this.f4888a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x0.class != obj.getClass()) {
            return false;
        }
        return com.google.android.exoplayer2.util.s0.c(this.f4888a, ((x0) obj).f4888a);
    }

    public int hashCode() {
        String str = this.f4888a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
