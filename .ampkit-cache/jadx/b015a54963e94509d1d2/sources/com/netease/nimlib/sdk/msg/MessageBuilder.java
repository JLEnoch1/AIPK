package com.netease.nimlib.sdk.msg;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.e;
import com.netease.nimlib.j.a;
import com.netease.nimlib.o.c;
import com.netease.nimlib.o.w;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.msg.attachment.AudioAttachment;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.attachment.ImageAttachment;
import com.netease.nimlib.sdk.msg.attachment.LocationAttachment;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.attachment.VideoAttachment;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.CustomMessageConfig;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.MessageRobotInfo;
import com.netease.nimlib.sdk.robot.model.RobotAttachment;
import com.netease.nimlib.sdk.robot.model.RobotMsgType;
import com.netease.nimlib.sdk.util.UriUtils;
import com.netease.nimlib.session.IMMessageImpl;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MessageBuilder {
    private static String buildBody(List<IMMessage> list) {
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (IMMessage iMMessage : list) {
            sb.append("\n");
            sb.append(a.a(iMMessage, e.b()));
        }
        return sb.substring(1);
    }

    private static String buildHeader(int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", i);
            jSONObject.put("terminal", 1);
            jSONObject.put("sdk_version", "10.2.6-beta");
            jSONObject.put("app_version", 100206);
            jSONObject.put("message_count", i2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public static String convertMessageToJson(IMMessage iMMessage) {
        if (iMMessage == null) {
            return null;
        }
        return a.a(iMMessage, e.b());
    }

    @NonNull
    public static AudioAttachment createAudioAttachment(File file, long j, String str) {
        AudioAttachment audioAttachment = new AudioAttachment();
        audioAttachment.setPath(file.getPath());
        audioAttachment.setSize(file.length());
        audioAttachment.setDuration(j);
        audioAttachment.setExtension(w.c(file.getName()));
        audioAttachment.setNosTokenSceneKey(str);
        return audioAttachment;
    }

    public static IMMessage createAudioMessage(String str, SessionTypeEnum sessionTypeEnum, File file, long j) {
        return createAudioMessage(str, sessionTypeEnum, file, j, NimNosSceneKeyConstant.NIM_DEFAULT_IM);
    }

    public static IMMessage createCustomMessage(String str, SessionTypeEnum sessionTypeEnum, MsgAttachment msgAttachment) {
        return createCustomMessage(str, sessionTypeEnum, null, msgAttachment, null);
    }

    public static IMMessage createEmptyMessage(String str, SessionTypeEnum sessionTypeEnum, long j) {
        IMMessageImpl iMMessageImpl = new IMMessageImpl();
        iMMessageImpl.setSessionId(str);
        iMMessageImpl.setSessionType(sessionTypeEnum);
        iMMessageImpl.setTime(j);
        return iMMessageImpl;
    }

    @NonNull
    public static FileAttachment createFileAttachment(File file, String str, String str2) {
        FileAttachment fileAttachment = new FileAttachment();
        fileAttachment.setPath(file.getPath());
        fileAttachment.setSize(file.length());
        fileAttachment.setDisplayName(str);
        fileAttachment.setExtension(w.c(file.getName()));
        fileAttachment.setNosTokenSceneKey(str2);
        return fileAttachment;
    }

    public static IMMessage createFileMessage(String str, SessionTypeEnum sessionTypeEnum, File file, String str2) {
        return createFileMessage(str, sessionTypeEnum, file, str2, NimNosSceneKeyConstant.NIM_DEFAULT_IM);
    }

    public static IMMessage createForwardMessage(IMMessage iMMessage, String str, SessionTypeEnum sessionTypeEnum) {
        if (iMMessage.getMsgType() == MsgTypeEnum.notification || iMMessage.getMsgType() == MsgTypeEnum.avchat || iMMessage.getMsgType() == MsgTypeEnum.robot) {
            return null;
        }
        IMMessageImpl iMMessageImplDeepClone = ((IMMessageImpl) iMMessage).deepClone();
        if (iMMessageImplDeepClone != null) {
            iMMessageImplDeepClone.setSessionId(str);
            iMMessageImplDeepClone.setSessionType(sessionTypeEnum);
            iMMessageImplDeepClone.setUuid(w.b());
            iMMessageImplDeepClone.setFromAccount(e.b());
            iMMessageImplDeepClone.setDirect(MsgDirectionEnum.Out);
            iMMessageImplDeepClone.setStatus(MsgStatusEnum.sending);
            iMMessageImplDeepClone.setTime(y.a());
            iMMessageImplDeepClone.setServerId(0L);
            iMMessageImplDeepClone.setMessageId(0L);
            iMMessageImplDeepClone.setMsgAck(false);
            iMMessageImplDeepClone.setHasSendAck(false);
            iMMessageImplDeepClone.setTeamMsgAckCount(0);
            iMMessageImplDeepClone.setTeamMsgUnAckCount(0);
            MsgAttachment attachment = iMMessageImplDeepClone.getAttachment();
            if (attachment != null && (attachment instanceof FileAttachment) && !TextUtils.isEmpty(((FileAttachment) attachment).getUrl())) {
                iMMessageImplDeepClone.setAttachStatus(AttachStatusEnum.def);
            }
        }
        return iMMessageImplDeepClone;
    }

    public static String createForwardMessageListFileDetail(List<? extends IMMessage> list) {
        String sessionId;
        if (list == null || list.isEmpty() || (sessionId = list.get(0).getSessionId()) == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (IMMessage iMMessage : list) {
            if (sessionId.equals(iMMessage.getSessionId()) && iMMessage.getMsgType() != MsgTypeEnum.notification && iMMessage.getMsgType() != MsgTypeEnum.avchat && iMMessage.getMsgType() != MsgTypeEnum.robot) {
                arrayList.add(iMMessage);
            }
        }
        return buildHeader(0, arrayList.size()) + "\n" + buildBody(arrayList);
    }

    public static IMMessage createFromJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return a.a(str, e.b());
    }

    @NonNull
    public static ImageAttachment createImageAttachment(File file, String str, String str2) {
        ImageAttachment imageAttachment = new ImageAttachment();
        imageAttachment.setPath(file.getPath());
        imageAttachment.setSize(file.length());
        int[] iArrA = c.a(file);
        imageAttachment.setWidth(iArrA[0]);
        imageAttachment.setHeight(iArrA[1]);
        imageAttachment.setDisplayName(str);
        imageAttachment.setExtension(w.c(file.getName()));
        imageAttachment.setNosTokenSceneKey(str2);
        return imageAttachment;
    }

    public static IMMessage createImageMessage(String str, SessionTypeEnum sessionTypeEnum, File file) {
        return createImageMessage(str, sessionTypeEnum, file, (String) null, NimNosSceneKeyConstant.NIM_DEFAULT_IM);
    }

    public static IMMessage createLocationMessage(String str, SessionTypeEnum sessionTypeEnum, double d, double d2, String str2) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.location.getValue());
        LocationAttachment locationAttachment = new LocationAttachment();
        locationAttachment.setLatitude(d);
        locationAttachment.setLongitude(d2);
        locationAttachment.setAddress(str2);
        iMMessageImplInitSendMessage.setAttachStatus(AttachStatusEnum.transferred);
        iMMessageImplInitSendMessage.setAttachment(locationAttachment);
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createNrtcNetcallMessage(String str, SessionTypeEnum sessionTypeEnum, MsgAttachment msgAttachment) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.nrtc_netcall.getValue());
        iMMessageImplInitSendMessage.setAttachment(msgAttachment);
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createRobotMessage(String str, SessionTypeEnum sessionTypeEnum, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("Invalid param, type and robot account should not be null");
        }
        if (str4.equals("01") && str5 == null) {
            throw new IllegalArgumentException("Invalid param, content should not be null");
        }
        if (str4.equals(RobotMsgType.LINK) && TextUtils.isEmpty(str6)) {
            throw new IllegalArgumentException("Invalid param, target should not be null");
        }
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.robot.getValue());
        RobotAttachment robotAttachment = new RobotAttachment();
        robotAttachment.initSend(str2, str4, str5, str6, str7);
        iMMessageImplInitSendMessage.setAttachment(robotAttachment);
        iMMessageImplInitSendMessage.setContent(str3);
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createRobotTextMessage(String str, SessionTypeEnum sessionTypeEnum, String str2, MessageRobotInfo messageRobotInfo) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.text.getValue());
        iMMessageImplInitSendMessage.setContent(str2);
        iMMessageImplInitSendMessage.setRobotInfo(messageRobotInfo);
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createRobotTipMessage(String str, SessionTypeEnum sessionTypeEnum, MessageRobotInfo messageRobotInfo) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.tip.getValue());
        iMMessageImplInitSendMessage.setRobotInfo(messageRobotInfo);
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createTextMessage(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.text.getValue());
        iMMessageImplInitSendMessage.setContent(str2);
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createTipMessage(String str, SessionTypeEnum sessionTypeEnum) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.tip.getValue());
        return iMMessageImplInitSendMessage;
    }

    @NonNull
    public static VideoAttachment createVideoAttachment(File file, long j, int i, int i2, String str, String str2) {
        VideoAttachment videoAttachment = new VideoAttachment();
        videoAttachment.setPath(file.getPath());
        videoAttachment.setSize(file.length());
        videoAttachment.setDuration(j);
        videoAttachment.setWidth(i);
        videoAttachment.setHeight(i2);
        videoAttachment.setDisplayName(str);
        videoAttachment.setExtension(w.c(file.getName()));
        videoAttachment.setNosTokenSceneKey(str2);
        return videoAttachment;
    }

    public static IMMessage createVideoMessage(String str, SessionTypeEnum sessionTypeEnum, File file, long j, int i, int i2, String str2) {
        return createVideoMessage(str, sessionTypeEnum, file, j, i, i2, str2, NimNosSceneKeyConstant.NIM_DEFAULT_IM);
    }

    private static IMMessageImpl initSendMessage(String str, SessionTypeEnum sessionTypeEnum) {
        IMMessageImpl iMMessageImpl = new IMMessageImpl();
        iMMessageImpl.setUuid(w.b());
        iMMessageImpl.setSessionId(str);
        iMMessageImpl.setFromAccount(e.b());
        iMMessageImpl.setDirect(MsgDirectionEnum.Out);
        iMMessageImpl.setStatus(MsgStatusEnum.sending);
        iMMessageImpl.setSessionType(sessionTypeEnum);
        iMMessageImpl.setTime(y.a());
        return iMMessageImpl;
    }

    public static IMMessage createAudioMessage(Context context, String str, SessionTypeEnum sessionTypeEnum, Uri uri, long j) {
        return createAudioMessage(context, str, sessionTypeEnum, uri, j, NimNosSceneKeyConstant.NIM_DEFAULT_IM);
    }

    public static IMMessage createCustomMessage(String str, SessionTypeEnum sessionTypeEnum, String str2, MsgAttachment msgAttachment) {
        return createCustomMessage(str, sessionTypeEnum, str2, msgAttachment, null);
    }

    public static IMMessage createFileMessage(Context context, String str, SessionTypeEnum sessionTypeEnum, Uri uri, String str2) {
        return createFileMessage(context, str, sessionTypeEnum, uri, str2, NimNosSceneKeyConstant.NIM_DEFAULT_IM);
    }

    public static IMMessage createImageMessage(Context context, String str, SessionTypeEnum sessionTypeEnum, Uri uri) {
        return createImageMessage(context, str, sessionTypeEnum, uri, null, NimNosSceneKeyConstant.NIM_DEFAULT_IM);
    }

    public static IMMessage createVideoMessage(Context context, String str, SessionTypeEnum sessionTypeEnum, Uri uri, long j, int i, int i2, String str2) {
        return createVideoMessage(context, str, sessionTypeEnum, uri, j, i, i2, str2, NimNosSceneKeyConstant.NIM_DEFAULT_IM);
    }

    public static IMMessage createAudioMessage(String str, SessionTypeEnum sessionTypeEnum, File file, long j, String str2) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.audio.getValue());
        if (j > 0 && j < 1000) {
            j = 1000;
        }
        iMMessageImplInitSendMessage.setAttachment(createAudioAttachment(file, j, str2));
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createCustomMessage(String str, SessionTypeEnum sessionTypeEnum, String str2, MsgAttachment msgAttachment, CustomMessageConfig customMessageConfig) {
        return createCustomMessage(str, sessionTypeEnum, str2, msgAttachment, customMessageConfig, NimNosSceneKeyConstant.NIM_DEFAULT_IM);
    }

    public static IMMessage createFileMessage(String str, SessionTypeEnum sessionTypeEnum, File file, String str2, String str3) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.file.getValue());
        iMMessageImplInitSendMessage.setAttachment(createFileAttachment(file, str2, str3));
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createImageMessage(String str, SessionTypeEnum sessionTypeEnum, File file, String str2) {
        return createImageMessage(str, sessionTypeEnum, file, str2, NimNosSceneKeyConstant.NIM_DEFAULT_IM);
    }

    public static IMMessage createVideoMessage(String str, SessionTypeEnum sessionTypeEnum, File file, long j, int i, int i2, String str2, String str3) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.video.getValue());
        VideoAttachment videoAttachmentCreateVideoAttachment = createVideoAttachment(file, j, i, i2, str2, str3);
        iMMessageImplInitSendMessage.setAttachment(videoAttachmentCreateVideoAttachment);
        c.a(file.getPath(), videoAttachmentCreateVideoAttachment.getThumbPathForSave());
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createCustomMessage(String str, SessionTypeEnum sessionTypeEnum, String str2, MsgAttachment msgAttachment, CustomMessageConfig customMessageConfig, String str3) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.custom.getValue());
        iMMessageImplInitSendMessage.setContent(str2);
        if (msgAttachment != null && (msgAttachment instanceof FileAttachment)) {
            ((FileAttachment) msgAttachment).setNosTokenSceneKey(str3);
        }
        iMMessageImplInitSendMessage.setAttachment(msgAttachment);
        iMMessageImplInitSendMessage.setConfig(customMessageConfig);
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createImageMessage(Context context, String str, SessionTypeEnum sessionTypeEnum, Uri uri, String str2) {
        return createImageMessage(context, str, sessionTypeEnum, uri, str2, NimNosSceneKeyConstant.NIM_DEFAULT_IM);
    }

    public static IMMessage createImageMessage(String str, SessionTypeEnum sessionTypeEnum, File file, String str2, String str3) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.image.getValue());
        iMMessageImplInitSendMessage.setAttachment(createImageAttachment(file, str2, str3));
        return iMMessageImplInitSendMessage;
    }

    @NonNull
    public static AudioAttachment createAudioAttachment(Context context, Uri uri, long j, String str) {
        AudioAttachment audioAttachment = new AudioAttachment();
        audioAttachment.setUri(uri);
        audioAttachment.setSize(UriUtils.getFileSizeFromUri(context, uri));
        audioAttachment.setDuration(j);
        audioAttachment.setExtension(UriUtils.getFileExtensionFromUri(context, uri));
        audioAttachment.setNosTokenSceneKey(str);
        return audioAttachment;
    }

    public static IMMessage createAudioMessage(Context context, String str, SessionTypeEnum sessionTypeEnum, Uri uri, long j, String str2) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.audio.getValue());
        if (j > 0 && j < 1000) {
            j = 1000;
        }
        iMMessageImplInitSendMessage.setAttachment(createAudioAttachment(context, uri, j, str2));
        return iMMessageImplInitSendMessage;
    }

    @NonNull
    public static FileAttachment createFileAttachment(Context context, Uri uri, String str, String str2) {
        FileAttachment fileAttachment = new FileAttachment();
        fileAttachment.setUri(uri);
        fileAttachment.setSize(UriUtils.getFileSizeFromUri(context, uri));
        fileAttachment.setDisplayName(str);
        fileAttachment.setExtension(UriUtils.getFileExtensionFromUri(context, uri));
        fileAttachment.setNosTokenSceneKey(str2);
        return fileAttachment;
    }

    public static IMMessage createFileMessage(Context context, String str, SessionTypeEnum sessionTypeEnum, Uri uri, String str2, String str3) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.file.getValue());
        iMMessageImplInitSendMessage.setAttachment(createFileAttachment(context, uri, str2, str3));
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createVideoMessage(Context context, String str, SessionTypeEnum sessionTypeEnum, Uri uri, long j, int i, int i2, String str2, String str3) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.video.getValue());
        VideoAttachment videoAttachmentCreateVideoAttachment = createVideoAttachment(context, uri, j, i, i2, str2, str3);
        iMMessageImplInitSendMessage.setAttachment(videoAttachmentCreateVideoAttachment);
        c.a(uri, videoAttachmentCreateVideoAttachment.getThumbPathForSave());
        return iMMessageImplInitSendMessage;
    }

    public static IMMessage createImageMessage(Context context, String str, SessionTypeEnum sessionTypeEnum, Uri uri, String str2, String str3) {
        IMMessageImpl iMMessageImplInitSendMessage = initSendMessage(str, sessionTypeEnum);
        iMMessageImplInitSendMessage.setMsgType(MsgTypeEnum.image.getValue());
        iMMessageImplInitSendMessage.setAttachment(createImageAttachment(context, uri, str2, str3));
        return iMMessageImplInitSendMessage;
    }

    @NonNull
    public static ImageAttachment createImageAttachment(Context context, Uri uri, String str, String str2) {
        ImageAttachment imageAttachment = new ImageAttachment();
        imageAttachment.setUri(uri);
        imageAttachment.setSize(UriUtils.getFileSizeFromUri(context, uri));
        int[] iArrA = c.a(context, uri);
        imageAttachment.setWidth(iArrA[0]);
        imageAttachment.setHeight(iArrA[1]);
        imageAttachment.setDisplayName(str);
        imageAttachment.setExtension(UriUtils.getFileExtensionFromUri(context, uri));
        imageAttachment.setNosTokenSceneKey(str2);
        return imageAttachment;
    }

    @NonNull
    public static VideoAttachment createVideoAttachment(Context context, Uri uri, long j, int i, int i2, String str, String str2) {
        VideoAttachment videoAttachment = new VideoAttachment();
        videoAttachment.setUri(uri);
        videoAttachment.setSize(UriUtils.getFileSizeFromUri(context, uri));
        videoAttachment.setDuration(j);
        videoAttachment.setWidth(i);
        videoAttachment.setHeight(i2);
        videoAttachment.setDisplayName(str);
        videoAttachment.setExtension(UriUtils.getFileExtensionFromUri(context, uri));
        videoAttachment.setNosTokenSceneKey(str2);
        return videoAttachment;
    }
}
