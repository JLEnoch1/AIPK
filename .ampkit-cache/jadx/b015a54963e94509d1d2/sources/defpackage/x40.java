package defpackage;

import android.content.Context;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class x40 implements LocalMethodCallHandler {
    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        String string;
        String string2;
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        Map<?, ?> mapE = e(obj, result);
        if (mapE != null) {
            Object obj2 = mapE.get("label");
            String str2 = "";
            if (obj2 == null || (string = obj2.toString()) == null) {
                string = "";
            }
            Object obj3 = mapE.get("text");
            if (obj3 != null && (string2 = obj3.toString()) != null) {
                str2 = string2;
            }
            nx.f24676a.a(context, string, str2);
            if (result != null) {
                result.success(d(0, "复制" + str2 + "成功"));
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
