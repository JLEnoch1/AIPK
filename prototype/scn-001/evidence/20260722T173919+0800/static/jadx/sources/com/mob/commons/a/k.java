package com.mob.commons.a;

import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.ab;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ResHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class k extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f13284c;
    private long d;
    private ArrayList<HashMap<String, String>> e;

    public k() {
        super(com.mob.commons.m.a("002hb"), 0L, com.mob.commons.m.a("004hbSdgbh"), 300L, c.a(com.mob.commons.m.a("002hb"), (Long) 0L));
        this.f13284c = null;
        this.d = 0L;
        this.e = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(MobSDK.getContext(), com.mob.commons.m.f13473c, true);
            if (!dataCacheFile.getParentFile().exists()) {
                dataCacheFile.getParentFile().mkdirs();
            }
            if (!dataCacheFile.exists()) {
                dataCacheFile.createNewFile();
            }
            this.f13284c = dataCacheFile.getAbsolutePath();
            this.d = ab.a().b(ab.f13308b, -1L);
        } catch (Throwable unused) {
        }
    }

    private boolean m() {
        try {
            File file = new File(this.f13284c);
            file.delete();
            file.createNewFile();
            return true;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return false;
        }
    }

    private HashMap<String, String> b(ArrayList<HashMap<String, String>> arrayList, String str) {
        for (HashMap<String, String> map : arrayList) {
            if (str.equals(map.get(com.mob.commons.m.a("003hKcfch")))) {
                return map;
            }
        }
        return new HashMap<>();
    }

    @Override // com.mob.commons.a.c
    protected void a() {
        DH.requester(MobSDK.getContext()).getIAForce(false, false).request(new DH.DHResponder() { // from class: com.mob.commons.a.k.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                ArrayList arrayListA = k.this.a(dHResponse.getIAForce(new int[0]));
                if (!TextUtils.isEmpty(k.this.f13284c)) {
                    k kVar = k.this;
                    kVar.a((ArrayList<HashMap<String, String>>) arrayListA, kVar.f13284c, DH.SyncMtd.getModel());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - k.this.d < ((Long) k.this.a(com.mob.commons.m.a("005hb3ch3bh"), 3600L)).longValue() * 1000 || !k.this.b((ArrayList<HashMap<String, String>>) arrayListA)) {
                    return;
                }
                k.this.d = ab.a().b(ab.f13308b, -1L);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<HashMap<String, String>> a(ArrayList<HashMap<String, String>> arrayList) throws Throwable {
        ArrayList<HashMap<String, String>> arrayListA = !TextUtils.isEmpty(this.f13284c) ? a(this.f13284c, DH.SyncMtd.getModel()) : null;
        if (arrayListA == null) {
            arrayListA = new ArrayList<>();
        }
        if (arrayListA.isEmpty()) {
            ab.a().a("key_rcdat", System.currentTimeMillis());
        }
        ArrayList<HashMap<String, String>> arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty() || com.mob.commons.b.f13317a) {
            com.mob.commons.b.f13317a = false;
            this.e = arrayList;
        }
        ArrayList<HashMap<String, String>> arrayList3 = this.e;
        if (arrayList3 != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                HashMap<String, String> map = arrayList3.get(i);
                String str = map != null ? map.get(com.mob.commons.m.a("003h%cfch")) : null;
                if (!TextUtils.isEmpty(str) && a(str)) {
                    HashMap<String, String> mapB = b(arrayListA, str);
                    mapB.put(com.mob.commons.m.a("003h>cfch"), str);
                    mapB.put(com.mob.commons.m.a("004cb?bdKd"), map.get(com.mob.commons.m.a("004cb?bdKd")));
                    mapB.put(com.mob.commons.m.a("007Wbb]dXbhdgbgbi.c"), map.get(com.mob.commons.m.a("007Wbb]dXbhdgbgbi.c")));
                    int i2 = mapB.get(com.mob.commons.m.a("008Cbhbe<cg-bgbd-dTdg")) == null ? 0 : Integer.parseInt(String.valueOf(mapB.get(com.mob.commons.m.a("008Cbhbe<cg-bgbd-dTdg"))));
                    mapB.put(com.mob.commons.m.a("008[bhbeZcgXbgbd)dMdg"), (((long) i2) + l()) + "");
                    if (!a(arrayListA, str)) {
                        arrayListA.add(mapB);
                    }
                }
            }
        }
        return arrayListA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(ArrayList<HashMap<String, String>> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return false;
        }
        try {
            HashMap<String, Object> map = new HashMap<>();
            map.put(com.mob.commons.m.a("008Qbh[daZbibhbaXbg"), Long.valueOf(ab.a().b("key_rcdat", -1L)));
            a(0L, "PRTMT", arrayList, map, false);
        } catch (Throwable unused) {
        }
        ab.a().a(ab.f13308b, System.currentTimeMillis());
        return m();
    }

    private static ArrayList<HashMap<String, String>> b(String str) {
        try {
            ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
            if (TextUtils.isEmpty(str)) {
                return arrayList;
            }
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(HashonHelper.fromJson(jSONArray.getJSONObject(i).toString()));
            }
            return arrayList;
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return new ArrayList<>();
        }
    }

    private boolean a(final String str) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        DH.requester(MobSDK.getContext()).getMpfof(true, str, 0).request(new DH.DHResponder() { // from class: com.mob.commons.a.k.2
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                boolean z = false;
                Object mpfof = dHResponse.getMpfof(new int[0]);
                if (mpfof == null) {
                    atomicBoolean.set(false);
                    return;
                }
                ApplicationInfo applicationInfoA = com.mob.tools.c.a(mpfof, str);
                if (applicationInfoA != null) {
                    int i = applicationInfoA.flags;
                    boolean z2 = (i & 1) == 0 && (i & 128) == 0;
                    boolean z3 = (i & 2097152) == 0;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    if (z2 && z3) {
                        z = true;
                    }
                    atomicBoolean2.set(z);
                }
            }
        });
        return atomicBoolean.get();
    }

    private boolean a(ArrayList<HashMap<String, String>> arrayList, String str) {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().get(com.mob.commons.m.a("003hHcfch")))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ArrayList<HashMap<String, String>> arrayList, String str, String str2) {
        ResHelper.writeToFileNoCompress(new File(str), a(str2, arrayList));
    }

    private ArrayList<HashMap<String, String>> a(String str, String str2) {
        return a(str2, ResHelper.readFromFileNoCompress(new File(str)));
    }

    private static byte[] a(String str, ArrayList<HashMap<String, String>> arrayList) {
        new HashonHelper();
        String strFromObject = HashonHelper.fromObject(arrayList);
        try {
            return Data.AES128Encode(str, strFromObject);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return strFromObject.getBytes();
        }
    }

    private static ArrayList<HashMap<String, String>> a(String str, byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    return b(Data.AES128PaddingDecode(str.getBytes("UTF-8"), bArr));
                }
            } catch (Throwable th) {
                MobLog.getInstance().w(th);
                return new ArrayList<>();
            }
        }
        return new ArrayList<>();
    }
}
