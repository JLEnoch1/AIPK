package defpackage;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.RequiresApi;
import cn.gov.zcy.gpcclient.R;
import cn.gov.zcy.gpcclient.ui.activity.ZcyMainActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.random.Random;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class bb2 implements ia2 {
    @Override // defpackage.ia2
    @RequiresApi(26)
    @SuppressLint({"PrivateApi"})
    public void a(Context context, String str, Object obj, MethodChannel.Result result) throws JSONException {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        Map map = (Map) obj;
        Object obj2 = map.get("badgeCount");
        Object obj3 = map.get("message");
        Object obj4 = map.get("pushTitle");
        Object obj5 = map.get("accId");
        Object obj6 = map.get("toSessionId");
        if (kw.f23738a.compareTo(AgooConstants.ACK_PACK_NULL) < 0) {
            try {
                Object objNewInstance = Class.forName("android.app.MiuiNotification").newInstance();
                Object obj7 = objNewInstance.getClass().getDeclaredField("extraNotification").get(objNewInstance);
                obj7.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj7, obj2);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("accId", obj5);
        jSONObject.put("toSessionId", obj6);
        if (pn1.a(obj2, 0)) {
            return;
        }
        Object systemService = context.getSystemService(RemoteMessageConst.NOTIFICATION);
        pn1.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        notificationManager.cancelAll();
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("zcy_im_badger", "zcy_im_badger", 3);
            notificationChannel.setShowBadge(true);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        Intent intent = new Intent(context, (Class<?>) ZcyMainActivity.class);
        intent.putExtra("fromBadger", "");
        intent.putExtra("arguments", jSONObject.toString());
        PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 134217728);
        Notification.Builder contentText = new Notification.Builder(context, "zcy_im_badger").setSmallIcon(R.mipmap.ic_launcher).setContentTitle(String.valueOf(obj4)).setContentText(String.valueOf(obj3));
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Int");
        Notification notificationBuild = contentText.setNumber(((Integer) obj2).intValue()).setAutoCancel(true).setContentIntent(activity).setChannelId("zcy_im_badger").setBadgeIconType(1).build();
        pn1.e(notificationBuild, "Builder(context, \"zcy_im…                 .build()");
        notificationManager.notify(Random.Default.nextInt(), notificationBuild);
        if (result != null) {
            result.success("角标设置成功");
        }
    }
}
