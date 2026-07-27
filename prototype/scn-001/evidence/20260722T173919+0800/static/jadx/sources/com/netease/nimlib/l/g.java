package com.netease.nimlib.l;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.NimStrings;
import com.netease.nimlib.sdk.msg.MessageNotifierCustomization;
import com.netease.nimlib.sdk.msg.MessageNotifierCustomizationCompat;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.session.IMMessageImpl;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f15363a;

    /* JADX INFO: renamed from: com.netease.nimlib.l.g$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15364a;

        static {
            int[] iArr = new int[MsgTypeEnum.values().length];
            f15364a = iArr;
            try {
                iArr[MsgTypeEnum.image.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15364a[MsgTypeEnum.audio.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15364a[MsgTypeEnum.video.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15364a[MsgTypeEnum.file.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15364a[MsgTypeEnum.location.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15364a[MsgTypeEnum.notification.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15364a[MsgTypeEnum.custom.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15364a[MsgTypeEnum.avchat.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15364a[MsgTypeEnum.tip.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15364a[MsgTypeEnum.nrtc_netcall.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public g(Context context) {
        this.f15363a = context;
    }

    public abstract int a(com.netease.nimlib.v2.i.a.a aVar);

    public abstract PendingIntent a(Map<String, com.netease.nimlib.v2.i.a.a> map);

    protected CharSequence a(com.netease.nimlib.v2.i.a.a aVar, String str) {
        SessionTypeEnum conversationTypeV1 = aVar.getConversationTypeV1();
        if (!TextUtils.isEmpty(aVar.getPushContent(str))) {
            return aVar.getPushContent(str);
        }
        MessageNotifierCustomization messageNotifierCustomization = com.netease.nimlib.c.f().messageNotifierCustomization;
        if ((aVar instanceof IMMessageImpl) && messageNotifierCustomization != null) {
            CharSequence charSequenceMakeNotifyContentChars = messageNotifierCustomization instanceof MessageNotifierCustomizationCompat ? ((MessageNotifierCustomizationCompat) messageNotifierCustomization).makeNotifyContentChars(str, (IMMessage) aVar) : messageNotifierCustomization.makeNotifyContent(str, (IMMessage) aVar);
            if (!TextUtils.isEmpty(charSequenceMakeNotifyContentChars)) {
                return charSequenceMakeNotifyContentChars;
            }
        }
        if (aVar.getMessageTypeV1() == MsgTypeEnum.text || !TextUtils.isEmpty(aVar.getText())) {
            if (!aVar.isPushNickEnable()) {
                return aVar.getText();
            }
            if (conversationTypeV1 != SessionTypeEnum.Team && conversationTypeV1 != SessionTypeEnum.SUPER_TEAM && conversationTypeV1 != SessionTypeEnum.QChat) {
                return aVar.getText();
            }
            return str + ": " + aVar.getText();
        }
        switch (AnonymousClass1.f15364a[aVar.getMessageTypeV1().ordinal()]) {
            case 1:
                return String.format(a().status_bar_image_message, str);
            case 2:
                return String.format(a().status_bar_audio_message, str);
            case 3:
                return String.format(a().status_bar_video_message, str);
            case 4:
                return String.format(a().status_bar_file_message, str);
            case 5:
                return String.format(a().status_bar_location_message, str);
            case 6:
                return String.format(a().status_bar_notification_message, str);
            case 7:
                return String.format(a().status_bar_custom_message, str);
            case 8:
                return String.format(a().status_bar_avchat_message, str);
            case 9:
                return String.format(a().status_bar_tip_message, str);
            case 10:
                return MsgTypeEnum.nrtc_netcall.getSendMessageTip();
            default:
                return String.format(a().status_bar_unsupported_message, str);
        }
    }

    public abstract CharSequence a(com.netease.nimlib.v2.i.a.a aVar, String str, Map<String, com.netease.nimlib.v2.i.a.a> map, boolean z);

    public abstract String a(com.netease.nimlib.v2.i.a.a aVar, int i, Map<String, com.netease.nimlib.v2.i.a.a> map, String str, boolean z, boolean z2);

    public abstract void a(Notification notification, int i);

    public abstract void a(@NonNull NotificationManager notificationManager, @NonNull i iVar);

    protected String b() {
        ApplicationInfo applicationInfo;
        if (this.f15363a.getApplicationInfo().labelRes != 0) {
            Context context = this.f15363a;
            return context.getString(context.getApplicationInfo().labelRes);
        }
        PackageManager packageManager = this.f15363a.getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(this.f15363a.getApplicationInfo().packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        return (String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : "");
    }

    protected NimStrings a() {
        return com.netease.nimlib.e.e();
    }

    protected String a(List<com.netease.nimlib.v2.i.a.a> list) {
        JSONArray jSONArray = new JSONArray();
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return jSONArray.toString();
        }
        for (com.netease.nimlib.v2.i.a.a aVar : list) {
            if (aVar != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("uuid", aVar.getMessageClientId());
                    jSONObject.putOpt("sessionId", aVar.getSessionId());
                    jSONObject.putOpt("sessionType", Integer.valueOf(aVar.getConversationTypeV1().getValue()));
                    jSONObject.putOpt("time", Long.valueOf(aVar.getCreateTime()));
                    jSONArray.put(jSONObject);
                } catch (Throwable th) {
                    com.netease.nimlib.log.c.b.a.d("NotificationStyle", "getSessionExtra error", th);
                }
            }
        }
        return jSONArray.toString();
    }

    protected String a(IMMessage iMMessage) {
        MessageNotifierCustomization messageNotifierCustomization = com.netease.nimlib.c.f().messageNotifierCustomization;
        if (messageNotifierCustomization != null) {
            return messageNotifierCustomization.makeCategory(iMMessage);
        }
        return null;
    }
}
