package defpackage;

import android.content.Context;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.p;

/* JADX INFO: loaded from: classes3.dex */
public final class e33 implements LocalMethodCallHandler {
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        if (!(obj instanceof Map)) {
            if (result != null) {
                result.success(b(-1, "参数错误"));
                return;
            }
            return;
        }
        Object obj2 = ((Map) obj).get("files");
        if (!(obj2 instanceof List) || ((List) obj2).isEmpty()) {
            if (result != null) {
                result.success(b(-1, "参数错误"));
                return;
            }
            return;
        }
        Iterable iterable = (Iterable) obj2;
        ArrayList arrayList = new ArrayList(p.s(iterable, 10));
        Iterator it = iterable.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String string = next != null ? next.toString() : null;
            if (!(string == null || string.length() == 0)) {
                if (!xv0.c(context, string)) {
                    i = xv0.d(string) ? 1 : -1;
                }
            }
            arrayList.add(Integer.valueOf(i));
        }
        if (result != null) {
            result.success(d(0, arrayList));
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
