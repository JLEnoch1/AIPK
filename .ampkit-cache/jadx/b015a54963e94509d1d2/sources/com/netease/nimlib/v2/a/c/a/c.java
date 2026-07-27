package com.netease.nimlib.v2.a.c.a;

import androidx.annotation.NonNull;
import com.netease.nimlib.v2.a.c.b.d;

/* JADX INFO: loaded from: classes4.dex */
public interface c extends com.netease.nimlib.v2.a.c.a.a {

    public static class a implements c {
    }

    public static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d.a f16866a;

        public b(d.a aVar) {
            this.f16866a = aVar;
        }

        public d.a a() {
            return this.f16866a;
        }

        public String toString() {
            return "DISCONNECT{reason=" + this.f16866a + '}';
        }
    }

    /* JADX INFO: renamed from: com.netease.nimlib.v2.a.c.a.c$c, reason: collision with other inner class name */
    public static class C0581c implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.netease.nimlib.biz.e.a f16867a;

        public C0581c(com.netease.nimlib.biz.e.a aVar) {
            this.f16867a = aVar;
        }

        public com.netease.nimlib.biz.e.a a() {
            return this.f16867a;
        }
    }

    public static class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final com.netease.nimlib.biz.e.a f16868a;

        public d(@NonNull com.netease.nimlib.biz.e.a aVar) {
            this.f16868a = aVar;
        }

        @NonNull
        public com.netease.nimlib.biz.e.a a() {
            return this.f16868a;
        }

        public String toString() {
            return "LOGIN_PROTOCOL_DONE{response=" + this.f16868a + '}';
        }
    }

    public static class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final com.netease.nimlib.biz.e.a f16869a;

        public e(@NonNull com.netease.nimlib.biz.e.a aVar) {
            this.f16869a = aVar;
        }
    }

    public static class f implements c {
    }

    public static class g<T> implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f16870a;

        public g(T t) {
            this.f16870a = t;
        }

        public T a() {
            return this.f16870a;
        }
    }
}
