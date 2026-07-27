package com.mob.commons.a;

import android.os.Handler;
import android.os.Message;
import com.mob.MobSDK;
import com.mob.commons.MobProduct;
import com.mob.commons.aa;
import com.mob.commons.u;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MDP;
import com.mob.tools.MobLog;
import com.mob.tools.b.h;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.ResHelper;
import com.mob.tools.utils.UIHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements Runnable {
    private static final WeakHashMap<String, Object> k = new WeakHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f13251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Object f13252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f13253c;
    private final String d;
    private final long e;
    private final long f;
    private volatile long g;
    private final int h;
    private int i;
    private boolean j;
    private long l;

    protected c(String str, String str2, long j) {
        this(str, 0L, str2, 0L, j);
    }

    private void m() {
        int i;
        if (this.j || (i = this.f13251a) < 0) {
            return;
        }
        this.f13251a = i + 1;
    }

    public c a(boolean z) {
        this.j = z;
        if (z) {
            this.l = 0L;
        }
        return this;
    }

    protected abstract void a() throws Throwable;

    public c b(boolean z) {
        this.f13251a = z ? 0 : -1;
        return this;
    }

    protected void c() {
    }

    public String d() {
        return this.f13253c;
    }

    protected boolean e() {
        return ((Long) com.mob.commons.b.a(this.f13253c, Long.valueOf(this.e))).longValue() != 0 && f();
    }

    protected final boolean f() {
        if ("bs,l,ol,wi,wl,ext,aa,".contains(this.f13253c + Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            return com.mob.commons.j.a().b();
        }
        return true;
    }

    protected boolean g() {
        return this.f13251a == 0;
    }

    public boolean h() {
        if (!e()) {
            return false;
        }
        z.f13535c.execute(this);
        return true;
    }

    protected boolean i() {
        boolean zA = com.mob.commons.b.a();
        boolean zB = com.mob.commons.b.b();
        if (!zA || !zB) {
            MobLog.getInstance().d("slt: " + d() + ", to: " + zA + ", conn: " + zB, new Object[0]);
            return false;
        }
        boolean zE = e();
        MobLog.getInstance().d("slt : " + getClass().getSimpleName() + ", to: " + zA + ", conn: " + zB + ", " + this.f13253c + ": " + zE + ", key: " + a(this.f13253c, 0) + ", gp: " + l() + " , oce " + this.j + " , tt " + this.f13251a, new Object[0]);
        return zE;
    }

    public long j() {
        return this.g;
    }

    public int k() {
        return this.h;
    }

    protected long l() {
        try {
            String str = this.d;
            if (str != null) {
                return Long.parseLong(String.valueOf(com.mob.commons.b.a(str, Long.valueOf(this.f))));
            }
            return 0L;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return 0L;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.l > 0) {
            l.a().a(this.l, this, this.i);
            this.l = 0L;
            return;
        }
        try {
            if (g()) {
                c();
            }
            if (i()) {
                a();
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    protected c(String str, long j, String str2, long j2, long j3) {
        this.f13251a = 0;
        this.i = 0;
        this.j = false;
        this.f13253c = str;
        this.d = str2;
        this.e = j;
        this.f = j2;
        this.h = getClass().hashCode();
        this.l = j3;
        this.g = System.currentTimeMillis();
    }

    protected void b() {
        long jL = l();
        if (jL > 0) {
            a(jL);
        } else {
            this.j = true;
        }
    }

    public c a(Object obj) {
        this.f13252b = obj;
        return this;
    }

    protected void a(int i) {
        this.i = i;
    }

    public <T> T a(String str, T t) {
        return (T) com.mob.commons.b.a(str, t);
    }

    protected TreeMap<String, Object> b(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            TreeMap<String, Object> treeMap = new TreeMap<>();
            h.a aVar = new h.a(obj);
            treeMap.put("ltdmt", Double.valueOf(aVar.b()));
            treeMap.put("lndmt", Double.valueOf(aVar.c()));
            return treeMap;
        } catch (Throwable unused) {
            return null;
        }
    }

    protected c a(long j) {
        if (j > 0) {
            this.g = System.currentTimeMillis() + (j * 1000);
        } else {
            this.g = -1L;
        }
        return this;
    }

    protected void a(final com.mob.tools.utils.e<HashMap<String, Object>> eVar) {
        if (((Integer) a(com.mob.commons.l.a("002XfmVi"), 0)).intValue() == 1) {
            DH.requester(MobSDK.getContext()).getPosCommForce(0, 0, true, false).request(new DH.DHResponder() { // from class: com.mob.commons.a.c.1
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    List<HashMap<String, Object>> listA = c.this.a(dHResponse.getPosCommForce(new int[0]));
                    if (listA == null || listA.isEmpty()) {
                        eVar.a(null);
                    } else {
                        eVar.a(listA.get(listA.size() - 1));
                    }
                }
            });
        } else {
            eVar.a(null);
        }
    }

    protected void a(long j, String str, Object obj) {
        a(j, str, obj, false);
    }

    protected void a(long j, String str, Object obj, boolean z) {
        a(j, str, obj, null, z);
    }

    protected void a(long j, String str, Object obj, HashMap<String, Object> map, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        final long j2 = j > 0 ? (j * 1000) + jCurrentTimeMillis : jCurrentTimeMillis;
        final HashMap<String, Object> map2 = new HashMap<>();
        map2.put(com.mob.commons.l.a("004kGgeNlh"), str);
        map2.put(com.mob.commons.l.a("004i4fkhkLk"), obj);
        map2.put(com.mob.commons.l.a("008]fe<fkhkRfkfhZh"), Long.valueOf(jCurrentTimeMillis));
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        if (z) {
            a(new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.commons.a.c.2
                @Override // com.mob.tools.utils.e
                public void a(HashMap<String, Object> map3) {
                    map2.put(com.mob.commons.l.a("002ei"), map3);
                    c.this.a(map3, map2);
                    com.mob.commons.c.a().a(j2, map2);
                }
            });
        } else {
            com.mob.commons.c.a().a(j2, map2);
        }
    }

    protected void a(HashMap<String, Object> map, final HashMap<String, Object> map2) {
        if (map == null || v.a(((Long) ResHelper.forceCast(map.get(com.mob.commons.f.f13432a), Long.valueOf(System.currentTimeMillis()))).longValue(), System.currentTimeMillis())) {
            return;
        }
        DH.requester(MobSDK.getContext()).getPosCommForce(0, 15, false, true).request(new DH.DHResponder() { // from class: com.mob.commons.a.c.3
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty()) {
                    return;
                }
                HashMap<String, Object> map3 = c.this.a(dHResponse.getPosCommForce(new int[0])).get(r3.size() - 1);
                map3.put("pt", 2);
                map2.put("nl", map3);
            }
        });
    }

    protected void a(String str, HashMap<String, Object> map) {
        a(str, map, false);
    }

    protected void a(String str, HashMap<String, Object> map, boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final HashMap<String, Object> map2 = new HashMap<>();
        map2.put(com.mob.commons.l.a("004k0ge[lh"), str);
        if (map != null) {
            map2.put(com.mob.commons.l.a("004VfeIfkf"), map);
        }
        map2.put(com.mob.commons.l.a("008Ffe=fkhk=fkfh$h"), Long.valueOf(jCurrentTimeMillis));
        if (z) {
            a(new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.commons.a.c.4
                @Override // com.mob.tools.utils.e
                public void a(HashMap<String, Object> map3) {
                    map2.put(com.mob.commons.l.a("002ei"), map3);
                    c.this.a(map3, map2);
                    com.mob.commons.c.a().a(jCurrentTimeMillis, map2);
                }
            });
        } else {
            com.mob.commons.c.a().a(jCurrentTimeMillis, map2);
        }
    }

    protected List<HashMap<String, Object>> a(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h.a aVar = new h.a(it.next());
            try {
                HashMap map = new HashMap();
                map.put("accmt", Float.valueOf(aVar.a()));
                if (aVar.i()) {
                    map.put("vacmt", Float.valueOf(aVar.j()));
                }
                map.put("ltdmt", Double.valueOf(aVar.b()));
                map.put("lndmt", Double.valueOf(aVar.c()));
                map.put(com.mob.commons.f.f13432a, Long.valueOf(aVar.d()));
                map.put("prvmt", aVar.e());
                map.put("atdmt", Double.valueOf(aVar.f()));
                map.put("brmt", Float.valueOf(aVar.g()));
                map.put("spmt", Float.valueOf(aVar.h()));
                arrayList.add(map);
            } catch (Throwable th) {
                MobLog.getInstance().d("[cl] glfe " + th, new Object[0]);
            }
        }
        return arrayList;
    }

    public static void a(String str, File file, String str2, String str3) throws Throwable {
        Object objNewInstance;
        Object objInvokeInstanceMethod = ReflectHelper.invokeInstanceMethod(MobSDK.getContext(), com.mob.commons.l.a("014 glXhk9gf)if=hkhkhgfmSf;fe@hQfl"), new Object[0]);
        ReflectHelper.importClass(com.mob.commons.l.a("028Afe$fi'fffkgjfnhkgehk,kh]fhfnhn1hBgkgf5if[hkhkhgfm+f@feGh)fl"), com.mob.commons.l.a("028Afe$fi'fffkgjfnhkgehk,kh]fhfnhn1hBgkgf5if[hkhkhgfm+f@feGh)fl"));
        file.setReadOnly();
        File parentFile = file.getParentFile();
        WeakHashMap<String, Object> weakHashMap = k;
        synchronized (weakHashMap) {
            objNewInstance = weakHashMap.get(str);
            if (objNewInstance == null) {
                objNewInstance = ReflectHelper.newInstance(com.mob.commons.l.a("028%fe@fiGfffkgjfnhkgehkUkhYfhfnhnJh8gkgfUifRhkhkhgfmAf>fe.h'fl"), file.getAbsolutePath(), parentFile.getAbsolutePath(), parentFile.getAbsolutePath(), objInvokeInstanceMethod);
                weakHashMap.put(str, objNewInstance);
            }
        }
        ResHelper.deleteFileAndFolder(parentFile);
        String strA = com.mob.commons.e.a((MobProduct) null);
        final Object objInvokeInstanceMethod2 = ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeInstanceMethod(objNewInstance, com.mob.commons.l.a("009i:fm:fUfegf$ifDhkhk"), str2), com.mob.commons.l.a("009Ggl4hk?je^hkj@fmfe"), str3, String.class);
        HashMap map = new HashMap();
        map.put(com.mob.commons.l.a("004%fefifkfe"), strA);
        map.put(com.mob.commons.l.a("004(fhfmfkfe"), com.mob.tools.b.c.a(MobSDK.getContext()).d().ah());
        map.put(com.mob.commons.l.a("010Hhkfegjim0h%flhkfkfmVg"), Integer.valueOf(MobSDK.SDK_VERSION_CODE));
        map.put(com.mob.commons.l.a("006fll,ke0h%ge"), u.a());
        map.put(com.mob.commons.l.a("009fll0gnNheGfl$hk"), MobSDK.getAppSecret());
        map.put(com.mob.commons.l.a("006?fefmfh%fFfkMg"), MobSDK.getDomain().getDomain());
        map.put(com.mob.commons.l.a("010=ghfmflNeh9hm9kkl.hk"), Boolean.valueOf(MobSDK.checkForceHttps()));
        map.put(com.mob.commons.l.a("009CghfmflPehSggWlLffjj"), Boolean.valueOf(MobSDK.checkV6()));
        map.put(com.mob.commons.l.a("004hehRgk"), Long.valueOf(((Long) com.mob.commons.b.a(com.mob.commons.l.a("004heh0gk"), 5L)).longValue()));
        map.put(com.mob.commons.l.a("002e<fe"), (String) com.mob.commons.b.a(com.mob.commons.l.a("002e%fe"), com.mob.commons.l.a("006Mjgjgjhjhjhjh")));
        map.put("usridt", aa.d());
        map.put("mdp", MDP.class.getName());
        final String strFromHashMap = HashonHelper.fromHashMap(map);
        ReflectHelper.invokeInstanceMethod(objInvokeInstanceMethod2, com.mob.commons.l.a("013.hkHhkMhfPeehGhkhkfkhhKih"), Boolean.TRUE);
        com.mob.commons.h.a().a(15);
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.commons.a.c.5
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    com.mob.commons.h.a().a(16);
                    ReflectHelper.invokeInstanceMethod(objInvokeInstanceMethod2, com.mob.commons.l.a("006'fk<g0fffmgjDh"), null, new Object[]{strFromHashMap});
                    com.mob.commons.h.a().a(17);
                } catch (Throwable th) {
                    com.mob.commons.h.a().a(7, th);
                }
                return false;
            }
        });
    }

    protected static long a(String str, Long l) {
        Map map = (Map) com.mob.commons.b.a(com.mob.commons.l.a("005EhkOiNfk]k>hk"), (Object) null);
        if (map == null) {
            return 0L;
        }
        return ((Long) ResHelper.forceCast(map.get(str), l)).longValue();
    }
}
