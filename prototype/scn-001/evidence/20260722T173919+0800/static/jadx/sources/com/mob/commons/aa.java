package com.mob.commons;

import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f13301a = {s.a("008=elfkfdgjgielflic"), s.a("006Aelhcelelflic"), s.a("007Shcghfjfeeeegic"), s.a("007Dhcghfjglekelfk"), s.a("009 elgiedgkgigjeegcil"), s.a("008Qhcghfjfdflelflic"), s.a("008Uhcghfjidekfdgjfl")};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static AtomicBoolean f13302b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static AtomicBoolean f13303c = new AtomicBoolean(false);
    private static final HashMap<String, MobProduct> d = new HashMap<>();

    public static void a() {
        g();
        z.f13535c.execute(new com.mob.tools.utils.i() { // from class: com.mob.commons.aa.1
            @Override // com.mob.tools.utils.i
            protected void a() {
                MobLog.getInstance().d("init sks start", new Object[0]);
                aa.b();
                MobLog.getInstance().d("init sks over", new Object[0]);
            }
        });
    }

    public static ArrayList<MobProduct> b() {
        ArrayList<MobProduct> arrayList;
        HashMap<String, MobProduct> map = d;
        synchronized (map) {
            if (x.h() && f13302b.compareAndSet(false, true)) {
                map.putAll(h());
            }
            arrayList = new ArrayList<>();
            arrayList.addAll(map.values());
        }
        return arrayList;
    }

    public static synchronized String c() {
        return a(b(), 0);
    }

    public static synchronized String d() {
        return a(b(), 1);
    }

    public static synchronized String e() {
        return a(b(), 2);
    }

    public static synchronized String f() {
        return a(b(), 3);
    }

    private static void g() {
        if (x.h() && f13303c.compareAndSet(false, true)) {
            try {
                MOBLINK moblink = new MOBLINK();
                if (moblink instanceof MobProduct) {
                    moblink.getProductTag();
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static HashMap<String, MobProduct> h() {
        Class<?> cls;
        HashMap<String, MobProduct> map = new HashMap<>();
        for (Object obj : t.f13502a) {
            try {
                cls = obj instanceof String ? Class.forName(String.valueOf(obj).trim()) : (Class) obj;
            } catch (Throwable unused) {
            }
            if (!MobProduct.class.isAssignableFrom(cls) || MobProduct.class.equals(cls)) {
                cls.newInstance();
            } else {
                MobProduct mobProduct = (MobProduct) cls.newInstance();
                String productTag = mobProduct.getProductTag();
                String[] strArr = f13301a;
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        String str = strArr[i];
                        if (str.equals(productTag)) {
                            map.put(str, mobProduct);
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return map;
    }

    public static void a(MobProduct mobProduct) {
        HashMap<String, MobProduct> map = d;
        synchronized (map) {
            if (mobProduct != null) {
                if (!map.containsKey(mobProduct.getProductTag())) {
                    map.put(mobProduct.getProductTag(), mobProduct);
                }
            }
        }
    }

    private static synchronized String a(final ArrayList<MobProduct> arrayList, final int i) {
        final String[] strArr;
        strArr = new String[]{""};
        DH.RequestBuilder carrier = DH.requester(MobSDK.getContext()).getMIUIVersion().getDetailNetworkTypeForStatic().getCarrier();
        if (x.b() && i != 3) {
            carrier.getDeviceKey();
        } else {
            carrier.getDeviceKeyFromCache(true);
        }
        carrier.request(new DH.DHResponder() { // from class: com.mob.commons.aa.2
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                String str;
                String str2;
                String str3 = "";
                String strEncode = TextUtils.isEmpty(DH.SyncMtd.getPackageName()) ? "" : URLEncoder.encode(DH.SyncMtd.getPackageName(), "utf-8");
                String strEncode2 = TextUtils.isEmpty(DH.SyncMtd.getAppVersionName()) ? "" : URLEncoder.encode(DH.SyncMtd.getAppVersionName(), "utf-8");
                String strEncode3 = TextUtils.isEmpty(DH.SyncMtd.getManufacturer()) ? "" : URLEncoder.encode(DH.SyncMtd.getManufacturer(), "utf-8");
                String strEncode4 = TextUtils.isEmpty(DH.SyncMtd.getModel()) ? "" : URLEncoder.encode(DH.SyncMtd.getModel(), "utf-8");
                String strEncode5 = TextUtils.isEmpty(dHResponse.getMIUIVersion()) ? "" : URLEncoder.encode(dHResponse.getMIUIVersion(), "utf-8");
                String strEncode6 = TextUtils.isEmpty(DH.SyncMtd.getOSVersionName()) ? "" : URLEncoder.encode(DH.SyncMtd.getOSVersionName(), "utf-8");
                HashMap<String, Object> mapB = s.a().b();
                String str4 = s.a("004Jfdglgl[l") + strEncode + ";" + strEncode2;
                String str5 = s.a("012_elilel=lJfd.eFdcdjdkdidcjg") + DH.SyncMtd.getOSVersionInt() + ";" + strEncode6;
                String str6 = s.a("004-elfleeIl") + ((!x.b() || i == 3) ? dHResponse.getDeviceKeyFromCache(new int[0]) : dHResponse.getDeviceKey());
                String str7 = s.a("0038gchc=l") + strEncode3 + ";" + strEncode4;
                if (!TextUtils.isEmpty(strEncode5)) {
                    str7 = str7 + ";" + strEncode5;
                }
                String str8 = s.a("003JeggiSl") + dHResponse.getDetailNetworkTypeForStatic() + ";" + dHResponse.getCarrier();
                String str9 = s.a("005Jfe=deKejTl") + Locale.getDefault().toString().replace(s.a("0027hkdj"), Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                String str10 = s.a("0047edfegkOl") + MobSDK.SDK_VERSION_CODE;
                String strA = s.a("004Velflic1l");
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        try {
                            MobProduct mobProduct = (MobProduct) arrayList.get(i2);
                            if (i2 != 0) {
                                str2 = str3;
                                try {
                                    strA = strA + Constants.ACCEPT_TIME_SEPARATOR_SP;
                                } catch (Throwable unused) {
                                }
                            } else {
                                str2 = str3;
                            }
                            try {
                                StringBuilder sb = new StringBuilder();
                                sb.append(strA);
                                String str11 = strA;
                                try {
                                    sb.append(mobProduct.getProductTag());
                                    sb.append(";");
                                    sb.append(mobProduct.getSdkver());
                                    sb.append(";");
                                    sb.append(mapB.get(mobProduct.getProductTag()));
                                    strA = sb.toString();
                                } catch (Throwable unused2) {
                                    strA = str11;
                                }
                            } catch (Throwable unused3) {
                            }
                        } catch (Throwable unused4) {
                            str2 = str3;
                        }
                        i2++;
                        str3 = str2;
                    }
                }
                String str12 = str3;
                String str13 = CSCenter.getInstance().isCusControllerNotNull() ? "DC/7" : "DC/2";
                int i3 = i;
                if (i3 == 1) {
                    str13 = "DC/[DC]";
                } else if (i3 == 2) {
                    str13 = "DC/[DC2]";
                }
                String timezone = DH.SyncMtd.getTimezone();
                if (TextUtils.isEmpty(timezone)) {
                    str = str12;
                } else {
                    str = s.a("003Cfcijdh") + timezone;
                }
                String strC = ac.a().c();
                String str14 = "TID/";
                if (!TextUtils.isEmpty(strC)) {
                    str14 = "TID/" + strC;
                }
                int iA = com.mob.commons.cc.a.a();
                String str15 = "SVM/" + iA;
                if (com.mob.tools.b.d.c()) {
                    if (!s.a("004!elflic9l").equals(strA)) {
                        strA = strA + Constants.ACCEPT_TIME_SEPARATOR_SP;
                    }
                    strA = strA + "CS;" + iA;
                }
                String strF = y.a().f();
                String str16 = "RD/";
                if (!TextUtils.isEmpty(strF)) {
                    str16 = "RD/" + strF;
                }
                strArr[0] = str4 + " " + str5 + " " + str6 + " " + str7 + " " + str8 + " " + str9 + " " + str10 + " " + strA + " " + str13 + " " + str + " " + str14 + " " + str15 + " " + str16;
            }
        });
        return strArr[0];
    }
}
