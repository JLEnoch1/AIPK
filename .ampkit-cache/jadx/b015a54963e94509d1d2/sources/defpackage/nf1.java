package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes.dex */
public final class nf1 implements ia2 {
    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        if (obj != null) {
            Intent intent = new Intent("EVALUATE_MESSAGE_STATUS_ACTION");
            intent.putExtra("arguments", obj.toString());
            LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
        }
    }
}
