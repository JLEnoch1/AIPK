package com.netease.nimflutter.services;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.aliyun.ams.emas.push.AgooMessageReceiver;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.chatroom.model.ChatRoomMessageImpl;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMessageExtension;
import com.netease.nimlib.sdk.chatroom.model.CustomChatRoomMessageConfig;
import com.netease.nimlib.sdk.msg.MessageBuilder;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageCreator;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageType;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.yunxin.kit.alog.ALog;
import com.umeng.analytics.pro.bd;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s14;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class MessageHelper {
    public static final MessageHelper INSTANCE = new MessageHelper();
    private static HashMap<String, V2NIMMessage> createMessageCache = new HashMap<>();

    private MessageHelper() {
    }

    private final IMMessageImpl configureWithMap(IMMessageImpl iMMessageImpl, Map<String, ? extends Object> map) {
        int iIntValue;
        Object obj = map.get(AgooMessageReceiver.MESSAGE_ID);
        if (obj == null) {
            obj = "-1";
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        iMMessageImpl.setMessageId(Long.parseLong((String) obj));
        iMMessageImpl.setSessionId((String) map.get("sessionId"));
        iMMessageImpl.setSessionType(FLTConvertKt.stringToSessionTypeEnum((String) map.get("sessionType")));
        iMMessageImpl.setMsgType(FLTConvertKt.stringToMsgTypeEnum((String) map.get("messageType")).getValue());
        Number number = (Number) map.get("messageSubType");
        if (number != null && (iIntValue = number.intValue()) > 0) {
            iMMessageImpl.setSubtype(iIntValue);
        }
        iMMessageImpl.setStatus(FLTConvertKt.stringToMsgStatusEnum((String) map.get("status")));
        iMMessageImpl.setDirect(FLTConvertKt.stringToMsgDirectionEnum((String) map.get("messageDirection")));
        iMMessageImpl.setFromAccount((String) map.get("fromAccount"));
        iMMessageImpl.setContent((String) map.get("content"));
        Object obj2 = map.get("timestamp");
        if (obj2 == null) {
            obj2 = 0L;
        }
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        iMMessageImpl.setTime(((Number) obj2).longValue());
        Object obj3 = map.get("messageAttachment");
        Map<String, ?> map2 = (Map) obj3;
        String string = null;
        MsgTypeEnum msgTypeEnumStringToMsgTypeEnum = FLTConvertKt.stringToMsgTypeEnum((String) (map2 != null ? map2.get("messageType") : null));
        AttachmentHelper attachmentHelper = AttachmentHelper.INSTANCE;
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
        iMMessageImpl.setAttachment(attachmentHelper.attachmentFromMap(msgTypeEnumStringToMsgTypeEnum, map2));
        iMMessageImpl.setAttachStatus(FLTConvertKt.stringToAttachStatusEnum((String) map.get("attachmentStatus")));
        iMMessageImpl.setUuid((String) map.get("uuid"));
        Object obj4 = map.get("serverId");
        if (obj4 == null) {
            obj4 = -1;
        }
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Number");
        iMMessageImpl.setServerId(((Number) obj4).longValue());
        iMMessageImpl.setConfig(FLTConvertKt.convertCustomMessageConfig((Map) map.get("config")));
        iMMessageImpl.setRemoteExtension(s14.c(map.get("remoteExtension")));
        iMMessageImpl.setLocalExtension(s14.c(map.get("localExtension")));
        iMMessageImpl.setCallbackExtension((String) map.get("callbackExtension"));
        iMMessageImpl.setPushPayload(s14.c(map.get("pushPayload")));
        iMMessageImpl.setPushContent((String) map.get("pushContent"));
        iMMessageImpl.setMemberPushOption(FLTConvertKt.convertMemberPushOption((Map) map.get("memberPushOption")));
        iMMessageImpl.setFromClientType(FLTConvertKt.stringToClientTypeEnum((String) map.get("senderClientType")));
        iMMessageImpl.setNIMAntiSpamOption(FLTConvertKt.convertNIMAntiSpamOption((Map) map.get("antiSpamOption")));
        Object obj5 = map.get("messageAck");
        if (obj5 == null) {
            obj5 = Boolean.FALSE;
        }
        pn1.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
        iMMessageImpl.setMsgAck(((Boolean) obj5).booleanValue());
        Object obj6 = map.get("hasSendAck");
        if (obj6 == null) {
            obj6 = Boolean.FALSE;
        }
        pn1.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
        iMMessageImpl.setHasSendAck(((Boolean) obj6).booleanValue());
        Object obj7 = map.get("ackCount");
        if (obj7 == null) {
            obj7 = 0;
        }
        pn1.d(obj7, "null cannot be cast to non-null type kotlin.Int");
        iMMessageImpl.setTeamMsgAckCount(((Integer) obj7).intValue());
        Object obj8 = map.get("unAckCount");
        if (obj8 == null) {
            obj8 = 0;
        }
        pn1.d(obj8, "null cannot be cast to non-null type kotlin.Int");
        iMMessageImpl.setTeamMsgUnAckCount(((Integer) obj8).intValue());
        Object obj9 = map.get("clientAntiSpam");
        if (obj9 == null) {
            obj9 = Boolean.FALSE;
        }
        pn1.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
        iMMessageImpl.setClientAntiSpam(((Boolean) obj9).booleanValue());
        Object obj10 = map.get("isInBlackList");
        if (obj10 == null) {
            obj10 = Boolean.FALSE;
        }
        pn1.d(obj10, "null cannot be cast to non-null type kotlin.Boolean");
        iMMessageImpl.setInBlackList(((Boolean) obj10).booleanValue());
        Object obj11 = map.get("isChecked");
        if (obj11 == null) {
            obj11 = Boolean.FALSE;
        }
        pn1.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
        iMMessageImpl.setChecked((Boolean) obj11);
        Object obj12 = map.get("sessionUpdate");
        if (obj12 == null) {
            obj12 = Boolean.TRUE;
        }
        pn1.d(obj12, "null cannot be cast to non-null type kotlin.Boolean");
        iMMessageImpl.setSessionUpdate(((Boolean) obj12).booleanValue());
        iMMessageImpl.setThreadOption(FLTConvertKt.convertMsgThreadOption((Map) map.get("messageThreadOption")));
        Object obj13 = map.get("quickCommentUpdateTime");
        if (obj13 == null) {
            obj13 = 0L;
        }
        pn1.d(obj13, "null cannot be cast to non-null type kotlin.Number");
        iMMessageImpl.setQuickCommentUpdateTime(((Number) obj13).longValue());
        Object obj14 = map.get("isDeleted");
        if (obj14 == null) {
            obj14 = Boolean.TRUE;
        }
        pn1.d(obj14, "null cannot be cast to non-null type kotlin.Boolean");
        iMMessageImpl.setDeleted(((Boolean) obj14).booleanValue());
        Object obj15 = map.get("yidunAntiCheating");
        if (obj15 != null) {
            Map map3 = obj15 instanceof Map ? (Map) obj15 : null;
            if (map3 != null) {
                string = new JSONObject(map3).toString();
            }
        }
        iMMessageImpl.setYidunAntiCheating(string);
        iMMessageImpl.setYidunAntiSpamExt((String) map.get("yidunAntiSpamExt"));
        iMMessageImpl.setYidunAntiSpamRes((String) map.get("yidunAntiSpamRes"));
        iMMessageImpl.setEnv((String) map.get(bd.f18270a));
        return iMMessageImpl;
    }

    private final V2NIMMessage createAudioMessage(String str, SessionTypeEnum sessionTypeEnum, Map<String, ?> map) {
        Object objM788constructorimpl;
        V2NIMMessage v2NIMMessageCreateAudioMessage;
        if (map == null) {
            return null;
        }
        try {
            Result.a aVar = Result.Companion;
            Object obj = map.get(FileAttachment.KEY_PATH);
            String str2 = obj instanceof String ? (String) obj : null;
            Object obj2 = map.get("duration");
            Number number = obj2 instanceof Number ? (Number) obj2 : null;
            Object obj3 = map.get("name");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            if (str2 != null) {
                pn1.c(number);
                v2NIMMessageCreateAudioMessage = V2NIMMessageCreator.createAudioMessage(str2, str3, null, (Integer) number);
            } else {
                v2NIMMessageCreateAudioMessage = null;
            }
            objM788constructorimpl = Result.m788constructorimpl(v2NIMMessageCreateAudioMessage);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        Throwable thM791exceptionOrNullimpl = Result.m791exceptionOrNullimpl(objM788constructorimpl);
        if (thM791exceptionOrNullimpl != null) {
            ALog.e("MessageHelper", "createAudioMessage exception:" + thM791exceptionOrNullimpl.getMessage());
        }
        return (V2NIMMessage) (Result.m794isFailureimpl(objM788constructorimpl) ? null : objM788constructorimpl);
    }

    private final V2NIMMessage createCustomMessage(String str, String str2) {
        return V2NIMMessageCreator.createCustomMessage(str, str2);
    }

    private final V2NIMMessage createFileMessage(String str, SessionTypeEnum sessionTypeEnum, Map<String, ?> map) {
        Object objM788constructorimpl;
        if (map == null) {
            return null;
        }
        try {
            Result.a aVar = Result.Companion;
            Object obj = map.get(FileAttachment.KEY_PATH);
            String str2 = obj instanceof String ? (String) obj : null;
            Object obj2 = map.get("name");
            objM788constructorimpl = Result.m788constructorimpl(str2 != null ? V2NIMMessageCreator.createFileMessage(str2, obj2 instanceof String ? (String) obj2 : null, null) : null);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        Throwable thM791exceptionOrNullimpl = Result.m791exceptionOrNullimpl(objM788constructorimpl);
        if (thM791exceptionOrNullimpl != null) {
            ALog.e("MessageHelper", "createFileMessage exception:" + thM791exceptionOrNullimpl.getMessage());
        }
        return (V2NIMMessage) (Result.m794isFailureimpl(objM788constructorimpl) ? null : objM788constructorimpl);
    }

    private final V2NIMMessage createImageMessage(String str, SessionTypeEnum sessionTypeEnum, Map<String, ?> map) {
        Object objM788constructorimpl;
        if (map == null) {
            return null;
        }
        try {
            Result.a aVar = Result.Companion;
            Object obj = map.get(FileAttachment.KEY_PATH);
            String str2 = obj instanceof String ? (String) obj : null;
            Object obj2 = map.get("name");
            String str3 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = map.get(FileAttachment.KEY_SCENE);
            if (obj3 instanceof String) {
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str2, options);
            objM788constructorimpl = Result.m788constructorimpl(str2 != null ? V2NIMMessageCreator.createImageMessage(str2, str3, NimNosSceneKeyConstant.NIM_DEFAULT_IM, Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight)) : null);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        Throwable thM791exceptionOrNullimpl = Result.m791exceptionOrNullimpl(objM788constructorimpl);
        if (thM791exceptionOrNullimpl != null) {
            ALog.e("MessageHelper", "createImageMessage exception:" + thM791exceptionOrNullimpl.getMessage());
        }
        return (V2NIMMessage) (Result.m794isFailureimpl(objM788constructorimpl) ? null : objM788constructorimpl);
    }

    private final IMMessage createLocationMessage(String str, SessionTypeEnum sessionTypeEnum, Map<String, ?> map) {
        if (map == null) {
            return null;
        }
        Object obj = map.get("lat");
        Number number = obj instanceof Number ? (Number) obj : null;
        Object obj2 = map.get("lng");
        Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
        Object obj3 = map.get("title");
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        pn1.c(number);
        double dDoubleValue = number.doubleValue();
        pn1.c(number2);
        return MessageBuilder.createLocationMessage(str, sessionTypeEnum, dDoubleValue, number2.doubleValue(), str2);
    }

    private final V2NIMMessage createTextMessage(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        return V2NIMMessageCreator.createTextMessage(str2);
    }

    private final IMMessage createTipMessage(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        IMMessage iMMessageCreateTipMessage = MessageBuilder.createTipMessage(str, sessionTypeEnum);
        iMMessageCreateTipMessage.setContent(str2);
        return iMMessageCreateTipMessage;
    }

    private final V2NIMMessage createVideoMessage(String str, SessionTypeEnum sessionTypeEnum, Map<String, ?> map) {
        Object objM788constructorimpl;
        V2NIMMessage v2NIMMessageCreateVideoMessage;
        if (map == null) {
            return null;
        }
        try {
            Result.a aVar = Result.Companion;
            Object obj = map.get(FileAttachment.KEY_PATH);
            String str2 = obj instanceof String ? (String) obj : null;
            Object obj2 = map.get("duration");
            Number number = obj2 instanceof Number ? (Number) obj2 : null;
            Object obj3 = map.get(MediaFormat.KEY_WIDTH);
            Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
            Object obj4 = map.get(MediaFormat.KEY_HEIGHT);
            Number number3 = obj4 instanceof Number ? (Number) obj4 : null;
            Object obj5 = map.get("name");
            String str3 = obj5 instanceof String ? (String) obj5 : null;
            if (str2 != null) {
                new File(str2);
                pn1.c(number);
                Integer numValueOf = Integer.valueOf(number.intValue());
                pn1.c(number2);
                Integer numValueOf2 = Integer.valueOf(number2.intValue());
                pn1.c(number3);
                v2NIMMessageCreateVideoMessage = V2NIMMessageCreator.createVideoMessage(str2, str3, null, numValueOf, numValueOf2, Integer.valueOf(number3.intValue()));
            } else {
                v2NIMMessageCreateVideoMessage = null;
            }
            objM788constructorimpl = Result.m788constructorimpl(v2NIMMessageCreateVideoMessage);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        Throwable thM791exceptionOrNullimpl = Result.m791exceptionOrNullimpl(objM788constructorimpl);
        if (thM791exceptionOrNullimpl != null) {
            ALog.e("MessageHelper", "createVideoMessage exception:" + thM791exceptionOrNullimpl.getMessage());
        }
        return (V2NIMMessage) (Result.m794isFailureimpl(objM788constructorimpl) ? null : objM788constructorimpl);
    }

    public final void addCacheMessage(V2NIMMessage v2NIMMessage) {
        pn1.f(v2NIMMessage, "message");
        HashMap<String, V2NIMMessage> map = createMessageCache;
        String messageClientId = v2NIMMessage.getMessageClientId();
        pn1.e(messageClientId, "message.messageClientId");
        map.put(messageClientId, v2NIMMessage);
    }

    public final ChatRoomMessage convertChatroomMessage(Map<String, ? extends Object> map) {
        pn1.f(map, "map");
        ChatRoomMessageImpl chatRoomMessageImpl = new ChatRoomMessageImpl();
        INSTANCE.configureWithMap(chatRoomMessageImpl, map);
        CustomChatRoomMessageConfig customChatRoomMessageConfig = new CustomChatRoomMessageConfig();
        Object obj = map.get("enableHistory");
        if (obj == null) {
            obj = Boolean.TRUE;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        customChatRoomMessageConfig.skipHistory = !((Boolean) obj).booleanValue();
        chatRoomMessageImpl.setChatRoomConfig(customChatRoomMessageConfig);
        Object obj2 = map.get("extension");
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 != null) {
            ChatRoomMessageExtension chatRoomMessageExtension = new ChatRoomMessageExtension();
            Object obj3 = map2.get("nickname");
            chatRoomMessageExtension.setSenderNick(obj3 instanceof String ? (String) obj3 : null);
            Object obj4 = map2.get("avatar");
            chatRoomMessageExtension.setSenderAvatar(obj4 instanceof String ? (String) obj4 : null);
            Object obj5 = map2.get("senderExtension");
            chatRoomMessageExtension.setSenderExtension(obj5 instanceof Map ? (Map) obj5 : null);
            chatRoomMessageImpl.setChatRoomMessageExtension(chatRoomMessageExtension);
        }
        return chatRoomMessageImpl;
    }

    public final IMMessage convertIMMessage(Map<String, ? extends Object> map) {
        if (map != null) {
            return FLTConvertKt.stringToSessionTypeEnum((String) map.get("sessionType")) == SessionTypeEnum.ChatRoom ? INSTANCE.convertChatroomMessage(map) : INSTANCE.configureWithMap(new IMMessageImpl(), map);
        }
        return null;
    }

    public final V2NIMMessage convertV2IMMessage(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        HashMap<String, V2NIMMessage> map2 = createMessageCache;
        Object obj = map.get("messageClientId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        return map2.get((String) obj);
    }

    public final V2NIMMessage createMessage(Map<String, ?> map) {
        pn1.f(map, "arguments");
        Integer num = (Integer) map.get("messageType");
        String str = (String) map.get("sessionId");
        SessionTypeEnum sessionTypeEnumStringToSessionTypeEnum = FLTConvertKt.stringToSessionTypeEnum((String) map.get("sessionType"));
        int value = V2NIMMessageType.V2NIM_MESSAGE_TYPE_TEXT.getValue();
        if (num != null && num.intValue() == value) {
            Object obj = map.get("text");
            return createTextMessage(str, sessionTypeEnumStringToSessionTypeEnum, obj instanceof String ? (String) obj : null);
        }
        int value2 = V2NIMMessageType.V2NIM_MESSAGE_TYPE_IMAGE.getValue();
        if (num != null && num.intValue() == value2) {
            Object obj2 = map.get("attachment");
            return createImageMessage(str, sessionTypeEnumStringToSessionTypeEnum, obj2 instanceof Map ? (Map) obj2 : null);
        }
        int value3 = V2NIMMessageType.V2NIM_MESSAGE_TYPE_AUDIO.getValue();
        if (num != null && num.intValue() == value3) {
            Object obj3 = map.get("attachment");
            return createAudioMessage(str, sessionTypeEnumStringToSessionTypeEnum, obj3 instanceof Map ? (Map) obj3 : null);
        }
        int value4 = V2NIMMessageType.V2NIM_MESSAGE_TYPE_VIDEO.getValue();
        if (num != null && num.intValue() == value4) {
            Object obj4 = map.get("attachment");
            return createVideoMessage(str, sessionTypeEnumStringToSessionTypeEnum, obj4 instanceof Map ? (Map) obj4 : null);
        }
        int value5 = V2NIMMessageType.V2NIM_MESSAGE_TYPE_FILE.getValue();
        if (num != null && num.intValue() == value5) {
            Object obj5 = map.get("attachment");
            return createFileMessage(str, sessionTypeEnumStringToSessionTypeEnum, obj5 instanceof Map ? (Map) obj5 : null);
        }
        int value6 = V2NIMMessageType.V2NIM_MESSAGE_TYPE_CUSTOM.getValue();
        if (num == null || num.intValue() != value6) {
            return null;
        }
        Object obj6 = map.get("text");
        String str2 = obj6 instanceof String ? (String) obj6 : null;
        Object obj7 = map.get("customRaw");
        return createCustomMessage(str2, obj7 instanceof String ? (String) obj7 : null);
    }

    public final HashMap<String, V2NIMMessage> getCreateMessageCache() {
        return createMessageCache;
    }

    public final String receiverOfMsg(IMMessage iMMessage) {
        String fromAccount;
        pn1.f(iMMessage, "msg");
        SessionTypeEnum sessionType = iMMessage.getSessionType();
        SessionTypeEnum sessionTypeEnum = SessionTypeEnum.None;
        if (sessionType == sessionTypeEnum || (fromAccount = MessageBuilder.createTextMessage("", sessionTypeEnum, "").getFromAccount()) == null) {
            return "";
        }
        return (!(iMMessage.getSessionType() == SessionTypeEnum.P2P) || pn1.a(fromAccount, iMMessage.getFromAccount())) ? iMMessage.getSessionId() : fromAccount;
    }

    public final void removeCacheMessage(Map<String, ?> map) {
        pn1.f(map, "arguments");
        HashMap<String, V2NIMMessage> map2 = createMessageCache;
        s14.c(map2).remove(map.get("messageClientId"));
    }

    public final String sessionIdOfMsg(MessageKey messageKey) {
        pn1.f(messageKey, "msgKey");
        SessionTypeEnum sessionType = messageKey.getSessionType();
        String fromAccount = messageKey.getFromAccount();
        return (sessionType != SessionTypeEnum.P2P || TextUtils.equals(MessageBuilder.createTextMessage("", SessionTypeEnum.None, "").getFromAccount(), fromAccount)) ? messageKey.getToAccount() : fromAccount;
    }

    public final void setCreateMessageCache(HashMap<String, V2NIMMessage> map) {
        pn1.f(map, "<set-?>");
        createMessageCache = map;
    }
}
