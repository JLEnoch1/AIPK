package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class fd5 implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f20779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vg5 f20780b;

    public fd5(vg5 vg5Var, boolean z) {
        this.f20780b = vg5Var;
        this.f20779a = z;
    }

    @Override // java.util.concurrent.Callable
    public String call() {
        Context contextA = this.f20780b.a();
        vl5 vl5Var = new vl5("up_msg_request_push_token", null);
        vl5Var.e = i55.b(contextA);
        String pushToken = ((u23) vg5.b(this.f20780b, ft4.f21351c.a(vl5Var))).getPushToken();
        if (!TextUtils.isEmpty(pushToken)) {
            mb5.f24159b.b(this.f20780b.a(), pushToken);
            if (this.f20779a) {
                vg5 vg5Var = this.f20780b;
                vg5Var.getClass();
                if (!TextUtils.isEmpty(pushToken)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("event_type", "down_msg_receive_token");
                    bundle.putString("push_token", pushToken);
                    e65 e65Var = new e65();
                    Context contextA2 = vg5Var.a();
                    Log.i("MessengerSrvConnection", "start bind service.");
                    try {
                        Intent intent = new Intent();
                        intent.setPackage(contextA2.getPackageName());
                        intent.setAction("com.hihonor.push.action.MESSAGING_EVENT");
                        Context applicationContext = contextA2.getApplicationContext();
                        e65Var.f20394c = applicationContext;
                        e65Var.f20393b = bundle;
                        if (applicationContext.bindService(intent, e65Var, 1)) {
                            Log.i("MessengerSrvConnection", "bind service succeeded.");
                        } else {
                            Log.e("MessengerSrvConnection", "bind service failed.");
                        }
                    } catch (Exception e) {
                        Log.e("MessengerSrvConnection", "bind service failed." + e.getMessage());
                    }
                }
            }
        }
        return pushToken;
    }
}
