package defpackage;

import android.content.Context;
import com.taobao.agoo.a.a.b;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c44 implements ia2 {
    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        try {
            pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
            ii3.q(context, new JSONObject((String) obj).optString("aid"));
            if (result != null) {
                result.success(b.JSON_SUCCESS);
            }
        } catch (Exception e) {
            System.out.print((Object) ("UpdateAidHandler 设置aid发生异常: " + e));
            if (result != null) {
                result.error("-1", "设置aid发生异常", e);
            }
        }
    }
}
