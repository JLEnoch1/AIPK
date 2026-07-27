package defpackage;

import android.content.Context;
import cn.gov.zcy.gpcclient.GPCClientApp;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes.dex */
public final class z3 implements ia2 {
    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        GPCClientApp.f2550c.d().b();
        if (result != null) {
            result.success("回退到首页.");
        }
    }
}
