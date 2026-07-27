package com.mob.tools.b;

import android.content.Context;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.MobSDK;
import com.mob.commons.C0759r;
import com.mob.commons.ab;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ResHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f13791a = null;
    private static volatile boolean d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f13792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, Object> f13793c;
    private volatile File g;
    private long k;
    private long l;
    private long m;
    private final byte[] e = new byte[0];
    private AtomicBoolean f = new AtomicBoolean(false);
    private ConcurrentLinkedQueue<CountDownLatch> h = new ConcurrentLinkedQueue<>();
    private volatile String i = null;
    private volatile int j = -1;

    private d(Context context) {
        this.f13792b = context;
    }

    private String e() {
        try {
            String str = (String) com.mob.commons.b.b(C0759r.b("002[eheh"), (Object) null);
            return str == null ? (String) com.mob.commons.b.b(C0759r.b("009;eheecidkefch;hbg"), (Object) null) : str;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public static boolean c() {
        return d;
    }

    public CountDownLatch d() {
        ConcurrentLinkedQueue<CountDownLatch> concurrentLinkedQueue = this.h;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        return this.h.peek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split("#")) == null || strArrSplit.length != 2) {
            return null;
        }
        return strArrSplit[1];
    }

    public int b() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split("#")) == null || strArrSplit.length != 2) {
            return null;
        }
        return strArrSplit[0];
    }

    private void d(String str) {
        File dataCacheFile = ResHelper.getDataCacheFile(this.f13792b, str);
        if (!dataCacheFile.exists() || dataCacheFile.length() <= 0) {
            return;
        }
        dataCacheFile.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(String str) {
        return (TextUtils.isEmpty(b(str)) || TextUtils.isEmpty(c(str))) ? false : true;
    }

    public static d a(Context context) {
        if (f13791a == null) {
            synchronized (d.class) {
                if (f13791a == null) {
                    f13791a = new d(context);
                }
            }
        }
        return f13791a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File b(File file, String str) {
        if (!file.exists()) {
            file.mkdirs();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        d(str);
        return new File(file, str);
    }

    public final CountDownLatch a() {
        return a(e());
    }

    public void a(int i) {
        this.j = i;
    }

    public final CountDownLatch a(final String str) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        MobLog.getInstance().d("dhs ofr: " + countDownLatch, new Object[0]);
        this.h.offer(countDownLatch);
        z.f.execute(new Runnable() { // from class: com.mob.tools.b.d.1
            @Override // java.lang.Runnable
            public void run() {
                com.mob.commons.g gVarA;
                Throwable th;
                String string;
                int i;
                int i2;
                File file;
                String str2;
                synchronized (d.this.e) {
                    com.mob.tools.c.a.f13895c.set(Boolean.TRUE);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        MobLog.getInstance().d("dhs stch: " + d.this.e(str), new Object[0]);
                        file = new File(MobSDK.getContext().getFilesDir(), C0759r.b("003PcbcbTg"));
                    } catch (Throwable th2) {
                        try {
                            MobLog.getInstance().d("dhs oops: " + th2.getMessage(), new Object[0]);
                            MobLog.getInstance().d(th2);
                            d.this.m = System.currentTimeMillis() - jCurrentTimeMillis;
                            MobLog.getInstance().d("dhs ctd: " + countDownLatch, new Object[0]);
                            countDownLatch.countDown();
                            d.this.h.remove(countDownLatch);
                            MobLog.getInstance().d("dhs tt " + d.this.m, new Object[0]);
                            if (d.this.m > 3500 && d.this.b() == 16) {
                                gVarA = com.mob.commons.g.a();
                                th = new Throwable(("-t-" + d.this.m) + "-d-" + d.this.l + "-l-" + d.this.k + " ");
                                StringBuilder sb = new StringBuilder();
                                sb.append("");
                                sb.append(d.this.i);
                                string = sb.toString();
                                i = 11;
                                i2 = 3;
                            }
                        } finally {
                        }
                    }
                    if (!d.this.e(str)) {
                        boolean unused = d.d = false;
                        ResHelper.deleteFileAndFolder(file);
                        d.this.m = System.currentTimeMillis() - jCurrentTimeMillis;
                        MobLog.getInstance().d("dhs ctd: " + countDownLatch, new Object[0]);
                        countDownLatch.countDown();
                        d.this.h.remove(countDownLatch);
                        MobLog.getInstance().d("dhs tt " + d.this.m, new Object[0]);
                        if (d.this.m > 3500 && d.this.b() == 16) {
                            com.mob.commons.g gVarA2 = com.mob.commons.g.a();
                            Throwable th3 = new Throwable(("-t-" + d.this.m) + "-d-" + d.this.l + "-l-" + d.this.k + " ");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("");
                            sb2.append(d.this.i);
                            gVarA2.a(3, 11, th3, sb2.toString());
                        }
                        return;
                    }
                    d.this.a(0);
                    String strB = d.this.b(str);
                    if (TextUtils.isEmpty(strB)) {
                        boolean unused2 = d.d = false;
                        com.mob.commons.g.a().a(-1, 4, "", "");
                        d.this.m = System.currentTimeMillis() - jCurrentTimeMillis;
                        MobLog.getInstance().d("dhs ctd: " + countDownLatch, new Object[0]);
                        countDownLatch.countDown();
                        d.this.h.remove(countDownLatch);
                        MobLog.getInstance().d("dhs tt " + d.this.m, new Object[0]);
                        if (d.this.m > 3500 && d.this.b() == 16) {
                            com.mob.commons.g gVarA3 = com.mob.commons.g.a();
                            Throwable th4 = new Throwable(("-t-" + d.this.m) + "-d-" + d.this.l + "-l-" + d.this.k + " ");
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("");
                            sb3.append(d.this.i);
                            gVarA3.a(3, 11, th4, sb3.toString());
                        }
                        return;
                    }
                    if (DH.SyncMtd.isInMainProcess()) {
                        str2 = strB;
                    } else {
                        String strReplace = DH.SyncMtd.getCurrentProcessName() + "";
                        String packageName = DH.SyncMtd.getPackageName();
                        if (strReplace.contains(packageName)) {
                            strReplace = strReplace.replace(packageName, "");
                        }
                        str2 = strB + HXBridgeUtil.UNDERLINE_STR + strReplace.replace(Constants.COLON_SEPARATOR, "");
                        try {
                            MobLog.getInstance().d("dhs cld nm " + str2, new Object[0]);
                        } catch (Throwable unused3) {
                        }
                    }
                    File fileB = d.this.b(file, str2);
                    boolean z = fileB != null && fileB.exists() && fileB.isFile();
                    MobLog.getInstance().d("dhs cac: " + z, new Object[0]);
                    String strMD5 = Data.MD5(fileB);
                    if (z) {
                        d.this.a(5);
                        boolean zEquals = strB.equals(strMD5);
                        MobLog.getInstance().d("dhs m5: " + zEquals, new Object[0]);
                        if (zEquals) {
                            MobLog.getInstance().d("dhs tbm: " + d.this.f.get(), new Object[0]);
                            if (!d.this.f.compareAndSet(false, true)) {
                                strMD5 = "";
                            }
                        } else {
                            d.this.a(6);
                            d dVar = d.this;
                            strMD5 = dVar.a(dVar.c(str), fileB, strB);
                        }
                    } else {
                        d.this.a(8);
                        d dVar2 = d.this;
                        strMD5 = dVar2.a(dVar2.c(str), fileB, strB);
                    }
                    MobLog.getInstance().d("dhs cl:  tm5: " + strMD5 + ", cm5: " + d.this.i, new Object[0]);
                    if (!TextUtils.isEmpty(strMD5) && !strMD5.equals(d.this.i)) {
                        d.this.a(fileB);
                        HashMap mapA = d.this.a(fileB, strMD5);
                        if (mapA == null || mapA.isEmpty()) {
                            try {
                                if (fileB.exists()) {
                                    fileB.delete();
                                }
                            } catch (Throwable unused4) {
                            }
                            MobLog.getInstance().d("dhs l fail", new Object[0]);
                        } else {
                            MobLog.getInstance().d("dhs l succ", new Object[0]);
                            f fVar = new f(mapA);
                            d.this.i = Data.MD5(fileB);
                            boolean unused5 = d.d = c.a(d.this.f13792b).a(fVar);
                            d.this.a(16);
                            MobLog.getInstance().d("dhs fin", new Object[0]);
                        }
                    }
                    d.this.m = System.currentTimeMillis() - jCurrentTimeMillis;
                    MobLog.getInstance().d("dhs ctd: " + countDownLatch, new Object[0]);
                    countDownLatch.countDown();
                    d.this.h.remove(countDownLatch);
                    MobLog.getInstance().d("dhs tt " + d.this.m, new Object[0]);
                    if (d.this.m > 3500 && d.this.b() == 16) {
                        gVarA = com.mob.commons.g.a();
                        th = new Throwable(("-t-" + d.this.m) + "-d-" + d.this.l + "-l-" + d.this.k + " ");
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("");
                        sb4.append(d.this.i);
                        string = sb4.toString();
                        i = 11;
                        i2 = 3;
                        gVarA.a(i2, i, th, string);
                    }
                    com.mob.tools.c.a.f13895c.set(Boolean.FALSE);
                }
            }
        });
        return countDownLatch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        if (this.g != null && this.g.exists()) {
            if (this.g.delete()) {
                MobLog.getInstance().d("dhs dof succ", new Object[0]);
            } else {
                MobLog.getInstance().d("dhs dof fail", new Object[0]);
            }
        }
        this.g = file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> a(File file, String str) {
        HashMap map = new HashMap();
        String strC = ab.a().c();
        if (TextUtils.isEmpty(strC)) {
            strC = HashonHelper.fromHashMap(map);
        }
        HashMap<String, Object> map2 = new HashMap<>();
        if (this.f13793c == null) {
            HashMap<String, Object> map3 = new HashMap<>();
            this.f13793c = map3;
            map3.put("cacheMap", new ConcurrentHashMap());
            this.f13793c.put("invokeTimesMap", new ConcurrentHashMap());
            this.f13793c.put("expireTimeMap", new ConcurrentHashMap());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            com.mob.commons.cc.a.a(MobSDK.getContext(), file.getAbsolutePath(), strC, map2, this.f13793c);
            this.k = System.currentTimeMillis() - jCurrentTimeMillis;
            MobLog.getInstance().d(TextUtils.isEmpty(null) ? String.format("dhs l %d", Long.valueOf(this.k)) : null, new Object[0]);
        } catch (Throwable th) {
            try {
                str = "dhs l e: " + th.getMessage();
                map2.clear();
                com.mob.commons.g.a().a(5, b(), th, "" + str);
                MobLog.getInstance().d(th);
            } catch (Throwable unused) {
            }
            this.k = System.currentTimeMillis() - jCurrentTimeMillis;
            if (TextUtils.isEmpty(str)) {
                str = String.format("dhs l %d", Long.valueOf(this.k));
            }
            MobLog.getInstance().d(str, new Object[0]);
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, File file, String str2) {
        FileOutputStream fileOutputStream;
        if (!TextUtils.isEmpty(str) && file != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str3 = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                fileOutputStream = new FileOutputStream(file);
                try {
                    MobLog.getInstance().d("dhs d...", new Object[0]);
                    new NetworkHelper().download(str, fileOutputStream, null);
                    String strMD5 = Data.MD5(file);
                    if (!TextUtils.equals(str2, strMD5)) {
                        com.mob.commons.g.a().a(-1, 20, "", str2);
                        if (file.exists()) {
                            file.delete();
                        }
                        v.a(fileOutputStream);
                        if (TextUtils.isEmpty(null)) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.l = jCurrentTimeMillis2;
                            str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis2));
                        }
                        MobLog.getInstance().d(str3, new Object[0]);
                        return "";
                    }
                    v.a(fileOutputStream);
                    if (TextUtils.isEmpty(null)) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                        this.l = jCurrentTimeMillis3;
                        str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis3));
                    }
                    MobLog.getInstance().d(str3, new Object[0]);
                    return strMD5;
                } catch (Throwable th) {
                    th = th;
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                        str3 = "dhs d e: " + th.getMessage();
                        MobLog.getInstance().d(th);
                        com.mob.commons.g.a().a(2, b(), th, "" + str2);
                        v.a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.l = jCurrentTimeMillis4;
                            str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis4));
                        }
                        MobLog.getInstance().d(str3, new Object[0]);
                        return "";
                    } catch (Throwable th2) {
                        v.a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.l = jCurrentTimeMillis5;
                            str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis5));
                        }
                        MobLog.getInstance().d(str3, new Object[0]);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }
        return "";
    }
}
