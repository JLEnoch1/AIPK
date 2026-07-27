package com.netease.nimlib.l;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.l.j;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.NimIntent;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.msg.constant.NotificationExtraTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.SessionAckInfo;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import defpackage.v85;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class j extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<Long> f15370b;

    /* JADX INFO: renamed from: com.netease.nimlib.l.j$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15372a;

        static {
            int[] iArr = new int[NotificationExtraTypeEnum.values().length];
            f15372a = iArr;
            try {
                iArr[NotificationExtraTypeEnum.JSON_ARR_STR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15372a[NotificationExtraTypeEnum.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public j(Context context) {
        super(context);
        this.f15370b = new HashSet<>();
    }

    private int b(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar != null) {
            return a(aVar.getServerIdV1());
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
        return !z ? str : b();
    }

    @Override // com.netease.nimlib.l.g
    public int a(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar != null) {
            this.f15370b.add(Long.valueOf(aVar.getServerIdV1()));
        }
        return b(aVar);
    }

    private int a(long j) {
        return Math.abs((int) j);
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
            aVar = (com.netease.nimlib.v2.i.a.a) map.values().toArray()[0];
            ArrayList arrayList = new ArrayList();
            arrayList.add(aVar);
            StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
            if (statusBarNotificationConfig == null || (notificationExtraTypeEnum = statusBarNotificationConfig.notificationExtraType) == null) {
                notificationExtraTypeEnum = NotificationExtraTypeEnum.MESSAGE;
            }
            if (AnonymousClass2.f15372a[notificationExtraTypeEnum.ordinal()] != 1) {
                intent.putExtra(NimIntent.EXTRA_NOTIFY_CONTENT, arrayList);
            } else {
                intent.putExtra(NimIntent.EXTRA_NOTIFY_SESSION_CONTENT, a(arrayList));
            }
        }
        intent.addFlags(603979776);
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(268435456);
        if (Build.VERSION.SDK_INT >= 23) {
            com.netease.nimlib.log.c.b.a.d("UnfoldedNotification", "PendingIntent.getActivity Flag = PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE");
            return PendingIntent.getActivity(this.f15363a, b(aVar), intent, 201326592);
        }
        com.netease.nimlib.log.c.b.a.d("UnfoldedNotification", "PendingIntent.getActivity Flag = PendingIntent.FLAG_UPDATE_CURRENT");
        return PendingIntent.getActivity(this.f15363a, b(aVar), intent, 134217728);
    }

    public void a(NotificationManager notificationManager) {
        Iterator<Long> it = this.f15370b.iterator();
        while (it.hasNext()) {
            notificationManager.cancel(h.MESSAGE.a(), a(it.next().longValue()));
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
        if (com.netease.nimlib.o.f.c((Collection) this.f15370b)) {
            com.netease.nimlib.log.c.b.a.d("UnfoldedNotification", "remove notification with no notification");
            return;
        }
        final List<SessionAckInfo> listB = iVar.b();
        if (com.netease.nimlib.o.f.c((Collection) listB)) {
            return;
        }
        Iterator it = com.netease.nimlib.o.f.d(com.netease.nimlib.o.f.c(MsgDBHelper.queryMsgListByServerId(com.netease.nimlib.o.f.b(this.f15370b, true, new v85())), new f.b<IMMessageImpl, IMMessage>() { // from class: com.netease.nimlib.l.j.1
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IMMessage transform(IMMessageImpl iMMessageImpl) {
                return iMMessageImpl;
            }
        }), new f.b() { // from class: z85
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return j.a(listB, (IMMessage) obj);
            }
        }).iterator();
        while (it.hasNext()) {
            long serverId = ((IMMessage) it.next()).getServerId();
            notificationManager.cancel(h.MESSAGE.a(), a(serverId));
            this.f15370b.remove(Long.valueOf(serverId));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(List list, IMMessage iMMessage) {
        if (iMMessage == null) {
            return Boolean.FALSE;
        }
        final String sessionId = iMMessage.getSessionId();
        final SessionTypeEnum sessionType = iMMessage.getSessionType();
        if (!TextUtils.isEmpty(sessionId) && sessionType != null) {
            final long time = iMMessage.getTime();
            return Boolean.valueOf(com.netease.nimlib.o.f.b(list, new f.b() { // from class: b95
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return j.a(sessionId, sessionType, time, (SessionAckInfo) obj);
                }
            }));
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(String str, SessionTypeEnum sessionTypeEnum, long j, SessionAckInfo sessionAckInfo) {
        return Boolean.valueOf(sessionAckInfo != null && str.equals(sessionAckInfo.getSessionId()) && sessionTypeEnum == sessionAckInfo.getSessionType() && j <= sessionAckInfo.getTime());
    }
}
