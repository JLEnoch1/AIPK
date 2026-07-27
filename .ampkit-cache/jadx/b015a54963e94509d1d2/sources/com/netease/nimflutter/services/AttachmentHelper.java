package com.netease.nimflutter.services;

import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomNotificationAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomPartClearAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomQueueChangeAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomRoomMemberInAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomTempMuteAddAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomTempMuteRemoveAttachment;
import com.netease.nimlib.sdk.msg.attachment.AudioAttachment;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.attachment.ImageAttachment;
import com.netease.nimlib.sdk.msg.attachment.LocationAttachment;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachment;
import com.netease.nimlib.sdk.msg.attachment.VideoAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.team.model.DismissAttachment;
import com.netease.nimlib.sdk.team.model.LeaveTeamAttachment;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;
import com.netease.yunxin.kit.alog.ALog;
import defpackage.k14;
import defpackage.pn1;
import defpackage.s31;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.b0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AttachmentHelper {
    public static final AttachmentHelper INSTANCE = new AttachmentHelper();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MsgTypeEnum.values().length];
            try {
                iArr[MsgTypeEnum.file.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MsgTypeEnum.audio.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MsgTypeEnum.video.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MsgTypeEnum.image.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MsgTypeEnum.location.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AttachmentHelper() {
    }

    public final MsgAttachment attachmentFromMap(MsgTypeEnum msgTypeEnum, Map<String, ?> map) {
        pn1.f(msgTypeEnum, "messageType");
        pn1.f(map, "arguments");
        Map mapV = b0.v(map);
        ExtensionsKt.update(mapV, FileAttachment.KEY_SCENE, new s31<String, Object, Object>() { // from class: com.netease.nimflutter.services.AttachmentHelper$attachmentFromMap$attachment$1$1
            @Override // defpackage.s31
            public final Object invoke(String str, Object obj) {
                pn1.f(str, "<anonymous parameter 0>");
                return FLTConvertKt.stringToNimNosSceneKeyConstant((String) obj);
            }
        });
        int i = WhenMappings.$EnumSwitchMapping$0[msgTypeEnum.ordinal()];
        if (i == 1) {
            return new FileAttachment(new JSONObject(mapV).toString());
        }
        if (i == 2) {
            return new AudioAttachment(new JSONObject(mapV).toString());
        }
        if (i == 3) {
            return new VideoAttachment(new JSONObject(mapV).toString());
        }
        if (i == 4) {
            return new ImageAttachment(new JSONObject(mapV).toString());
        }
        if (i != 5) {
            return null;
        }
        return new LocationAttachment(new JSONObject(mapV).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, Object> attachmentToMap(MsgTypeEnum msgTypeEnum, MsgAttachment msgAttachment) {
        Map<String, Object> mapH;
        pn1.f(msgTypeEnum, "messageType");
        if (msgAttachment instanceof ImageAttachment) {
            mapH = ExtensionsKt.toMap((ImageAttachment) msgAttachment);
        } else if (msgAttachment instanceof AudioAttachment) {
            mapH = ExtensionsKt.toMap((AudioAttachment) msgAttachment);
        } else if (msgAttachment instanceof VideoAttachment) {
            mapH = ExtensionsKt.toMap((VideoAttachment) msgAttachment);
        } else if (msgAttachment instanceof LocationAttachment) {
            mapH = ExtensionsKt.toMap((LocationAttachment) msgAttachment);
        } else if (msgAttachment instanceof FileAttachment) {
            mapH = ExtensionsKt.toMap((FileAttachment) msgAttachment);
        } else if (msgAttachment instanceof ChatRoomRoomMemberInAttachment) {
            mapH = ExtensionsKt.toMap((ChatRoomRoomMemberInAttachment) msgAttachment);
        } else if (msgAttachment instanceof ChatRoomTempMuteAddAttachment) {
            mapH = ExtensionsKt.toMap((ChatRoomTempMuteAddAttachment) msgAttachment);
        } else if (msgAttachment instanceof ChatRoomTempMuteRemoveAttachment) {
            mapH = ExtensionsKt.toMap((ChatRoomTempMuteRemoveAttachment) msgAttachment);
        } else if (msgAttachment instanceof ChatRoomQueueChangeAttachment) {
            mapH = ExtensionsKt.toMap((ChatRoomQueueChangeAttachment) msgAttachment);
        } else if (msgAttachment instanceof ChatRoomPartClearAttachment) {
            mapH = ExtensionsKt.toMap((ChatRoomPartClearAttachment) msgAttachment);
        } else if (msgAttachment instanceof ChatRoomNotificationAttachment) {
            mapH = ExtensionsKt.toMap((ChatRoomNotificationAttachment) msgAttachment);
        } else if (msgAttachment instanceof MuteMemberAttachment) {
            mapH = ExtensionsKt.toMap((MuteMemberAttachment) msgAttachment);
        } else if (msgAttachment instanceof MemberChangeAttachment) {
            mapH = ExtensionsKt.toMap((MemberChangeAttachment) msgAttachment);
        } else if (msgAttachment instanceof DismissAttachment) {
            mapH = ExtensionsKt.toMap((DismissAttachment) msgAttachment);
        } else if (msgAttachment instanceof LeaveTeamAttachment) {
            mapH = ExtensionsKt.toMap((LeaveTeamAttachment) msgAttachment);
        } else if (msgAttachment instanceof UpdateTeamAttachment) {
            mapH = ExtensionsKt.toMap((UpdateTeamAttachment) msgAttachment);
        } else {
            if (msgTypeEnum == MsgTypeEnum.custom) {
                CustomAttachment customAttachment = msgAttachment instanceof CustomAttachment ? (CustomAttachment) msgAttachment : null;
                if (customAttachment == null || (mapH = ExtensionsKt.toMap(customAttachment)) == null) {
                    mapH = b0.h();
                }
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("message type ");
                sb.append(msgTypeEnum);
                sb.append(" with unknown attachment type: ");
                sb.append(msgAttachment != 0 ? msgAttachment.getClass().getName() : null);
                ALog.e("AttachmentHelper", sb.toString());
                mapH = b0.h();
            }
        }
        return b0.n(mapH, msgAttachment instanceof NotificationAttachment ? a0.f(k14.a("type", Integer.valueOf(((NotificationAttachment) msgAttachment).getType().getValue()))) : b0.h());
    }
}
