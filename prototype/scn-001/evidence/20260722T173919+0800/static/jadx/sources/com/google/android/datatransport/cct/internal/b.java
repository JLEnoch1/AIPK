package com.google.android.datatransport.cct.internal;

import com.baidu.idl.face.platform.common.ConstantHelper;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import defpackage.ev0;
import defpackage.fl2;
import defpackage.gl2;
import defpackage.h20;
import defpackage.oo0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements h20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h20 f9204a = new b();

    private static final class a implements fl2<com.google.android.datatransport.cct.internal.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f9205a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ev0 f9206b = ev0.d(Constants.KEY_SDK_VERSION);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ev0 f9207c = ev0.d(Constants.KEY_MODEL);
        private static final ev0 d = ev0.d("hardware");
        private static final ev0 e = ev0.d(ConstantHelper.LOG_DE);
        private static final ev0 f = ev0.d("product");
        private static final ev0 g = ev0.d("osBuild");
        private static final ev0 h = ev0.d("manufacturer");
        private static final ev0 i = ev0.d("fingerprint");
        private static final ev0 j = ev0.d("locale");
        private static final ev0 k = ev0.d(bt.O);
        private static final ev0 l = ev0.d("mccMnc");
        private static final ev0 m = ev0.d("applicationBuild");

        private a() {
        }

        @Override // defpackage.fl2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.cct.internal.a aVar, gl2 gl2Var) throws IOException {
            gl2Var.a(f9206b, aVar.m());
            gl2Var.a(f9207c, aVar.j());
            gl2Var.a(d, aVar.f());
            gl2Var.a(e, aVar.d());
            gl2Var.a(f, aVar.l());
            gl2Var.a(g, aVar.k());
            gl2Var.a(h, aVar.h());
            gl2Var.a(i, aVar.e());
            gl2Var.a(j, aVar.g());
            gl2Var.a(k, aVar.c());
            gl2Var.a(l, aVar.i());
            gl2Var.a(m, aVar.b());
        }
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.b$b, reason: collision with other inner class name */
    private static final class C0422b implements fl2<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0422b f9208a = new C0422b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ev0 f9209b = ev0.d("logRequest");

        private C0422b() {
        }

        @Override // defpackage.fl2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(i iVar, gl2 gl2Var) throws IOException {
            gl2Var.a(f9209b, iVar.c());
        }
    }

    private static final class c implements fl2<ClientInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f9210a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ev0 f9211b = ev0.d("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ev0 f9212c = ev0.d("androidClientInfo");

        private c() {
        }

        @Override // defpackage.fl2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ClientInfo clientInfo, gl2 gl2Var) throws IOException {
            gl2Var.a(f9211b, clientInfo.c());
            gl2Var.a(f9212c, clientInfo.b());
        }
    }

    private static final class d implements fl2<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f9213a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ev0 f9214b = ev0.d("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ev0 f9215c = ev0.d("eventCode");
        private static final ev0 d = ev0.d("eventUptimeMs");
        private static final ev0 e = ev0.d("sourceExtension");
        private static final ev0 f = ev0.d("sourceExtensionJsonProto3");
        private static final ev0 g = ev0.d("timezoneOffsetSeconds");
        private static final ev0 h = ev0.d("networkConnectionInfo");

        private d() {
        }

        @Override // defpackage.fl2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j jVar, gl2 gl2Var) throws IOException {
            gl2Var.c(f9214b, jVar.c());
            gl2Var.a(f9215c, jVar.b());
            gl2Var.c(d, jVar.d());
            gl2Var.a(e, jVar.f());
            gl2Var.a(f, jVar.g());
            gl2Var.c(g, jVar.h());
            gl2Var.a(h, jVar.e());
        }
    }

    private static final class e implements fl2<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f9216a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ev0 f9217b = ev0.d("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ev0 f9218c = ev0.d("requestUptimeMs");
        private static final ev0 d = ev0.d("clientInfo");
        private static final ev0 e = ev0.d("logSource");
        private static final ev0 f = ev0.d("logSourceName");
        private static final ev0 g = ev0.d("logEvent");
        private static final ev0 h = ev0.d("qosTier");

        private e() {
        }

        @Override // defpackage.fl2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(k kVar, gl2 gl2Var) throws IOException {
            gl2Var.c(f9217b, kVar.g());
            gl2Var.c(f9218c, kVar.h());
            gl2Var.a(d, kVar.b());
            gl2Var.a(e, kVar.d());
            gl2Var.a(f, kVar.e());
            gl2Var.a(g, kVar.c());
            gl2Var.a(h, kVar.f());
        }
    }

    private static final class f implements fl2<NetworkConnectionInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f9219a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ev0 f9220b = ev0.d("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ev0 f9221c = ev0.d("mobileSubtype");

        private f() {
        }

        @Override // defpackage.fl2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(NetworkConnectionInfo networkConnectionInfo, gl2 gl2Var) throws IOException {
            gl2Var.a(f9220b, networkConnectionInfo.c());
            gl2Var.a(f9221c, networkConnectionInfo.b());
        }
    }

    private b() {
    }

    @Override // defpackage.h20
    public void a(oo0<?> oo0Var) {
        C0422b c0422b = C0422b.f9208a;
        oo0Var.a(i.class, c0422b);
        oo0Var.a(com.google.android.datatransport.cct.internal.d.class, c0422b);
        e eVar = e.f9216a;
        oo0Var.a(k.class, eVar);
        oo0Var.a(g.class, eVar);
        c cVar = c.f9210a;
        oo0Var.a(ClientInfo.class, cVar);
        oo0Var.a(com.google.android.datatransport.cct.internal.e.class, cVar);
        a aVar = a.f9205a;
        oo0Var.a(com.google.android.datatransport.cct.internal.a.class, aVar);
        oo0Var.a(com.google.android.datatransport.cct.internal.c.class, aVar);
        d dVar = d.f9213a;
        oo0Var.a(j.class, dVar);
        oo0Var.a(com.google.android.datatransport.cct.internal.f.class, dVar);
        f fVar = f.f9219a;
        oo0Var.a(NetworkConnectionInfo.class, fVar);
        oo0Var.a(h.class, fVar);
    }
}
