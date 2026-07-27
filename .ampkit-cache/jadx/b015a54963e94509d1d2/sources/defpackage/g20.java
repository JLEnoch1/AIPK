package defpackage;

import android.content.Context;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes.dex */
public final class g20 implements ia2 {
    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        if (result != null) {
            result.success(new sb1().r(a0.f(k14.a("mobile_privacy_url", ii3.j(context)))));
        }
    }
}
