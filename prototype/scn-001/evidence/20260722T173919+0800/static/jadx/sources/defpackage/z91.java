package defpackage;

import android.content.Context;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes3.dex */
public final class z91 implements LocalMethodCallHandler {
    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        br1 br1VarC = ji3.c(context);
        if (result != null) {
            pn1.e(br1VarC, "jsonObject");
            result.success(d(0, br1VarC));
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
