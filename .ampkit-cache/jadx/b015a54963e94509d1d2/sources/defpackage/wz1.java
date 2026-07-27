package defpackage;

import android.content.Context;
import com.taobao.agoo.a.a.b;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class wz1 implements ia2 {
    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        try {
            pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
            JSONObject jSONObject = new JSONObject((String) obj);
            System.out.print((Object) ("LoginInfoSettingHandler 设置Native登录状态:" + jSONObject));
            ii3.t(context, jSONObject);
            ii3.v(context, jSONObject.optInt("status", Integer.MIN_VALUE));
            ii3.u(context, jSONObject.optString("operatorId"));
            ii3.w(context, jSONObject.optLong("userId"));
            ii3.z(context, jSONObject.optString("tokenType"));
            ii3.p(context, jSONObject.optString("accessToken"));
            ii3.r(context, jSONObject.optString("districtCode"));
            ii3.s(context, jSONObject.optString("districtName"));
            ii3.A(context, jSONObject.optString("userType"));
            if (result != null) {
                result.success(b.JSON_SUCCESS);
            }
        } catch (Exception e) {
            System.out.print((Object) ("LoginInfoSettingHandler 设置Native登录状态发生异常: " + e));
            if (result != null) {
                result.error("-1", "设置Native登录状态发生异常", e);
            }
        }
    }
}
