package com.mob.commons;

import android.os.Process;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.FileLocker;
import com.mob.tools.utils.HashonHelper;
import java.net.InetSocketAddress;
import java.nio.channels.ServerSocketChannel;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f13512a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static AtomicInteger f13513b = new AtomicInteger(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static AtomicBoolean f13514c = new AtomicBoolean(false);
    private static AtomicBoolean d = new AtomicBoolean(false);
    private static w e = new w();
    private static volatile String f;

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, boolean z2) {
        if (!z2) {
            e.a();
        }
        if (!z) {
            if (z2) {
                return;
            }
            e.b();
            return;
        }
        if (TextUtils.isEmpty(C0759r.f13497a)) {
            String strK = ab.a().k();
            if (TextUtils.isEmpty(strK)) {
                strK = i();
            }
            if (!TextUtils.isEmpty(strK)) {
                C0759r.f13499c = strK;
                ab.a().e(strK);
            }
        } else {
            C0759r.f13499c = C0759r.f13497a;
            ab.a().e(C0759r.f13497a);
        }
        if (TextUtils.isEmpty(C0759r.f13498b)) {
            String strL = ab.a().l();
            if (!TextUtils.isEmpty(strL)) {
                C0759r.d = strL;
            }
        } else {
            C0759r.d = C0759r.f13498b;
            ab.a().f(C0759r.f13498b);
        }
        CountDownLatch countDownLatchG = g();
        MobLog.getInstance().d(DH.SyncMtd.isInMainProcess() ? "main" : "sub", new Object[0]);
        if (!z2) {
            a(countDownLatchG);
        } else {
            aa.a();
            b.h();
        }
    }

    public static int d() {
        int iC = c();
        return iC != -1 ? iC : e();
    }

    public static int e() {
        int iB = ab.b() ? ab.a().b(ab.e, -1) : -1;
        MobLog.getInstance().d("get py grtd status cac: " + iB, new Object[0]);
        return iB;
    }

    public static String f() {
        return "ecpgnjvr<1fxsowaktq0{EKhPmziWUVCNdy2uDJFH|LYZQGTXRO:43l87;/6MI>\"@A?\\9[)_]5=.(S'~盺朼-";
    }

    public static CountDownLatch g() {
        return !d.getAndSet(true) ? com.mob.tools.b.c.a(MobSDK.getContext()).a() : new CountDownLatch(0);
    }

    public static boolean h() {
        String strA = u.a();
        return (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA.trim()) || TextUtils.equals(strA, i())) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String i() {
        /*
            java.lang.String r0 = "001n"
            java.lang.String r1 = com.mob.commons.x.f
            if (r1 != 0) goto L7b
            android.content.Context r1 = com.mob.MobSDK.getContext()     // Catch: java.lang.Throwable -> L73
            java.io.File r1 = r1.getFilesDir()     // Catch: java.lang.Throwable -> L73
            java.lang.String r1 = r1.getAbsolutePath()     // Catch: java.lang.Throwable -> L73
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L73
            if (r2 != 0) goto L3a
            java.lang.String r2 = com.mob.commons.l.a(r0)     // Catch: java.lang.Throwable -> L73
            int r2 = r1.lastIndexOf(r2)     // Catch: java.lang.Throwable -> L73
            r3 = 0
            java.lang.String r1 = r1.substring(r3, r2)     // Catch: java.lang.Throwable -> L73
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L73
            if (r2 != 0) goto L3a
            java.lang.String r0 = com.mob.commons.l.a(r0)     // Catch: java.lang.Throwable -> L73
            int r0 = r1.lastIndexOf(r0)     // Catch: java.lang.Throwable -> L73
            int r0 = r0 + 1
            java.lang.String r0 = r1.substring(r0)     // Catch: java.lang.Throwable -> L73
            goto L3b
        L3a:
            r0 = 0
        L3b:
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L73
            if (r1 != 0) goto L7b
            java.lang.String r1 = "utf-8"
            byte[] r0 = r0.getBytes(r1)     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = com.mob.tools.utils.Data.CRC32(r0)     // Catch: java.lang.Throwable -> L73
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L73
            if (r1 != 0) goto L7b
            byte[] r0 = r0.getBytes()     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = com.mob.tools.utils.Data.byteToHex(r0)     // Catch: java.lang.Throwable -> L73
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L73
            if (r1 != 0) goto L7b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L73
            r1.<init>()     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = "s"
            r1.append(r2)     // Catch: java.lang.Throwable -> L73
            r1.append(r0)     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L73
            com.mob.commons.x.f = r0     // Catch: java.lang.Throwable -> L73
            goto L7b
        L73:
            r0 = move-exception
            com.mob.tools.log.NLog r1 = com.mob.tools.MobLog.getInstance()
            r1.d(r0)
        L7b:
            java.lang.String r0 = com.mob.commons.x.f
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.x.i():java.lang.String");
    }

    private static void k() {
        try {
            ServerSocketChannel serverSocketChannelOpen = ServerSocketChannel.open();
            serverSocketChannelOpen.configureBlocking(false);
            try {
                serverSocketChannelOpen.socket().bind(new InetSocketAddress(37926));
                q.f13480a = false;
                serverSocketChannelOpen.close();
            } catch (Throwable unused) {
                q.f13480a = true;
            }
        } catch (Throwable unused2) {
        }
    }

    private static void l() {
        l.a().a(new k() { // from class: com.mob.commons.x.3
            @Override // com.mob.commons.k
            public void a(boolean z, boolean z2, long j) {
                if (z) {
                    MobLog.getInstance().d("fg.", new Object[0]);
                    boolean unused = x.f13512a = true;
                } else {
                    MobLog.getInstance().d("bg.", new Object[0]);
                    boolean unused2 = x.f13512a = false;
                }
            }
        });
    }

    public static int c() {
        MobLog.getInstance().d("get py grtd status mem: " + f13513b.get(), new Object[0]);
        return f13513b.get();
    }

    public static void a(final boolean z) {
        z.f13535c.execute(new com.mob.tools.utils.i() { // from class: com.mob.commons.x.1
            @Override // com.mob.tools.utils.i
            protected void a() {
                com.mob.tools.c.a.f13894b.set(Boolean.TRUE);
                com.mob.tools.b.a();
                if (!TextUtils.isEmpty("M-")) {
                    Thread.currentThread().setName("M-" + l.a("0042inknjmjh"));
                }
                int iB = ab.b() ? ab.a().b(ab.e, -1) : -1;
                if (x.f13513b.get() == -1) {
                    x.f13513b.set(iB);
                }
                if (x.f13513b.get() == 1) {
                    x.b(true, z);
                } else {
                    x.b(false, z);
                }
                NLog mobLog = MobLog.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append(z ? l.a("002Sfl;h") : "");
                sb.append("init cfg over. py ");
                sb.append(x.f13513b.get());
                mobLog.d(sb.toString(), new Object[0]);
                com.mob.tools.c.a.f13894b.set(Boolean.FALSE);
            }
        });
    }

    public static void a(final CountDownLatch countDownLatch) {
        if (f13514c.compareAndSet(false, true)) {
            if (ab.a().q() == 0) {
                ab.a().a(System.currentTimeMillis());
            }
            C0759r.a(MobSDK.getContext());
            k();
            l();
            aa.a();
            q.a().b();
            new com.mob.tools.utils.j("PY-C") { // from class: com.mob.commons.x.2
                @Override // com.mob.tools.utils.j
                protected void a() {
                    com.mob.tools.c.a.f13894b.set(Boolean.TRUE);
                    MobLog.getInstance().d("g lk st: " + Process.myPid(), new Object[0]);
                    boolean zA = p.a(p.a(p.g), new o() { // from class: com.mob.commons.x.2.1
                        @Override // com.mob.commons.o
                        public boolean a(FileLocker fileLocker) {
                            MobLog.getInstance().d("g lk pd: " + Process.myPid() + ", proc st", new Object[0]);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            ab.r();
                            b.a(countDownLatch);
                            MobLog.getInstance().d("g lk pd: " + Process.myPid() + ", proc ed, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", release: y", new Object[0]);
                            return false;
                        }
                    });
                    MobLog.getInstance().d("g lk res: " + zA + Process.myPid(), new Object[0]);
                    com.mob.tools.c.a.f13894b.set(Boolean.FALSE);
                }
            }.start();
        }
    }

    public static boolean a() {
        return f13512a;
    }

    public static boolean b() {
        return f13513b.get() == 1;
    }

    public static void b(final boolean z) {
        f13513b.set(z ? 1 : 0);
        MobLog.getInstance().d("submit py: " + z, new Object[0]);
        new com.mob.tools.utils.j(l.a("004,inknjmjg")) { // from class: com.mob.commons.x.4
            @Override // com.mob.tools.utils.j
            protected void a() {
                int iE = x.e();
                ab.a().a(ab.e, z ? 1 : 0);
                if (!z || iE == 1) {
                    return;
                }
                CountDownLatch countDownLatchG = x.g();
                MobLog.getInstance().d(DH.SyncMtd.isInMainProcess() ? "main" : "sub", new Object[0]);
                x.a(countDownLatchG);
                DH.requester(MobSDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: com.mob.commons.x.4.1
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        try {
                            x.b(z, dHResponse.getDetailNetworkTypeForStatic());
                        } catch (Throwable th) {
                            MobLog.getInstance().d(th);
                            try {
                                x.b(z, dHResponse.getDetailNetworkTypeForStatic());
                            } catch (Throwable th2) {
                                MobLog.getInstance().d(th2);
                            }
                        }
                    }
                });
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, String str) throws Throwable {
        HashMap<String, Object> mapA = u.a(str);
        mapA.put(l.a("009Jfkhkhfglfl.hhSinKl"), String.valueOf(z));
        String str2 = i.a().a("gclg") + l.a("036nl_flfkff;fe6geEnlCfmYi3fk8e8geYnf5fiOkj^fmflfkifKfk5fkfm3gn3hkOkfkOfihk");
        HashMap<String, String> map = new HashMap<>();
        map.put(l.a("003$gjMh(ge"), u.a());
        map.put(l.a("013Ugmhk(h?fljmggfe1hgkBfkLk?ge"), aa.f());
        String strHttpGet = new NetworkHelper().httpGet(str2, mapA, map);
        MobLog.getInstance().d("RS sp: " + strHttpGet, new Object[0]);
        HashMap mapFromJson = HashonHelper.fromJson(strHttpGet);
        if (mapFromJson != null) {
            if ("200".equals(String.valueOf(mapFromJson.get(l.a("004eMfmfe4h"))))) {
                return;
            }
            throw new Throwable("RS code is not 200: " + strHttpGet);
        }
        throw new Throwable("RS is illegal: " + strHttpGet);
    }
}
