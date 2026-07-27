package com.mob.commons;

import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.HashonHelper;
import com.netease.nimlib.sdk.SDKOptions;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
public class i {
    private static i e;
    private ArrayList<String> h;
    private volatile HashMap<String, Long> i;
    private ReentrantReadWriteLock j;
    private ReentrantReadWriteLock k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final CountDownLatch f13449c = new CountDownLatch(1);
    private static final String d = C0759r.b("006^dcfggbgbfgdf");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static HashMap<String, String> f13447a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ArrayList<String> f13448b = new ArrayList<>(Arrays.asList(C0759r.b("017ci8chgj i^egckdbdgehcbdgehck4b;cjce"), C0759r.b("017ciEchgj@i<geckdbdgehcbdgehck;b6cjce"), C0759r.b("017ciZchgj5i(gdckdbdgehcbdgehckWbNcjce"), C0759r.b("017ci5chgjTi?ieckdbdgehcbdgehck:bNcjce"), C0759r.b("017ciEchgj i!gkckdbdgehcbdgehckCb]cjce"), C0759r.b("018ci?chgjKiSegckcecjeeehcfci3fSckIb cjce"), C0759r.b("018ci=chgjVi$geckcecjeeehcfci;fOck0bGcjce"), C0759r.b("018ci?chgj!i9gdckcecjeeehcfci3f!ck9b)cjce"), C0759r.b("018ciSchgj9iSieckcecjeeehcfci fJck.b%cjce"), C0759r.b("018ciEchgj;iTgkckcecjeeehcfci.fAckOb?cjce")));
    private volatile CountDownLatch l = f13449c;
    private volatile HashMap<String, HashMap<String, ArrayList<String>>> f = ab.a().m();
    private volatile HashMap<String, String> g = ab.a().n();

    static {
        f13447a.put("gcfg", C0759r.b("016ci;chgjHb(ckcbcfXhOch3f0ehckPbBcjce"));
        f13447a.put("gclg", C0759r.b("016ciYchgjcbckcbcf=h;ch)fHehck)bGcjce"));
        f13447a.put("el", C0759r.b("018ci2chgj8eOdh_bRckcbcfAhWchEf,ehckRb!cjce"));
        f13447a.put("dg", C0759r.b("020+cb*eQccehgjcb8chcSckcbcf8h5ch?f-ehckPb;cjce"));
        f13447a.put("dtc", "api-df.dutils.com");
        f13447a.put("tcig", "m.mpl.dutils.com");
        f13447a.put("gdg", "api-gd.dutils.com");
    }

    private i() {
        ArrayList<String> arrayListO = ab.a().o();
        this.h = arrayListO;
        if (arrayListO == null || arrayListO.isEmpty()) {
            this.h = f13448b;
        }
        this.i = ab.a().p();
        this.j = new ReentrantReadWriteLock();
        this.k = new ReentrantReadWriteLock();
    }

    private static boolean c(String str) {
        if (TextUtils.isEmpty(str) || str.equals("127.0.0.1") || str.startsWith("10.") || str.startsWith("192.168")) {
            return false;
        }
        if (str.startsWith("172.")) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length > 1) {
                try {
                    int i = Integer.parseInt(strArrSplit[1]);
                    return i < 16 || i > 31;
                } catch (Throwable th) {
                    MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                }
            }
        }
        return true;
    }

    public void b() {
        if (this.l != f13449c && this.l.getCount() != 0) {
            MobLog.getInstance().d("DM obt abort", new Object[0]);
            return;
        }
        MobLog.getInstance().d("DM obt start", new Object[0]);
        this.l = new CountDownLatch(1);
        z.f13535c.execute(new Runnable() { // from class: com.mob.commons.i.1
            @Override // java.lang.Runnable
            public void run() {
                i iVar = i.this;
                iVar.a(iVar.l, 0);
            }
        });
    }

    public static i a() {
        if (e == null) {
            synchronized (i.class) {
                if (e == null) {
                    e = new i();
                }
            }
        }
        return e;
    }

    private boolean b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                InetAddress[] allByName = InetAddress.getAllByName(str);
                if (allByName != null) {
                    for (InetAddress inetAddress : allByName) {
                        if (!c(inetAddress.getHostAddress())) {
                            MobLog.getInstance().d("DM ck ht: " + str + ", fai", new Object[0]);
                            return false;
                        }
                    }
                }
                MobLog.getInstance().d("DM ck ht: " + str + ", suc", new Object[0]);
                return true;
            } catch (Throwable th) {
                MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
            }
        }
        MobLog.getInstance().d("DM ck ht: " + str + ", fai_emp|exp", new Object[0]);
        return false;
    }

    public String a(String str) {
        return v.a(a().a(d, str, f13447a.get(str), false));
    }

    public String a(String str, String str2, String str3, boolean z) {
        HashMap<String, ArrayList<String>> map;
        ArrayList<String> arrayList;
        MobLog.getInstance().d("DM get: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str3 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + z, new Object[0]);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            boolean z2 = this.l.getCount() == 0;
            try {
                if (this.j.readLock().tryLock(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, TimeUnit.MILLISECONDS) && this.f != null && this.f.containsKey(str) && (map = this.f.get(str)) != null && map.containsKey(str2) && (arrayList = map.get(str2)) != null && !arrayList.isEmpty()) {
                    for (String str4 : arrayList) {
                        if (z && a(str, str2)) {
                            if (a(str, str2, str4)) {
                                MobLog.getInstance().d("DM rtn [cac|chk]: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str4, new Object[0]);
                                HashMap<String, String> map2 = this.g;
                                StringBuilder sb = new StringBuilder();
                                sb.append(str);
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                sb.append(str2);
                                map2.put(sb.toString(), str4);
                                ab.a().d(this.g);
                                try {
                                    this.j.readLock().unlock();
                                } catch (Throwable th) {
                                    MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                                }
                                return str4;
                            }
                        } else {
                            if (this.g.containsKey(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2)) {
                                String str5 = this.g.get(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2);
                                MobLog.getInstance().d("DM rtn [cac|chk_abt]: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str5, new Object[0]);
                                try {
                                    this.j.readLock().unlock();
                                } catch (Throwable th2) {
                                    MobLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                                }
                                return str5;
                            }
                            if (!TextUtils.isEmpty(str4)) {
                                MobLog.getInstance().d("DM rtn [cac]: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str4, new Object[0]);
                                try {
                                    this.j.readLock().unlock();
                                } catch (Throwable th3) {
                                    MobLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                                }
                                return str4;
                            }
                        }
                    }
                }
                try {
                    this.j.readLock().unlock();
                } catch (Throwable th4) {
                    MobLog.getInstance().d(th4, "DM " + th4.getMessage(), new Object[0]);
                }
            } catch (Throwable th5) {
                try {
                    MobLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                    try {
                        this.j.readLock().unlock();
                    } catch (Throwable th6) {
                        MobLog.getInstance().d(th6, "DM " + th6.getMessage(), new Object[0]);
                    }
                } catch (Throwable th7) {
                    try {
                        this.j.readLock().unlock();
                    } catch (Throwable th8) {
                        MobLog.getInstance().d(th8, "DM " + th8.getMessage(), new Object[0]);
                    }
                    throw th7;
                }
            }
            try {
                this.g.remove(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2);
                ab.a().d(this.g);
                if (z && a(str, str2)) {
                    if (a(str, str2, str3)) {
                        MobLog.getInstance().d("DM rtn [def|chk_true]: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str3, new Object[0]);
                        HashMap<String, String> map3 = this.g;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        sb2.append(str2);
                        map3.put(sb2.toString(), str3);
                        ab.a().d(this.g);
                        return str3;
                    }
                    if (!z2) {
                        if (this.l.await(PushUIConfig.dismissTime, TimeUnit.MILLISECONDS)) {
                            MobLog.getInstance().d("DM awt next", new Object[0]);
                            return a(str, str2, str3, z);
                        }
                        MobLog.getInstance().d("DM rtn [def|awt_to]" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str3, new Object[0]);
                        return str3;
                    }
                    MobLog.getInstance().d("DM rtn [def|chk_false]" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str3, new Object[0]);
                    return str3;
                }
                if (this.g.containsKey(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2)) {
                    String str6 = this.g.get(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2);
                    MobLog.getInstance().d("DM rtn [def|chk_abt]: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str6, new Object[0]);
                    return str6;
                }
                MobLog.getInstance().d("DM rtn [def]" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str3, new Object[0]);
                return str3;
            } catch (Throwable th9) {
                MobLog.getInstance().d(th9, "DM " + th9.getMessage(), new Object[0]);
                MobLog.getInstance().d("DM rtn [def|exp]" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str3, new Object[0]);
                return str3;
            }
        }
        MobLog.getInstance().d("DM Params 'sName' or 'aName' is null", new Object[0]);
        return str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CountDownLatch countDownLatch, int i) {
        Object obj;
        try {
            ArrayList<String> arrayList = this.h;
            if (arrayList != null && i < arrayList.size()) {
                String strA = v.a(this.h.get(i) + "/dm");
                HashMap<String, Object> map = new HashMap<>();
                map.put(C0759r.b("006ciiOdgDeAdb"), u.a());
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.connectionTimeout = 3000;
                networkTimeOut.readTimout = 5000;
                String strHttpGetNew = new NetworkHelper().httpGetNew(strA, map, null, networkTimeOut);
                MobLog.getInstance().d("DM resp: " + strHttpGetNew, new Object[0]);
                HashMap mapFromJson = HashonHelper.fromJson(strHttpGetNew);
                if (mapFromJson != null && !mapFromJson.isEmpty() && (obj = mapFromJson.get(C0759r.b("004bGcjcbJe"))) != null && ((Integer) obj).intValue() == 200) {
                    HashMap map2 = (HashMap) mapFromJson.get(C0759r.b("004Qcb chc"));
                    if (map2 != null && !map2.isEmpty()) {
                        try {
                            HashMap map3 = (HashMap) map2.get(C0759r.b("004=cb?chc"));
                            if (map3 != null && !map3.isEmpty()) {
                                HashMap map4 = new HashMap();
                                for (Map.Entry entry : map3.entrySet()) {
                                    String str = (String) entry.getKey();
                                    HashMap map5 = (HashMap) entry.getValue();
                                    HashMap map6 = new HashMap();
                                    if (map5 != null && !map5.isEmpty()) {
                                        for (Map.Entry entry2 : map5.entrySet()) {
                                            String str2 = (String) entry2.getKey();
                                            ArrayList<String> arrayList2 = (ArrayList) entry2.getValue();
                                            ArrayList arrayList3 = new ArrayList();
                                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                                for (String str3 : arrayList2) {
                                                    if (b(str3)) {
                                                        arrayList3.add(str3);
                                                    }
                                                }
                                            }
                                            if (!arrayList3.isEmpty()) {
                                                map6.put(str2, arrayList3);
                                            }
                                        }
                                    }
                                    if (!map6.isEmpty()) {
                                        map4.put(str, map6);
                                    }
                                }
                                if (!map4.isEmpty()) {
                                    try {
                                        MobLog.getInstance().d("DM busi w 2 cac: " + map4, new Object[0]);
                                        if (this.j.writeLock().tryLock(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, TimeUnit.MILLISECONDS)) {
                                            this.f.clear();
                                            this.f.putAll(map4);
                                            ab.a().c(this.f);
                                        }
                                        try {
                                            this.j.writeLock().unlock();
                                        } catch (Throwable th) {
                                            MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                                        }
                                    } catch (Throwable th2) {
                                        try {
                                            MobLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                                            try {
                                                this.j.writeLock().unlock();
                                            } catch (Throwable th3) {
                                                MobLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                                            }
                                        } finally {
                                        }
                                    }
                                } else {
                                    MobLog.getInstance().d("DM busi no avai dm", new Object[0]);
                                }
                            }
                        } finally {
                            try {
                            } finally {
                            }
                        }
                        try {
                            ArrayList<String> arrayList4 = (ArrayList) map2.get("p");
                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                ArrayList arrayList5 = new ArrayList();
                                for (String str4 : arrayList4) {
                                    if (b(str4)) {
                                        arrayList5.add(str4);
                                    }
                                }
                                if (!arrayList5.isEmpty()) {
                                    MobLog.getInstance().d("DM prx w 2 cac: " + arrayList5, new Object[0]);
                                    this.h.clear();
                                    this.h.addAll(arrayList5);
                                    ab.a().a(this.h);
                                } else {
                                    MobLog.getInstance().d("DM prx no avai dm", new Object[0]);
                                }
                            }
                        } catch (Throwable th4) {
                            MobLog.getInstance().d(th4, "DM " + th4.getMessage(), new Object[0]);
                        }
                    }
                } else {
                    a(countDownLatch, i + 1);
                }
            } else {
                MobLog.getInstance().w("DM No pdm");
            }
        } catch (Throwable th5) {
            try {
                MobLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                a(countDownLatch, i + 1);
                if (countDownLatch.getCount() <= 0) {
                }
            } finally {
                if (countDownLatch.getCount() > 0) {
                }
            }
        }
    }

    private boolean a(String str, String str2) {
        Long l;
        boolean z = true;
        try {
            if (this.k.readLock().tryLock(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, TimeUnit.MILLISECONDS)) {
                String str3 = str + HXBridgeUtil.UNDERLINE_STR + str2;
                if (this.i != null && this.i.containsKey(str3) && (l = this.i.get(str3)) != null) {
                    if (System.currentTimeMillis() - l.longValue() < 1800000) {
                        z = false;
                    }
                }
            }
            try {
                this.k.readLock().unlock();
            } catch (Throwable th) {
                MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
            }
        } catch (Throwable th2) {
            try {
                MobLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                try {
                    this.k.readLock().unlock();
                } catch (Throwable th3) {
                    MobLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                }
            } catch (Throwable th4) {
                try {
                    this.k.readLock().unlock();
                } catch (Throwable th5) {
                    MobLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                }
                throw th4;
            }
        }
        MobLog.getInstance().d("DM ck dur: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ", pass: " + z, new Object[0]);
        return z;
    }

    private boolean a(String str, String str2, String str3) {
        boolean zB = b(str3);
        if (zB) {
            try {
                if (this.k.writeLock().tryLock(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, TimeUnit.MILLISECONDS)) {
                    this.i.put(str + HXBridgeUtil.UNDERLINE_STR + str2, Long.valueOf(System.currentTimeMillis()));
                    ab.a().e(this.i);
                }
                try {
                    this.k.writeLock().unlock();
                } catch (Throwable th) {
                    MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                }
            } catch (Throwable th2) {
                try {
                    MobLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                    try {
                        this.k.writeLock().unlock();
                    } catch (Throwable th3) {
                        MobLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                    }
                } catch (Throwable th4) {
                    try {
                        this.k.writeLock().unlock();
                    } catch (Throwable th5) {
                        MobLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                    }
                    throw th4;
                }
            }
        }
        return zB;
    }
}
