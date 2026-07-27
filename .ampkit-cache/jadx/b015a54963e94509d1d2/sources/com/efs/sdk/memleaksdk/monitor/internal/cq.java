package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.bk;
import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cq {

    public static abstract class a extends cq {

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$a$a, reason: collision with other inner class name */
        public static final class C0400a extends a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f8747a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final cq f8748b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final bk.b f8749c;
            private final String d;
            private final bn e;
            private final long f;

            public /* synthetic */ C0400a(long j, cq cqVar, bk.b bVar, String str, bn bnVar, long j2, int i) {
                this(j, cqVar, bVar, str, bnVar, (i & 32) != 0 ? 0L : j2);
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq
            public long a() {
                return this.f8747a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.a
            public cq b() {
                return this.f8748b;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.a
            public bk.b c() {
                return this.f8749c;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.a
            public String d() {
                return this.d;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.a
            public long e() {
                return this.f;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.b
            public bn f() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0400a(long j, cq cqVar, bk.b bVar, String str, bn bnVar, long j2) {
                super((byte) 0);
                pn1.f(cqVar, "parent");
                pn1.f(bVar, "refFromParentType");
                pn1.f(str, "refFromParentName");
                pn1.f(bnVar, "matcher");
                this.f8747a = j;
                this.f8748b = cqVar;
                this.f8749c = bVar;
                this.d = str;
                this.e = bnVar;
                this.f = j2;
            }
        }

        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f8750a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final cq f8751b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final bk.b f8752c;
            private final String d;
            private final long e;

            public /* synthetic */ b(long j, cq cqVar, bk.b bVar, String str, long j2, int i) {
                this(j, cqVar, bVar, str, (i & 16) != 0 ? 0L : j2);
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq
            public long a() {
                return this.f8750a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.a
            public cq b() {
                return this.f8751b;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.a
            public bk.b c() {
                return this.f8752c;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.a
            public String d() {
                return this.d;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.a
            public long e() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j, cq cqVar, bk.b bVar, String str, long j2) {
                super((byte) 0);
                pn1.f(cqVar, "parent");
                pn1.f(bVar, "refFromParentType");
                pn1.f(str, "refFromParentName");
                this.f8750a = j;
                this.f8751b = cqVar;
                this.f8752c = bVar;
                this.d = str;
                this.e = j2;
            }
        }

        private a() {
            super((byte) 0);
        }

        public abstract cq b();

        public abstract bk.b c();

        public abstract String d();

        public abstract long e();

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    public interface b {
        bn f();
    }

    public static abstract class c extends cq {

        public static final class a extends c implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f8753a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ap f8754b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final bn f8755c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, ap apVar, bn bnVar) {
                super((byte) 0);
                pn1.f(apVar, "gcRoot");
                pn1.f(bnVar, "matcher");
                this.f8753a = j;
                this.f8754b = apVar;
                this.f8755c = bnVar;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq
            public long a() {
                return this.f8753a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.c
            public ap b() {
                return this.f8754b;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.b
            public bn f() {
                return this.f8755c;
            }
        }

        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f8756a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ap f8757b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j, ap apVar) {
                super((byte) 0);
                pn1.f(apVar, "gcRoot");
                this.f8756a = j;
                this.f8757b = apVar;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq
            public long a() {
                return this.f8756a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.cq.c
            public ap b() {
                return this.f8757b;
            }
        }

        private c() {
            super((byte) 0);
        }

        public abstract ap b();

        public /* synthetic */ c(byte b2) {
            this();
        }
    }

    private cq() {
    }

    public /* synthetic */ cq(byte b2) {
        this();
    }

    public abstract long a();
}
