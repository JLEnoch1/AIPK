package com.netease.nimlib.v2.a.c.b;

import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMConnectStatus;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginStatus;
import com.netease.nimlib.v2.a.c.a.a;
import com.netease.nimlib.v2.a.c.a.c;
import com.netease.nimlib.v2.a.f;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class d<T extends com.netease.nimlib.v2.a.f> extends com.netease.nimlib.v2.a.c.b.a<T> {
    private final int d;
    private final com.netease.nimlib.v2.f.a e;
    private final com.netease.nimlib.biz.e.a f;
    private final com.netease.nimlib.biz.e.a g;
    private final a h;
    private boolean i;

    public static abstract class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Throwable f16879a;

        /* JADX INFO: renamed from: com.netease.nimlib.v2.a.c.b.d$a$a, reason: collision with other inner class name */
        public static class C0582a extends a {
            public C0582a(Throwable th) {
                super(th);
            }
        }

        public static class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final boolean f16880a;

            public b(Throwable th, boolean z) {
                super(th);
                this.f16880a = z;
            }

            public boolean b() {
                return this.f16880a;
            }

            public String toString() {
                return "TIMEOUT{apiTimeout=" + this.f16880a + ", cause=" + a() + '}';
            }
        }

        protected a(Throwable th) {
            this.f16879a = th;
        }

        public Throwable a() {
            return this.f16879a;
        }
    }

    private d(com.netease.nimlib.v2.a.c.b<T> bVar, int i, com.netease.nimlib.v2.f.a aVar, com.netease.nimlib.biz.e.a aVar2, com.netease.nimlib.biz.e.a aVar3, a aVar4) {
        super(bVar, V2NIMLoginStatus.V2NIM_LOGIN_STATUS_LOGOUT, V2NIMConnectStatus.V2NIM_CONNECT_STATUS_DISCONNECTED);
        this.i = true;
        this.d = i;
        this.e = aVar;
        this.f = aVar2;
        this.g = aVar3;
        this.h = aVar4;
    }

    public static <T extends com.netease.nimlib.v2.a.f> d<T> b(com.netease.nimlib.v2.a.c.b<T> bVar, com.netease.nimlib.biz.e.a aVar) {
        return new d<>(bVar, 2, null, null, aVar, null);
    }

    public void a(boolean z) {
        this.i = z;
    }

    public boolean c() {
        return this.i;
    }

    public int d() {
        return this.d;
    }

    public com.netease.nimlib.v2.f.a e() {
        return this.e;
    }

    public com.netease.nimlib.biz.e.a f() {
        return this.f;
    }

    public static <T extends com.netease.nimlib.v2.a.f> d<T> a(com.netease.nimlib.v2.a.c.b<T> bVar) {
        return new d<>(bVar, 0, null, null, null, null);
    }

    public static <T extends com.netease.nimlib.v2.a.f> d<T> a(com.netease.nimlib.v2.a.c.b<T> bVar, com.netease.nimlib.v2.f.a aVar) {
        return new d<>(bVar, 1, aVar, null, null, null);
    }

    public static <T extends com.netease.nimlib.v2.a.f> d<T> a(com.netease.nimlib.v2.a.c.b<T> bVar, com.netease.nimlib.biz.e.a aVar) {
        return new d<>(bVar, 4, null, aVar, null, null);
    }

    public static <T extends com.netease.nimlib.v2.a.f> d<T> a(com.netease.nimlib.v2.a.c.b<T> bVar, a aVar) {
        return new d<>(bVar, 3, null, null, null, aVar);
    }

    @Override // com.netease.nimlib.v2.a.c.b.a
    protected com.netease.nimlib.v2.a.c.b.a<T> a(a.C0580a<T> c0580a) {
        return this.f16875a.a(c0580a, com.netease.nimlib.v2.a.c.b.h(), c0580a.b(), c0580a.c()) ? new b(this.f16875a, c0580a.a(), c0580a.b(), c0580a.c()) : this;
    }

    @Override // com.netease.nimlib.v2.a.c.b.a
    protected com.netease.nimlib.v2.a.c.b.a<T> a(c.d dVar) {
        com.netease.nimlib.biz.e.a aVarA = dVar.a();
        return aVarA.r() != V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS.getCode() ? a(this.f16875a, aVarA) : this;
    }

    @Override // com.netease.nimlib.v2.a.c.b.a
    protected com.netease.nimlib.v2.a.c.b.a<T> a(c.g<T> gVar) {
        return new f(this.f16875a, gVar.a());
    }

    @Override // com.netease.nimlib.v2.a.c.b.a
    public void a(com.netease.nimlib.v2.a.c.b.a<T> aVar, com.netease.nimlib.v2.a.c.a.a aVar2) {
        this.f16875a.a(aVar, aVar2, this);
    }

    @Override // com.netease.nimlib.v2.a.c.b.a
    public V2NIMLoginStatus a() {
        if (this.f16875a instanceof com.netease.nimlib.v2.a.c.a) {
            int i = this.d;
            if (i == 0 || i == 1 || i == 2) {
                return V2NIMLoginStatus.V2NIM_LOGIN_STATUS_LOGOUT;
            }
            if (i != 3 && i != 4) {
                return super.a();
            }
            if (c()) {
                return V2NIMLoginStatus.V2NIM_LOGIN_STATUS_UNLOGIN;
            }
            return V2NIMLoginStatus.V2NIM_LOGIN_STATUS_LOGOUT;
        }
        return super.a();
    }
}
