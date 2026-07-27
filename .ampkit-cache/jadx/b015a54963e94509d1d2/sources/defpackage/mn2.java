package defpackage;

import android.content.Context;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class mn2 implements ia2 {
    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        if (obj instanceof Map) {
            IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context, "wx3ed9d996a169c38a");
            pn1.e(iwxapiCreateWXAPI, "createWXAPI(context, appId)");
            WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
            Map map = (Map) obj;
            Object obj2 = map.get("userName");
            if (obj2 == null) {
                obj2 = "";
            }
            req.userName = (String) obj2;
            Object obj3 = map.get(FileAttachment.KEY_PATH);
            req.path = (String) (obj3 != null ? obj3 : "");
            Object obj4 = map.get("miniProgramType");
            if (obj4 == null) {
                obj4 = 0;
            }
            req.miniprogramType = ((Integer) obj4).intValue();
            boolean zSendReq = iwxapiCreateWXAPI.sendReq(req);
            if (result != null) {
                result.success(Boolean.valueOf(zSendReq));
            }
        }
    }
}
