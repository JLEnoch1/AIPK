package com.mob.commons;

import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class u {
    public static void a(boolean z) {
        try {
            x.a(z);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
    }

    public static int b() {
        int iD = x.d();
        if (iD == 1) {
            return 1;
        }
        return iD == 0 ? -1 : 0;
    }

    public static boolean c() {
        int iB = b();
        if (iB == 2 || iB == 1) {
            return b.b();
        }
        return false;
    }

    public static boolean d() {
        int iB = b();
        if (iB != 2 && iB != 1) {
            return true;
        }
        x.g();
        return true ^ b.a();
    }

    public static HashMap<String, Object> e() {
        final HashMap<String, Object>[] mapArr = {new HashMap<>()};
        DH.requester(MobSDK.getContext()).getCarrier().getDetailNetworkTypeForStatic().getMIUIVersion().getSignMD5().getODH().request(new DH.DHResponder() { // from class: com.mob.commons.u.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                mapArr[0] = u.a(dHResponse.getDetailNetworkTypeForStatic());
                mapArr[0].put(s.a("006%fidcehdd%fXdj"), Integer.valueOf(MobSDK.SDK_VERSION_CODE));
                mapArr[0].put(s.a("004Wdcdgdidc"), e.a((MobProduct) null));
                mapArr[0].put(s.a("006djjFdd_fNdj"), Integer.valueOf(DH.SyncMtd.getAppVersion()));
                mapArr[0].put(s.a("007cd9djdjdiPf]dj"), dHResponse.getCarrier());
                mapArr[0].put(s.a("005>dfdkdcEfg"), DH.SyncMtd.getModel());
                mapArr[0].put(s.a("0073ef8dci dkdjec"), DH.SyncMtd.getManufacturer());
                mapArr[0].put(s.a("006'fiecfidd f5dj"), DH.SyncMtd.getOSVersionName());
                mapArr[0].put(s.a("005Wdgdidd+fXdj"), dHResponse.getMIUIVersion());
                mapArr[0].put(s.a("009SfiecfiddOf;djdi'ei"), Integer.valueOf(DH.SyncMtd.getOSVersionInt()));
                mapArr[0].put(s.a("010cg+di=fei@fcdidfYf"), Long.valueOf(System.currentTimeMillis()));
                mapArr[0].put(s.a("006djj-dfdchi"), dHResponse.getSignMD5());
                mapArr[0].put(s.a("005:ffdj-deBdc"), DH.SyncMtd.getBrand());
                mapArr[0].put("usridt", aa.c());
                mapArr[0].put(s.a("004<dfdkdidc"), dHResponse.getODH());
            }
        });
        return mapArr[0];
    }

    public static String a() {
        if (TextUtils.isEmpty(C0759r.f13497a) && MobSDK.getContext() != null) {
            C0759r.a(MobSDK.getContext());
        }
        if (TextUtils.isEmpty(C0759r.f13497a)) {
            return C0759r.f13499c;
        }
        return C0759r.f13497a;
    }

    public static HashMap<String, Object> a(String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(s.a("006djj-eh)fHec"), a());
        map.put(s.a("006djjjQehej"), DH.SyncMtd.getPackageName());
        map.put(s.a("006djjGdd;fXdj"), DH.SyncMtd.getAppVersionName());
        map.put(s.a("004jgdi"), String.valueOf(DH.SyncMtd.getPlatformCode()));
        map.put(s.a("011efi[fgdkdjehVi$ec_jf"), str);
        String strB = e.b();
        if (!TextUtils.isEmpty(strB)) {
            map.put(s.a("004Mdcdgdidc"), strB);
        }
        return map;
    }

    public static String a(String str, String str2, String str3, boolean z) {
        if (d()) {
            MobLog.getInstance().d("isForb: true", new Object[0]);
            return null;
        }
        return i.a().a(str, str2, str3, z);
    }
}
