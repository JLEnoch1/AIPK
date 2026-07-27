package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.alibaba.sdk.android.push.honor.HonorRegister;
import com.alibaba.sdk.android.push.huawei.HuaWeiRegister;
import com.alibaba.sdk.android.push.register.MeizuRegister;
import com.alibaba.sdk.android.push.register.MiPushRegister;
import com.alibaba.sdk.android.push.register.VivoRegister;
import com.umeng.analytics.pro.f;

/* JADX INFO: loaded from: classes.dex */
public final class r23 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25792a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public static final class b implements k20 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25793a;

        b(Context context) {
            this.f25793a = context;
        }

        @Override // defpackage.k20
        public void a(String str, String str2) {
            Log.i("PushInitialize", "CONNECT SUCCESS: " + str2);
            ii3.y(this.f25793a, str2);
            if (ii3.a(this.f25793a)) {
                Log.i("PushInitialize", "Push注册成功，绑定设备");
                LocalBroadcastManager.getInstance(this.f25793a).sendBroadcast(new Intent("DEVICE_BIND"));
            }
        }

        @Override // defpackage.k20
        public void onFailed(String str, String str2) {
            Log.i("PushInitialize", "CONNECT FAILED. " + str2);
        }
    }

    public void a(Context context) {
        pn1.f(context, f.X);
        t23.a().c(context, new b(context));
        MiPushRegister.register(context.getApplicationContext(), "2882303761517916143", "5671791664143");
        Application application = (Application) context;
        HuaWeiRegister.register(application, "100553501");
        MeizuRegister.register(context.getApplicationContext(), "129384", "8f0e216a206b46128bd9c729a85e945a");
        VivoRegister.register(context.getApplicationContext());
        HonorRegister.register(application);
    }
}
