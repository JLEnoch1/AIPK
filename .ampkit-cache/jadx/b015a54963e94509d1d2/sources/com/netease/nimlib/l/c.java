package com.netease.nimlib.l;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.NimIntent;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.msg.constant.NotificationExtraTypeEnum;
import com.netease.nimlib.sdk.msg.model.SessionAckInfo;
import com.netease.nimlib.session.w;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static SessionAckInfo f15343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f15344c;

    /* JADX INFO: renamed from: com.netease.nimlib.l.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15345a;

        static {
            int[] iArr = new int[NotificationExtraTypeEnum.values().length];
            f15345a = iArr;
            try {
                iArr[NotificationExtraTypeEnum.JSON_ARR_STR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15345a[NotificationExtraTypeEnum.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public c(Context context) {
        super(context);
    }

    @Override // com.netease.nimlib.l.g
    public CharSequence a(com.netease.nimlib.v2.i.a.a aVar, String str, Map<String, com.netease.nimlib.v2.i.a.a> map, boolean z) {
        return map == null ? "" : map.size() == 1 ? z ? a().status_bar_hidden_message_content : a(aVar, str) : String.format(a().status_bar_multi_messages_incoming, Integer.valueOf(map.size()));
    }

    @Override // com.netease.nimlib.l.g
    public String a(com.netease.nimlib.v2.i.a.a aVar, int i, Map<String, com.netease.nimlib.v2.i.a.a> map, String str, boolean z, boolean z2) {
        int iMin;
        if (map == null || map.size() != 1 || z) {
            return b();
        }
        if (!z2 || (iMin = Math.min(i, 99)) <= 1) {
            return str;
        }
        return ((str + "(") + iMin) + ")";
    }

    @Override // com.netease.nimlib.l.g
    public int a(com.netease.nimlib.v2.i.a.a aVar) {
        f15343b = new w(aVar.getConversationTypeV1(), aVar.getSessionId(), aVar.getCreateTime());
        return 0;
    }

    @Override // com.netease.nimlib.l.g
    public PendingIntent a(Map<String, com.netease.nimlib.v2.i.a.a> map) {
        NotificationExtraTypeEnum notificationExtraTypeEnum;
        Intent intent = new Intent();
        intent.setComponent(d.b());
        ArrayList arrayList = new ArrayList(map.values());
        StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
        if (statusBarNotificationConfig == null || (notificationExtraTypeEnum = statusBarNotificationConfig.notificationExtraType) == null) {
            notificationExtraTypeEnum = NotificationExtraTypeEnum.MESSAGE;
        }
        if (AnonymousClass1.f15345a[notificationExtraTypeEnum.ordinal()] != 1) {
            intent.putExtra(NimIntent.EXTRA_NOTIFY_CONTENT, arrayList);
        } else {
            intent.putExtra(NimIntent.EXTRA_NOTIFY_SESSION_CONTENT, a(arrayList));
        }
        intent.addFlags(603979776);
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(268435456);
        if (Build.VERSION.SDK_INT >= 23) {
            com.netease.nimlib.log.c.b.a.d("FoldedNotification", "PendingIntent.getActivity Flag = PendingIntent.FLAG_CANCEL_CURRENT | PendingIntent.FLAG_IMMUTABLE");
            return PendingIntent.getActivity(this.f15363a, h.MESSAGE.c(), intent, 335544320);
        }
        com.netease.nimlib.log.c.b.a.d("FoldedNotification", "PendingIntent.getActivity Flag = PendingIntent.FLAG_CANCEL_CURRENT");
        return PendingIntent.getActivity(this.f15363a, h.MESSAGE.c(), intent, 268435456);
    }

    public void a(NotificationManager notificationManager) {
        notificationManager.cancel(h.MESSAGE.a(), 0);
        f15343b = null;
    }

    @Override // com.netease.nimlib.l.g
    public void a(@NonNull NotificationManager notificationManager, @NonNull i iVar) {
        if (iVar.a() != 0) {
            return;
        }
        a(notificationManager);
    }

    @Override // com.netease.nimlib.l.g
    public void a(Notification notification, int i) {
        Boolean bool = this.f15344c;
        if (bool == null || bool.booleanValue()) {
            try {
                Object obj = notification.getClass().getDeclaredField("extraNotification").get(notification);
                obj.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj, Integer.valueOf(i));
                this.f15344c = Boolean.TRUE;
            } catch (Exception unused) {
                this.f15344c = Boolean.FALSE;
            }
        }
    }
}
