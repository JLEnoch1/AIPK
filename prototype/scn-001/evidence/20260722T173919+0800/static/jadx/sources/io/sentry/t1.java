package io.sentry;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.protocol.Contexts;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Experimental
public final class t1 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mg3 f22786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22788c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final mg3 j;
    private Map<String, Object> k;

    public static final class b implements xq1<t1> {
        private Exception c(String str, mf1 mf1Var) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            mf1Var.b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        /* JADX WARN: Removed duplicated region for block: B:77:0x013c A[PHI: r4
          0x013c: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:72:0x012b, B:75:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public io.sentry.t1 a(defpackage.kl2 r20, defpackage.mf1 r21) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 426
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.sentry.t1.b.a(kl2, mf1):io.sentry.t1");
        }
    }

    @Deprecated
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f22789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f22790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Map<String, Object> f22791c;

        public static final class a implements xq1<c> {
            @Override // defpackage.xq1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c a(kl2 kl2Var, mf1 mf1Var) throws Exception {
                kl2Var.beginObject();
                String strF0 = null;
                String strF02 = null;
                ConcurrentHashMap concurrentHashMap = null;
                while (kl2Var.peek() == JsonToken.NAME) {
                    String strNextName = kl2Var.nextName();
                    strNextName.hashCode();
                    if (strNextName.equals("id")) {
                        strF0 = kl2Var.f0();
                    } else if (strNextName.equals("segment")) {
                        strF02 = kl2Var.f0();
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                    }
                }
                c cVar = new c(strF0, strF02);
                cVar.c(concurrentHashMap);
                kl2Var.endObject();
                return cVar;
            }
        }

        public String a() {
            return this.f22789a;
        }

        @Deprecated
        public String b() {
            return this.f22790b;
        }

        public void c(Map<String, Object> map) {
            this.f22791c = map;
        }

        private c(String str, String str2) {
            this.f22789a = str;
            this.f22790b = str2;
        }
    }

    t1(mg3 mg3Var, String str) {
        this(mg3Var, str, null, null, null, null, null, null, null);
    }

    public String a() {
        return this.h;
    }

    public void b(Map<String, Object> map) {
        this.k = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("trace_id").d(mf1Var, this.f22786a);
        pl2Var.f("public_key").h(this.f22787b);
        if (this.f22788c != null) {
            pl2Var.f("release").h(this.f22788c);
        }
        if (this.d != null) {
            pl2Var.f("environment").h(this.d);
        }
        if (this.e != null) {
            pl2Var.f("user_id").h(this.e);
        }
        if (this.f != null) {
            pl2Var.f("user_segment").h(this.f);
        }
        if (this.g != null) {
            pl2Var.f("transaction").h(this.g);
        }
        if (this.h != null) {
            pl2Var.f("sample_rate").h(this.h);
        }
        if (this.i != null) {
            pl2Var.f("sampled").h(this.i);
        }
        if (this.j != null) {
            pl2Var.f(Contexts.REPLAY_ID).d(mf1Var, this.j);
        }
        Map<String, Object> map = this.k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.k.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    t1(mg3 mg3Var, String str, String str2, String str3, String str4, String str5, String str6, String str7, mg3 mg3Var2) {
        this(mg3Var, str, str2, str3, str4, null, str5, str6, str7, mg3Var2);
    }

    @Deprecated
    t1(mg3 mg3Var, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, mg3 mg3Var2) {
        this.f22786a = mg3Var;
        this.f22787b = str;
        this.f22788c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = mg3Var2;
    }
}
