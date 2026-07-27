package com.beizi.fusion.tool;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.beizi.fusion.BeiZis;
import com.beizi.fusion.d.a.b;
import com.beizi.fusion.model.RequestInfo;

/* JADX INFO: loaded from: classes2.dex */
public class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f7346a = "OaidUtil";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f7348c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b.a f7347b = new b.a() { // from class: com.beizi.fusion.tool.ad.1
        @Override // com.beizi.fusion.d.a.b.a
        public void a(@NonNull String str) {
            Log.e(ad.f7346a, "code cn Oaid:" + str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String unused = ad.f7348c = str;
            Context contextE = com.beizi.fusion.c.b.a().e();
            an.a(contextE, "__OAID__", (Object) ad.f7348c);
            an.a(contextE, "__CNOAID__", (Object) ad.f7348c);
            if (RequestInfo.getInstance(contextE).getDevInfo() != null) {
                if (ae.b() && BeiZis.isLimitPersonalAds()) {
                    return;
                }
                RequestInfo.getInstance(contextE).getDevInfo().setOaid(ad.f7348c);
                RequestInfo.getInstance(contextE).getDevInfo().setCnOaid(ad.f7348c);
            }
        }
    };
    private static boolean d = true;
}
