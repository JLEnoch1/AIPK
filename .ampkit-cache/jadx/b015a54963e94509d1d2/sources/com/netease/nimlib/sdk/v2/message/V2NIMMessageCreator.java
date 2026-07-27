package com.netease.nimlib.sdk.v2.message;

import android.text.TextUtils;
import com.netease.nimlib.e;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageAntispamConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessagePushConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRobotConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRouteConfig;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageType;
import com.netease.nimlib.sdk.v2.message.model.V2NIMMessageCallDuration;
import com.netease.nimlib.sdk.v2.storage.V2NIMStorageSceneConfig;
import com.netease.nimlib.v2.i.b.a.a;
import com.netease.nimlib.v2.i.b.a.b;
import com.netease.nimlib.v2.i.b.a.c;
import com.netease.nimlib.v2.i.b.a.d;
import com.netease.nimlib.v2.i.b.a.e;
import com.netease.nimlib.v2.i.b.a.f;
import com.netease.nimlib.v2.i.b.a.h;
import com.netease.nimlib.v2.i.b.d;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class V2NIMMessageCreator {
    private static final String TAG = "V2NIMMessageCreator";

    public static V2NIMMessage createAudioMessage(String str, String str2, String str3, Integer num) {
        d dVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_AUDIO);
        b.a aVarA = b.a.a();
        if (!TextUtils.isEmpty(str)) {
            aVarA.a(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            aVarA.b(str2);
        }
        if (TextUtils.isEmpty(str3)) {
            aVarA.f(V2NIMStorageSceneConfig.DEFAULT_IM.getSceneName());
        } else {
            aVarA.f(str3);
        }
        if (num != null) {
            aVarA.a(num.intValue());
        }
        dVarCreateV2Message.setAttachment(aVarA.b());
        return dVarCreateV2Message;
    }

    public static V2NIMMessage createCallMessage(int i, String str, int i2, List<V2NIMMessageCallDuration> list, String str2) {
        d dVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_CALL);
        dVarCreateV2Message.setText(str2);
        dVarCreateV2Message.setAttachment(new c(i, str, i2, list));
        return dVarCreateV2Message;
    }

    public static V2NIMMessage createCustomMessage(String str, String str2) {
        d dVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_CUSTOM);
        dVarCreateV2Message.setText(str);
        dVarCreateV2Message.setAttachment(new a(str2));
        return dVarCreateV2Message;
    }

    public static V2NIMMessage createFileMessage(String str, String str2, String str3) {
        d dVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_FILE);
        d.a aVarA = d.a.a();
        if (!TextUtils.isEmpty(str)) {
            aVarA.a(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            aVarA.b(str2);
        }
        if (TextUtils.isEmpty(str3)) {
            aVarA.f(V2NIMStorageSceneConfig.DEFAULT_IM.getSceneName());
        } else {
            aVarA.f(str3);
        }
        dVarCreateV2Message.setAttachment(aVarA.b());
        return dVarCreateV2Message;
    }

    public static V2NIMMessage createForwardMessage(V2NIMMessage v2NIMMessage) {
        com.netease.nimlib.v2.i.b.d dVarI;
        if (!(v2NIMMessage instanceof com.netease.nimlib.v2.i.b.d) || v2NIMMessage.getMessageType() == V2NIMMessageType.V2NIM_MESSAGE_TYPE_NOTIFICATION || v2NIMMessage.getMessageType() == V2NIMMessageType.V2NIM_MESSAGE_TYPE_ROBOT || v2NIMMessage.getMessageType() == V2NIMMessageType.V2NIM_MESSAGE_TYPE_TIPS || v2NIMMessage.getMessageType() == V2NIMMessageType.V2NIM_MESSAGE_TYPE_AVCHAT || (dVarI = ((com.netease.nimlib.v2.i.b.d) v2NIMMessage).i()) == null) {
            return null;
        }
        dVarI.c(w.b());
        dVarI.d(e.b());
        dVarI.a(MsgDirectionEnum.Out);
        dVarI.setStatus(MsgStatusEnum.sending);
        dVarI.d(com.netease.nimlib.n.f.a.b());
        dVarI.c(0L);
        dVarI.b(0L);
        dVarI.a(false);
        dVarI.a((V2NIMMessageConfig) null);
        dVarI.a((V2NIMMessagePushConfig) null);
        dVarI.a((V2NIMMessageAntispamConfig) null);
        dVarI.a((V2NIMMessageRouteConfig) null);
        dVarI.a((V2NIMMessageRobotConfig) null);
        return dVarI;
    }

    public static V2NIMMessage createImageMessage(String str, String str2, String str3, Integer num, Integer num2) {
        com.netease.nimlib.v2.i.b.d dVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_IMAGE);
        e.a aVarA = e.a.a();
        if (!TextUtils.isEmpty(str)) {
            aVarA.a(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            aVarA.b(str2);
        }
        if (TextUtils.isEmpty(str3)) {
            aVarA.f(V2NIMStorageSceneConfig.DEFAULT_IM.getSceneName());
        } else {
            aVarA.f(str3);
        }
        if (num != null) {
            aVarA.a(num.intValue());
        }
        if (num2 != null) {
            aVarA.b(num2.intValue());
        }
        dVarCreateV2Message.setAttachment(aVarA.b());
        return dVarCreateV2Message;
    }

    public static V2NIMMessage createLocationMessage(double d, double d2, String str) {
        com.netease.nimlib.v2.i.b.d dVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_LOCATION);
        dVarCreateV2Message.setAttachment(new f(d, d2, str));
        return dVarCreateV2Message;
    }

    public static V2NIMMessage createTextMessage(String str) {
        com.netease.nimlib.v2.i.b.d dVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_TEXT);
        dVarCreateV2Message.setText(str);
        return dVarCreateV2Message;
    }

    public static V2NIMMessage createTipsMessage(String str) {
        com.netease.nimlib.v2.i.b.d dVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_TIPS);
        dVarCreateV2Message.setText(str);
        return dVarCreateV2Message;
    }

    private static com.netease.nimlib.v2.i.b.d createV2Message(V2NIMMessageType v2NIMMessageType) {
        com.netease.nimlib.v2.i.b.d dVar = new com.netease.nimlib.v2.i.b.d();
        dVar.c(w.b());
        dVar.a(v2NIMMessageType);
        dVar.d(com.netease.nimlib.n.f.a.b());
        return dVar;
    }

    public static V2NIMMessage createVideoMessage(String str, String str2, String str3, Integer num, Integer num2, Integer num3) {
        com.netease.nimlib.v2.i.b.d dVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_VIDEO);
        h.a aVarA = h.a.a();
        if (!TextUtils.isEmpty(str)) {
            aVarA.a(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            aVarA.b(str2);
        }
        if (TextUtils.isEmpty(str3)) {
            aVarA.f(V2NIMStorageSceneConfig.DEFAULT_IM.getSceneName());
        } else {
            aVarA.f(str3);
        }
        if (num != null) {
            aVarA.c(num.intValue());
        }
        if (num2 != null) {
            aVarA.a(num2.intValue());
        }
        if (num3 != null) {
            aVarA.b(num3.intValue());
        }
        dVarCreateV2Message.setAttachment(aVarA.b());
        return dVarCreateV2Message;
    }
}
