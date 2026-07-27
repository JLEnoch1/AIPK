package com.baidu.mshield.x6.e;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f5680a;

    public g(Context context, int i) {
        this.f5680a = context;
    }

    public JSONObject a() {
        try {
            return b();
        } catch (Throwable th) {
            a(th);
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(50:5|6|7|8|9|10|11|12|13|14|15|16|(1:18)(1:19)|20|21|22|23|24|25|124|26|(1:30)|31|(1:33)(1:34)|35|36|(1:38)(1:39)|40|41|42|(1:44)(1:45)|46|50|51|52|(2:128|53)|(15:55|(1:57)(1:59)|120|60|118|61|76|77|78|(1:80)|81|(9:83|84|85|(4:89|(2:92|90)|130|93)|94|95|96|97|98)|99|(2:101|(3:103|(4:107|(2:110|108)|131|111)|112))|113)(9:67|77|78|(0)|81|(0)|99|(0)|113)|70|71|126|72|76|77|78|(0)|81|(0)|99|(0)|113) */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x019a, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x019b, code lost:
    
        com.baidu.mshield.x6.f.f.b(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0278 A[Catch: all -> 0x02f6, TryCatch #2 {all -> 0x02f6, blocks: (B:3:0x0008, B:5:0x0022, B:7:0x002b, B:9:0x0034, B:11:0x0045, B:13:0x0056, B:15:0x0078, B:20:0x0087, B:22:0x008c, B:24:0x0095, B:50:0x00fc, B:52:0x0112, B:78:0x01a2, B:81:0x01a9, B:83:0x01d2, B:85:0x01fa, B:87:0x0208, B:89:0x020e, B:90:0x0212, B:92:0x0218, B:93:0x0222, B:94:0x0236, B:96:0x025e, B:98:0x0267, B:99:0x026e, B:101:0x0278, B:103:0x0284, B:105:0x02a3, B:107:0x02a9, B:108:0x02ad, B:110:0x02b3, B:111:0x02bd, B:112:0x02d1, B:113:0x02d6, B:70:0x018d, B:75:0x019b, B:49:0x00f9, B:26:0x00b5, B:35:0x00dc, B:40:0x00e6, B:42:0x00eb, B:46:0x00f4, B:72:0x0192), top: B:122:0x0008, inners: #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d2 A[Catch: all -> 0x02f6, TRY_LEAVE, TryCatch #2 {all -> 0x02f6, blocks: (B:3:0x0008, B:5:0x0022, B:7:0x002b, B:9:0x0034, B:11:0x0045, B:13:0x0056, B:15:0x0078, B:20:0x0087, B:22:0x008c, B:24:0x0095, B:50:0x00fc, B:52:0x0112, B:78:0x01a2, B:81:0x01a9, B:83:0x01d2, B:85:0x01fa, B:87:0x0208, B:89:0x020e, B:90:0x0212, B:92:0x0218, B:93:0x0222, B:94:0x0236, B:96:0x025e, B:98:0x0267, B:99:0x026e, B:101:0x0278, B:103:0x0284, B:105:0x02a3, B:107:0x02a9, B:108:0x02ad, B:110:0x02b3, B:111:0x02bd, B:112:0x02d1, B:113:0x02d6, B:70:0x018d, B:75:0x019b, B:49:0x00f9, B:26:0x00b5, B:35:0x00dc, B:40:0x00e6, B:42:0x00eb, B:46:0x00f4, B:72:0x0192), top: B:122:0x0008, inners: #3, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject b() {
        /*
            Method dump skipped, instruction units count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x6.e.g.b():org.json.JSONObject");
    }

    public final void a(Throwable th) {
        com.baidu.mshield.x6.f.f.b(th);
    }

    public static String a(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return null;
            }
            String stringExtra = intentRegisterReceiver.getStringExtra("technology");
            return TextUtils.isEmpty(stringExtra) ? "unknown" : stringExtra;
        } catch (Exception e) {
            com.baidu.mshield.x6.f.f.b(e);
            return null;
        }
    }
}
