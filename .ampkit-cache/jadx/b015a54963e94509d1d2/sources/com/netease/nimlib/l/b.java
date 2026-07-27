package com.netease.nimlib.l;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.NimIntent;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.msg.constant.NotificationExtraTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.SessionAckInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, long[]> f15341b;

    /* JADX INFO: renamed from: com.netease.nimlib.l.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15342a;

        static {
            int[] iArr = new int[NotificationExtraTypeEnum.values().length];
            f15342a = iArr;
            try {
                iArr[NotificationExtraTypeEnum.JSON_ARR_STR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15342a[NotificationExtraTypeEnum.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(Context context) {
        super(context);
        this.f15341b = new HashMap<>();
    }

    private int b(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar != null) {
            return Math.abs((int) aVar.getServerIdV1());
        }
        return 0;
    }

    @Override // com.netease.nimlib.l.g
    public CharSequence a(com.netease.nimlib.v2.i.a.a aVar, String str, Map<String, com.netease.nimlib.v2.i.a.a> map, boolean z) {
        return z ? a().status_bar_hidden_message_content : a(aVar, str);
    }

    @Override // com.netease.nimlib.l.g
    public void a(Notification notification, int i) {
    }

    @Override // com.netease.nimlib.l.g
    public String a(com.netease.nimlib.v2.i.a.a aVar, int i, Map<String, com.netease.nimlib.v2.i.a.a> map, String str, boolean z, boolean z2) {
        long[] jArr;
        if (aVar == null || z) {
            return b();
        }
        return (!z2 || (jArr = this.f15341b.get(a(aVar.getSessionId(), aVar.getConversationTypeV1()))) == null || jArr[1] < 1) ? str : String.format(Locale.getDefault(), "%s(%d)", str, Long.valueOf(jArr[1] + 1));
    }

    @Override // com.netease.nimlib.l.g
    public int a(com.netease.nimlib.v2.i.a.a aVar) {
        String strA = a(aVar.getSessionId(), aVar.getConversationTypeV1());
        long createTime = aVar.getCreateTime();
        long[] jArr = this.f15341b.get(strA);
        if (jArr != null) {
            jArr[1] = jArr[1] + 1;
            jArr[2] = createTime;
            return (int) jArr[0];
        }
        int size = this.f15341b.size();
        this.f15341b.put(strA, new long[]{size, 1, createTime});
        return size;
    }

    private String a(String str, SessionTypeEnum sessionTypeEnum) {
        return String.format("%s|%s", str, sessionTypeEnum);
    }

    @Override // com.netease.nimlib.l.g
    public PendingIntent a(Map<String, com.netease.nimlib.v2.i.a.a> map) {
        com.netease.nimlib.v2.i.a.a aVar;
        NotificationExtraTypeEnum notificationExtraTypeEnum;
        Intent intent = new Intent();
        intent.setComponent(d.b());
        if (map == null || map.size() <= 0) {
            aVar = null;
        } else {
            aVar = (com.netease.nimlib.v2.i.a.a) new ArrayList(map.values()).get(0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(aVar);
            StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
            if (statusBarNotificationConfig == null || (notificationExtraTypeEnum = statusBarNotificationConfig.notificationExtraType) == null) {
                notificationExtraTypeEnum = NotificationExtraTypeEnum.MESSAGE;
            }
            if (AnonymousClass1.f15342a[notificationExtraTypeEnum.ordinal()] != 1) {
                intent.putExtra(NimIntent.EXTRA_NOTIFY_CONTENT, arrayList);
            } else {
                intent.putExtra(NimIntent.EXTRA_NOTIFY_SESSION_CONTENT, a(arrayList));
            }
        }
        intent.addFlags(603979776);
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(268435456);
        if (Build.VERSION.SDK_INT >= 23) {
            com.netease.nimlib.log.c.b.a.d("ContactFoldedNotification", "PendingIntent.getActivity Flag = PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE");
            return PendingIntent.getActivity(this.f15363a, b(aVar), intent, 201326592);
        }
        com.netease.nimlib.log.c.b.a.d("ContactFoldedNotification", "PendingIntent.getActivity Flag = PendingIntent.FLAG_UPDATE_CURRENT");
        return PendingIntent.getActivity(this.f15363a, b(aVar), intent, 134217728);
    }

    public void a(NotificationManager notificationManager) {
        Iterator<long[]> it = this.f15341b.values().iterator();
        while (it.hasNext()) {
            notificationManager.cancel(h.MESSAGE.a(), (int) it.next()[0]);
            it.remove();
        }
    }

    @Override // com.netease.nimlib.l.g
    public void a(@NonNull NotificationManager notificationManager, @NonNull i iVar) {
        int iA = iVar.a();
        if (iA == 0) {
            a(notificationManager);
            return;
        }
        if (iA != 2) {
            return;
        }
        HashMap<String, long[]> map = this.f15341b;
        if (map != null && !map.isEmpty()) {
            List<SessionAckInfo> listB = iVar.b();
            if (com.netease.nimlib.o.f.c((Collection) listB)) {
                return;
            }
            for (SessionAckInfo sessionAckInfo : com.netease.nimlib.o.f.d(listB, new f.b() { // from class: ks4
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return this.f23710a.a((SessionAckInfo) obj);
                }
            })) {
                String strA = a(sessionAckInfo.getSessionId(), sessionAckInfo.getSessionType());
                long[] jArr = this.f15341b.get(strA);
                if (jArr != null && jArr.length != 0) {
                    notificationManager.cancel(h.MESSAGE.a(), (int) jArr[0]);
                    this.f15341b.remove(strA);
                }
            }
            return;
        }
        com.netease.nimlib.log.c.b.a.d("ContactFoldedNotification", "remove notification with no notification");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean a(SessionAckInfo sessionAckInfo) {
        if (sessionAckInfo == null) {
            return Boolean.FALSE;
        }
        String sessionId = sessionAckInfo.getSessionId();
        SessionTypeEnum sessionType = sessionAckInfo.getSessionType();
        if (!TextUtils.isEmpty(sessionId) && sessionType != null) {
            long time = sessionAckInfo.getTime();
            long[] jArr = this.f15341b.get(a(sessionId, sessionType));
            if (jArr == null || jArr.length < 3) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(jArr[2] <= time);
        }
        return Boolean.FALSE;
    }
}
