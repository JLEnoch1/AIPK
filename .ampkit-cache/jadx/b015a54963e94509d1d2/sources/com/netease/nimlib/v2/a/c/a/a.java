package com.netease.nimlib.v2.a.c.a;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public interface a {

    /* JADX INFO: renamed from: com.netease.nimlib.v2.a.c.a.a$a, reason: collision with other inner class name */
    public static class C0580a<T> implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final T f16863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f16864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f16865c;
        private final boolean d;
        private final boolean e;

        public C0580a(@NonNull T t, boolean z, boolean z2, boolean z3, boolean z4) {
            this.f16863a = t;
            this.f16864b = z;
            this.f16865c = z2;
            this.d = z3;
            this.e = z4;
        }

        @NonNull
        public T a() {
            return this.f16863a;
        }

        public boolean b() {
            return this.f16864b;
        }

        public boolean c() {
            return this.f16865c;
        }

        public boolean d() {
            return this.d;
        }

        public boolean e() {
            return this.e;
        }

        public String toString() {
            return "LOGIN{loginInfo=" + this.f16863a + ", loginByApi=" + this.f16864b + ", autoLogin=" + this.f16865c + ", needPreprocess=" + this.d + ", byRetry=" + this.e + '}';
        }
    }

    public static class b implements a {
    }
}
