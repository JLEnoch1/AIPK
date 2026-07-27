package com.mob.commons;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.MobSDK;
import com.mob.tools.MDP;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetCommunicator;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.FileLocker;
import com.mob.tools.utils.FileUtils;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ResHelper;
import com.mob.tools.utils.SQLiteHelper;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.by;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f13360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile SQLiteHelper.SingleTableDB f13361b;

    private static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a[] f13369a = new a[3];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f13370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HashMap<String, Object> f13371c;

        private a(long j, HashMap<String, Object> map) {
            this.f13370b = j;
            this.f13371c = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                p.a(p.a(p.f13478b), new o() { // from class: com.mob.commons.c.a.1
                    @Override // com.mob.commons.o
                    public boolean a(FileLocker fileLocker) {
                        DH.requester(MobSDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: com.mob.commons.c.a.1.1
                            @Override // com.mob.tools.utils.DH.DHResponder
                            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                                b bVarB;
                                ContentValues contentValues = new ContentValues();
                                contentValues.put(C0759r.b("004h)chceXe"), String.valueOf(a.this.f13370b));
                                if (a.this.f13371c != null) {
                                    a.this.f13371c.put(C0759r.b("006ciiZdg2eOdb"), u.a());
                                    a.this.f13371c.put(C0759r.b("006ciiiBdgdi"), DH.SyncMtd.getPackageName());
                                    a.this.f13371c.put(C0759r.b("006cii7cc?e;ci"), DH.SyncMtd.getAppVersionName());
                                    long jLongValue = ((Long) com.mob.commons.b.a(C0759r.b("010Jeh@hYci@cheUdidbddcb"), 0L)).longValue();
                                    if (jLongValue != 0) {
                                        a.this.f13371c.put(C0759r.b("010Beh-hWci'cheBdidbddcb"), Long.valueOf(jLongValue));
                                    }
                                }
                                contentValues.put(C0759r.b("004CcbGchc"), Base64.encodeToString(Data.AES128Encode(Data.rawMD5(DH.SyncMtd.getManufacturer()), HashonHelper.fromHashMap(a.this.f13371c).getBytes("utf-8")), 2));
                                SQLiteHelper.insert(c.f13361b, contentValues);
                                long jLongValue2 = ((Long) com.mob.commons.b.a(C0759r.b("004Icb0e5cfJi"), 2L)).longValue();
                                if (C0759r.b("004d:cj$de").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                    jLongValue2 = 120;
                                }
                                if (!com.mob.commons.b.c() || (bVarB = b.b()) == null) {
                                    return;
                                }
                                if (jLongValue2 <= 0) {
                                    bVarB.run();
                                } else {
                                    if (com.mob.commons.a.l.a().a(jLongValue2, bVarB)) {
                                        return;
                                    }
                                    bVarB.c();
                                }
                            }
                        });
                        return false;
                    }
                });
            } finally {
                try {
                } finally {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static a b(long j, HashMap<String, Object> map) {
            a[] aVarArr = f13369a;
            synchronized (aVarArr) {
                for (int i = 0; i < 3; i++) {
                    a aVar = aVarArr[i];
                    if (aVar != null) {
                        aVar.f13370b = j;
                        HashMap<String, Object> map2 = aVar.f13371c;
                        if (map2 != null) {
                            map2.clear();
                        }
                        aVar.f13371c = map;
                        aVarArr[i] = null;
                        return aVar;
                    }
                }
                return new a(j, map);
            }
        }

        private void a() {
            try {
                a[] aVarArr = f13369a;
                synchronized (aVarArr) {
                    for (int i = 0; i < 3; i++) {
                        if (aVarArr[i] == null) {
                            this.f13370b = 0L;
                            HashMap<String, Object> map = this.f13371c;
                            if (map != null) {
                                map.clear();
                            }
                            this.f13371c = null;
                            aVarArr[i] = this;
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final b[] f13374b = {new b()};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f13375a = false;

        /* JADX INFO: Access modifiers changed from: private */
        public static b b() {
            b[] bVarArr = f13374b;
            synchronized (bVarArr) {
                b bVar = bVarArr[0];
                if (bVar == null) {
                    return null;
                }
                bVarArr[0] = null;
                if (bVar.f13375a) {
                    bVar.f13375a = false;
                }
                return bVar;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            b[] bVarArr = f13374b;
            synchronized (bVarArr) {
                if (bVarArr[0] == null) {
                    bVarArr[0] = this;
                }
            }
            this.f13375a = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            DH.requester(MobSDK.getContext()).getDeviceKey().getDetailNetworkTypeForStatic().getDataNtType().request(new DH.DHResponder() { // from class: com.mob.commons.c.b.1
                /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
                
                    com.mob.commons.a.l.a().d();
                 */
                @Override // com.mob.tools.utils.DH.DHResponder
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onResponse(com.mob.tools.utils.DH.DHResponse r6) {
                    /*
                        r5 = this;
                        r0 = 50
                        java.lang.String[][] r1 = new java.lang.String[r0][]     // Catch: java.lang.Throwable -> L41
                        com.mob.commons.c$b r2 = com.mob.commons.c.b.this     // Catch: java.lang.Throwable -> L41
                        int r2 = com.mob.commons.c.b.a(r2, r1)     // Catch: java.lang.Throwable -> L41
                    La:
                        if (r2 <= 0) goto L3b
                        com.mob.commons.c$b r3 = com.mob.commons.c.b.this     // Catch: java.lang.Throwable -> L41
                        android.util.SparseArray r3 = com.mob.commons.c.b.a(r3, r1, r2, r6)     // Catch: java.lang.Throwable -> L41
                        int r4 = r3.size()     // Catch: java.lang.Throwable -> L41
                        if (r4 != 0) goto L26
                        com.mob.commons.c$b r4 = com.mob.commons.c.b.this     // Catch: java.lang.Throwable -> L41
                        boolean r4 = r4.f13375a     // Catch: java.lang.Throwable -> L41
                        if (r4 == 0) goto L26
                        com.mob.commons.a.l r6 = com.mob.commons.a.l.a()     // Catch: java.lang.Throwable -> L41
                        r6.d()     // Catch: java.lang.Throwable -> L41
                        goto L3b
                    L26:
                        int r4 = r3.size()     // Catch: java.lang.Throwable -> L41
                        if (r4 <= 0) goto L31
                        com.mob.commons.c$b r4 = com.mob.commons.c.b.this     // Catch: java.lang.Throwable -> L41
                        com.mob.commons.c.b.a(r4, r3)     // Catch: java.lang.Throwable -> L41
                    L31:
                        if (r2 >= r0) goto L34
                        goto L3b
                    L34:
                        com.mob.commons.c$b r2 = com.mob.commons.c.b.this     // Catch: java.lang.Throwable -> L41
                        int r2 = com.mob.commons.c.b.a(r2, r1)     // Catch: java.lang.Throwable -> L41
                        goto La
                    L3b:
                        com.mob.commons.c$b r6 = com.mob.commons.c.b.this
                        com.mob.commons.c.b.a(r6)
                        return
                    L41:
                        r6 = move-exception
                        com.mob.commons.c$b r0 = com.mob.commons.c.b.this
                        com.mob.commons.c.b.a(r0)
                        throw r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.c.b.AnonymousClass1.onResponse(com.mob.tools.utils.DH$DHResponse):void");
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a(String[][] strArr) {
            long j;
            int i = 0;
            Cursor cursorQuery = null;
            try {
                cursorQuery = SQLiteHelper.query(c.f13361b, new String[]{C0759r.b("004h[chceUe"), C0759r.b("004=cb6chc")}, null, null, "time desc");
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused) {
                        }
                    }
                    return 0;
                }
                if (!cursorQuery.moveToFirst()) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable unused2) {
                    }
                    return 0;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i2 = 0;
                try {
                    do {
                        try {
                            String[] strArr2 = {cursorQuery.getString(0), cursorQuery.getString(1)};
                            try {
                                j = Long.parseLong(strArr2[0]);
                            } catch (Throwable unused3) {
                                j = -1;
                            }
                            if (j <= jCurrentTimeMillis) {
                                strArr[i2] = strArr2;
                                i2++;
                            }
                            if (i2 < strArr.length) {
                            }
                            cursorQuery.close();
                            return i2;
                        } catch (Throwable th) {
                            th = th;
                            i = i2;
                        }
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return i2;
                } catch (Throwable unused4) {
                    return i2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                MobLog.getInstance().w(th);
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable unused5) {
                    }
                }
                return i;
            } catch (Throwable th3) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable unused6) {
                    }
                }
                throw th3;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a(SparseArray<String> sparseArray) {
            try {
                StringBuilder sb = new StringBuilder();
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append('\'');
                    sb.append(sparseArray.valueAt(i));
                    sb.append('\'');
                }
                try {
                    return SQLiteHelper.delete(c.f13361b, "time in (" + sb.toString() + ")", null);
                } catch (Throwable th) {
                    MobLog.getInstance().w(th);
                    return SQLiteHelper.delete(c.f13361b, "time in (" + sb.toString() + ")", null);
                }
            } catch (Throwable th2) {
                MobLog.getInstance().w(th2);
                return 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SparseArray<String> a(String[][] strArr, int i, DH.DHResponse dHResponse) {
            HashMap<String, Object> map;
            ArrayList arrayList;
            SparseArray<String> sparseArray = new SparseArray<>();
            try {
                map = new HashMap<>();
                map.put(C0759r.b("004ifch"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
                map.put(C0759r.b("006,cb]e(ccch6be"), dHResponse.getDeviceKey());
                map.put(C0759r.b("005Ececjcb-ef"), DH.SyncMtd.getModel());
                map.put(C0759r.b("004Lcbcfchcb"), e.a((MobProduct) null));
                map.put(C0759r.b("011deh$efcjcidgUhMdb<ie"), dHResponse.getDetailNetworkTypeForStatic());
                map.put(C0759r.b("015.cbAchcZdf=eh)efcjcidgebdb]ie"), Integer.valueOf(dHResponse.getDataNtType()));
                arrayList = new ArrayList();
                byte[] bArrRawMD5 = Data.rawMD5(DH.SyncMtd.getManufacturer());
                for (int i2 = 0; i2 < i; i2++) {
                    String[] strArr2 = strArr[i2];
                    try {
                        HashMap mapFromJson = HashonHelper.fromJson(new String(Data.AES128Decode(bArrRawMD5, Base64.decode(strArr2[1], 2)), "utf-8").trim());
                        sparseArray.put(i2, strArr2[0]);
                        arrayList.add(mapFromJson);
                    } catch (Throwable th) {
                        MobLog.getInstance().w(th);
                    }
                }
            } catch (Throwable th2) {
                MobLog.getInstance().w(th2);
            }
            if (arrayList.isEmpty()) {
                return new SparseArray<>();
            }
            map.put(C0759r.b("005'cb:chcXeh"), arrayList);
            map.put(C0759r.b("005hTcjdgVed"), ac.a().b());
            HashMap<String, String> map2 = new HashMap<>();
            map2.put(C0759r.b("013Zdjeh]e]cigjddcbNedh9ch_hGdb"), aa.c());
            map2.put(C0759r.b("004Ocecjchcb"), com.mob.tools.b.c.a(MobSDK.getContext()).d().ai());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = 30000;
            if (!"200".equals(String.valueOf(HashonHelper.fromJson((String) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", networkTimeOut).requestWithoutEncode(false, map2, map, i.a().a("gclg") + "/v6/gcl", false)).get(C0759r.b("006>eh>hch-cfeh"))))) {
                sparseArray.clear();
            }
            return sparseArray;
        }
    }

    private c() {
        try {
            Context context = MobSDK.getContext();
            String str = m.f13471a;
            File dataCacheFile = ResHelper.getDataCacheFile(context, str, true);
            if (dataCacheFile.exists() && dataCacheFile.length() > 209715200) {
                dataCacheFile.delete();
                dataCacheFile = ResHelper.getDataCacheFile(MobSDK.getContext(), str, true);
            }
            f13361b = SQLiteHelper.getDatabase(dataCacheFile.getAbsolutePath(), C0759r.b("008OekBchcSejKeci") + HXBridgeUtil.UNDERLINE_STR + 1);
            f13361b.addField(C0759r.b("004h:chceOe"), C0759r.b("004heTdh<h"), true);
            f13361b.addField(C0759r.b("004?cb2chc"), C0759r.b("004heNdh]h"), true);
            b bVarB = b.b();
            if (bVarB != null) {
                com.mob.commons.a.l.a().a(0L, 180, bVarB);
            }
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
    }

    private static File b(Object... objArr) throws Throwable {
        int i;
        InputStream fileInputStream;
        File file;
        FileOutputStream fileOutputStream;
        h hVarA;
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        String str3 = (String) objArr[4];
        String str4 = (String) objArr[5];
        InputStream inputStream = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            File file2 = new File(MobSDK.getContext().getFilesDir(), C0759r.b("003Aeh<bb"));
            byte[] bArr = (byte[]) objArr[2];
            try {
                i = Integer.parseInt(String.valueOf(objArr[3]));
            } catch (Throwable unused) {
                i = 0;
            }
            if (bArr == null || i <= 0 || bArr.length < i || !str.equals(Data.MD5(bArr, 0, i))) {
                File file3 = new File(file2, C0759r.b("008b!cjYdVdeckeh_bb"));
                if (file3.exists() && str.equals(Data.MD5(file3))) {
                    fileInputStream = new FileInputStream(file3);
                } else {
                    h.a().a(20);
                    file3.delete();
                    fileInputStream = null;
                }
            } else {
                fileInputStream = new ByteArrayInputStream(bArr, 0, i);
            }
            if (fileInputStream != null) {
                try {
                    file = new File(file2, String.valueOf(System.currentTimeMillis()));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file4 = new File(file, file.getName() + C0759r.b("004:ckfcch<i"));
                    try {
                        fileOutputStream = new FileOutputStream(file4);
                        try {
                            Data.AES128Decode(str2, fileInputStream, fileOutputStream);
                            v.a(fileInputStream, fileOutputStream);
                            try {
                                if (j.a().b()) {
                                    h.a().a(14);
                                    com.mob.commons.a.c.a(str, file4, str3, str4);
                                } else {
                                    h.a().a(19);
                                }
                                try {
                                    ResHelper.deleteFileAndFolder(file);
                                } catch (Throwable th) {
                                    th = th;
                                    hVarA = h.a();
                                    hVarA.a(4, th);
                                }
                            } catch (Throwable th2) {
                                try {
                                    h.a().a(6, th2);
                                    try {
                                        ResHelper.deleteFileAndFolder(file);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        hVarA = h.a();
                                        hVarA.a(4, th);
                                    }
                                } finally {
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            v.a(fileInputStream, fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        fileOutputStream = null;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStream = fileInputStream;
                    v.a(inputStream);
                    throw th;
                }
            } else {
                file = null;
                inputStream = fileInputStream;
            }
            v.a(inputStream);
            return file;
        } catch (Throwable th7) {
            th = th7;
            v.a(inputStream);
            throw th;
        }
    }

    public static synchronized c a() {
        if (f13360a == null) {
            f13360a = new c();
        }
        return f13360a;
    }

    public void a(long j, HashMap<String, Object> map) {
        boolean zA = com.mob.commons.b.a();
        MobLog.getInstance().d("DH PD: " + map.get(C0759r.b("004h)dbMie")) + ", to: " + zA, new Object[0]);
        if (zA) {
            z.d.execute(a.b(j, map));
        }
    }

    public static void a(Object... objArr) {
        try {
            try {
                h.a().a(13);
                ResHelper.deleteFileAndFolder(b(objArr));
            } catch (Throwable th) {
                try {
                    h.a().a(5, th);
                    ResHelper.deleteFileAndFolder(null);
                } catch (Throwable th2) {
                    try {
                        ResHelper.deleteFileAndFolder(null);
                    } catch (Throwable th3) {
                        h.a().a(4, th3);
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            h.a().a(4, th4);
        }
    }

    public static void a(final ArrayList<HashMap<String, Object>> arrayList, final com.mob.tools.utils.e<Void> eVar) throws Throwable {
        if (arrayList != null && !arrayList.isEmpty()) {
            DH.requester(MobSDK.getContext()).getDeviceKey().getMIUIVersion().getAdvertisingID().request(new DH.DHResponder() { // from class: com.mob.commons.c.1
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    try {
                        File file = new File(MobSDK.getContext().getFilesDir(), C0759r.b("0035ehee$f"));
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        final ArrayList arrayList2 = new ArrayList();
                        for (HashMap map : arrayList) {
                            try {
                                Boolean bool = (Boolean) map.get(C0759r.b("002cTeh"));
                                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                                String str = (String) map.get(C0759r.b("002(deCf"));
                                String str2 = (String) map.get("m");
                                String str3 = (String) map.get("args");
                                Object obj = map.get(C0759r.b("002Hchcb"));
                                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                                    String strA = e.a((MobProduct) null);
                                    HashMap map2 = new HashMap();
                                    map2.put(C0759r.b("004[cbcfchcb"), strA);
                                    map2.put(C0759r.b("005hOcjdg*ed"), ac.a().b());
                                    map2.put(C0759r.b("004Ucecjchcb"), com.mob.tools.b.c.a(MobSDK.getContext()).d().ah());
                                    map2.put(C0759r.b("010Yehcbdgfj8e%ciehchcjPd"), Integer.valueOf(MobSDK.SDK_VERSION_CODE));
                                    map2.put(C0759r.b("006ciiDdg_eUdb"), u.a());
                                    map2.put(C0759r.b("009ciiQdkOeb8ciSeh"), MobSDK.getAppSecret());
                                    map2.put(C0759r.b("006Kcbcjce7cXchId"), MobSDK.getDomain().getDomain());
                                    map2.put(C0759r.b("010Jdecjci!beFejVhhi?eh"), Boolean.valueOf(MobSDK.checkForceHttps()));
                                    map2.put(C0759r.b("009!decjciYbe dd;i.ccgg"), Boolean.valueOf(MobSDK.checkV6()));
                                    map2.put(C0759r.b("004ebe4dh"), Long.valueOf(((Long) com.mob.commons.b.a(C0759r.b("004ebe6dh"), 5L)).longValue()));
                                    map2.put(C0759r.b("002b2cb"), (String) com.mob.commons.b.a(C0759r.b("002b1cb"), C0759r.b("006Tgdgdgegegege")));
                                    map2.put("usridt", aa.e());
                                    map2.put(C0759r.b("002Mchcb"), obj);
                                    if (!TextUtils.isEmpty(str3)) {
                                        map2.put("args", HashonHelper.fromJson(str3));
                                    }
                                    map2.put(C0759r.b("008Ucb*e5ccchQbe]ddcb"), dHResponse.getDeviceKey());
                                    map2.put(Constants.KEY_IMEI, null);
                                    map2.put(Constants.KEY_IMSI, null);
                                    map2.put("sno", null);
                                    map2.put("ssno", null);
                                    map2.put("miui", dHResponse.getMIUIVersion());
                                    map2.put(C0759r.b("005<cecjcbAef"), DH.SyncMtd.getModel());
                                    map2.put(C0759r.b("007%de_cbhJcjcidb"), DH.SyncMtd.getManufacturer());
                                    map2.put(C0759r.b("005@eeci=cd_cb"), DH.SyncMtd.getBrand());
                                    map2.put(C0759r.b("005c$cbehchcb"), dHResponse.getAdvertisingID());
                                    map2.put(C0759r.b("006cii(cc@eKci"), DH.SyncMtd.getAppVersionName());
                                    map2.put("appVerCode", Integer.valueOf(DH.SyncMtd.getAppVersion()));
                                    map2.put(C0759r.b("011icb1dgPc]diGeTdf$cZceNe"), DH.SyncMtd.getPackageName());
                                    map2.put(C0759r.b("005]eeehehchcb"), null);
                                    map2.put("osint", Integer.valueOf(DH.SyncMtd.getOSVersionInt()));
                                    map2.put("osname", DH.SyncMtd.getOSVersionName());
                                    map2.put("mdpName", MDP.class.getName());
                                    String strFromHashMap = HashonHelper.fromHashMap(map2);
                                    String strCheckHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str);
                                    if (!TextUtils.isEmpty(str2)) {
                                        File file2 = new File(file, str2);
                                        if (zBooleanValue) {
                                            arrayList2.add(file2.getAbsolutePath());
                                        }
                                        c.b(String.valueOf(obj), file2, zBooleanValue, strCheckHttpRequestUrl, str2, strFromHashMap);
                                    }
                                }
                            } catch (Throwable th) {
                                g.a().a(2, 50, th, ResHelper.forceCast(map.get(C0759r.b("002Hchcb")), -1) + "");
                            }
                        }
                        FileUtils.deleteFilesInDirWithFilter(file, new FileFilter() { // from class: com.mob.commons.c.1.1
                            @Override // java.io.FileFilter
                            public boolean accept(File file3) {
                                return !arrayList2.contains(file3.getAbsolutePath());
                            }
                        });
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        } else {
            eVar.a(null);
        }
    }

    public static String a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iArr.length; i++) {
            if (iArr[i] < x.f().length()) {
                sb.append((char) (r2.charAt(iArr[i]) - 2));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final String str, final File file, final boolean z, final String str2, final String str3, final String str4) {
        new Thread(new Runnable() { // from class: com.mob.commons.c.2
            @Override // java.lang.Runnable
            public void run() {
                Throwable th;
                int i;
                FileOutputStream fileOutputStream;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = null;
                    if (z) {
                        try {
                            if (file.exists() && str3.equals(Data.MD5(file))) {
                                if (c.b(str, 5, file.getAbsolutePath(), null, str4)) {
                                    return;
                                }
                                file.delete();
                                return;
                            }
                            int i2 = 6;
                            try {
                                if (file.exists()) {
                                    file.delete();
                                }
                                i = 7;
                                try {
                                    try {
                                        fileOutputStream = new FileOutputStream(file);
                                        try {
                                            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                                            networkTimeOut.readTimout = 60000;
                                            networkTimeOut.connectionTimeout = by.f18323b;
                                            new NetworkHelper().download(str2, fileOutputStream, networkTimeOut);
                                            v.a(fileOutputStream);
                                            if (file.length() <= 0 || !TextUtils.equals(str3, Data.MD5(file))) {
                                                if (file.exists()) {
                                                    file.delete();
                                                    return;
                                                }
                                                return;
                                            } else {
                                                if (c.b(str, 7, file.getAbsolutePath(), null, str4)) {
                                                    return;
                                                }
                                                file.delete();
                                                return;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            v.a(fileOutputStream);
                                            if (file.length() > 0 && TextUtils.equals(str3, Data.MD5(file))) {
                                                if (!c.b(str, 7, file.getAbsolutePath(), null, str4)) {
                                                    file.delete();
                                                }
                                                i2 = 7;
                                            } else if (file.exists()) {
                                                file.delete();
                                            }
                                            try {
                                                throw th;
                                            } catch (Throwable th3) {
                                                i = i2;
                                                th = th3;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    fileOutputStream = null;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                i = 6;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            i = 5;
                        }
                    } else {
                        if (file.exists()) {
                            file.delete();
                        }
                        try {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                try {
                                    NetworkHelper.NetworkTimeOut networkTimeOut2 = new NetworkHelper.NetworkTimeOut();
                                    networkTimeOut2.readTimout = 60000;
                                    networkTimeOut2.connectionTimeout = by.f18323b;
                                    new NetworkHelper().download(str2, byteArrayOutputStream2, networkTimeOut2);
                                    v.a(byteArrayOutputStream2);
                                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                    if (byteArray.length <= 0 || !TextUtils.equals(str3, Data.MD5(byteArray))) {
                                        return;
                                    }
                                    try {
                                        c.b(str, 9, null, byteArray, str4);
                                        return;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        i = 9;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    v.a(byteArrayOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                i = 8;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                        }
                    }
                } catch (Throwable th12) {
                    th = th12;
                    i = 13;
                }
                g.a().a(5, i, th, str);
                MobLog.getInstance().d(th);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(String str, int i, String str2, byte[] bArr, String str3) {
        try {
            Method method = null;
            boolean z = false;
            for (Method method2 : com.mob.tools.c.a.class.getMethods()) {
                Annotation[] annotations = method2.getAnnotations();
                if (annotations != null) {
                    int length = annotations.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        Annotation annotation = annotations[i2];
                        if (annotation != null && annotation.annotationType() == com.mob.tools.c.b.class) {
                            method = method2;
                            z = true;
                            break;
                        }
                        i2++;
                    }
                    if (z) {
                        break;
                    }
                }
            }
            if (bArr != null) {
                com.mob.commons.cc.a.a(MobSDK.getContext(), bArr, str3, method);
            } else {
                com.mob.commons.cc.a.a(MobSDK.getContext(), str2, str3, method);
            }
            return true;
        } catch (Throwable th) {
            try {
                g.a().a(6, i, th, str);
                MobLog.getInstance().d(th);
            } catch (Throwable unused) {
            }
            return false;
        }
    }
}
