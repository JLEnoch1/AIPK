package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class vo0 implements LocalMethodCallHandler {
    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        if (e(obj, result) != null) {
            Intent intent = new Intent("ENTER_IM_SESSION_SCENE_ACTION");
            intent.putExtra("arguments", new sb1().r(obj));
            LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
            if (result != null) {
                result.success(d(0, "finish success"));
            }
        }
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public Object b(int i, String str) {
        return LocalMethodCallHandler.DefaultImpls.b(this, i, str);
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public boolean c(Context context) {
        return LocalMethodCallHandler.DefaultImpls.d(this, context);
    }

    public Object d(int i, Object obj) {
        return LocalMethodCallHandler.DefaultImpls.c(this, i, obj);
    }

    public Map<?, ?> e(Object obj, MethodChannel.Result result) {
        return LocalMethodCallHandler.DefaultImpls.e(this, obj, result);
    }
}
