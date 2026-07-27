package defpackage;

import android.content.Context;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import defpackage.fs3;
import io.flutter.plugin.common.MethodChannel;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class x91 implements LocalMethodCallHandler {
    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(bt.A, "1");
        linkedHashMap.put(DispatchConstants.PLATFORM, AnalyticsConstants.SDK_TYPE);
        linkedHashMap.put("systemName", AnalyticsConstants.SDK_TYPE);
        fs3.a aVar = fs3.f21343a;
        linkedHashMap.put("version", aVar.n());
        linkedHashMap.put("appVersion", aVar.o(context));
        linkedHashMap.put("deviceId", aVar.g(context));
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.p(context));
        sb.append('*');
        sb.append(aVar.l(context));
        linkedHashMap.put("screenPixel", sb.toString());
        linkedHashMap.put("density", Float.valueOf(aVar.a(context)));
        linkedHashMap.put("manufacturer", aVar.h());
        linkedHashMap.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, aVar.j());
        linkedHashMap.put("brand", aVar.c());
        linkedHashMap.put(Constants.KEY_MODEL, aVar.i());
        linkedHashMap.put("board", aVar.b());
        linkedHashMap.put("fingerprint", aVar.d());
        linkedHashMap.put("hardware", aVar.e());
        linkedHashMap.put(Constants.KEY_HOST, aVar.f());
        linkedHashMap.put("sdk", Integer.valueOf(aVar.k()));
        if (result != null) {
            result.success(d(0, linkedHashMap));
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
