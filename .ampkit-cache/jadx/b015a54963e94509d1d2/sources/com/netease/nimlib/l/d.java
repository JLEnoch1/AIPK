package com.netease.nimlib.l;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.netease.nimlib.l;
import com.netease.nimlib.o.s;
import com.netease.nimlib.o.z;
import com.netease.nimlib.plugin.interact.IMixPushInteract;
import com.netease.nimlib.sdk.NimPermissionRequester;
import com.netease.nimlib.sdk.NimPermissionResultCallback;
import com.netease.nimlib.sdk.NotificationFoldStyle;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.StatusBarNotificationFilter;
import com.netease.nimlib.sdk.msg.MessageBuilder;
import com.netease.nimlib.sdk.msg.MessageNotifierCustomization;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.CustomMessageConfig;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.RevokeMsgNotification;
import com.netease.nimlib.sdk.msg.model.SessionAckInfo;
import com.netease.nimlib.session.IMMessageImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static d h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ComponentName f15347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15348c;
    private f i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f15346a = com.netease.nimlib.c.b();
    private Map<String, com.netease.nimlib.v2.i.a.a> d = new LinkedHashMap();
    private int e = -1;
    private int f = -1;
    private Calendar g = Calendar.getInstance();

    /* JADX INFO: renamed from: com.netease.nimlib.l.d$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15355a;

        static {
            int[] iArr = new int[NotificationFoldStyle.values().length];
            f15355a = iArr;
            try {
                iArr[NotificationFoldStyle.EXPAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15355a[NotificationFoldStyle.CONTACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15355a[NotificationFoldStyle.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private d() {
        l();
        k();
        this.i = new f();
    }

    private static com.netease.nimlib.v2.i.a.a b(List<? extends com.netease.nimlib.v2.i.a.a> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (a(list.get(size))) {
                return list.get(size);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(List<? extends com.netease.nimlib.v2.i.a.a> list, String str, int i, boolean z) {
        NotificationFoldStyle notificationFoldStyle = com.netease.nimlib.c.f().statusBarNotificationConfig.notificationFoldStyle;
        int i2 = AnonymousClass4.f15355a[notificationFoldStyle.ordinal()];
        if (i2 != 1 && i2 != 2) {
            com.netease.nimlib.team.h.a(false);
            com.netease.nimlib.v2.i.a.a aVarB = b(list);
            if (aVarB != null) {
                a(aVarB, str, i, z);
                return;
            } else {
                com.netease.nimlib.log.b.k(String.format("showIncomingMsgNotify pushMessage null foldStyle %s", notificationFoldStyle));
                return;
            }
        }
        com.netease.nimlib.team.h.a(list.size() > 5);
        for (int i3 = 0; i3 < list.size(); i3++) {
            com.netease.nimlib.v2.i.a.a aVar = list.get(i3);
            if (a(aVar)) {
                a(aVar, str, 1, z);
            } else {
                com.netease.nimlib.log.b.k("showIncomingMsgNotify needPush false foldStyle %s needPush false");
            }
        }
        com.netease.nimlib.team.h.a();
    }

    private boolean e() {
        IMixPushInteract iMixPushInteract = (IMixPushInteract) com.netease.nimlib.plugin.interact.b.a().a(IMixPushInteract.class);
        return iMixPushInteract != null && iMixPushInteract.c();
    }

    private boolean f() {
        IMixPushInteract iMixPushInteract = (IMixPushInteract) com.netease.nimlib.plugin.interact.b.a().a(IMixPushInteract.class);
        return iMixPushInteract != null && iMixPushInteract.e();
    }

    private boolean g() {
        StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
        if (statusBarNotificationConfig == null) {
            return true;
        }
        return statusBarNotificationConfig.downTimeEnableNotification;
    }

    private synchronized void h() {
        a(new Runnable() { // from class: e15
            @Override // java.lang.Runnable
            public final void run() {
                this.f20357a.n();
            }
        }, "clear");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void n() {
        this.i.b();
        this.f15348c = 0;
        this.d.clear();
    }

    private boolean j() {
        StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
        if (statusBarNotificationConfig == null || !statusBarNotificationConfig.downTimeToggle) {
            return false;
        }
        a(statusBarNotificationConfig.downTimeBegin, statusBarNotificationConfig.downTimeEnd, false);
        if (this.e == 0 && this.f == 0) {
            return false;
        }
        this.g.setTimeInMillis(System.currentTimeMillis());
        int i = (this.g.get(11) * 100) + this.g.get(12);
        int i2 = this.e;
        int i3 = this.f;
        return i2 <= i3 ? i >= i2 && i <= i3 : i >= i2 || i <= i3;
    }

    private void k() {
        StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
        if (statusBarNotificationConfig == null) {
            return;
        }
        Class<? extends Activity> cls = statusBarNotificationConfig.notificationEntrance;
        if (cls == null) {
            Intent launchIntentForPackage = this.f15346a.getPackageManager().getLaunchIntentForPackage(this.f15346a.getPackageName());
            this.f15347b = launchIntentForPackage != null ? launchIntentForPackage.getComponent() : null;
        }
        if (this.f15347b == null) {
            this.f15347b = new ComponentName(this.f15346a, cls);
        }
    }

    private void l() {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.netease.nimlib.l.d.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals("android.intent.action.USER_PRESENT")) {
                    d.this.m();
                    return;
                }
                if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
                        return;
                    }
                    d.this.m();
                } else if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    l.a(false);
                }
            }
        };
        l.a(true);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        try {
            com.netease.nimlib.c.b().registerReceiver(broadcastReceiver, intentFilter);
            com.netease.nimlib.log.c.b.a.d("MessageNotifier", "registerReceiver");
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.b("MessageNotifier", "registerReceiver error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        l.a(true);
        String strB = l.b();
        if (TextUtils.isEmpty(strB) || !this.d.containsKey(strB)) {
            return;
        }
        a();
    }

    private static boolean a(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar == null) {
            return false;
        }
        if (aVar.getDirect() == MsgDirectionEnum.Out) {
            com.netease.nimlib.log.b.k("MessageNotifier needPush message.getDirect() == MsgDirectionEnum.Out");
            return false;
        }
        if (!aVar.isPushEnabled()) {
            return false;
        }
        if (aVar.getMessageTypeV1() != MsgTypeEnum.notification) {
            return true;
        }
        com.netease.nimlib.log.b.k("MessageNotifier needPush type == MsgTypeEnum.notification");
        return false;
    }

    private static d c() {
        if (h == null) {
            h = new d();
        }
        return h;
    }

    public static void b(final List<? extends com.netease.nimlib.v2.i.a.a> list, final String str, final int i, final boolean z) {
        if (!d()) {
            com.netease.nimlib.log.b.k("showIncomingMsgNotify checkConfig false");
            return;
        }
        if (Build.VERSION.SDK_INT >= 33 && !s.a(com.netease.nimlib.c.b(), "android.permission.POST_NOTIFICATIONS")) {
            com.netease.nimlib.log.b.k("showIncomingMsgNotify checkPermission POST_NOTIFICATIONS false");
            NimPermissionRequester nimPermissionRequester = com.netease.nimlib.c.f().statusBarNotificationConfig.postNotificationsRequester;
            if (nimPermissionRequester != null) {
                nimPermissionRequester.requestPermission("android.permission.POST_NOTIFICATIONS", new NimPermissionResultCallback() { // from class: com.netease.nimlib.l.d.1
                    @Override // com.netease.nimlib.sdk.NimPermissionResultCallback
                    public void onRequestPermissionsResult(String str2, boolean z2) {
                        if ("android.permission.POST_NOTIFICATIONS".equals(str2) && z2) {
                            d.d((List<? extends com.netease.nimlib.v2.i.a.a>) list, str, i, z);
                        }
                    }
                });
                return;
            }
            return;
        }
        d(list, str, i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void d(com.netease.nimlib.v2.i.a.a aVar, String str, int i, boolean z) {
        boolean z2;
        StatusBarNotificationFilter statusBarNotificationFilter;
        if (aVar.getConversationTypeV1() == SessionTypeEnum.QChat) {
            if (f()) {
                com.netease.nimlib.log.c.b.a.N("message has mixPushed, cancel notify");
                return;
            }
        } else if (e()) {
            com.netease.nimlib.log.c.b.a.N("message has mixPushed, cancel notify");
            return;
        }
        if ((aVar instanceof IMMessageImpl) && com.netease.nimlib.c.f().statusBarNotificationConfig != null && (statusBarNotificationFilter = com.netease.nimlib.c.f().statusBarNotificationConfig.notificationFilter) != null) {
            StatusBarNotificationFilter.FilterPolicy filterPolicyApply = statusBarNotificationFilter.apply((IMMessage) aVar);
            if (filterPolicyApply == StatusBarNotificationFilter.FilterPolicy.PERMIT) {
                com.netease.nimlib.log.b.k("MessageNotifier show as app PERMIT");
                a(aVar, str, i, j(), z);
                return;
            } else if (filterPolicyApply == StatusBarNotificationFilter.FilterPolicy.DENY) {
                com.netease.nimlib.log.b.k("MessageNotifier skip as app DENY");
                return;
            }
        }
        boolean zB = b(aVar);
        boolean zF = com.netease.nimlib.e.f();
        boolean zA = com.netease.nimlib.team.h.a(aVar);
        boolean zA2 = com.netease.nimlib.superteam.d.a(aVar);
        com.netease.nimlib.log.b.k(String.format("MessageNotifier show isForcePush %b isSbNotifyOn %b teamMute %b superTeamMute %b", Boolean.valueOf(zB), Boolean.valueOf(zF), Boolean.valueOf(zA), Boolean.valueOf(zA2)));
        if (zB) {
            z2 = true;
        } else {
            if (!zF || zA || zA2) {
                return;
            }
            String strB = l.a() ^ true ? "" : l.b();
            boolean zEquals = strB.equals(com.netease.nimlib.session.j.a(aVar.getSessionId(), aVar.getConversationTypeV1().getValue()));
            boolean zEquals2 = strB.equals("all");
            boolean zC = com.netease.nimlib.user.c.c(aVar.getSessionId());
            z2 = (!zEquals && !zEquals2) && zC;
            com.netease.nimlib.log.b.k(String.format("MessageNotifier show equalPeer %b equalAll %b isNeedMessageNotify %b", Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2), Boolean.valueOf(zC)));
        }
        boolean z3 = !zB && j();
        boolean zG = g();
        if (z3 && !zG) {
            z2 = false;
        }
        com.netease.nimlib.log.b.k(String.format("MessageNotifier show dontDisturb %b isDownTimeEnableNotification %b", Boolean.valueOf(z3), Boolean.valueOf(zG)));
        if (z2) {
            a(aVar, str, i, z3, z);
        }
    }

    public static void a(List<? extends IMMessageImpl> list, String str, int i, boolean z) {
        b(new ArrayList(list), str, i, z);
    }

    private static void a(com.netease.nimlib.v2.i.a.a aVar, String str, int i, boolean z) {
        if (d()) {
            c().b(aVar, str, i, z);
        }
    }

    public static void a(RevokeMsgNotification revokeMsgNotification, boolean z) {
        if (d() && com.netease.nimlib.e.g() && com.netease.nimlib.session.j.a(revokeMsgNotification)) {
            IMMessage message = revokeMsgNotification.getMessage();
            String fromNick = message.getFromNick();
            IMMessageImpl iMMessageImpl = (IMMessageImpl) MessageBuilder.createTextMessage(message.getSessionId(), message.getConversationTypeV1(), "撤回了一条消息");
            iMMessageImpl.setFromAccount(message.getSenderId());
            iMMessageImpl.setServerId(message.getServerIdV1());
            MessageNotifierCustomization messageNotifierCustomization = com.netease.nimlib.c.f().messageNotifierCustomization;
            if (messageNotifierCustomization != null) {
                String strMakeRevokeMsgTip = messageNotifierCustomization.makeRevokeMsgTip(revokeMsgNotification.getRevokeAccount(), message);
                if (!TextUtils.isEmpty(strMakeRevokeMsgTip)) {
                    iMMessageImpl.setPushContent(strMakeRevokeMsgTip);
                    CustomMessageConfig customMessageConfig = new CustomMessageConfig();
                    customMessageConfig.enablePushNick = false;
                    iMMessageImpl.setConfig(customMessageConfig);
                }
            }
            boolean z2 = com.netease.nimlib.c.f().statusBarNotificationConfig.ring;
            boolean z3 = com.netease.nimlib.c.f().statusBarNotificationConfig.vibrate;
            com.netease.nimlib.c.f().statusBarNotificationConfig.ring = false;
            com.netease.nimlib.c.f().statusBarNotificationConfig.vibrate = false;
            c().b(iMMessageImpl, fromNick, com.netease.nimlib.c.f().shouldConsiderRevokedMessageUnreadCount ? -1 : 0, z);
            com.netease.nimlib.c.f().statusBarNotificationConfig.ring = z2;
            com.netease.nimlib.c.f().statusBarNotificationConfig.vibrate = z3;
        }
    }

    public static ComponentName b() {
        return c().f15347b;
    }

    private synchronized void b(final com.netease.nimlib.v2.i.a.a aVar, final String str, final int i, final boolean z) {
        a(new Runnable() { // from class: a05
            @Override // java.lang.Runnable
            public final void run() {
                this.f1143a.d(aVar, str, i, z);
            }
        }, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW);
    }

    private boolean b(com.netease.nimlib.v2.i.a.a aVar) {
        return aVar.isForcePush();
    }

    private static boolean d() {
        return com.netease.nimlib.c.f().statusBarNotificationConfig != null;
    }

    private synchronized void b(final NotificationFoldStyle notificationFoldStyle) {
        a(new Runnable() { // from class: n05
            @Override // java.lang.Runnable
            public final void run() {
                this.f24456a.d(notificationFoldStyle);
            }
        }, "update");
    }

    public static void a(String str, String str2) {
        if (d()) {
            c().a(str, str2, true);
        }
    }

    public static void a() {
        if (d()) {
            c().h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void d(NotificationFoldStyle notificationFoldStyle) {
        this.i.a(notificationFoldStyle);
    }

    private synchronized void c(List<SessionAckInfo> list) {
        this.i.a(list);
        for (SessionAckInfo sessionAckInfo : list) {
            if (sessionAckInfo != null) {
                String sessionId = sessionAckInfo.getSessionId();
                SessionTypeEnum sessionType = sessionAckInfo.getSessionType();
                if (!TextUtils.isEmpty(sessionId) && sessionType != null) {
                    this.d.remove(com.netease.nimlib.session.j.a(sessionId, sessionType.getValue()));
                }
            }
        }
    }

    public static void a(List<SessionAckInfo> list) {
        if (d()) {
            c().c(list);
        }
    }

    public static void a(NotificationFoldStyle notificationFoldStyle) {
        if (d()) {
            c().b(notificationFoldStyle);
        }
    }

    private void a(com.netease.nimlib.v2.i.a.a aVar, String str, int i, boolean z, boolean z2) {
        Map<String, com.netease.nimlib.v2.i.a.a> map;
        this.f15348c += i;
        String strA = com.netease.nimlib.session.j.a(aVar.getSessionId(), aVar.getConversationTypeV1().getValue());
        this.d.put(strA, aVar);
        this.f15348c = Math.max(this.f15348c, 0);
        int i2 = AnonymousClass4.f15355a[com.netease.nimlib.c.f().statusBarNotificationConfig.notificationFoldStyle.ordinal()];
        if (i2 != 1 && i2 != 2) {
            map = this.d;
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(strA, aVar);
            map = linkedHashMap;
        }
        this.i.a(aVar, map, str, this.f15348c, z, z2);
    }

    private void a(String str, String str2, boolean z) {
        if (z || this.e == -1) {
            try {
                String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
                this.e = (Integer.parseInt(strArrSplit[0]) * 100) + Integer.parseInt(strArrSplit[1]);
                String[] strArrSplit2 = str2.split(Constants.COLON_SEPARATOR);
                this.f = (Integer.parseInt(strArrSplit2[0]) * 100) + Integer.parseInt(strArrSplit2[1]);
            } catch (Exception unused) {
            }
        }
    }

    private void a(Runnable runnable, final String str) {
        z.b(runnable, 2147483647L, new z.a() { // from class: com.netease.nimlib.l.d.2
            @Override // com.netease.nimlib.o.z.a
            public void a(long j) {
                com.netease.nimlib.log.c.b.a.d("MessageNotifier", "" + str + "(cost=" + j + ")");
            }
        }).run();
    }
}
