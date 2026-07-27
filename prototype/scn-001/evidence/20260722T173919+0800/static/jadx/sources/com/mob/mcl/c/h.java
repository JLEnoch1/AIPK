package com.mob.mcl.c;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.location.LocationConst;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.mob.MobSDK;
import com.mob.commons.MobProduct;
import com.mob.commons.aa;
import com.mob.commons.ab;
import com.mob.commons.i;
import com.mob.commons.s;
import com.mob.commons.u;
import com.mob.commons.z;
import com.mob.mcl.BusinessCallBack;
import com.mob.mcl.BusinessMessageCallback;
import com.mob.mcl.BusinessMessageListener;
import com.mob.mcl.MobMCL;
import com.mob.mcl.TcpStatus;
import com.mob.mcl.TcpStatusListener;
import com.mob.mcl.a;
import com.mob.mgs.OnIdChangeListener;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.ActivityTracker;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.UIHandler;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class h implements d {
    private static volatile h n;
    private TcpStatusListener B;
    private TcpStatus C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f13602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13603b;
    public ArrayList<String> d;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public String k;
    public long l;
    public boolean m;
    private NetworkHelper o;
    private HashonHelper p;
    private f q;
    private String r;
    private String s;
    private Context t;
    private MobMCL.ELPMessageListener u;
    private HashMap<Integer, HashSet<BusinessMessageListener>> v;
    private boolean w;
    private com.mob.mcl.d.c x;
    private OnIdChangeListener y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AtomicLong f13604c = new AtomicLong(0);
    public int e = 270;
    public int f = 500;
    private int z = 1;
    private AtomicBoolean A = new AtomicBoolean(false);

    private h() {
        com.mob.mcl.d.b.a().b("TP tpHelper init");
        this.q = new f(this);
        this.o = new NetworkHelper();
        this.p = new HashonHelper();
        this.v = new HashMap<>();
        this.x = new com.mob.mcl.d.c(MobSDK.getContext());
        this.t = MobSDK.getContext();
    }

    private String i() {
        return this.s + this.t.getPackageName();
    }

    private String j() {
        ArrayList<MobProduct> arrayListB = aa.b();
        HashMap<String, Object> mapB = s.a().b();
        StringBuilder sb = new StringBuilder("COMMON;" + MobSDK.SDK_VERSION_CODE);
        int size = arrayListB.size();
        for (int i = 0; i < size; i++) {
            try {
                MobProduct mobProduct = arrayListB.get(i);
                if (!TextUtils.equals("COMMON", mobProduct.getProductTag())) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(mobProduct.getProductTag());
                    sb.append(";");
                    sb.append(mobProduct.getSdkver());
                    sb.append(";");
                    sb.append(mapB.get(mobProduct.getProductTag()));
                }
            } catch (Throwable unused) {
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (c()) {
            return;
        }
        l();
    }

    private void l() {
        com.mob.mcl.b.a.f13554a.execute(new Runnable() { // from class: com.mob.mcl.c.h.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (h.this.c()) {
                        return;
                    }
                    if (!h.this.d()) {
                        h.this.f();
                    }
                    h.this.a(new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mcl.c.h.3.1
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                        }
                    });
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void m() {
        if (com.mob.mgs.impl.f.a().d() && this.A.compareAndSet(false, true)) {
            b().b(com.mob.mgs.impl.f.a().c(), com.mob.mgs.impl.f.a().e());
        }
    }

    public boolean d() {
        ArrayList<String> arrayList;
        return this.g && this.h && !this.w && (arrayList = this.d) != null && arrayList.size() > 0 && !TextUtils.isEmpty(this.f13603b);
    }

    public boolean e() {
        return d() && this.i;
    }

    public void f() {
        HashMap<String, Object> mapFromJson;
        boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
        com.mob.mcl.d.b.a().b("TP cf, main p: " + zIsInMainProcess);
        if (zIsInMainProcess) {
            if (TextUtils.isEmpty(this.s) || this.t == null) {
                com.mob.mcl.d.b.a().b("TP mcl has not been initialized");
                return;
            }
            try {
                String strB = ab.a().b("tcp_config", (String) null);
                if (!TextUtils.isEmpty(strB)) {
                    HashMap<String, Object> mapFromJson2 = HashonHelper.fromJson(strB);
                    if (mapFromJson2.containsKey("requestTimes")) {
                        Object obj = mapFromJson2.get("requestTimes");
                        if (((obj == null || !(obj instanceof Long)) ? (obj == null || !(obj instanceof Integer)) ? 0L : ((Integer) obj).intValue() : ((Long) obj).longValue()) + 86400000 > System.currentTimeMillis() && b().a(mapFromJson2) && ab.a().b("use_config", true)) {
                            com.mob.mcl.d.b.a().b("TP cf cc : " + strB);
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                com.mob.mcl.d.b.a().b(th.getMessage());
            }
            try {
                HashMap map = (HashMap) com.mob.commons.b.a("sti", (Object) null);
                if (map == null || map.isEmpty()) {
                    NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                    networkTimeOut.readTimout = 10000;
                    networkTimeOut.connectionTimeout = 5000;
                    HashMap<String, Object> map2 = new HashMap<>();
                    map2.put("appkey", this.r);
                    map2.put("pushId", i());
                    map2.put("products", j());
                    String str = i.a().a("tcig") + "/tcp/config/init";
                    String strHttpPostNew = this.o.httpPostNew(str, map2, null, networkTimeOut);
                    com.mob.mcl.d.b.a().b("TP cf url : " + str + " -> rp : " + strHttpPostNew);
                    mapFromJson = HashonHelper.fromJson(strHttpPostNew);
                } else {
                    mapFromJson = new HashMap<>();
                    mapFromJson.put("code", 200);
                    mapFromJson.put("data", map);
                }
                mapFromJson.put("requestTimes", Long.valueOf(System.currentTimeMillis()));
                if (b().a(mapFromJson)) {
                    ab.a().a("use_config", true);
                    ab.a().a("tcp_config", HashonHelper.fromHashMap(mapFromJson));
                }
            } catch (Throwable th2) {
                com.mob.mcl.d.b.a().b(th2.getMessage());
            }
        }
    }

    public void g() {
        if (TextUtils.isEmpty(this.k) || this.l <= 0) {
            String strB = ab.a().b("suid", "");
            long jB = ab.a().b("create_suid_time", 0L);
            if (TextUtils.isEmpty(strB)) {
                strB = UUID.randomUUID().toString();
            }
            if (jB <= 0) {
                jB = System.currentTimeMillis();
            }
            a(strB, jB);
        }
    }

    public String h() {
        return String.format("%16s", Integer.valueOf(Math.abs(Arrays.hashCode(new Object[]{this.r, i()})))).replaceAll(" ", "0").substring(0, 16);
    }

    public static h b() {
        if (n == null) {
            synchronized (h.class) {
                if (n == null) {
                    n = new h();
                }
            }
        }
        return n;
    }

    public boolean c() {
        f fVar = this.q;
        return (fVar == null || !fVar.b() || this.f13604c.get() == 0) ? false : true;
    }

    private void c(final com.mob.tools.utils.e<String> eVar) {
        final HashMap map = new HashMap();
        map.put("appkey", this.r);
        map.put("apppkg", this.t.getPackageName());
        map.put("plat", 1);
        map.put("pushId", i());
        map.put("guardId", this.k);
        try {
            DH.requester(this.t).getMpfo(this.t.getPackageName(), 128).request(new DH.DHResponder() { // from class: com.mob.mcl.c.h.8
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    ApplicationInfo applicationInfoA;
                    Bundle bundle;
                    Object obj;
                    Object mpfo = dHResponse.getMpfo(new int[0]);
                    if (mpfo != null && (applicationInfoA = com.mob.tools.c.a(mpfo, h.this.t.getPackageName())) != null && (bundle = applicationInfoA.metaData) != null && !bundle.isEmpty() && (obj = bundle.get("mob_id_ver")) != null) {
                        map.put("version", String.valueOf(obj));
                    }
                    HashonHelper unused = h.this.p;
                    String strFromHashMap = HashonHelper.fromHashMap(map);
                    com.mob.tools.utils.e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a(strFromHashMap);
                    }
                }
            });
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            String strFromHashMap = HashonHelper.fromHashMap(map);
            if (eVar != null) {
                eVar.a(strFromHashMap);
            }
        }
    }

    public boolean a() {
        return (this.g && this.h && !this.w) ? false : true;
    }

    public void a(OnIdChangeListener onIdChangeListener) {
        this.y = onIdChangeListener;
    }

    public void a(String str) {
        this.x.b(str);
    }

    public void a(MobMCL.ELPMessageListener eLPMessageListener) {
        this.u = eLPMessageListener;
    }

    private void b(long j, boolean z) {
        if (this.q != null) {
            try {
                String strB = b(this.f13604c.get());
                HashMap map = new HashMap();
                map.put("repeat", Boolean.valueOf(z));
                String strFromHashMap = HashonHelper.fromHashMap(map);
                e eVar = new e(1007, c(strB, strFromHashMap));
                eVar.f13596c = j;
                this.q.a(eVar);
                com.mob.mcl.d.b.a().b("TP sd ty = " + eVar.f13595b + " , u = " + j + " bo : " + strFromHashMap);
            } catch (Throwable th) {
                com.mob.mcl.d.b.a().a(th);
            }
        }
    }

    public void a(int i, BusinessMessageListener businessMessageListener) {
        HashSet<BusinessMessageListener> hashSet;
        Iterator<Map<String, Object>> it;
        try {
            com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: bisType = " + i + ", listener = " + businessMessageListener);
            Integer numValueOf = Integer.valueOf(i);
            if (businessMessageListener == null) {
                com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: remove key = " + numValueOf);
                this.v.remove(numValueOf);
                return;
            }
            if (this.v.containsKey(numValueOf)) {
                hashSet = this.v.get(numValueOf);
            } else {
                hashSet = new HashSet<>();
                this.v.put(numValueOf, hashSet);
            }
            HashSet<BusinessMessageListener> hashSet2 = hashSet;
            hashSet2.add(businessMessageListener);
            if (g.a().b()) {
                com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: has cached msg");
                List<Map<String, Object>> listC = g.a().c();
                ArrayList<Map<String, Object>> arrayList = new ArrayList();
                Iterator<Map<String, Object>> it2 = listC.iterator();
                while (it2.hasNext()) {
                    Map<String, Object> next = it2.next();
                    Object obj = next.get("bisType");
                    int iIntValue = obj != null ? ((Integer) obj).intValue() : 0;
                    final String str = (String) next.get("workId");
                    final String str2 = (String) next.get(BodyData.TYPE_JSON);
                    com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: cachedBisType = " + iIntValue + ", target bisType = " + numValueOf);
                    if (iIntValue == numValueOf.intValue()) {
                        for (final BusinessMessageListener businessMessageListener2 : hashSet2) {
                            final int i2 = iIntValue;
                            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.mcl.c.h.1
                                @Override // android.os.Handler.Callback
                                public boolean handleMessage(Message message) {
                                    if (businessMessageListener2 == null) {
                                        return false;
                                    }
                                    com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: callback to messageReceived. bisType: " + i2 + ", workId: " + str + ", msg: " + str2);
                                    businessMessageListener2.messageReceived(i2, str, str2);
                                    return false;
                                }
                            });
                            it2 = it2;
                        }
                        it = it2;
                        com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: mark msg to rm. msg = " + next);
                        arrayList.add(next);
                    } else {
                        it = it2;
                    }
                    it2 = it;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                for (Map<String, Object> map : arrayList) {
                    com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: rm msg = " + map);
                    g.a().b(map);
                }
                return;
            }
            com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: no cached msg");
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: error");
            com.mob.mcl.d.b.a().a(th);
        }
    }

    private String c(String str, String str2) throws Throwable {
        return Base64.encodeToString(Data.AES128Encode(str, str2), 2);
    }

    public void b(final BusinessCallBack<Boolean> businessCallBack) {
        final boolean zC = c();
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.mcl.c.h.6
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                BusinessCallBack businessCallBack2 = businessCallBack;
                if (businessCallBack2 == null) {
                    return false;
                }
                businessCallBack2.callback(Boolean.valueOf(zC));
                return false;
            }
        });
    }

    public void b(final com.mob.tools.utils.e<Boolean> eVar) {
        c(new com.mob.tools.utils.e<String>() { // from class: com.mob.mcl.c.h.9
            @Override // com.mob.tools.utils.e
            public void a(String str) {
                if (h.this.a(1003, str) != null) {
                    com.mob.tools.utils.e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                com.mob.tools.utils.e eVar3 = eVar;
                if (eVar3 != null) {
                    eVar3.a(Boolean.FALSE);
                }
            }
        });
    }

    private String b(long j) {
        return String.format("%16s", Integer.valueOf(Math.abs(Arrays.hashCode(new long[]{j})))).replaceAll(" ", "0").substring(0, 16);
    }

    private HashMap<String, Object> b(HashMap<String, Object> map) {
        return (a(map, "code", 0) == 200 && map.containsKey("data")) ? (HashMap) map.get("data") : new HashMap<>();
    }

    private HashMap<String, Object> b(String str) {
        HashMap<String, Object> map = new HashMap<>();
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("{")) {
                com.mob.mcl.d.b.a().b(str);
                return b(HashonHelper.fromJson(str));
            }
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
        }
        return map;
    }

    public void b(String str, String str2) {
        try {
            NetworkHelper networkHelper = new NetworkHelper();
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.connectionTimeout = 2000;
            networkTimeOut.readTimout = 5000;
            HashMap<String, Object> map = new HashMap<>();
            map.put("appkey", u.a());
            map.put("pkg", DH.SyncMtd.getPackageName());
            map.put("duidOld", str2);
            map.put("duidNew", str);
            map.put("appVer", DH.SyncMtd.getAppVersionName());
            map.put("plat", Integer.valueOf(DH.SyncMtd.getPlatformCode()));
            String str3 = i.a().a("tcig") + "/tcp/push/pbsd";
            com.mob.mcl.d.b.a().b("[Request]TP url = " + str3 + "\nheaders = " + ((Object) null) + "\nvalues = " + map);
            String strHttpPostNew = networkHelper.httpPostNew(str3, map, null, networkTimeOut);
            com.mob.mcl.d.b.a().b("[Response]TP url = " + str3 + "\nresp = " + strHttpPostNew);
            HashMap mapFromJson = HashonHelper.fromJson(strHttpPostNew);
            if (mapFromJson != null && !mapFromJson.isEmpty() && !"200".equals(String.valueOf(mapFromJson.get("code")))) {
                throw new Throwable("Req failed: " + strHttpPostNew);
            }
            this.z = 1;
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            if (this.z < 3) {
                try {
                    Thread.sleep(r2 * 1000);
                } catch (InterruptedException unused) {
                    com.mob.mcl.d.b.a().a(th);
                }
                this.z++;
                b(str, str2);
                return;
            }
            this.z = 1;
        }
    }

    public void a(Context context, String str, String str2) {
        this.t = context;
        this.r = str;
        if (!TextUtils.isEmpty(str2)) {
            this.s = str2;
        }
        g();
        ActivityTracker.getInstance(context).addTracker(com.mob.mcl.a.a(new a.C0504a() { // from class: com.mob.mcl.c.h.4
            @Override // com.mob.mcl.a.C0504a
            public void a() {
                h.this.k();
            }

            @Override // com.mob.mcl.a.C0504a
            public void b() {
                h.this.k();
            }
        }));
        this.x.a();
    }

    public HashMap<String, Object> a(String str, String str2, int i) throws Throwable {
        if (this.q == null) {
            return null;
        }
        com.mob.mcl.d.b.a().b("TP rg main = " + str + " , bo = " + str2 + " , out = " + i);
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        this.q.a(new InetSocketAddress(strArrSplit[0], Integer.parseInt(strArrSplit[1])), true, true, 5000);
        this.f13604c.set(0L);
        e eVar = new e(1001, c(this.f13603b, str2));
        eVar.f13596c = this.f13602a;
        e eVar2 = this.q.a(eVar).get((long) i, TimeUnit.MILLISECONDS);
        if (eVar2 != null && eVar2.f13595b == 1000) {
            String strA = a(this.f13603b, eVar2.d);
            eVar2.d = strA;
            return b(strA);
        }
        com.mob.mcl.d.b.a().b("TP rp : " + eVar2);
        return null;
    }

    public HashMap<String, Object> a(int i, String str) {
        return a(i, 10000, str);
    }

    public void b(TcpStatusListener tcpStatusListener) {
        if (this.B == tcpStatusListener) {
            this.B = null;
        }
    }

    public HashMap<String, Object> a(int i, int i2, String str) {
        e eVar;
        if (this.q == null) {
            return null;
        }
        try {
            String strB = b(this.f13604c.get());
            com.mob.mcl.d.b.a().b("TP sd ty = " + i + " , bo = " + str + " , out = " + i2);
            if (TextUtils.isEmpty(str)) {
                eVar = new e(i);
            } else {
                eVar = new e(i, c(strB, str));
            }
            c cVarA = this.q.a(eVar);
            if (cVarA != null) {
                e eVar2 = cVarA.get(i2, TimeUnit.MILLISECONDS);
                if (eVar2 != null && eVar2.f13595b == 1000) {
                    String strA = a(strB, eVar2.d);
                    eVar2.d = strA;
                    return b(strA);
                }
                com.mob.mcl.d.b.a().b("TP rp : " + eVar2);
                return null;
            }
            com.mob.mcl.d.b.a().b("TP rp : null");
            return null;
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            return null;
        }
    }

    public void b(TcpStatus tcpStatus) {
        TcpStatusListener tcpStatusListener = this.B;
        if (tcpStatusListener != null) {
            TcpStatus tcpStatus2 = this.C;
            if (tcpStatus2 != null) {
                tcpStatus = tcpStatus2;
            }
            tcpStatusListener.onStatus(tcpStatus);
            this.C = null;
        }
    }

    private void a(long j, boolean z) {
        if (this.q != null) {
            try {
                String strB = b(this.f13604c.get());
                HashMap map = new HashMap();
                map.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, Boolean.valueOf(z));
                String strFromHashMap = HashonHelper.fromHashMap(map);
                e eVar = new e(1006, c(strB, strFromHashMap));
                com.mob.mcl.d.b.a().b("TP sd ty = " + eVar.f13595b + " , u = " + j + " bo : " + strFromHashMap);
                eVar.f13596c = j;
                this.q.a(eVar);
            } catch (Throwable th) {
                com.mob.mcl.d.b.a().a(th);
            }
        }
    }

    private c a(long j) {
        if (this.q == null) {
            return null;
        }
        try {
            e eVar = new e(1005);
            eVar.f13596c = j;
            c cVarA = this.q.a(eVar);
            com.mob.mcl.d.b.a().b("TP sd ty = " + eVar.f13595b + " , u = " + j + " bo : " + eVar.d);
            return cVarA;
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            return null;
        }
    }

    public boolean a(int i, int i2) {
        if (i2 >= 4) {
            return false;
        }
        if (a(1002, i, (String) null) != null) {
            return true;
        }
        if (i2 != 0 && i2 != 1) {
            a(3000, i2 + 1);
            return false;
        }
        a(1000, i2 + 1);
        return false;
    }

    public void a(BusinessCallBack<Boolean> businessCallBack) {
        boolean zC = c();
        if (businessCallBack != null) {
            businessCallBack.callback(Boolean.valueOf(zC));
        }
        if (zC) {
            return;
        }
        com.mob.mcl.b.a.f13554a.execute(new Runnable() { // from class: com.mob.mcl.c.h.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!h.b().d()) {
                        h.b().f();
                    }
                    h.this.a(new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mcl.c.h.5.1
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                        }
                    });
                } catch (Throwable unused) {
                }
            }
        });
    }

    private boolean a(HashMap<String, Object> map) {
        try {
            this.m = false;
            HashMap<String, Object> mapB = b(map);
            if (mapB.containsKey("domains") && mapB.containsKey("uniqueId") && mapB.containsKey("uniqueKey")) {
                this.d = (ArrayList) mapB.get("domains");
                this.f13602a = ((Long) mapB.get("uniqueId")).longValue();
                this.f13603b = (String) mapB.get("uniqueKey");
                this.e = a(mapB, "tick", this.e);
                this.g = a(mapB, "globalSwitch", 0) == 1;
                this.h = a(mapB, "connectSwitch", 0) == 1;
                this.i = a(mapB, "forwardSwitch", 0) == 1;
                this.j = a(mapB, "bindRequestSwitch", 0) == 1;
                this.f = a(mapB, "wr", this.f);
                if (mapB.containsKey("determineDomain")) {
                    String str = (String) mapB.get("determineDomain");
                    if (!TextUtils.isEmpty(str)) {
                        if (this.d == null) {
                            this.d = new ArrayList<>();
                        }
                        this.d.remove(str);
                        this.d.add(0, str);
                    }
                }
                ArrayList<String> arrayList = this.d;
                if (arrayList != null && arrayList.size() > 0) {
                    if (!TextUtils.isEmpty(this.f13603b)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
        }
        return false;
    }

    public void a(com.mob.tools.utils.e<Boolean> eVar) {
        a(5000, eVar);
    }

    public synchronized void a(final int i, final com.mob.tools.utils.e<Boolean> eVar) {
        if (d()) {
            c(new com.mob.tools.utils.e<String>() { // from class: com.mob.mcl.c.h.7
                @Override // com.mob.tools.utils.e
                public void a(String str) {
                    h hVar = h.this;
                    boolean zA = hVar.a(hVar.m, hVar.d.get(0), 0, str, i);
                    com.mob.tools.utils.e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a(Boolean.valueOf(zA));
                    }
                }
            });
        } else {
            b().a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + this.g + ", connect: " + this.h + ", forceClose:" + this.w + ")"));
            if (eVar != null) {
                eVar.a(Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean a(boolean z, String str, int i, String str2, int i2) {
        String message;
        try {
            if (i < this.d.size() && i < 3) {
                com.mob.mcl.d.b.a().b("TP rg domain : " + str + " count : " + i);
                try {
                    HashMap<String, Object> mapA = a(str, str2, i2);
                    if (mapA != null && mapA.containsKey("type")) {
                        int iIntValue = ((Integer) mapA.get("type")).intValue();
                        if (iIntValue == 1 && mapA.containsKey("token")) {
                            this.f13604c.set(((Long) mapA.get("token")).longValue());
                            b.a().b();
                            com.mob.mcl.d.b.a().a("TP register success");
                            m();
                            b().a(TcpStatus.obtain(10));
                            return true;
                        }
                        if (iIntValue == 2 && mapA.containsKey(DispatchConstants.DOMAIN)) {
                            String str3 = (String) mapA.get(DispatchConstants.DOMAIN);
                            if (!TextUtils.isEmpty(str3)) {
                                return a(true, str3, 2, str2, i2);
                            }
                        } else if (iIntValue == 3) {
                            this.w = true;
                            this.q.a();
                            m();
                            b().a(TcpStatus.obtain(24).setDetailedMsg("Connection out of limit"));
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    com.mob.mcl.d.b.a().b("TP register exp : " + th.getMessage());
                }
                int i3 = i + 1;
                if (i3 < this.d.size() && !z) {
                    return a(false, this.d.get(i3), i3, str2, i2);
                }
            }
            message = null;
            ab.a().a("tcp_config", (String) null);
            this.d = null;
        } catch (Throwable th2) {
            message = th2.getMessage();
            com.mob.mcl.d.b.a().a(th2);
        }
        m();
        b().a(TcpStatus.obtain(24).setDetailedMsg("Exception: " + message));
        return false;
    }

    public synchronized void a(String str, long j) {
        if (this.y != null && !String.valueOf(this.k).equals(str)) {
            this.y.onChanged(this.k, str);
        }
        this.k = str;
        this.l = j;
        ab.a().a("suid", this.k);
        ab.a().a("create_suid_time", this.l);
    }

    @Override // com.mob.mcl.c.d
    public void a(a aVar, e eVar) {
        try {
            if (TextUtils.isEmpty(eVar.d)) {
                return;
            }
            if (this.f13604c.get() == 0) {
                com.mob.mcl.d.b.a().b("TP received push msg, but send token is 0");
                return;
            }
            String strA = a(b(this.f13604c.get()), eVar.d);
            eVar.d = strA;
            int i = eVar.f13595b;
            if (i == 9001) {
                com.mob.mcl.d.b.a().b("TP msg push msgType: " + eVar.f13595b + " body = " + eVar.d);
                c cVarA = a(eVar.f13596c);
                HashMap<String, Object> mapB = b(eVar.d);
                if (mapB.containsKey("data")) {
                    int iA = a(mapB, FileAttachment.KEY_EXPIRE, 0);
                    String str = (String) mapB.get("workId");
                    String str2 = (String) mapB.get("data");
                    boolean z = a(mapB, "needRepeat", 0) == 1;
                    int iA2 = a(mapB, "type", 0);
                    if (iA2 != 1 && iA2 != 2) {
                        boolean zA = a(eVar.f13596c, str, iA, iA2, str2, cVarA);
                        if (z) {
                            b(eVar.f13596c, zA);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("data", str2);
                    bundle.putInt(FileAttachment.KEY_EXPIRE, iA);
                    bundle.putString("workId", str);
                    bundle.putLong("uniqueId", eVar.f13596c);
                    bundle.putInt("msgType", iA2);
                    boolean z2 = a(bundle) == 1;
                    if (z) {
                        b(eVar.f13596c, z2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 9002) {
                final String str3 = (String) b(strA).get(DispatchConstants.DOMAIN);
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                this.m = true;
                c(new com.mob.tools.utils.e<String>() { // from class: com.mob.mcl.c.h.10
                    @Override // com.mob.tools.utils.e
                    public void a(String str4) {
                        h.this.a(true, str3, 2, str4, 5000);
                    }
                });
                return;
            }
            if (i == 9004) {
                com.mob.mcl.d.b.a().b("TP mg ty: " + eVar.f13595b + " bo = " + eVar.d);
                a(eVar.f13596c);
                HashMap<String, Object> mapB2 = b(eVar.d);
                if (mapB2.containsKey("data") && mapB2.containsKey("targetPackage")) {
                    String str4 = (String) mapB2.get("targetPackage");
                    String str5 = (String) mapB2.get("data");
                    int iA3 = a(mapB2, "logicTimeout", 1000);
                    if (TextUtils.isEmpty(str5) || TextUtils.isEmpty(str4)) {
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("data", str5);
                    bundle2.putLong("uniqueId", eVar.f13596c);
                    com.mob.apc.a aVarA = com.mob.mcl.a.a.a().a(9004, bundle2, str4, iA3);
                    if (aVarA != null && aVarA.e != null) {
                        a(eVar.f13596c, true);
                    } else {
                        com.mob.mcl.d.b.a().b("TP apc fw rp mg is null");
                        a(eVar.f13596c, false);
                    }
                }
            }
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
        }
    }

    public int a(Bundle bundle) {
        if (this.u == null) {
            return -1;
        }
        if (a(bundle.getString("workId"), bundle.getInt(FileAttachment.KEY_EXPIRE))) {
            return 1;
        }
        return this.u.messageReceived(bundle) ? 1 : 0;
    }

    private synchronized boolean a(String str, int i) {
        if (i != 0) {
            if (!TextUtils.isEmpty(str)) {
                if (System.currentTimeMillis() <= this.x.a(str)) {
                    return true;
                }
                this.x.a(str, System.currentTimeMillis() + ((long) (i * 1000)));
            }
        }
        return false;
    }

    public boolean a(long j, String str, int i, int i2, String str2) {
        try {
            if (a(str, i)) {
                return true;
            }
            a(j, str, i2, str2);
            return false;
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            return false;
        }
    }

    public boolean a(final long j, final String str, int i, final int i2, final String str2, final c cVar) {
        try {
            if (a(str, i)) {
                return true;
            }
            z.f13535c.execute(new com.mob.tools.utils.i() { // from class: com.mob.mcl.c.h.11
                @Override // com.mob.tools.utils.i
                protected void a() throws Throwable {
                    e eVar;
                    int i3;
                    c cVar2 = cVar;
                    if (cVar2 != null) {
                        try {
                            eVar = cVar2.get(h.this.f, TimeUnit.MILLISECONDS);
                        } catch (Throwable th) {
                            com.mob.mcl.d.b.a().a(th);
                            eVar = null;
                        }
                        if (eVar == null || eVar.f13595b != 1000) {
                            com.mob.mcl.d.b.a().b("TP rp : " + eVar);
                            i3 = 0;
                        } else {
                            com.mob.mcl.d.b.a().b("TP rp acked: ");
                            i3 = 1;
                        }
                    } else {
                        i3 = 0;
                    }
                    h.this.a(j, str, i2, str2, i3);
                }
            });
            return false;
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            return false;
        }
    }

    private void a(long j, String str, int i, String str2) {
        a(j, str, i, str2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, final String str, int i, String str2, final int i2) {
        try {
            HashMap mapFromJson = HashonHelper.fromJson(str2);
            mapFromJson.put("uniqueId", Long.valueOf(j));
            final String strFromHashMap = HashonHelper.fromHashMap(mapFromJson);
            final Integer numValueOf = Integer.valueOf(i);
            if (this.v.containsKey(numValueOf)) {
                com.mob.mcl.d.b.a().b("[dealBusinessMsg]TP Biz msg listener detected, callback directly. bisType: " + numValueOf);
                for (final BusinessMessageListener businessMessageListener : this.v.get(numValueOf)) {
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.mcl.c.h.2
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            BusinessMessageListener businessMessageListener2 = businessMessageListener;
                            if (businessMessageListener2 == null) {
                                return false;
                            }
                            if (businessMessageListener2 instanceof BusinessMessageCallback) {
                                com.mob.mcl.d.b.a().b("[dealBusinessMsg]TP callback to messageReceived with st. bisType: " + numValueOf + ", workId: " + str + ", msg: " + strFromHashMap);
                                ((BusinessMessageCallback) businessMessageListener).messageReceived(i2, numValueOf.intValue(), str, strFromHashMap);
                                return false;
                            }
                            com.mob.mcl.d.b.a().b("[dealBusinessMsg]TP callback to messageReceived. bisType: " + numValueOf + ", workId: " + str + ", msg: " + strFromHashMap);
                            businessMessageListener.messageReceived(numValueOf.intValue(), str, strFromHashMap);
                            return false;
                        }
                    });
                }
                return;
            }
            com.mob.mcl.d.b.a().b("[dealBusinessMsg]TP No biz msg listener detected, cache msg. bisType: " + numValueOf);
            HashMap map = new HashMap();
            map.put("bisType", numValueOf);
            map.put("workId", str);
            map.put(BodyData.TYPE_JSON, strFromHashMap);
            g.a().a(map);
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
        }
    }

    @Override // com.mob.mcl.c.d
    public void a(a aVar, Throwable th) {
        com.mob.mcl.d.b bVarA = com.mob.mcl.d.b.a();
        StringBuilder sb = new StringBuilder();
        sb.append("TP exceptionCaught : ");
        sb.append(th != null ? th.getMessage() : "");
        bVarA.b(sb.toString());
    }

    @Override // com.mob.mcl.c.d
    public void a(a aVar) {
        com.mob.mcl.d.b.a().b("TP sessionOpened");
    }

    @Override // com.mob.mcl.c.d
    public void a(a aVar, boolean z) {
        com.mob.mcl.d.b.a().b("TP sessionClosed " + z);
        b.a().c();
        if (z) {
            l();
        }
    }

    public String a(String str, String str2) throws Throwable {
        return Data.AES128Decode(str, Base64.decode(str2, 2));
    }

    public static int a(HashMap<String, Object> map, String str, int i) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return i;
    }

    public void a(TcpStatusListener tcpStatusListener) {
        this.B = tcpStatusListener;
    }

    public void a(TcpStatus tcpStatus) {
        this.C = tcpStatus;
    }
}
