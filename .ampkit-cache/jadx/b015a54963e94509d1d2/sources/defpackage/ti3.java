package defpackage;

import android.content.Context;
import cn.sharesdk.dingding.friends.Dingding;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;
import com.example.config.APPConfig;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.mob.MobSDK;
import com.mob.PrivacyPolicy;
import com.umeng.analytics.pro.f;
import kotlin.collections.b0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ti3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26507a = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: ti3$a$a, reason: collision with other inner class name */
        public static final class C0721a implements PrivacyPolicy.OnPolicyListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f26508a;

            C0721a(Context context) {
                this.f26508a = context;
            }

            @Override // com.mob.PrivacyPolicy.OnPolicyListener
            public void onComplete(PrivacyPolicy privacyPolicy) {
                ii3.x(this.f26508a, privacyPolicy != null ? privacyPolicy.getContent() : null);
            }

            @Override // com.mob.PrivacyPolicy.OnPolicyListener
            public void onFailure(Throwable th) {
            }
        }

        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        private final void a(Context context) {
            APPConfig aPPConfig = APPConfig.INSTANCE;
            MobSDK.init(context, aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getMobShareAppKey(), aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getMobShareSecret());
            String str = Wechat.NAME;
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            ShareSDK.setPlatformDevInfo(str, b0.j(k14.a("AppId", aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getMobShareWeChatAppId()), k14.a("AppSecret", aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getMobShareWeChatAppKey()), k14.a("BypassApproval", bool), k14.a("Enable", bool2)));
            ShareSDK.setPlatformDevInfo(WechatMoments.NAME, b0.j(k14.a("AppId", aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getMobShareWeChatMomentsAppId()), k14.a("AppSecret", aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getMobShareWeChatMomentsAppKey()), k14.a("BypassApproval", bool), k14.a("Enable", bool2)));
            ShareSDK.setPlatformDevInfo(Dingding.NAME, b0.j(k14.a("AppId", aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getMobDingdingAppId()), k14.a("AppSecret", aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getMobDingdingAppSecret()), k14.a("BypassApproval", bool), k14.a("Enable", bool2)));
        }

        public final void b(Context context) {
            pn1.f(context, f.X);
            a(context);
            MobSDK.submitPolicyGrantResult(true);
            PrivacyPolicy.getPrivacyPolicyAsync(1, new C0721a(context));
        }

        public final void c(JSONObject jSONObject, oi3 oi3Var) {
            pn1.f(jSONObject, RemoteMessageConst.MessageBody.PARAM);
            pn1.f(oi3Var, "shareCompleteHandler");
            new qi3(oi3Var).a(jSONObject);
        }
    }
}
