package defpackage;

import android.content.Context;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class ri3 implements LocalMethodCallHandler {

    public static final class a implements ni3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MethodChannel.Result f25925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ri3 f25926b;

        a(MethodChannel.Result result, ri3 ri3Var) {
            this.f25925a = result;
            this.f25926b = ri3Var;
        }

        @Override // defpackage.ni3
        public void a(int i, String str) {
            MethodChannel.Result result;
            pn1.f(str, "msg");
            boolean z = i >= 0;
            if (z) {
                MethodChannel.Result result2 = this.f25925a;
                if (result2 != null) {
                    result2.success(this.f25926b.d(i, str));
                    return;
                }
                return;
            }
            if (z || (result = this.f25925a) == null) {
                return;
            }
            result.success(this.f25926b.b(i, str));
        }
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, com.umeng.ccg.a.z);
        Map<?, ?> mapE = e(obj, result);
        if (mapE != null) {
            ui3.f26804a.a(new JSONObject(mapE), new a(result, this));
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
