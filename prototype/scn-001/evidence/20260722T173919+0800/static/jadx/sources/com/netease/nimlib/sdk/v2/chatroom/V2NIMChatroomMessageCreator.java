package com.netease.nimlib.sdk.v2.chatroom;

import android.text.TextUtils;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.v2.chatroom.config.V2NIMChatroomMessageConfig;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomMessage;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageAntispamConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRouteConfig;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageType;
import com.netease.nimlib.sdk.v2.storage.V2NIMStorageSceneConfig;
import com.netease.nimlib.v2.chatroom.g.g;
import com.netease.nimlib.v2.i.b.a.a;
import com.netease.nimlib.v2.i.b.a.b;
import com.netease.nimlib.v2.i.b.a.d;
import com.netease.nimlib.v2.i.b.a.e;
import com.netease.nimlib.v2.i.b.a.f;
import com.netease.nimlib.v2.i.b.a.h;

/* JADX INFO: loaded from: classes4.dex */
public class V2NIMChatroomMessageCreator {
    private static final String TAG = "V2NIMChatroomMessageCreator";

    public static V2NIMChatroomMessage createAudioMessage(String str, String str2, String str3, Integer num) {
        g gVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_AUDIO);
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
        gVarCreateV2Message.a(aVarA.b());
        return gVarCreateV2Message;
    }

    public static V2NIMChatroomMessage createCustomMessage(String str) {
        g gVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_CUSTOM);
        gVarCreateV2Message.a(new a(str));
        return gVarCreateV2Message;
    }

    public static V2NIMChatroomMessage createFileMessage(String str, String str2, String str3) {
        g gVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_FILE);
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
        gVarCreateV2Message.a(aVarA.b());
        return gVarCreateV2Message;
    }

    public static V2NIMChatroomMessage createForwardMessage(V2NIMChatroomMessage v2NIMChatroomMessage) {
        g gVarD;
        if (!(v2NIMChatroomMessage instanceof g) || v2NIMChatroomMessage.getMessageType() == V2NIMMessageType.V2NIM_MESSAGE_TYPE_NOTIFICATION || v2NIMChatroomMessage.getMessageType() == V2NIMMessageType.V2NIM_MESSAGE_TYPE_ROBOT || v2NIMChatroomMessage.getMessageType() == V2NIMMessageType.V2NIM_MESSAGE_TYPE_TIPS || v2NIMChatroomMessage.getMessageType() == V2NIMMessageType.V2NIM_MESSAGE_TYPE_AVCHAT || (gVarD = ((g) v2NIMChatroomMessage).d()) == null) {
            return null;
        }
        gVarD.a(w.b());
        gVarD.b(null);
        gVarD.a(MsgDirectionEnum.Out);
        gVarD.a(com.netease.nimlib.n.f.a.b());
        gVarD.a((V2NIMChatroomMessageConfig) null);
        gVarD.a((V2NIMMessageAntispamConfig) null);
        gVarD.a((V2NIMMessageRouteConfig) null);
        return gVarD;
    }

    public static V2NIMChatroomMessage createImageMessage(String str, String str2, String str3, Integer num, Integer num2) {
        g gVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_IMAGE);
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
        gVarCreateV2Message.a(aVarA.b());
        return gVarCreateV2Message;
    }

    public static V2NIMChatroomMessage createLocationMessage(double d, double d2, String str) {
        g gVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_LOCATION);
        gVarCreateV2Message.a(new f(d, d2, str));
        return gVarCreateV2Message;
    }

    public static V2NIMChatroomMessage createTextMessage(String str) {
        g gVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_TEXT);
        gVarCreateV2Message.d(str);
        return gVarCreateV2Message;
    }

    public static V2NIMChatroomMessage createTipsMessage(String str) {
        g gVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_TIPS);
        gVarCreateV2Message.d(str);
        return gVarCreateV2Message;
    }

    private static g createV2Message(V2NIMMessageType v2NIMMessageType) {
        g gVar = new g();
        gVar.a(w.b());
        gVar.a(v2NIMMessageType);
        gVar.a(com.netease.nimlib.n.f.a.b());
        return gVar;
    }

    public static V2NIMChatroomMessage createVideoMessage(String str, String str2, String str3, Integer num, Integer num2, Integer num3) {
        g gVarCreateV2Message = createV2Message(V2NIMMessageType.V2NIM_MESSAGE_TYPE_VIDEO);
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
        gVarCreateV2Message.a(aVarA.b());
        return gVarCreateV2Message;
    }
}
