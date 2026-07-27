package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import cn.gov.zcy.gpcclient.ui.activity.ZcyMainActivity;
import com.netease.nimlib.sdk.NimIntent;
import com.netease.nimlib.sdk.mixpush.MixPushMessageHandler;
import com.netease.nimlib.sdk.msg.MessageBuilder;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ii4 implements MixPushMessageHandler {
    private ComponentName a(Context context) {
        return new ComponentName(context, (Class<?>) ZcyMainActivity.class);
    }

    @Override // com.netease.nimlib.sdk.mixpush.MixPushMessageHandler
    public boolean cleanMixPushNotifications(int i) {
        return true;
    }

    @Override // com.netease.nimlib.sdk.mixpush.MixPushMessageHandler
    public boolean onNotificationClicked(Context context, Map<String, String> map) {
        if (map == null) {
            return false;
        }
        Log.e("ZcyMixPushMessage", "onNotificationClicked1");
        String str = map.get("sessionID");
        if (str == null) {
            str = map.get("sessionId");
        }
        String strName = SessionTypeEnum.P2P.name();
        if (str == null || strName == null) {
            return false;
        }
        Log.e("ZcyMixPushMessage", "onNotificationClicked2");
        ArrayList arrayList = new ArrayList();
        IMMessage iMMessageCreateEmptyMessage = MessageBuilder.createEmptyMessage(str, SessionTypeEnum.valueOf(strName), 0L);
        HashMap map2 = new HashMap();
        map2.put("toSessionId", map.get("toSessionId"));
        iMMessageCreateEmptyMessage.setPushPayload(map2);
        arrayList.add(iMMessageCreateEmptyMessage);
        Intent intent = new Intent();
        intent.setComponent(a(context));
        intent.addFlags(603979776);
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.putExtra(NimIntent.EXTRA_NOTIFY_CONTENT, arrayList);
        context.startActivity(intent);
        Log.e("ZcyMixPushMessage", "onNotificationClicked3");
        return true;
    }
}
