package com.mob.commons;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetCommunicator;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.FileLocker;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ResHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static AtomicBoolean f13318b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static AtomicBoolean f13319c = new AtomicBoolean(false);
    private static AtomicBoolean d = new AtomicBoolean(false);
    private static volatile HashMap<String, Object> e = null;
    private static ConcurrentHashMap<String, Object> f = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Object> g = new ConcurrentHashMap<>();
    private static CountDownLatch h = new CountDownLatch(1);
    private static CountDownLatch i = new CountDownLatch(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f13317a = false;
    private static volatile boolean j = false;
    private static final AtomicBoolean k = new AtomicBoolean(false);
    private static volatile boolean l = false;
    private static volatile AtomicBoolean m = new AtomicBoolean(false);
    private static AtomicInteger n = new AtomicInteger(3);

    public static boolean d() {
        return c();
    }

    public static ConcurrentHashMap<String, Object> e() {
        return f;
    }

    public static ConcurrentHashMap<String, Object> f() {
        return g;
    }

    public static ArrayList<String> g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m.a("004Scjcjccdj"));
        arrayList.add(m.a("005=dhcjcjccdj"));
        arrayList.add(m.a("005edSbbZde"));
        arrayList.add(m.a("009@cdbh,dUbcbe[dcaUca"));
        arrayList.add(m.a("010KbfbfbfNa1bebhcbbi:cc"));
        return (ArrayList) a(m.a("004<debgdg=a"), arrayList);
    }

    public static void h() {
        if (a()) {
            c(3);
        }
    }

    private static void n() {
        a(m.a("003@dgdd-e"), m.a("007?bjbhdgPe$ddbh@a"));
    }

    private static void o() {
        a(m.a("003Adg@aa"), m.a("009(fabidd(jGbjbdbd+aa"), m.a("016PfabiddJja*bibdbd)jJbadddg=jSbdbaAa"), m.a("005RfabedjFeJbb"), m.a("0122bjcf?gIfdfffbgifcfggidffb"));
    }

    private static void p() {
        Object obj = p.i;
        synchronized (obj) {
            h.a().a(10);
            obj.notifyAll();
        }
    }

    private static void q() {
        Object obj = p.j;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    private static void r() {
        com.mob.tools.utils.h.a().a(m.a("004$bi<bFbgba"), (Integer) 1);
        com.mob.tools.utils.h.a().a(m.a("003bee"), (Integer) 1);
        com.mob.tools.utils.h.a().a(m.a("003e<biBa"), (Integer) 1);
        com.mob.tools.utils.h.a().a(m.a("002'debg"), (Integer) 1);
        com.mob.tools.utils.h.a().a(m.a("002]dddg"), (Integer) 1);
    }

    private static void s() {
        if (x.h() && k.compareAndSet(false, true)) {
            try {
                com.mob.mgs.impl.b.a();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean c() {
        return (((Integer) a(m.a("002cMbh"), 0)).intValue() == 1) || x.a();
    }

    private static boolean d(String str) {
        List list = (List) a(m.a("002ae"), (Object) null);
        return (list == null || list.size() == 0 || !list.contains(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(String str) {
        String strB;
        File file;
        File file2 = null;
        Closeable closeable = null;
        Closeable closeable2 = null;
        try {
            h.a().a(0);
            strB = v.b(str);
            file = new File(MobSDK.getContext().getFilesDir(), m.a("003Xdg[aa"));
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (!j.a().b()) {
                h.a().a(18);
                o();
                return;
            }
            if (TextUtils.isEmpty(strB)) {
                h.a().a(1);
                return;
            }
            try {
                if (c()) {
                    h.a().a(2);
                    HashMap map = (HashMap) new NetCommunicator(1024, "9e87e8d4b8f52f2916d0fb4342aa6b54a81a05666d0bdb23cc5ebf3a07440bc3976adff1ce11c64ddcdbfc017920648217196d51e3165e780e58b5460c525ee9", "13bda4b87eb42ab9e64e6b4f3d17cf8005a4ae94af37bc9fd76ebd91a828f017c81bd63cbe2924e361e20003b9e5f47cdac1f5fba5fca05730a32c5c65869590287207e79a604a2aac429e55f0d35c211367bd226dd5e57df7810f036071854aa1061a0f34b418b9178895a531107c652a428cfa6ecfa65333580ae7e0edf0e1").requestSynchronized(u.e(), strB, false);
                    h.a().a(3);
                    String str2 = (String) map.get(m.a("002[cdBe"));
                    String str3 = (String) map.get("m");
                    Boolean bool = (Boolean) map.get(m.a("002bIdg"));
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    String str4 = (String) map.get(m.a("002bKcf"));
                    String str5 = (String) map.get(m.a("002ac"));
                    String str6 = (String) map.get(m.a("0023cd(c"));
                    if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str4)) {
                        h.a().a(4);
                        ResHelper.deleteFileAndFolder(file);
                    } else {
                        synchronized (p.i) {
                            f.clear();
                            f.put("h", str3);
                            f.put("k", str4);
                            f.put(m.a("002ac"), str5);
                            f.put(m.a("002[cdYc"), str6);
                            String strCheckHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str2);
                            if (zBooleanValue) {
                                h.a().a(5);
                                File file3 = new File(file, m.a("008a<biKc-cdbjdg aa"));
                                if (!file3.exists() || !str3.equals(Data.MD5(file3))) {
                                    h.a().a(6);
                                    ResHelper.deleteFileAndFolder(file);
                                    file.mkdirs();
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                        try {
                                            new NetworkHelper().download(strCheckHttpRequestUrl, fileOutputStream, null);
                                            h.a().a(7);
                                            v.a(fileOutputStream);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            closeable = fileOutputStream;
                                            v.a(closeable);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                            } else {
                                h.a().a(8);
                                ResHelper.deleteFileAndFolder(file);
                                final byte[][] bArr = new byte[1][];
                                final int[] iArr = new int[1];
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream() { // from class: com.mob.commons.b.6
                                        @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                                        public void close() throws IOException {
                                            super.close();
                                            bArr[0] = ((ByteArrayOutputStream) this).buf;
                                            iArr[0] = ((ByteArrayOutputStream) this).count;
                                        }
                                    };
                                    try {
                                        new NetworkHelper().download(strCheckHttpRequestUrl, byteArrayOutputStream, null);
                                        h.a().a(9);
                                        v.a(byteArrayOutputStream);
                                        f.put(m.a("0011dd"), bArr[0]);
                                        f.put("s", Integer.valueOf(iArr[0]));
                                    } catch (Throwable th4) {
                                        th = th4;
                                        closeable2 = byteArrayOutputStream;
                                        v.a(closeable2);
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            }
                        }
                    }
                    p();
                }
            } finally {
                p();
            }
        } catch (Throwable th6) {
            th = th6;
            file2 = file;
            ResHelper.deleteFileAndFolder(file2);
            h.a().a(2, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(String str) {
        Throwable th;
        File file;
        try {
            String strB = v.b(str);
            file = new File(MobSDK.getContext().getFilesDir(), m.a("003Hdgdd7e"));
            try {
                File file2 = new File(MobSDK.getContext().getFilesDir(), m.a("007>bjbhdg<eZddbhTa"));
                if (!j.a().b()) {
                    ResHelper.deleteFileAndFolder(file);
                    ResHelper.deleteFileAndFolder(file2);
                } else {
                    if (!TextUtils.isEmpty(strB)) {
                        if (c()) {
                            HashMap<String, Object> mapE = u.e();
                            mapE.put(m.a("007:bb1dUbhdgbgbi8c"), String.valueOf(com.mob.commons.cc.a.a()));
                            ArrayList arrayList = (ArrayList) ((HashMap) new NetCommunicator(1024, "9e87e8d4b8f52f2916d0fb4342aa6b54a81a05666d0bdb23cc5ebf3a07440bc3976adff1ce11c64ddcdbfc017920648217196d51e3165e780e58b5460c525ee9", "13bda4b87eb42ab9e64e6b4f3d17cf8005a4ae94af37bc9fd76ebd91a828f017c81bd63cbe2924e361e20003b9e5f47cdac1f5fba5fca05730a32c5c65869590287207e79a604a2aac429e55f0d35c211367bd226dd5e57df7810f036071854aa1061a0f34b418b9178895a531107c652a428cfa6ecfa65333580ae7e0edf0e1").requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), mapE, strB, true)).get(m.a("004e6bgdg@g"));
                            if (arrayList != null && !arrayList.isEmpty()) {
                                synchronized (p.j) {
                                    g.clear();
                                    g.put(m.a("002eg"), arrayList);
                                }
                            }
                            ResHelper.deleteFileAndFolder(file);
                            ResHelper.deleteFileAndFolder(file2);
                            return;
                        }
                        return;
                    }
                    ResHelper.deleteFileAndFolder(file);
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    g.a().a(9, -1, th, "-1");
                    ResHelper.deleteFileAndFolder(file);
                } finally {
                    q();
                }
            }
        } catch (Throwable th3) {
            th = th3;
            file = null;
        }
    }

    public static <T> T b(String str, T t) {
        if (TextUtils.isEmpty(str)) {
            return t;
        }
        if (e != null) {
            return (T) a(e, str, t);
        }
        return (T) a((HashMap<String, Object>) HashonHelper.fromJson(ab.a().c()), str, t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(boolean z) {
        if (b()) {
            MobLog.getInstance().d("b db st", new Object[0]);
            e.a((MobProduct) null);
            if (z) {
                com.mob.commons.a.d.a().b();
            }
        }
    }

    public static void a(CountDownLatch countDownLatch) {
        b(countDownLatch);
    }

    public static <T> T a(String str, T t) {
        if (TextUtils.isEmpty(str) || e == null || !CSCenter.getInstance().isConfigEnable()) {
            return t;
        }
        if (b(e)) {
            e.clear();
            e = new HashMap<>();
            c(2);
        }
        return (T) ResHelper.forceCast(e.get(str), t);
    }

    public static boolean b() {
        return ((Integer) a(m.a("004aEbiMcc"), 0)).intValue() == 1;
    }

    private static void c(int i2) {
        if (d.compareAndSet(false, true)) {
            String str = String.format(m.a("005.cbeafihidg"), Integer.valueOf(i2));
            if (i2 == 2) {
                z.f13535c.execute(b(str, i2));
            } else {
                b(str, i2).run();
            }
        }
    }

    private static void b(CountDownLatch countDownLatch) {
        HashMap mapFromJson = HashonHelper.fromJson(ab.a().c());
        if (b((HashMap<String, Object>) mapFromJson)) {
            ab.a().c((String) null);
            mapFromJson = null;
        }
        if (a()) {
            a((HashMap<String, Object>) mapFromJson, false);
            if (mapFromJson != null && !mapFromJson.isEmpty()) {
                MobLog.getInstance().d("g ch: y", new Object[0]);
                boolean z = System.currentTimeMillis() - ab.a().b(ab.m, 0L) < 2000;
                MobLog.getInstance().d("g ch fre: " + z, new Object[0]);
                if (!z) {
                    c(2);
                }
                if (countDownLatch != null) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        MobLog.getInstance().d("g dhs_w cdl: " + countDownLatch, new Object[0]);
                        countDownLatch.await(3500L, TimeUnit.MILLISECONDS);
                        MobLog.getInstance().d("g dhs_w end, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                    } catch (Throwable th) {
                        MobLog.getInstance().d(th);
                    }
                }
                a(true, false, z, 2);
                return;
            }
            MobLog.getInstance().d("g ch: n", new Object[0]);
            c(1);
        }
    }

    private static CountDownLatch c(HashMap<String, Object> map) {
        CountDownLatch countDownLatch;
        String str = (String) ResHelper.forceCast(map.get(m.a("002_dgdg")), null);
        CountDownLatch countDownLatchA = com.mob.tools.b.d.a(MobSDK.getContext()).a(str);
        try {
            HashMap<String, Object> map2 = (HashMap) map.get(m.a("002d:bd"));
            countDownLatch = countDownLatchA;
            try {
                String str2 = (String) ResHelper.forceCast((String) map.get(m.a("002a9ba")), m.a("006Rfcfcfdfdfdfd"));
                long jLongValue = ((Long) ResHelper.forceCast(map.get(m.a("004dad,cg")), 5L)).longValue();
                HashMap<String, Object> map3 = (HashMap) map.get(m.a("002[chGh"));
                HashMap map4 = (HashMap) map.get(m.a("004QchYhaHba"));
                Integer num = (Integer) map.get(m.a("004Fch]d7bi*g"));
                HashMap map5 = new HashMap();
                map5.put(m.a("002 bi.f"), map.get(m.a("002 bi.f")));
                map5.put(m.a("002*dgdg"), str);
                map5.put(m.a("002d;bd"), map2);
                map5.put(m.a("002a6ba"), str2);
                map5.put(m.a("004dad:cg"), Long.valueOf(jLongValue));
                map5.put(m.a("004JchAdTbiFg"), num);
                map5.put(m.a("003=bhbgba"), ResHelper.forceCast((String) map.get(m.a("003=bhbgba")), null));
                map5.put(m.a("003Kdgbi7a"), map.get(m.a("003Kdgbi7a")));
                map5.put(m.a("003_dgbg'g"), map.get(m.a("003_dgbg'g")));
                map5.put("aps", map.get("aps"));
                map5.put(m.a("005+dg@e1bg7g:dg"), map.get(m.a("005+dg@e1bg7g:dg")));
                map5.put(m.a("0030bh.hg"), map.get(m.a("0030bh.hg")));
                map5.put("ndi", map.get("ndi"));
                map5.put("dm", map.get("dm"));
                map5.put("sti", map.get("sti"));
                map5.put(m.a("0047bhchSa-cd"), ResHelper.forceCast(map.get(m.a("0047bhchSa-cd")), Integer.valueOf(RemoteMessageConst.DEFAULT_TTL)));
                if (map2 == null || map2.size() <= 0 || TextUtils.isEmpty(str2)) {
                    if (map3 != null && map3.size() > 0 && map4 != null && map4.size() > 0) {
                        a(map5, map, map2, map3, map4, num, countDownLatch);
                        j.a().a(map, map2, map3);
                    }
                    map.put(m.a("010;baAdSbbbg6adUdabgbdQd"), Long.valueOf(System.currentTimeMillis()));
                    ab.a().c(HashonHelper.fromHashMap(map));
                    r();
                } else {
                    a(map5, map, map2, map3, map4, num, countDownLatch);
                    j.a().a(map, map2, map3);
                    map.put(m.a("010;baAdSbbbg6adUdabgbdQd"), Long.valueOf(System.currentTimeMillis()));
                    ab.a().c(HashonHelper.fromHashMap(map));
                    r();
                }
            } catch (Throwable th) {
                th = th;
                MobLog.getInstance().d(th);
            }
        } catch (Throwable th2) {
            th = th2;
            countDownLatch = countDownLatchA;
        }
        return countDownLatch;
    }

    private static <T> T a(HashMap<String, Object> map, String str, T t) {
        return (TextUtils.isEmpty(str) || b(map) || !a(map)) ? t : (T) ResHelper.forceCast(map.get(str), t);
    }

    public static <T> T a(String str, T t, long j2) {
        try {
            if ((e == null || e.isEmpty()) && h.getCount() > 0) {
                if (j2 > 0) {
                    h.await(j2, TimeUnit.MILLISECONDS);
                } else {
                    h.await();
                }
            }
            if (!d(str) && i.getCount() > 0) {
                if (j2 > 0) {
                    i.await(j2, TimeUnit.MILLISECONDS);
                } else {
                    i.await();
                }
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        return (T) a(str, t);
    }

    private static boolean a(HashMap<String, Object> map) {
        return map == null || ((Integer) ResHelper.forceCast(map.get(m.a("002g)bi")), 0)).intValue() == 0;
    }

    public static boolean a() {
        return ((Integer) a(m.a("002g0bi"), 0)).intValue() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(int i2) {
        MobLog.getInstance().d("b ob st", new Object[0]);
        if (a() && b()) {
            final String str = (String) a(m.a("003TcdQca"), (Object) null);
            if (TextUtils.isEmpty(str)) {
                if (i2 == 3 || x.b()) {
                    p();
                }
                o();
            } else if (i2 == 3 || f13318b.compareAndSet(false, true)) {
                new com.mob.tools.utils.j(m.a("003Rdjgjfi") + i2) { // from class: com.mob.commons.b.1
                    @Override // com.mob.tools.utils.j
                    protected void a() {
                        p.a(p.a(p.d), false, new o() { // from class: com.mob.commons.b.1.1
                            @Override // com.mob.commons.o
                            public boolean a(FileLocker fileLocker) {
                                synchronized (b.f) {
                                    b.e(str);
                                }
                                return false;
                            }
                        });
                    }
                }.start();
            }
            if (a() && b()) {
                final String str2 = (String) a("sbr", (Object) null);
                if (TextUtils.isEmpty(str2)) {
                    n();
                    q();
                    return;
                } else {
                    if (i2 == 3 || f13319c.compareAndSet(false, true)) {
                        new com.mob.tools.utils.j("DS-" + i2) { // from class: com.mob.commons.b.2
                            @Override // com.mob.tools.utils.j
                            protected void a() {
                                p.a(p.a(p.e), false, new o() { // from class: com.mob.commons.b.2.1
                                    @Override // com.mob.commons.o
                                    public boolean a(FileLocker fileLocker) {
                                        synchronized (b.g) {
                                            b.f(str2);
                                        }
                                        return false;
                                    }
                                });
                            }
                        }.start();
                        return;
                    }
                    return;
                }
            }
            q();
            n();
            return;
        }
        if (i2 == 3 || x.b()) {
            p();
        }
        o();
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && a() && b() && ((Integer) a(str, 0)).intValue() != 0;
    }

    private static void a(HashMap<String, Object> map, boolean z) {
        e = new HashMap<>();
        if (map != null) {
            e.putAll(map);
        }
        try {
            if (z) {
                h.countDown();
                i.countDown();
            } else {
                h.countDown();
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(final boolean z, final boolean z2, final boolean z3, final int i2) {
        new com.mob.tools.utils.j("PY-B" + i2) { // from class: com.mob.commons.b.3
            @Override // com.mob.tools.utils.j
            protected void a() {
                MobLog.getInstance().d("b enter:" + Process.myPid() + ", lbms: " + b.j + ", fc" + z + ", ol: " + z2 + ", gf: " + z3 + ", in: " + i2, new Object[0]);
                if (!b.j) {
                    MobLog.getInstance().d("b lk st: " + Process.myPid(), new Object[0]);
                    p.a(p.a(p.f), new o() { // from class: com.mob.commons.b.3.1
                        @Override // com.mob.commons.o
                        public boolean a(FileLocker fileLocker) {
                            boolean unused = b.j = true;
                            MobLog.getInstance().d("b lk: " + Process.myPid() + ", proc st", new Object[0]);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            b.c(z2);
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            if (!z || z3) {
                                b.b(i2);
                            }
                            MobLog.getInstance().d("b lk: " + Process.myPid() + ", proc ed, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", release: n", new Object[0]);
                            Looper.prepare();
                            Looper.loop();
                            return true;
                        }
                    });
                    return;
                }
                MobLog.getInstance().d("b lked already: " + Process.myPid(), new Object[0]);
                b.c(z2);
                if (!z || z3) {
                    b.b(i2);
                }
            }
        }.start();
    }

    private static void a(HashMap<String, Object> map, HashMap<String, Object> map2, HashMap<String, Object> map3, HashMap<String, Object> map4, HashMap<String, Object> map5, Integer num, CountDownLatch countDownLatch) {
        if (num != null && num.intValue() == 2) {
            com.mob.tools.c.a.f13894b.set(Boolean.FALSE);
            try {
                countDownLatch.await(3500L, TimeUnit.MILLISECONDS);
                MobLog.getInstance().d("dhs wt geot.2 ovr", new Object[0]);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        boolean zA = j.a().a(true);
        j.a().c().put(m.a("006d!bdbfbhOdUdg"), Boolean.valueOf(zA));
        if (map3 != null && map3.size() > 0 && !zA) {
            MobLog.getInstance().d("dhs em dg", new Object[0]);
            map2.clear();
            map2.putAll(map);
            map2.putAll(map3);
            return;
        }
        if (map4 != null && map4.size() > 0 && !j.a().a(map5)) {
            MobLog.getInstance().d("dhs gpe dg", new Object[0]);
            map2.clear();
            map2.putAll(map);
            map2.putAll(map4);
            return;
        }
        map2.remove(m.a("002<ch h"));
        map2.remove(m.a("002d<bd"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.mob.tools.utils.i b(final String str, final int i2) {
        return new com.mob.tools.utils.i() { // from class: com.mob.commons.b.4
            @Override // com.mob.tools.utils.i
            protected void a() {
                com.mob.tools.c.a.f13894b.set(Boolean.TRUE);
                if (!TextUtils.isEmpty("M-")) {
                    Thread.currentThread().setName("M-" + str);
                }
                b.b(new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.commons.b.4.1
                    @Override // com.mob.tools.utils.e
                    public void a(HashMap<String, Object> map) {
                        try {
                            b.b(map, i2);
                            if (map == null) {
                                com.mob.commons.a.l lVarA = com.mob.commons.a.l.a();
                                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                lVarA.e(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, b.b(str, i2));
                            }
                        } finally {
                            b.d.set(false);
                        }
                    }
                });
                com.mob.tools.c.a.f13894b.set(Boolean.FALSE);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(HashMap<String, Object> map, int i2) {
        if (map == null) {
            HashMap<String, Object> mapFromJson = HashonHelper.fromJson(ab.a().d());
            if (!b(mapFromJson)) {
                map = mapFromJson;
            }
            ab.a().e();
        }
        CountDownLatch countDownLatchC = (map == null || map.isEmpty()) ? null : c(map);
        a(map, true);
        com.mob.tools.c.a.f13894b.set(Boolean.FALSE);
        if (((Integer) a("dm", 1)).intValue() == 1 && m.compareAndSet(false, true)) {
            i.a().b();
        }
        if (!l) {
            s();
        }
        if (countDownLatchC == null) {
            countDownLatchC = com.mob.tools.b.d.a(MobSDK.getContext()).a();
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            MobLog.getInstance().d("ge dhs_w cdl: " + countDownLatchC, new Object[0]);
            countDownLatchC.await(3500L, TimeUnit.MILLISECONDS);
            MobLog.getInstance().d("ge dhs_w end, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        a(false, true, true, i2);
    }

    private static void a(String... strArr) {
        File filesDir = MobSDK.getContext().getFilesDir();
        for (String str : strArr) {
            try {
                v.a(new File(filesDir, str));
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final com.mob.tools.utils.e<HashMap<String, Object>> eVar) {
        com.mob.tools.c.a.f13894b.set(Boolean.TRUE);
        DH.requester(MobSDK.getContext()).getDetailNetworkTypeForStatic().getODH().request(new DH.DHResponder() { // from class: com.mob.commons.b.5
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                com.mob.tools.c.a.f13894b.set(Boolean.TRUE);
                try {
                    HashMap mapB = b.b(dHResponse);
                    long j2 = 1;
                    while (b.n.get() > 0 && (mapB == null || mapB.isEmpty())) {
                        try {
                            Thread.sleep(1000 * j2);
                        } catch (Throwable th) {
                            MobLog.getInstance().d(th);
                        }
                        mapB = b.b(dHResponse);
                        if (mapB == null || mapB.isEmpty()) {
                            b.n.getAndDecrement();
                            j2 *= 2;
                        }
                    }
                    eVar.a(mapB);
                } catch (Throwable th2) {
                    MobLog.getInstance().d(th2);
                    eVar.a(null);
                }
            }
        });
    }

    private static boolean b(HashMap<String, Object> map) {
        if (map != null) {
            long jLongValue = ((Long) ResHelper.forceCast(map.get(m.a("010Aba9dCbbbgKadQdabgbd;d")), 0L)).longValue();
            long jIntValue = ((long) ((Integer) ResHelper.forceCast(map.get(m.a("004Mbhch^aZcd")), Integer.valueOf(RemoteMessageConst.DEFAULT_TTL))).intValue()) * 1000;
            if (jLongValue != 0) {
                if (jIntValue > 0) {
                    return System.currentTimeMillis() - jLongValue >= jIntValue;
                }
                if (jIntValue == 0) {
                    return System.currentTimeMillis() - jLongValue >= 86400000;
                }
                return true ^ v.a(System.currentTimeMillis(), jLongValue);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HashMap<String, Object> b(DH.DHResponse dHResponse) {
        try {
            String packageName = DH.SyncMtd.getPackageName();
            String strA = u.a();
            HashMap<String, String> map = new HashMap<>();
            map.put(m.a("003^cf6dDca"), strA);
            map.put(m.a("013Lcidg?d3bhficcbaWdcg*bg>g-ca"), aa.f());
            map.put(m.a("004Ubdbibgba"), dHResponse.getODH());
            HashMap<String, Object> mapA = u.a(dHResponse.getDetailNetworkTypeForStatic());
            mapA.put(m.a("002g0dg"), String.valueOf(System.currentTimeMillis()));
            int i2 = 1;
            mapA.put("nbs", 1);
            int privacyGrantedStatus = MobSDK.getPrivacyGrantedStatus();
            if (privacyGrantedStatus != -1) {
                mapA.put(m.a("009?bgdgdbchbh9dd*ej)h"), String.valueOf(privacyGrantedStatus == 1));
            }
            String strA2 = m.a("002*bbff");
            if (!MobSDK.checkV6()) {
                i2 = -1;
            }
            mapA.put(strA2, String.valueOf(i2));
            mapA.put("ait", Long.valueOf(ab.a().q()));
            String strB = e.b();
            if (!TextUtils.isEmpty(strB)) {
                mapA.put("psid", strB + packageName);
            }
            String strHttpGet = new NetworkHelper().httpGet(i.a().a("gcfg") + "/v6/gcf", mapA, map);
            HashMap mapFromJson = HashonHelper.fromJson(strHttpGet);
            if (mapFromJson.isEmpty()) {
                return null;
            }
            if ("200".equals(String.valueOf(mapFromJson.get(m.a("006 dg)gbg;bedg"))))) {
                byte[] bArrRawMD5 = Data.rawMD5((strA + Constants.COLON_SEPARATOR + packageName + Constants.COLON_SEPARATOR + mapFromJson.get(m.a("009g7bgbdVdCdg9gb<bd=h"))).getBytes("utf-8"));
                String str = (String) ResHelper.forceCast(mapFromJson.get(m.a("002(dg,a")));
                if (str != null) {
                    String str2 = new String(Data.AES128Decode(bArrRawMD5, Base64.decode(str, 2)), "utf-8");
                    MobLog.getInstance().d("sw: " + str2, new Object[0]);
                    HashMap<String, Object> mapFromJson2 = HashonHelper.fromJson(str2);
                    if (!mapFromJson2.isEmpty()) {
                        mapFromJson2.put(m.a("010[ba?d7bbbg'ad<dabgbd@d"), Long.valueOf(SystemClock.elapsedRealtime()));
                        ab.a().d(HashonHelper.fromHashMap(mapFromJson2));
                        return mapFromJson2;
                    }
                    throw new Throwable("RS is illegal: " + strHttpGet);
                }
                throw new Throwable("RS is illegal: " + strHttpGet);
            }
            throw new Throwable("RS is illegal: " + strHttpGet);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return null;
        }
    }
}
