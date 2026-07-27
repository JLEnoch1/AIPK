package com.mob.tools.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.GnssStatus;
import android.os.Build;
import android.os.Handler;
import com.mob.MobSDK;
import com.mob.commons.CSCenter;
import com.mob.commons.l;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"MissingPermission"})
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static f f14075a;
    private volatile Object d;
    private volatile Class<?> f;
    private long g;
    private a h;
    private volatile Object i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile List f14076b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile List f14077c = new ArrayList();
    private volatile Object e = f();

    public interface a {
        void a();
    }

    private f() {
    }

    private Object f() {
        HashMap map = new HashMap();
        final int iIdentityHashCode = System.identityHashCode(map);
        try {
            map.put(l.a("0178fm^g5hgfm'efkCfkfm$gLgfXjfg]glLh?fe"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.5
                @Override // com.mob.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    if (objArr != null) {
                        try {
                            if (objArr.length > 0) {
                                MobLog.getInstance().d("[212] oncge" + objArr[0], new Object[0]);
                                Object obj = objArr[0];
                                if (obj instanceof List) {
                                    f.this.f14077c.addAll((List) obj);
                                } else {
                                    f.this.f14077c.add(objArr[0]);
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                MobLog.getInstance().d(th);
                                synchronized (f.this) {
                                    notifyAll();
                                    return null;
                                }
                            } catch (Throwable th2) {
                                synchronized (f.this) {
                                    notifyAll();
                                    throw th2;
                                }
                            }
                        }
                    }
                    f.this.i();
                    synchronized (f.this) {
                        notifyAll();
                    }
                    return null;
                }
            });
            map.put("equals", new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.6
                @Override // com.mob.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    Object obj;
                    MobLog.getInstance().d("equals " + objArr, new Object[0]);
                    if (objArr == null || (obj = objArr[0]) == null) {
                        return Boolean.FALSE;
                    }
                    return Boolean.valueOf(obj.hashCode() == iIdentityHashCode);
                }
            });
            map.put(l.a("008jf*hk(jEgffmfeCh"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.7
                @Override // com.mob.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    MobLog.getInstance().d(l.a("008jfRhk%jFgffmfe,h"), new Object[0]);
                    return Integer.valueOf(iIdentityHashCode);
                }
            });
            return ReflectHelper.createProxy((Map<String, ReflectHelper.a<Object[], Object>>) map, (Class<?>[]) new Class[]{j()});
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private GnssStatus.Callback g() {
        if (Build.VERSION.SDK_INT >= 31) {
            return new GnssStatus.Callback() { // from class: com.mob.tools.utils.f.8
                @Override // android.location.GnssStatus.Callback
                public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                    super.onSatelliteStatusChanged(gnssStatus);
                    f.this.h();
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        try {
            a aVar = this.h;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th, "%s", "[cl]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.e != null) {
            ReflectHelper.invokeInstanceMethod(this.d, l.a("013]fl2hHfhfmff6hDgmIl3feUfkh(hk"), new Object[]{this.e}, new Class[]{j()}, null);
        }
    }

    private Class<?> j() {
        if (this.f == null) {
            try {
                this.f = Class.forName(l.a("033fg feflfmfkfefn1i:fm3efk^fkfm'gUfnhgfmQefk$fkfm gKhgfkhk5khgh6fl"));
            } catch (Throwable unused) {
            }
        }
        return this.f;
    }

    public static f a() {
        if (f14075a == null) {
            synchronized (f.class) {
                if (f14075a == null) {
                    f14075a = new f();
                }
            }
        }
        return f14075a;
    }

    private Object b(String str) {
        if (Build.VERSION.SDK_INT <= 25) {
            return com.mob.tools.b.e.a(MobSDK.getContext()).b(str);
        }
        try {
            return com.mob.tools.b.h.a(MobSDK.getContext(), str);
        } catch (Throwable unused) {
            return com.mob.tools.b.e.a(MobSDK.getContext()).b(str);
        }
    }

    private void d() {
        if (com.mob.commons.d.g()) {
            try {
                if (DH.SyncMtd.checkPermission(l.a("039fgGfeflfmfkfefnUlhPflfhfkhkhkfkfmNgOfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) {
                    if (this.d == null) {
                        this.d = DH.SyncMtd.getSystemServiceSafe(l.a("008iVfmLefkEfkfmTg"));
                    }
                    if (this.d == null) {
                        return;
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i < 31 && MobSDK.getContext().getApplicationInfo().targetSdkVersion < 31) {
                        com.mob.commons.a.l.a().b().post(new Runnable() { // from class: com.mob.tools.utils.f.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    ReflectHelper.invokeInstanceMethod(f.this.d, l.a("020f-fefekfUlJhkgnDkfk;fihkhgfkhk_khghAfl"), new Object[]{f.this.e()}, new Class[]{Class.forName(l.a("026fgIfeflfmfkfefnPi(fmPefkWfkfm.g%fnkfJl4hkgn2kfk;fihk") + "$" + l.a("008[hgfkhk9khgh[fl"))});
                                    MobLog.getInstance().d("[212] rg < 31", new Object[0]);
                                } catch (Throwable th) {
                                    MobLog.getInstance().d(th, "%s", "[cl]");
                                }
                            }
                        });
                    } else if (i >= 31) {
                        ReflectHelper.invokeInstanceMethod(this.d, l.a("0262flPh.glfkhk%kh flkf^g2hkhkgnHkfk@fihkgfRfii,hhKfeEgj"), new Object[]{g(), com.mob.commons.a.l.a().b()}, new Class[]{GnssStatus.Callback.class, Handler.class});
                        MobLog.getInstance().d("[212] rg >= 31", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th, "%s", "[212]");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object e() throws Throwable {
        HashMap map = new HashMap();
        final int iIdentityHashCode = System.identityHashCode(map);
        map.put(l.a("018QfmBg(kf>l hkgnWkfkLfihkgf$jfgOgl3h2fe"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.2
            @Override // com.mob.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                if (objArr == null || ((Integer) objArr[0]).intValue() != 4) {
                    return null;
                }
                f.this.h();
                return null;
            }
        });
        map.put("equals", new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.3
            @Override // com.mob.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                if (objArr != null) {
                    Object obj = objArr[0];
                    if (obj != null) {
                        return Boolean.valueOf(obj.hashCode() == iIdentityHashCode);
                    }
                }
                return Boolean.FALSE;
            }
        });
        map.put(l.a("008jf+hkEj_gffmfeRh"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.4
            @Override // com.mob.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                return Integer.valueOf(iIdentityHashCode);
            }
        });
        return ReflectHelper.createProxy((Map<String, ReflectHelper.a<Object[], Object>>) map, (Class<?>[]) new Class[]{Class.forName(l.a("026fg8feflfmfkfefnWi^fm5efkLfkfm)g1fnkfDlBhkgn_kfk*fihk") + "$" + l.a("008^hgfkhk'khghMfl"))});
    }

    public Object c() {
        return b(l.a("003WglSlPhk"));
    }

    private void b(Context context, String str, long j) {
        if (com.mob.commons.d.e()) {
            try {
                com.mob.tools.b.e.a(context).a(str, 1000L, 0.0f, this.e);
                wait(j);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
            i();
        }
    }

    public void a(a aVar) {
        this.h = aVar;
        d();
    }

    public List a(Context context, int i, int i2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (CSCenter.getInstance().isLocationDataEnable()) {
            arrayList.addAll(a(z2));
            if (arrayList.isEmpty()) {
                synchronized (f.class) {
                    arrayList.addAll(a(z2));
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(a(context, i, i2, z));
                    }
                }
            }
        } else {
            arrayList.add(CSCenter.getInstance().getLocation());
        }
        return arrayList;
    }

    public Object b() {
        return this.i;
    }

    private List a(Context context, int i, int i2, boolean z) {
        Object objB;
        Object objB2;
        ArrayList arrayList = new ArrayList();
        try {
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        if (DH.SyncMtd.checkPermission(l.a("039fgAfeflfmfkfefn-lh_flfhfkhkhkfkfm_g)fnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi")) || DH.SyncMtd.checkPermission(l.a("041fgLfeflfmfkfefn,lh*flfhfkhkhkfkfmDgNfnhfgfgfikgngnfjgfijhfilgnikfjhgijgfhfheggijgi"))) {
            if (this.d == null) {
                this.d = DH.SyncMtd.getSystemServiceSafe(l.a("008i-fm%efkOfkfmEg"));
            }
            if (this.d == null) {
                return null;
            }
            synchronized (this) {
                if (i != 0) {
                    try {
                        if (a(this.d, l.a("003Hgl6lQhk"))) {
                            a(context, l.a("003=gl;l$hk"), i * 1000);
                        }
                    } finally {
                    }
                }
                if ((i2 != 0) && a(this.d, l.a("007ghkYhifmflgj"))) {
                    a(context, l.a("007ghk(hifmflgj"), i2 * 1000);
                }
            }
            return arrayList;
        }
        if (this.f14077c.isEmpty() && z) {
            Object objB3 = b(l.a("003)gl2l+hk"));
            if (objB3 != null) {
                this.f14077c.add(objB3);
            }
            if (this.f14077c.isEmpty() && (objB2 = b(l.a("007ghkLhifmflgj"))) != null) {
                this.f14077c.add(objB2);
            }
            if (this.f14077c.isEmpty() && (objB = b("passive")) != null) {
                this.f14077c.add(objB);
            }
        }
        if (!this.f14077c.isEmpty()) {
            for (Object obj : this.f14077c) {
                if (obj != null) {
                    this.f14076b.add(ReflectHelper.newInstance(ReflectHelper.importClass(l.a("025fg1feflfmfkfefn'iTfm*efkZfkfm,g]fnhgfm,efk0fkfmCg")), obj));
                    arrayList.add(ReflectHelper.newInstance(ReflectHelper.importClass(l.a("025fgWfeflfmfkfefnWi fm+efk_fkfm?g<fnhgfm@efkPfkfm<g")), obj));
                }
            }
            this.g = System.currentTimeMillis();
            this.f14077c.clear();
        }
        return arrayList;
    }

    private void a(Context context, String str, long j) {
        if (Build.VERSION.SDK_INT <= 25) {
            b(context, str, j);
            return;
        }
        try {
            Object objA = com.mob.tools.b.h.a(context, str, j);
            if (objA != null) {
                this.f14077c.add(objA);
            }
        } catch (Throwable th) {
            MobLog.getInstance().d("[212] cur err " + th, new Object[0]);
            b(context, str, j);
        }
    }

    private boolean a(Object obj, String str) {
        return com.mob.commons.d.e() && ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(obj, l.a("017<fkhkinflfmfffkfeIhKflik6gf3hhLihKfe"), Boolean.FALSE, str)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047 A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #0 {all -> 0x004d, blocks: (B:4:0x0007, B:6:0x000f, B:8:0x001d, B:9:0x0023, B:11:0x0029, B:13:0x002f, B:14:0x0047), top: B:19:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List a(boolean r6) {
        /*
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r6 != 0) goto L47
            java.util.List r6 = r5.f14076b     // Catch: java.lang.Throwable -> L4d
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> L4d
            if (r6 != 0) goto L47
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L4d
            long r3 = r5.g     // Catch: java.lang.Throwable -> L4d
            long r1 = r1 - r3
            r3 = 180000(0x2bf20, double:8.8932E-319)
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 > 0) goto L47
            java.util.List r6 = r5.f14076b     // Catch: java.lang.Throwable -> L4d
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L4d
        L23:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto L55
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto L23
            java.lang.String r2 = "025fg)feflfmfkfefn8iBfmUefkTfkfmBg*fnhgfm;efk]fkfm!g"
            java.lang.String r2 = com.mob.commons.l.a(r2)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r2 = com.mob.tools.utils.ReflectHelper.importClass(r2)     // Catch: java.lang.Throwable -> L4d
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L4d
            r4 = 0
            r3[r4] = r1     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r1 = com.mob.tools.utils.ReflectHelper.newInstance(r2, r3)     // Catch: java.lang.Throwable -> L4d
            r0.add(r1)     // Catch: java.lang.Throwable -> L4d
            goto L23
        L47:
            java.util.List r6 = r5.f14076b     // Catch: java.lang.Throwable -> L4d
            r6.clear()     // Catch: java.lang.Throwable -> L4d
            goto L55
        L4d:
            r6 = move-exception
            com.mob.tools.log.NLog r1 = com.mob.tools.MobLog.getInstance()
            r1.d(r6)
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.tools.utils.f.a(boolean):java.util.List");
    }

    public void a(Object obj) {
        if (obj != null) {
            this.i = obj;
        }
    }

    public boolean a(String str) {
        return (l.a("003SglMl>hk").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("039fg*feflfmfkfefnTlh+flfhfkhkhkfkfm=gDfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || (l.a("007ghkVhifmflgj").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("039fgQfeflfmfkfefnZlhBflfhfkhkhkfkfm gWfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || ((l.a("007ghk(hifmflgj").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("041fgDfeflfmfkfefnSlhSflfhfkhkhkfkfm_gIfnhfgfgfikgngnfjgfijhfilgnikfjhgijgfhfheggijgi"))) || (("passive".equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("039fgEfeflfmfkfefn:lhHflfhfkhkhkfkfmSg:fnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || ("passive".equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("041fg'feflfmfkfefnWlhXflfhfkhkhkfkfm8gFfnhfgfgfikgngnfjgfijhfilgnikfjhgijgfhfheggijgi")))));
    }
}
