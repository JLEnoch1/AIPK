package defpackage;

import android.content.Context;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class t53 implements LocalMethodCallHandler {
    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        String string;
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        if (!(obj instanceof Map)) {
            if (result != null) {
                result.success(b(-4, "param format must be JSONObject"));
                return;
            }
            return;
        }
        Object obj2 = ((Map) obj).get("key");
        if (obj2 == null || (string = obj2.toString()) == null) {
            string = "";
        }
        ji3.i(context, string, null);
        if (result != null) {
            String strF = ji3.f(context, string);
            pn1.e(strF, "getString(context, key)");
            result.success(d(0, strF));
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
}
