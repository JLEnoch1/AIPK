package com.netease.nimlib.l;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.l.a.c;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.NimStrings;
import com.netease.nimlib.sdk.NotificationFoldStyle;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.msg.MessageNotifierCustomization;
import com.netease.nimlib.sdk.msg.MessageNotifierCustomizationCompat;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.SessionAckInfo;
import com.netease.nimlib.sdk.uinfo.UserInfoProvider;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.team.TeamDBHelper;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f15359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NotificationFoldStyle f15360b;
    private NotificationManager d;
    private Bitmap f;
    private long e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f15361c = com.netease.nimlib.c.b();

    /* JADX INFO: renamed from: com.netease.nimlib.l.f$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15362a;

        static {
            int[] iArr = new int[NotificationFoldStyle.values().length];
            f15362a = iArr;
            try {
                iArr[NotificationFoldStyle.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15362a[NotificationFoldStyle.EXPAND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15362a[NotificationFoldStyle.CONTACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    f() {
        StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
        if (statusBarNotificationConfig != null) {
            if (statusBarNotificationConfig.notificationFoldStyle == null) {
                statusBarNotificationConfig.notificationFoldStyle = NotificationFoldStyle.ALL;
            }
            this.f15360b = statusBarNotificationConfig.notificationFoldStyle;
            a();
        }
        this.d = (NotificationManager) this.f15361c.getSystemService(RemoteMessageConst.NOTIFICATION);
        e.e(this.f15361c);
    }

    private NimStrings c() {
        return com.netease.nimlib.e.e();
    }

    private boolean d() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.e < 1500) {
            return true;
        }
        this.e = jElapsedRealtime;
        return false;
    }

    void a() {
        int i = AnonymousClass1.f15362a[this.f15360b.ordinal()];
        if (i == 1) {
            this.f15359a = new c(this.f15361c);
        } else if (i == 2) {
            this.f15359a = new j(this.f15361c);
        } else {
            if (i != 3) {
                return;
            }
            this.f15359a = new b(this.f15361c);
        }
    }

    void b() {
        g gVar = this.f15359a;
        if (gVar != null) {
            gVar.a(this.d, new i(0));
        }
    }

    private int b(StatusBarNotificationConfig statusBarNotificationConfig) {
        int i = statusBarNotificationConfig.notificationSmallIconId;
        return i == 0 ? this.f15361c.getApplicationInfo().icon : i;
    }

    private String b(com.netease.nimlib.v2.i.a.a aVar, String str) {
        com.netease.nimlib.superteam.c cVarQueryTeamMember;
        com.netease.nimlib.team.f fVarQueryTeamMember;
        UserInfoProvider userInfoProvider = com.netease.nimlib.c.f().userInfoProvider;
        if (userInfoProvider != null) {
            String displayNameForMessageNotifier = userInfoProvider.getDisplayNameForMessageNotifier(aVar.getSenderId(), aVar.getSessionId(), aVar.getConversationTypeV1());
            if (!TextUtils.isEmpty(displayNameForMessageNotifier)) {
                return displayNameForMessageNotifier;
            }
        }
        if (aVar.getConversationTypeV1() == SessionTypeEnum.Team && (fVarQueryTeamMember = TeamDBHelper.queryTeamMember(aVar.getSessionId(), aVar.getSenderId())) != null && !TextUtils.isEmpty(fVarQueryTeamMember.getTeamNick())) {
            return fVarQueryTeamMember.getTeamNick();
        }
        if (aVar.getConversationTypeV1() != SessionTypeEnum.SUPER_TEAM || (cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(aVar.getSessionId(), aVar.getSenderId())) == null || TextUtils.isEmpty(cVarQueryTeamMember.getTeamNick())) {
            return !TextUtils.isEmpty(str) ? str : aVar.getSenderId();
        }
        return cVarQueryTeamMember.getTeamNick();
    }

    void a(NotificationFoldStyle notificationFoldStyle) {
        NotificationFoldStyle notificationFoldStyle2 = this.f15360b;
        if (notificationFoldStyle2 == null && notificationFoldStyle == null) {
            notificationFoldStyle = NotificationFoldStyle.ALL;
        } else {
            if (notificationFoldStyle == notificationFoldStyle2) {
                return;
            }
            if (notificationFoldStyle == null) {
                notificationFoldStyle = NotificationFoldStyle.ALL;
            }
        }
        com.netease.nimlib.c.f().statusBarNotificationConfig.notificationFoldStyle = notificationFoldStyle;
        this.f15360b = notificationFoldStyle;
        b();
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void a(@NonNull com.netease.nimlib.v2.i.a.a aVar, Map<String, com.netease.nimlib.v2.i.a.a> map, String str, int i, boolean z, boolean z2) {
        String str2;
        String strA;
        int i2;
        boolean z3;
        String str3;
        String strD;
        StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
        if (statusBarNotificationConfig != null && this.f15359a != null) {
            String strB = b(aVar, str);
            String strA2 = a(aVar, strB);
            if (statusBarNotificationConfig.hideContent) {
                strA = this.f15359a.a().status_bar_hidden_message_title;
                str2 = strA2;
            } else {
                str2 = strA2;
                strA = this.f15359a.a(aVar, i, map, strA2, statusBarNotificationConfig.titleOnlyShowAppName, z2);
            }
            CharSequence charSequenceA = this.f15359a.a(aVar, strB, map, statusBarNotificationConfig.hideContent);
            int iA = this.f15359a.a(aVar);
            CharSequence charSequenceA2 = a(aVar, strB, str2);
            int iB = b(statusBarNotificationConfig);
            try {
                this.f15361c.getResources().getDrawable(iB);
            } catch (Throwable unused) {
                iB = this.f15361c.getApplicationInfo().icon;
            }
            long createTime = aVar.getCreateTime();
            Bitmap bitmapA = a(statusBarNotificationConfig, aVar, map);
            String strA3 = this.f15359a.a((IMMessage) aVar);
            PendingIntent pendingIntentA = a(map);
            if (pendingIntentA == null) {
                com.netease.nimlib.log.b.k("showStatusBarNotify pendingIntent null");
                return;
            }
            boolean zD = d();
            boolean z4 = statusBarNotificationConfig.ring && !zD;
            if (!statusBarNotificationConfig.vibrate || zD) {
                i2 = iA;
                z3 = false;
            } else {
                i2 = iA;
                z3 = true;
            }
            String strA4 = e.a(this.f15361c, z, zD, z4, z3);
            if (!w.b((CharSequence) strA4)) {
                if (!z) {
                    str3 = strA4;
                    if ((!statusBarNotificationConfig.ring && !statusBarNotificationConfig.vibrate) || zD) {
                        strD = e.d(this.f15361c);
                    } else if (z4 && z3) {
                        strD = e.a(this.f15361c);
                    } else if (z4) {
                        strD = e.b(this.f15361c);
                    } else if (z3) {
                        strD = e.c(this.f15361c);
                    }
                }
                boolean z5 = z3;
                c.d dVar = new c.d(this.f15361c, strD);
                dVar.a((CharSequence) strA).b(charSequenceA).a(true).a(pendingIntentA).c(charSequenceA2).a(iB).a(createTime).a(bitmapA).c(statusBarNotificationConfig.notificationColor).a(strA3);
                a((z4 || z) ? false : true, (z5 || z) ? false : true, statusBarNotificationConfig, dVar);
                Notification notificationA = dVar.a();
                com.netease.nimlib.log.b.k(String.format("showStatusBarNotify notification category: %s, title: %s, content: %s ", notificationA.category, dVar.f15310b, dVar.f15311c));
                if (!z2) {
                    this.f15359a.a(notificationA, i);
                }
                this.d.notify(h.MESSAGE.a(), i2, notificationA);
                return;
            }
            str3 = strA4;
            strD = str3;
            boolean z52 = z3;
            c.d dVar2 = new c.d(this.f15361c, strD);
            dVar2.a((CharSequence) strA).b(charSequenceA).a(true).a(pendingIntentA).c(charSequenceA2).a(iB).a(createTime).a(bitmapA).c(statusBarNotificationConfig.notificationColor).a(strA3);
            a((z4 || z) ? false : true, (z52 || z) ? false : true, statusBarNotificationConfig, dVar2);
            Notification notificationA2 = dVar2.a();
            com.netease.nimlib.log.b.k(String.format("showStatusBarNotify notification category: %s, title: %s, content: %s ", notificationA2.category, dVar2.f15310b, dVar2.f15311c));
            if (!z2) {
            }
            this.d.notify(h.MESSAGE.a(), i2, notificationA2);
            return;
        }
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(statusBarNotificationConfig == null);
        objArr[1] = Boolean.valueOf(this.f15359a == null);
        com.netease.nimlib.log.b.k(String.format("showStatusBarNotify config is null %b notificationStyle is null %b", objArr));
    }

    void a(List<SessionAckInfo> list) {
        i iVar = new i(2);
        iVar.a(list);
        g gVar = this.f15359a;
        if (gVar != null) {
            gVar.a(this.d, iVar);
        }
    }

    private PendingIntent a(Map<String, com.netease.nimlib.v2.i.a.a> map) {
        return this.f15359a.a(map);
    }

    private CharSequence a(com.netease.nimlib.v2.i.a.a aVar, String str, String str2) {
        CharSequence charSequenceMakeTicker;
        MessageNotifierCustomization messageNotifierCustomization = com.netease.nimlib.c.f().messageNotifierCustomization;
        if ((aVar instanceof IMMessageImpl) && messageNotifierCustomization != null) {
            if (messageNotifierCustomization instanceof MessageNotifierCustomizationCompat) {
                charSequenceMakeTicker = ((MessageNotifierCustomizationCompat) messageNotifierCustomization).makeTickerChars(str, (IMMessage) aVar);
            } else {
                charSequenceMakeTicker = messageNotifierCustomization.makeTicker(str, (IMMessage) aVar);
            }
            if (!TextUtils.isEmpty(charSequenceMakeTicker)) {
                return charSequenceMakeTicker;
            }
        }
        return String.format(c().status_bar_ticker_text, str2);
    }

    private String a(com.netease.nimlib.v2.i.a.a aVar, String str) {
        String strQueryTeamName;
        UserInfoProvider userInfoProvider = com.netease.nimlib.c.f().userInfoProvider;
        if ((aVar instanceof IMMessageImpl) && userInfoProvider != null) {
            String displayTitleForMessageNotifier = userInfoProvider.getDisplayTitleForMessageNotifier((IMMessage) aVar);
            if (!TextUtils.isEmpty(displayTitleForMessageNotifier)) {
                return displayTitleForMessageNotifier;
            }
        }
        SessionTypeEnum conversationTypeV1 = aVar.getConversationTypeV1();
        if (conversationTypeV1 == SessionTypeEnum.P2P) {
            return str;
        }
        SessionTypeEnum sessionTypeEnum = SessionTypeEnum.Team;
        if (conversationTypeV1 != sessionTypeEnum && conversationTypeV1 != SessionTypeEnum.SUPER_TEAM) {
            Context context = this.f15361c;
            return context.getString(context.getApplicationInfo().labelRes);
        }
        String sessionId = aVar.getSessionId();
        if (conversationTypeV1 == sessionTypeEnum) {
            strQueryTeamName = TeamDBHelper.queryTeamName(sessionId);
        } else {
            strQueryTeamName = SuperTeamDBHelper.queryTeamName(sessionId);
        }
        if (TextUtils.isEmpty(strQueryTeamName)) {
            strQueryTeamName = a(strQueryTeamName);
        }
        return strQueryTeamName == null ? sessionId : strQueryTeamName;
    }

    private String a(String str) {
        StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
        return (statusBarNotificationConfig == null || TextUtils.isEmpty(statusBarNotificationConfig.customTitleWhenTeamNameEmpty)) ? str : statusBarNotificationConfig.customTitleWhenTeamNameEmpty;
    }

    private Bitmap a(com.netease.nimlib.v2.i.a.a aVar, Map<String, com.netease.nimlib.v2.i.a.a> map) {
        UserInfoProvider userInfoProvider = com.netease.nimlib.c.f().userInfoProvider;
        if (userInfoProvider == null) {
            return null;
        }
        if ((this.f15359a instanceof c) && map.size() > 1) {
            return null;
        }
        SessionTypeEnum conversationTypeV1 = aVar.getConversationTypeV1();
        SessionTypeEnum sessionTypeEnum = SessionTypeEnum.P2P;
        if (conversationTypeV1 == sessionTypeEnum) {
            return userInfoProvider.getAvatarForMessageNotifier(sessionTypeEnum, aVar.getSenderId());
        }
        SessionTypeEnum conversationTypeV12 = aVar.getConversationTypeV1();
        SessionTypeEnum sessionTypeEnum2 = SessionTypeEnum.Team;
        if (conversationTypeV12 == sessionTypeEnum2) {
            return userInfoProvider.getAvatarForMessageNotifier(sessionTypeEnum2, aVar.getSessionId());
        }
        SessionTypeEnum conversationTypeV13 = aVar.getConversationTypeV1();
        SessionTypeEnum sessionTypeEnum3 = SessionTypeEnum.SUPER_TEAM;
        if (conversationTypeV13 == sessionTypeEnum3) {
            return userInfoProvider.getAvatarForMessageNotifier(sessionTypeEnum3, aVar.getSessionId());
        }
        SessionTypeEnum conversationTypeV14 = aVar.getConversationTypeV1();
        SessionTypeEnum sessionTypeEnum4 = SessionTypeEnum.Ysf;
        if (conversationTypeV14 == sessionTypeEnum4) {
            return com.netease.nimlib.e.j().getAvatarForMessageNotifier(sessionTypeEnum4, aVar.getSenderId());
        }
        SessionTypeEnum conversationTypeV15 = aVar.getConversationTypeV1();
        SessionTypeEnum sessionTypeEnum5 = SessionTypeEnum.QChat;
        if (conversationTypeV15 == sessionTypeEnum5) {
            return userInfoProvider.getAvatarForMessageNotifier(sessionTypeEnum5, aVar.getSenderId());
        }
        return null;
    }

    private void a(boolean z, boolean z2, StatusBarNotificationConfig statusBarNotificationConfig, c.d dVar) {
        boolean zA = a(statusBarNotificationConfig);
        int i = zA ? 0 : 4;
        if (z2) {
            i |= 2;
        }
        if (z) {
            String str = statusBarNotificationConfig.notificationSound;
            if (str != null) {
                dVar.a(Uri.parse(str));
            } else {
                i |= 1;
            }
        }
        dVar.b(i);
        if (zA) {
            a(dVar, statusBarNotificationConfig);
        }
    }

    private boolean a(StatusBarNotificationConfig statusBarNotificationConfig) {
        return statusBarNotificationConfig.ledARGB != -1 && statusBarNotificationConfig.ledOnMs > 0 && statusBarNotificationConfig.ledOffMs > 0;
    }

    private void a(c.d dVar, StatusBarNotificationConfig statusBarNotificationConfig) {
        dVar.a(statusBarNotificationConfig.ledARGB, statusBarNotificationConfig.ledOnMs, statusBarNotificationConfig.ledOffMs);
    }

    private Bitmap a(StatusBarNotificationConfig statusBarNotificationConfig, com.netease.nimlib.v2.i.a.a aVar, Map<String, com.netease.nimlib.v2.i.a.a> map) {
        Bitmap bitmapA = !statusBarNotificationConfig.hideContent ? a(aVar, map) : null;
        if (bitmapA != null) {
            return bitmapA;
        }
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            return bitmap;
        }
        Drawable drawableLoadIcon = this.f15361c.getApplicationInfo().loadIcon(this.f15361c.getPackageManager());
        if (drawableLoadIcon == null || !(drawableLoadIcon instanceof BitmapDrawable)) {
            return null;
        }
        Bitmap bitmap2 = ((BitmapDrawable) drawableLoadIcon).getBitmap();
        this.f = bitmap2;
        return bitmap2;
    }
}
