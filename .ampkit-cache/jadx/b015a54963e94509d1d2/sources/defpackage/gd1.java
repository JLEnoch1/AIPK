package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.pro.f;
import defpackage.es3;
import java.util.Map;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes.dex */
public final class gd1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21531a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        private final String b(Context context) {
            String strM = ii3.m(context);
            String strK = ii3.k(context);
            String strA = es3.f20589a.a(context);
            Log.i("ZCY-PUSH", "pushId:" + strK + " androidDeviceId:" + strA + " uuid:" + strM);
            if (!TextUtils.isEmpty(strK)) {
                strM = strK;
            }
            if (TextUtils.isEmpty(strA)) {
                strA = strM;
            }
            pn1.e(strA, "deviceId");
            return strA;
        }

        public final Map<String, Object> a(Context context) {
            pn1.f(context, f.X);
            return b0.k(k14.a("tokenType", ii3.l(context)), k14.a("accessToken", ii3.b(context)), k14.a("userAgent", ad1.a(context)), k14.a("_zcy_log_client_uuid", ii3.m(context)));
        }

        public final Map<String, Object> c(Context context) {
            pn1.f(context, f.X);
            es3.a aVar = es3.f20589a;
            return b0.k(k14.a("allowBind", Boolean.valueOf(ii3.a(context))), k14.a("userId", ii3.i(context)), k14.a("deviceId", b(context)), k14.a("pushDeviceId", ii3.k(context)), k14.a("appChannel", t54.f26395a.a(context)), k14.a("versionName", aVar.d(context)), k14.a("osVersion", aVar.c()));
        }
    }
}
