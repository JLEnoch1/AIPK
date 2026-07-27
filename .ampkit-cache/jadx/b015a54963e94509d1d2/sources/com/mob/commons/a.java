package com.mob.commons;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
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
import java.io.DataOutputStream;
import java.io.File;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f13231a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f13232b = new byte[0];

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        ab abVarA = ab.a();
        String str = ab.f13307a;
        long jB = abVarA.b(str, -1L);
        if (jB != -1) {
            return System.currentTimeMillis() >= jB + (((Long) com.mob.commons.b.a(m.a("005%babgchKbh"), 2592000L)).longValue() * 1000);
        }
        ab.a().a(str, System.currentTimeMillis());
        return false;
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final List<String> f13241a = Arrays.asList("4c5f81a0-4728-476f-a57f-b46fa44f07d3", "f6af99e2-2b64-4eb6-aba6-4d44fb935939", "00000000-0000-0000-0000-000000000000");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<String> f13242b;

        private b() {
        }

        private void c() {
            c cVarI = MobSDK.SDK_VERSION_CODE + 30 >= d() ? ab.a().i() : e();
            if (cVarI != null && cVarI.c() != null) {
                this.f13242b = cVarI.c();
            }
            if (this.f13242b == null) {
                this.f13242b = f13241a;
            }
        }

        private int d() {
            return Integer.parseInt(new SimpleDateFormat("yyyyMMdd").format(new Date()));
        }

        private c e() {
            try {
                NetworkHelper networkHelper = new NetworkHelper();
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.connectionTimeout = 2000;
                networkTimeOut.readTimout = 5000;
                String strHttpPostNew = networkHelper.httpPostNew(i.a().a("dg") + "/getDuidBlacklist", null, null, networkTimeOut);
                HashMap mapFromJson = HashonHelper.fromJson(strHttpPostNew);
                if (mapFromJson != null && !mapFromJson.isEmpty()) {
                    if (!"200".equals(String.valueOf(mapFromJson.get(m.a("006.dgGgbg-bedg"))))) {
                        throw new Throwable("RS is illegal: " + strHttpPostNew);
                    }
                    String strValueOf = String.valueOf(mapFromJson.get(m.a("0041baObgb")));
                    if (!TextUtils.isEmpty(strValueOf)) {
                        c cVarA = c.a(Data.AES128Decode(f(), Base64.decode(strValueOf, 0)));
                        ab.a().a(cVarA);
                        return cVarA;
                    }
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
            return null;
        }

        private String f() {
            String[] strArr = {"QvxJJ", "FYsAX", "cvWe", "MqlWJL"};
            return strArr[1] + strArr[3] + new String[]{"akuRE", "wbMqR", "uBs", "CDpnc"}[3];
        }

        public C0498a a() {
            c();
            return b();
        }

        public C0498a b() {
            boolean z = true;
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final String[] strArr = new String[1];
            DH.requester(MobSDK.getContext()).getAdvertisingID().request(new DH.DHResponder() { // from class: com.mob.commons.a.b.1
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                    try {
                        strArr[0] = dHResponse.getAdvertisingID();
                    } finally {
                        countDownLatch.countDown();
                    }
                }
            });
            try {
                countDownLatch.await(500L, TimeUnit.MILLISECONDS);
            } catch (Throwable unused) {
            }
            try {
                String model = DH.SyncMtd.getModel();
                String strTrim = model == null ? null : model.trim();
                String strH = y.a().h();
                if (TextUtils.isEmpty(strH)) {
                    strH = (TextUtils.isEmpty(strArr[0]) || this.f13242b.contains(strArr[0])) ? null : strArr[0];
                }
                if (TextUtils.isEmpty(strH)) {
                    strH = a(SystemClock.elapsedRealtime());
                } else {
                    z = false;
                }
                String str = strTrim + Constants.COLON_SEPARATOR + strH + Constants.COLON_SEPARATOR + ((Object) null) + Constants.COLON_SEPARATOR + ((Object) null);
                try {
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
                String strByteToHex = !TextUtils.isEmpty(str) ? Data.byteToHex(Data.SHA1(str)) : null;
                if (z) {
                    strByteToHex = "s_" + strByteToHex;
                }
                C0498a c0498a = new C0498a(strByteToHex, System.currentTimeMillis(), "client", 0L, Base64.encodeToString(str.getBytes(), 2));
                ab.a().a(c0498a);
                return c0498a;
            } catch (Throwable th2) {
                MobLog.getInstance().d(th2);
                return null;
            }
        }

        private String a(long j) {
            String string = UUID.randomUUID().toString();
            return TextUtils.isEmpty(string) ? b(j) : string;
        }

        private String b(long j) {
            ByteArrayOutputStream byteArrayOutputStream;
            DataOutputStream dataOutputStream;
            String strByteToHex = null;
            try {
                long jNextLong = new SecureRandom().nextLong();
                long jCurrentTimeMillis = j + System.currentTimeMillis();
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    try {
                        dataOutputStream.writeLong(jNextLong);
                        dataOutputStream.writeLong(jCurrentTimeMillis);
                        strByteToHex = Data.byteToHex(byteArrayOutputStream.toByteArray());
                        v.a(dataOutputStream, byteArrayOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            MobLog.getInstance().d(th);
                            v.a(dataOutputStream, byteArrayOutputStream);
                        } catch (Throwable th2) {
                            v.a(dataOutputStream, byteArrayOutputStream);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    dataOutputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
                dataOutputStream = null;
            }
            return strByteToHex;
        }
    }

    private String c() {
        return m.a("0160dgbacfbjXaZbibdbdbi4cbh-bjdgbacf");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File d() {
        return ResHelper.getDataCacheFile(MobSDK.getContext(), m.f13472b, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> e() {
        try {
            return a(DH.SyncMtd.getModel(), ResHelper.readFromFileNoCompress(d()));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return new HashMap<>();
        }
    }

    synchronized String b() {
        String strA;
        Throwable th;
        try {
            strA = a();
            try {
                if (!TextUtils.isEmpty(strA) && !TextUtils.equals("null", strA)) {
                    return strA;
                }
                C0498a c0498aA = new b().a();
                if (c0498aA != null) {
                    strA = c0498aA.c();
                }
            } catch (Throwable th2) {
                th = th2;
                MobLog.getInstance().d(th);
            }
        } catch (Throwable th3) {
            strA = null;
            th = th3;
        }
        return strA;
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<String> f13246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<String> f13247b;

        public c(List<String> list, List<String> list2) {
            this.f13246a = list;
            this.f13247b = list2;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static c a(String str) {
            List<String> listB;
            List<String> listB2;
            if (!TextUtils.isEmpty(str)) {
                try {
                    HashMap mapFromJson = HashonHelper.fromJson(str);
                    Object obj = mapFromJson.get("idfas");
                    if (obj == null) {
                        listB = null;
                    } else if (obj instanceof String) {
                        listB = b((String) obj);
                    } else if (obj instanceof List) {
                        listB = (List) obj;
                    }
                    Object obj2 = mapFromJson.get("oiid");
                    if (obj2 == null) {
                        listB2 = null;
                    } else if (obj2 instanceof String) {
                        listB2 = b((String) obj2);
                    } else if (obj2 instanceof List) {
                        listB2 = (List) obj2;
                    }
                    return new c(listB, listB2);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return null;
        }

        public HashMap<String, Object> b() {
            HashMap<String, Object> map = new HashMap<>();
            map.put("idfas", this.f13246a);
            map.put("oiid", this.f13247b);
            return map;
        }

        public List<String> c() {
            return this.f13246a;
        }

        public List<String> d() {
            return this.f13247b;
        }

        private static List<String> b(String str) {
            String[] strArrSplit;
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length > 0) {
                return new ArrayList(Arrays.asList(strArrSplit));
            }
            return new ArrayList();
        }

        public String a() {
            return HashonHelper.fromHashMap(b());
        }
    }

    synchronized String a() {
        C0498a c0498aJ = ab.a().j();
        if (c0498aJ == null || TextUtils.isEmpty(c0498aJ.c())) {
            return null;
        }
        return c0498aJ.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] b(String str, HashMap<String, Object> map) {
        String strFromHashMap = HashonHelper.fromHashMap(map);
        try {
            return Data.AES128Encode(str, strFromHashMap);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return strFromHashMap.getBytes();
        }
    }

    public void a(final MobProduct mobProduct, final com.mob.tools.utils.e<Void> eVar) {
        MobLog.getInstance().d("di init", new Object[0]);
        DH.RequestBuilder grammaticalGender = DH.requester(MobSDK.getContext()).getAdvertisingID().getCarrier().getMemoryInfo().getSizeInfo().cx().isRooted().getDeviceType().checkPad().getScreenSize().getDetailNetworkTypeForStatic().getODH().getOD().getAppLastUpdateTime().getMIUIVersion().getInnerAppLanguage().getGrammaticalGender();
        if (((Integer) com.mob.commons.b.a("ndi", 0)).intValue() == 1) {
            grammaticalGender.getLATime(m.a("028j7ba-bgbj*dgcadg>gd=bd!jebKdgDgLfi6fdbCba6dKbhbj!g-cg(g")).getLATime(m.a("035j@baQbgbj_dgcadg,gdGbd'j^deKbgafeKbgdgAg7bfdg:dgg,bg<cOchdgbjcgbdYe")).getLATime(m.a("028jVba@bgbjOdgcadgNgd6bdYje8bi%a6cfdg0dgg.bg(cSchdgbjbadd")).getLATime(m.a("005j+baYbgb")).getLATime(m.a("012jZba,bgbjDdgcadg*gdKbd")).getLATime(m.a("018j,ba>bgbj[dgcadgIgdMbdMj9bedgCd0bhdg")).getLATime(m.a("045jMba;bgbj'dgcadg8gd:bdHjWbedgMd3bhdg?j*dfOj(dg6dggGbg:cAchdgbfcdbgWcEchOd bh.hQbhbg2cgUbjcgbdPe"));
        }
        grammaticalGender.request(new DH.DHResponder() { // from class: com.mob.commons.a.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    synchronized (a.this.f13232b) {
                        String strA = a.this.a(e.f13422a, dHResponse);
                        HashMap mapE = a.this.e();
                        boolean zA = a.this.a((HashMap<String, Object>) mapE, dHResponse);
                        boolean zF = a.this.f();
                        a.this.f13231a = zA || zF;
                        boolean zA2 = a.this.a((HashMap<String, Object>) mapE, mobProduct, dHResponse);
                        MobLog.getInstance().d("map: " + mapE + "\nisCh: " + zA + ", isG: " + zF + ", isReg: " + zA2, ", udif:" + a.this.f13231a);
                        if (a.this.f13231a) {
                            if (TextUtils.isEmpty(strA)) {
                                strA = e.f13422a;
                            }
                            a.this.a((HashMap<String, Object>) mapE, strA, dHResponse);
                        }
                        if (zA || zA2) {
                            a.this.a((HashMap<String, Object>) mapE);
                        }
                    }
                } finally {
                    eVar.a(null);
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.mob.commons.a$a, reason: collision with other inner class name */
    static class C0498a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f13238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f13239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f13240c;
        private long d;
        private String e;

        public C0498a(String str, long j, String str2, long j2, String str3) {
            this.f13238a = str;
            this.f13239b = j;
            this.f13240c = str2;
            this.d = j2;
            this.e = str3;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x007a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static C0498a a(String str) {
            long jIntValue;
            long j;
            long jIntValue2;
            if (!TextUtils.isEmpty(str)) {
                try {
                    HashMap mapFromJson = HashonHelper.fromJson(str);
                    String str2 = (String) mapFromJson.get(m.a("004Pbabebgba"));
                    if (TextUtils.isEmpty(str2) || TextUtils.equals("null", str2)) {
                        str2 = null;
                    }
                    String str3 = (String) mapFromJson.get("genType");
                    String str4 = (TextUtils.isEmpty(str3) || TextUtils.equals("null", str3)) ? null : str3;
                    String str5 = (String) mapFromJson.get(m.a("002.chIh"));
                    String str6 = (TextUtils.isEmpty(str5) || TextUtils.equals("null", str5)) ? null : str5;
                    Object obj = mapFromJson.get("gt");
                    if (obj == null) {
                        jIntValue = 0;
                    } else if (obj instanceof Long) {
                        jIntValue = ((Long) obj).longValue();
                    } else if (obj instanceof Integer) {
                        jIntValue = ((Integer) obj).intValue();
                    }
                    Object obj2 = mapFromJson.get("expTime");
                    if (obj2 == null) {
                        j = 0;
                    } else {
                        if (obj2 instanceof Long) {
                            jIntValue2 = ((Long) obj2).longValue();
                        } else {
                            if (obj2 instanceof Integer) {
                                jIntValue2 = ((Integer) obj2).intValue();
                            }
                            j = 0;
                        }
                        j = jIntValue2;
                    }
                    return new C0498a(str2, jIntValue, str4, j, str6);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return null;
        }

        public HashMap<String, Object> b() {
            HashMap<String, Object> map = new HashMap<>();
            map.put(m.a("004+babebgba"), this.f13238a);
            map.put("gt", Long.valueOf(this.f13239b));
            map.put("genType", this.f13240c);
            map.put("expTime", Long.valueOf(this.d));
            map.put(m.a("0026chPh"), this.e);
            return map;
        }

        public String c() {
            return this.f13238a;
        }

        public long d() {
            return this.f13239b;
        }

        public String e() {
            return this.f13240c;
        }

        public long f() {
            return this.d;
        }

        public String g() {
            return this.e;
        }

        public String a() {
            return HashonHelper.fromHashMap(b());
        }

        public boolean a(long j) {
            long j2 = this.d;
            return j2 == 0 || j + (j2 * 1000) <= System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, DH.DHResponse dHResponse) {
        try {
            if (!com.mob.commons.b.c()) {
                return null;
            }
            C0498a c0498aJ = ab.a().j();
            if (c0498aJ != null && !c0498aJ.a(ab.a().b("key_request_duid_time", 0L)) && !y.a().d()) {
                return null;
            }
            HashMap<String, Object> map = new HashMap<>();
            map.put(m.a("004hebg"), 1);
            map.put(m.a("005(bdbiba!de"), DH.SyncMtd.getModel());
            map.put(m.a("007IcdEbag=bibhca"), DH.SyncMtd.getManufacturer());
            map.put("admt", dHResponse.getAdvertisingID());
            map.put("oamt", com.mob.tools.b.c.a(MobSDK.getContext()).d().ah());
            map.put("btt", Long.valueOf(SystemClock.elapsedRealtime()));
            map.put(m.a("004Hbhbabgba"), y.a().e());
            map.put("v", y.a().b());
            map.put(m.a("004hGbebgba"), y.a().g());
            map.put(m.a("005Qbabhbdbgba"), y.a().h());
            map.put(m.a("008g)bi8h[bfbabhbddg"), y.a().i());
            if (c0498aJ == null) {
                map.put(m.a("004Xbabebgba"), str);
                map.put("genType", "common");
            } else {
                map.put(m.a("004@babebgba"), c0498aJ.c());
                map.put("gt", Long.valueOf(c0498aJ.d()));
                map.put("genType", c0498aJ.e());
                map.put("expTime", Long.valueOf(c0498aJ.f()));
                map.put(m.a("002%ch!h"), c0498aJ.g());
            }
            HashMap map2 = (HashMap) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd").requestWithoutEncode(true, null, map, i.a().a("dg") + "/v4/dgen", true);
            if (map2 != null) {
                ab.a().a("key_request_duid_time", System.currentTimeMillis());
                String str2 = (String) map2.get(m.a("0040bhbabgba"));
                if (!TextUtils.isEmpty(str2)) {
                    y.a().a(str2);
                }
                C0498a c0498aA = C0498a.a(HashonHelper.fromHashMap(map2));
                if (c0498aA != null) {
                    ab.a().a(c0498aA);
                    return c0498aA.c();
                }
            }
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(HashMap<String, Object> map, MobProduct mobProduct, DH.DHResponse dHResponse) {
        if (mobProduct == null) {
            mobProduct = new MobProduct() { // from class: com.mob.commons.Authorizer$2
                @Override // com.mob.commons.MobProduct
                public String getProductTag() {
                    return m.a("006Gcbeffafaefce");
                }

                @Override // com.mob.commons.MobProduct
                public int getSdkver() {
                    return MobSDK.SDK_VERSION_CODE;
                }
            };
        }
        boolean z = false;
        try {
            HashMap map2 = (HashMap) map.get(m.a("007bhhJccEc!cdbi"));
            if (map2 == null) {
                map2 = new HashMap();
                map.put(m.a("007bhhEccDc]cdbi"), map2);
                z = true;
            }
            HashMap map3 = (HashMap) map2.get(DH.SyncMtd.getPackageName());
            String str = map3 != null ? (String) map3.get(mobProduct.getProductTag()) : null;
            String strA = u.a();
            if (str == null || !str.equals(strA)) {
                if (a(mobProduct, map, dHResponse)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        return z;
    }

    private boolean a(MobProduct mobProduct, HashMap<String, Object> map, DH.DHResponse dHResponse) throws Throwable {
        if (!com.mob.commons.b.c()) {
            return false;
        }
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put(m.a("007hPbhbibabeXag"), mobProduct.getProductTag());
        C0498a c0498aJ = ab.a().j();
        String strC = c0498aJ != null ? c0498aJ.c() : null;
        String strValueOf = String.valueOf(DH.SyncMtd.getPackageName());
        map2.put(m.a("006bhh7cf8d_ca"), u.a());
        map2.put(m.a("004+babebgba"), strC);
        map2.put(m.a("006bhhhJcfch"), strValueOf);
        map2.put(m.a("006bhh@bb0dKbh"), String.valueOf(DH.SyncMtd.getAppVersion()));
        map2.put(m.a("006'dgbacfbbSdPbh"), String.valueOf(mobProduct.getSdkver()));
        map2.put(m.a("007cdgCdebibhcf"), String.valueOf(dHResponse.getDetailNetworkTypeForStatic()));
        String str = i.a().a("dg") + m.a("006j+badgbgchAc");
        HashMap<String, String> map3 = new HashMap<>();
        map3.put(m.a("013^cidg8d^bhficcba>dcgXbg;gEca"), aa.c());
        map3.put(m.a("004<bdbibgba"), dHResponse.getODH());
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 10000;
        HashMap mapFromJson = HashonHelper.fromJson(new NetworkHelper().httpPostNew(str, map2, map3, networkTimeOut));
        if (m.a("004g!bhbeHd").equals(String.valueOf(mapFromJson.get(m.a("004^bh'dAbe>h"))))) {
            this.f13231a = true;
        }
        if (!"200".equals(String.valueOf(mapFromJson.get(m.a("006Xdg%gbgZbedg"))))) {
            return false;
        }
        HashMap map4 = (HashMap) map.get(m.a("007bhh.cc1c cdbi"));
        HashMap map5 = (HashMap) map4.get(strValueOf);
        if (map5 == null) {
            map5 = new HashMap();
        }
        map5.put(mobProduct.getProductTag(), u.a());
        map4.put(strValueOf, map5);
        map.put(m.a("007bhhYccBcDcdbi"), map4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(HashMap<String, Object> map, String str, DH.DHResponse dHResponse) {
        try {
            if (com.mob.commons.b.c()) {
                HashMap map2 = (HashMap) map.get(m.a("010Eba^dNbbbg.ad@ccAc<cdbi"));
                HashMap map3 = new HashMap();
                map3.put(m.a("005gFbicf2dc"), ac.a().b());
                for (Map.Entry entry : map2.entrySet()) {
                    map3.put(entry.getKey(), entry.getValue());
                }
                try {
                    map3.put(m.a("007ab4bhbhbgPd3bh"), Integer.valueOf(Integer.parseInt(String.valueOf(map3.get(m.a("007ab?bhbhbgLdKbh"))))));
                } catch (Throwable unused) {
                }
                map3.put(m.a("004Rbabebgba"), str);
                HashMap<String, Long> memoryInfo = dHResponse.getMemoryInfo();
                HashMap<String, HashMap<String, Long>> sizeInfo = dHResponse.getSizeInfo();
                if (memoryInfo != null) {
                    map3.put(m.a("003%bh?bKbd"), memoryInfo.get(m.a("005g9bi5gbe")));
                }
                if (sizeInfo != null) {
                    HashMap<String, Long> map4 = sizeInfo.get(m.a("006Qdgba4ab+bhba"));
                    if (map4 != null) {
                        map3.put(m.a("013;dgbaUab)bhbacj6gRbibhNb>ch?d"), map4.get(m.a("005gAbiKgbe")));
                    }
                    HashMap<String, Long> map5 = sizeInfo.get(m.a("004UbaVbgb"));
                    if (map5 != null) {
                        map3.put(m.a("011Eba7bgb:cjTgUbibh3b7chSd"), map5.get(m.a("005gPbiXgbe")));
                    }
                }
                try {
                    String str2 = (String) map3.get("fsuud");
                    if (!TextUtils.isEmpty(str2)) {
                        map3.put("fsuud", HashonHelper.fromJson(str2));
                    }
                } catch (Throwable unused2) {
                }
                map3.put(m.a("0060bhbibdccbdch"), dHResponse.getMIUIVersion());
                String strEncodeToString = Base64.encodeToString(Data.AES128Encode(c(), HashonHelper.fromHashMap(map3)), 2);
                HashMap<String, Object> map6 = new HashMap<>();
                map6.put("m", strEncodeToString);
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 30000;
                networkTimeOut.connectionTimeout = 30000;
                NetworkHelper networkHelper = new NetworkHelper();
                String str3 = i.a().a("dg") + m.a("006j7babgOcEcdbi");
                HashMap<String, String> map7 = new HashMap<>();
                map7.put(m.a("0136cidgBd*bhficcbaJdcg.bg3g;ca"), aa.c());
                map7.put(m.a("004Bbdbibgba"), com.mob.tools.b.c.a(MobSDK.getContext()).d().ai());
                if ("200".equals(String.valueOf(HashonHelper.fromJson(networkHelper.httpPostNew(str3, map6, map7, networkTimeOut)).get(m.a("0069dg9gbg;bedg"))))) {
                    ab.a().a(ab.f13307a, System.currentTimeMillis());
                }
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final HashMap<String, Object> map) {
        p.a(p.a(p.f13479c), new o() { // from class: com.mob.commons.a.2
            @Override // com.mob.commons.o
            public boolean a(FileLocker fileLocker) {
                ResHelper.writeToFileNoCompress(a.this.d(), a.b(DH.SyncMtd.getModel(), map));
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0307  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(HashMap<String, Object> map, DH.DHResponse dHResponse) {
        boolean z;
        boolean z2;
        int i;
        boolean z3 = true;
        if (map == null) {
            map = new HashMap<>();
            z = true;
        } else {
            z = false;
        }
        HashMap map2 = (HashMap) map.get(m.a("010RbaCd]bbbgMad6ccRc[cdbi"));
        if (map2 == null) {
            map2 = new HashMap();
            map.put(m.a("0105baEd1bbbg1ad'ccKcVcdbi"), map2);
            z = true;
        }
        Object obj = map2.get("admt");
        String advertisingID = dHResponse.getAdvertisingID();
        if (advertisingID == null || advertisingID.equals(obj)) {
            z2 = false;
        } else {
            map2.put("admt", advertisingID);
            z2 = true;
        }
        Object obj2 = map2.get(m.a("004(biEbVbgba"));
        String strAh = com.mob.tools.b.c.a(MobSDK.getContext()).d().ah();
        if ((obj2 != null || TextUtils.isEmpty(strAh)) && (obj2 == null || String.valueOf(obj2).equals(strAh))) {
            i = 0;
        } else {
            map2.put(m.a("004'bi)bNbgba"), strAh);
            z2 = true;
            i = 1;
        }
        Object obj3 = map2.get(m.a("004 bhbabgba"));
        String strC = y.a().c();
        if ((obj3 == null && !TextUtils.isEmpty(strC)) || (obj3 != null && !String.valueOf(obj3).equals(strC))) {
            map2.put(m.a("004$bhbabgba"), strC);
            i |= 2;
            z2 = true;
        }
        Object obj4 = map2.get(m.a("005Ibabhbdbgba"));
        String strH = y.a().h();
        if ((obj4 == null && !TextUtils.isEmpty(strH)) || (obj4 != null && !String.valueOf(obj4).equals(strH))) {
            map2.put(m.a("005Hbabhbdbgba"), strH);
            i |= 4;
            z2 = true;
        }
        Object obj5 = map2.get(m.a("004h)bebgba"));
        String strG = y.a().g();
        if ((obj5 == null && !TextUtils.isEmpty(strG)) || (obj5 != null && !String.valueOf(obj5).equals(strG))) {
            map2.put(m.a("004hZbebgba"), strG);
            i |= 8;
            z2 = true;
        }
        Object obj6 = map2.get("v");
        String strB = y.a().b();
        if ((obj6 == null && !TextUtils.isEmpty(strB)) || (obj6 != null && !String.valueOf(obj6).equals(strB))) {
            map2.put("v", strB);
            z2 = true;
        }
        map2.put("cid_modify", Integer.valueOf(i));
        if (z2) {
            z = true;
        }
        Object obj7 = map2.get(m.a("005Tbdbiba0de"));
        String model = DH.SyncMtd.getModel();
        if (model != null && !model.equals(obj7)) {
            map2.put(m.a("005Rbdbiba)de"), model);
            z = true;
        }
        Object obj8 = map2.get(m.a("007=cd8bag2bibhca"));
        String manufacturer = DH.SyncMtd.getManufacturer();
        if (manufacturer != null && !manufacturer.equals(obj8)) {
            map2.put(m.a("007Rcd1bag3bibhca"), manufacturer);
            z = true;
        }
        Object obj9 = map2.get(m.a("007ab[bhbhbg*dKbh"));
        String carrier = dHResponse.getCarrier();
        if (carrier != null && !carrier.equals(obj9)) {
            map2.put(m.a("007ab%bhbhbg0d<bh"), carrier);
            z = true;
        }
        Object obj10 = map2.get(m.a("006>dgcadgbbQdEbh"));
        String oSVersionName = DH.SyncMtd.getOSVersionName();
        if (oSVersionName != null && !oSVersionName.equals(obj10)) {
            map2.put(m.a("006 dgcadgbb,d-bh"), oSVersionName);
            z = true;
        }
        Object obj11 = map2.get(m.a("002TcgHh"));
        boolean zCx = dHResponse.cx();
        if (obj11 == null || !String.valueOf(zCx ? 1 : 0).equals(String.valueOf(obj11))) {
            map2.put(m.a("0023cgZh"), Integer.valueOf(zCx ? 1 : 0));
            z = true;
        }
        Object obj12 = map2.get(m.a("007GddbhJdb'cfJdEba"));
        boolean zIsRooted = dHResponse.isRooted();
        map2.put(m.a("007?ddbh@dbUcf@dGba"), Boolean.valueOf(zIsRooted));
        if ((obj12 == null && zIsRooted) || (obj12 != null && !String.valueOf(obj12).equals(String.valueOf(zIsRooted)))) {
            z = true;
        }
        String strValueOf = String.valueOf(map2.get("prelangmt"));
        String strValueOf2 = String.valueOf(dHResponse.getInnerAppLanguage());
        if (!TextUtils.equals(strValueOf, strValueOf2)) {
            map2.put("prelangmt", strValueOf2);
            z = true;
        }
        Object obj13 = map2.get("gramgendt");
        int grammaticalGender = dHResponse.getGrammaticalGender();
        if (obj13 == null || !TextUtils.equals(String.valueOf(obj13), String.valueOf(grammaticalGender))) {
            map2.put("gramgendt", Integer.valueOf(grammaticalGender));
            z = true;
        }
        if (((Integer) com.mob.commons.b.a("ndi", 0)).intValue() == 1) {
            String str = (String) map2.get("fsuud");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("fbt", Long.valueOf(dHResponse.getLATime(0)));
            linkedHashMap.put("fwt", Long.valueOf(dHResponse.getLATime(1)));
            linkedHashMap.put("fls", Long.valueOf(dHResponse.getLATime(2)));
            linkedHashMap.put("fda", Long.valueOf(dHResponse.getLATime(3)));
            linkedHashMap.put("fsm", Long.valueOf(dHResponse.getLATime(4)));
            linkedHashMap.put("fus", Long.valueOf(dHResponse.getLATime(5)));
            linkedHashMap.put("fsf", Long.valueOf(dHResponse.getLATime(6)));
            String strFromHashMap = HashonHelper.fromHashMap(linkedHashMap);
            if (TextUtils.equals(str, strFromHashMap)) {
                z3 = z;
            } else {
                map2.put("fsuud", strFromHashMap);
            }
        }
        map2.put(m.a("004hebg"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
        map2.put(m.a("010_baRd^bbbgCad7dacaWhd"), dHResponse.getDeviceType());
        map2.put(m.a("003hbHba"), Integer.valueOf(dHResponse.checkPad() ? 1 : 0));
        map2.put(m.a("010Mdg$aBbhZddc4dgbgebWd"), dHResponse.getScreenSize());
        HashMap<String, Object> mapA = com.mob.commons.b.d.a(MobSDK.getContext());
        if (mapA != null && mapA.size() > 0) {
            map2.putAll(mapA);
        }
        return z3;
    }

    private static HashMap<String, Object> a(String str, byte[] bArr) throws Throwable {
        return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
    }
}
