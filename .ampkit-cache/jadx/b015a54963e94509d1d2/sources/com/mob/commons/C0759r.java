package com.mob.commons;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: com.mob.commons.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C0759r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f13497a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String f13498b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile String f13499c = null;
    public static volatile String d = null;
    public static volatile InternationalDomain e = null;
    public static volatile boolean f = false;
    public static volatile boolean g = false;
    public static volatile boolean h = true;
    public static volatile boolean i = false;
    public static volatile String j;
    private static AtomicBoolean k = new AtomicBoolean(false);
    private static final String l = b("0090gbcjeedkekhbckce@h");
    private static final String m = b("011.dk6gcZciIe;dkekhbckceSh");
    private static final String n = b("0108gbcjeefkcfeh?gEckce3h");
    private static final String o = b("012ZdkHebDfj[eEcichdedbckce h");
    private static final String p = b("009Ddkgbdkdkekhbckce^h");
    private static final String q = b("010Vgbcjeeedch3dHdgckce(h");
    private static HashMap<String, HashMap<String, Object>> r = new HashMap<>();

    public static void a(Context context) {
        try {
            if (k.compareAndSet(false, true)) {
                try {
                    if (f13497a == null) {
                        String str = (String) MobMeta.get(null, b("010;gbcjeegjecSiiDhb0e?db"), String.class, null);
                        if (TextUtils.isEmpty(str)) {
                            String strK = ab.a().k();
                            if (TextUtils.isEmpty(strK)) {
                                strK = x.i();
                            }
                            if (!TextUtils.isEmpty(strK)) {
                                f13499c = strK;
                                ab.a().e(strK);
                            }
                        } else {
                            f13497a = str;
                            f13499c = str;
                            ab.a().e(str);
                        }
                    }
                    if (f13498b == null) {
                        String str2 = (String) MobMeta.get(null, b("013Egbcjeegjec_ii0dk(eb=ciYeh"), String.class, null);
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) MobMeta.get(null, b("012 gbcjeegjec_ii6dk@eAci!eh"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str2)) {
                            String strL = ab.a().l();
                            if (!TextUtils.isEmpty(strL)) {
                                d = strL;
                            }
                        } else {
                            f13498b = str2;
                            d = str2;
                            ab.a().f(str2);
                        }
                    }
                } catch (Throwable unused) {
                }
                try {
                    String str3 = (String) MobMeta.get(null, b("006)ekcjce!c<chCd"), String.class, null);
                    if (str3 != null) {
                        e = InternationalDomain.domainOf(str3);
                    }
                } catch (Throwable unused2) {
                    e = InternationalDomain.DEFAULT;
                }
                j = (String) MobMeta.get(null, b("015NgbcjeegjfgcbfjchcccjecHii4ddcb"), String.class, null);
                String strB = b("0090gbcjeegjejUhhiNeh");
                Class cls = Boolean.TYPE;
                Boolean bool = Boolean.FALSE;
                f = ((Boolean) MobMeta.get(null, strB, cls, bool)).booleanValue();
                g = ((Boolean) MobMeta.get(null, b("006Sgbcjeegjfjgg"), cls, bool)).booleanValue();
                h = ((Boolean) MobMeta.get(null, b("008TgbcjeegjRef5cjdi"), cls, Boolean.TRUE)).booleanValue();
                i = ((Boolean) MobMeta.get(null, b("007?gbcjeegjhcfkfk"), cls, bool)).booleanValue();
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    public static String b(String str) {
        return v.a(str, 98);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T a(String str, Class<T> cls, MobProduct mobProduct) {
        Object obj;
        GZIPInputStream gZIPInputStream;
        HashMap<String, Object> map;
        ObjectInputStream objectInputStream;
        T tCast;
        T t = null;
        try {
            String strA = a(mobProduct);
            if (r.containsKey(strA)) {
                map = r.get(strA);
                gZIPInputStream = null;
                objectInputStream = null;
            } else {
                try {
                    gZIPInputStream = new GZIPInputStream(MobSDK.getContext().getResources().getAssets().open(strA));
                    try {
                        objectInputStream = new ObjectInputStream(gZIPInputStream);
                        try {
                            HashMap<String, Object> map2 = (HashMap) objectInputStream.readObject();
                            if (map2 != null) {
                                try {
                                    if (!map2.isEmpty()) {
                                        r.put(strA, map2);
                                    }
                                } catch (Throwable unused) {
                                    map = map2;
                                    try {
                                        MobLog.getInstance().d("No ast file", new Object[0]);
                                    } catch (Throwable th) {
                                        th = th;
                                        obj = null;
                                        t = (T) objectInputStream;
                                        try {
                                            MobLog.getInstance().d(th);
                                            v.a(t, gZIPInputStream);
                                            return (T) obj;
                                        } catch (Throwable th2) {
                                            v.a(t, gZIPInputStream);
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            map = map2;
                        } catch (Throwable unused2) {
                            map = null;
                        }
                    } catch (Throwable unused3) {
                        map = null;
                        objectInputStream = null;
                    }
                } catch (Throwable unused4) {
                    map = null;
                    gZIPInputStream = null;
                    objectInputStream = null;
                }
            }
            if (map != null && !map.isEmpty()) {
                obj = map.get(str);
                if (b("009Mgbcjeegjej0hhi%eh").equals(str) && obj != null && (obj instanceof String)) {
                    t = (T) Boolean.valueOf(b("003 db$eWeh").equalsIgnoreCase(String.valueOf(obj)) || b("004hBcicfCe").equalsIgnoreCase(String.valueOf(obj)));
                } else if (obj != null) {
                    if (cls == null) {
                        t = (T) obj;
                    } else if (cls != Void.class) {
                        try {
                            if (cls == Boolean.TYPE) {
                                if (obj instanceof String) {
                                    tCast = (T) Boolean.valueOf((String) obj);
                                } else {
                                    tCast = (T) Boolean.class.cast(obj);
                                }
                            } else if (cls == Integer.TYPE) {
                                if (obj instanceof String) {
                                    tCast = (T) Integer.valueOf((String) obj);
                                } else {
                                    tCast = (T) Integer.class.cast(obj);
                                }
                            } else if (cls == Byte.TYPE) {
                                if (obj instanceof String) {
                                    tCast = (T) Byte.valueOf((String) obj);
                                } else {
                                    tCast = (T) Byte.class.cast(obj);
                                }
                            } else {
                                Class<T> cls2 = Character.TYPE;
                                if (cls == cls2) {
                                    if (obj instanceof String) {
                                        tCast = cls2.cast(obj);
                                    } else {
                                        tCast = (T) Character.class.cast(obj);
                                    }
                                } else if (cls == Short.TYPE) {
                                    if (obj instanceof String) {
                                        tCast = (T) Short.valueOf((String) obj);
                                    } else {
                                        tCast = (T) Short.class.cast(obj);
                                    }
                                } else if (cls == Long.TYPE) {
                                    if (obj instanceof String) {
                                        tCast = (T) Long.valueOf((String) obj);
                                    } else {
                                        tCast = (T) Long.class.cast(obj);
                                    }
                                } else if (cls == Float.TYPE) {
                                    if (obj instanceof String) {
                                        tCast = (T) Float.valueOf((String) obj);
                                    } else {
                                        tCast = (T) Float.class.cast(obj);
                                    }
                                } else if (cls == Double.TYPE) {
                                    if (obj instanceof String) {
                                        tCast = (T) Double.valueOf((String) obj);
                                    } else {
                                        tCast = (T) Double.class.cast(obj);
                                    }
                                } else {
                                    tCast = cls.cast(obj);
                                }
                            }
                            t = tCast;
                        } catch (Throwable th3) {
                            try {
                                MobLog.getInstance().d(th3);
                                t = (T) obj;
                            } catch (Throwable th4) {
                                th = th4;
                                t = (T) objectInputStream;
                                MobLog.getInstance().d(th);
                                v.a(t, gZIPInputStream);
                                return (T) obj;
                            }
                        }
                    }
                }
            }
            v.a(objectInputStream, gZIPInputStream);
            return t;
        } catch (Throwable th5) {
            th = th5;
            obj = null;
            gZIPInputStream = null;
        }
    }

    public static <T> T a(String str) {
        try {
            Bundle bundle = com.mob.tools.b.c.a(MobSDK.getContext()).d().a(MobSDK.getContext().getPackageName(), 128).metaData;
            if (bundle == null) {
                return null;
            }
            T t = (T) bundle.get(str);
            if (b("009Fgbcjeegjej2hhiGeh").equals(str) && t != null && (t instanceof String)) {
                return (T) Boolean.valueOf(b("0035dbKe:eh").equalsIgnoreCase(String.valueOf(t)));
            }
            if (t != null) {
                return t;
            }
            return null;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private static String a(MobProduct mobProduct) {
        String str;
        String str2 = l;
        if (mobProduct == null) {
            return str2;
        }
        try {
            String productTag = mobProduct.getProductTag();
            if (b("008^dkejecfifhdkekhb").equals(productTag)) {
                str = m;
            } else if (b("006Bdkgbdkdkekhb").equals(productTag)) {
                str = p;
            } else if (b("007Kgbfgeieddddfhb").equals(productTag)) {
                str = q;
            } else if (b("0072gbfgeifkdjdkej").equals(productTag)) {
                str = n;
            } else {
                if (!b("009[dkfhdcfjfhfiddfbhk").equals(productTag)) {
                    return str2;
                }
                str = o;
            }
            return str;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return str2;
        }
    }
}
