package com.netease.nimlib.chatroom.plugin;

import android.content.Context;
import com.netease.nimlib.chatroom.d;
import com.netease.nimlib.i.k;
import com.netease.nimlib.o.l;
import com.netease.nimlib.plugin.a;
import com.netease.nimlib.plugin.interact.IChatRoomInteract;
import com.netease.nimlib.plugin.interact.IV2ChatRoomInteract;
import com.netease.nimlib.plugin.interact.b;
import com.netease.nimlib.sdk.chatroom.ChatRoomService;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomNotificationAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomPartClearAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomQueueBatchAddAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomQueueChangeAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomRecallAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomRoomMemberInAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomTempMuteAddAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomTempMuteRemoveAttachment;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.NotificationType;
import com.netease.nimlib.v2.chatroom.plugin.V2ChatRoomInteract;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class Plugin implements a {

    /* JADX INFO: renamed from: com.netease.nimlib.chatroom.plugin.Plugin$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15015a;

        static {
            int[] iArr = new int[NotificationType.values().length];
            f15015a = iArr;
            try {
                iArr[NotificationType.ChatRoomMemberIn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15015a[NotificationType.ChatRoomMemberExit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15015a[NotificationType.ChatRoomMemberBlackAdd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15015a[NotificationType.ChatRoomMemberBlackRemove.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15015a[NotificationType.ChatRoomMemberMuteAdd.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15015a[NotificationType.ChatRoomMemberMuteRemove.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15015a[NotificationType.ChatRoomManagerAdd.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15015a[NotificationType.ChatRoomManagerRemove.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15015a[NotificationType.ChatRoomCommonAdd.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15015a[NotificationType.ChatRoomCommonRemove.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f15015a[NotificationType.ChatRoomClose.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f15015a[NotificationType.ChatRoomInfoUpdated.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f15015a[NotificationType.ChatRoomMemberKicked.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f15015a[NotificationType.ChatRoomMyRoomRoleUpdated.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f15015a[NotificationType.ChatRoomRoomMuted.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f15015a[NotificationType.ChatRoomRoomDeMuted.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f15015a[NotificationType.ChatRoomTagsUpdate.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f15015a[NotificationType.ChatRoomMemberTempMuteAdd.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f15015a[NotificationType.ChatRoomMemberTempMuteRemove.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f15015a[NotificationType.ChatRoomRecall.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f15015a[NotificationType.ChatRoomQueueBatchAdd.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f15015a[NotificationType.ChatRoomQueueChange.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f15015a[NotificationType.ChatRoomQueueBatchChange.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
        }
    }

    @Override // com.netease.nimlib.plugin.a
    public Map<Class<?>, Class<? extends k>> a() {
        HashMap map = new HashMap(1);
        map.put(ChatRoomService.class, com.netease.nimlib.chatroom.e.a.class);
        return map;
    }

    @Override // com.netease.nimlib.plugin.a
    public void a(Context context, boolean z, boolean z2) {
    }

    @Override // com.netease.nimlib.plugin.a
    public Map<Class<? extends com.netease.nimlib.biz.e.a>, com.netease.nimlib.biz.c.a> b() {
        return null;
    }

    @Override // com.netease.nimlib.plugin.a
    public void b(Context context) {
        d.e().a(context);
    }

    @Override // com.netease.nimlib.plugin.a
    public void c(Context context) {
        d.e().a(false);
        if (d.e().b() == 0) {
            d.e().a();
            d.e().a(context);
        }
    }

    @Override // com.netease.nimlib.plugin.a
    public MsgAttachment a(int i, JSONObject jSONObject) {
        NotificationAttachment chatRoomRoomMemberInAttachment;
        NotificationAttachment notificationAttachment = null;
        if (i == MsgTypeEnum.notification.getValue()) {
            try {
                NotificationType notificationTypeTypeOfValue = NotificationType.typeOfValue(l.a(jSONObject, "id"));
                switch (AnonymousClass1.f15015a[notificationTypeTypeOfValue.ordinal()]) {
                    case 1:
                        chatRoomRoomMemberInAttachment = new ChatRoomRoomMemberInAttachment();
                        notificationAttachment = chatRoomRoomMemberInAttachment;
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        chatRoomRoomMemberInAttachment = new ChatRoomNotificationAttachment();
                        notificationAttachment = chatRoomRoomMemberInAttachment;
                        break;
                    case 18:
                        chatRoomRoomMemberInAttachment = new ChatRoomTempMuteAddAttachment();
                        notificationAttachment = chatRoomRoomMemberInAttachment;
                        break;
                    case 19:
                        chatRoomRoomMemberInAttachment = new ChatRoomTempMuteRemoveAttachment();
                        notificationAttachment = chatRoomRoomMemberInAttachment;
                        break;
                    case 20:
                        chatRoomRoomMemberInAttachment = new ChatRoomRecallAttachment();
                        notificationAttachment = chatRoomRoomMemberInAttachment;
                        break;
                    case 21:
                        chatRoomRoomMemberInAttachment = new ChatRoomQueueBatchAddAttachment();
                        notificationAttachment = chatRoomRoomMemberInAttachment;
                        break;
                    case 22:
                        chatRoomRoomMemberInAttachment = new ChatRoomQueueChangeAttachment();
                        notificationAttachment = chatRoomRoomMemberInAttachment;
                        break;
                    case 23:
                        chatRoomRoomMemberInAttachment = new ChatRoomPartClearAttachment();
                        notificationAttachment = chatRoomRoomMemberInAttachment;
                        break;
                }
                if (notificationAttachment != null) {
                    notificationAttachment.setType(notificationTypeTypeOfValue);
                    notificationAttachment.parse(jSONObject.getJSONObject("data"));
                }
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.d("Attach", "parse attachment error: " + e);
            }
        }
        return notificationAttachment;
    }

    @Override // com.netease.nimlib.plugin.a
    public void a(Context context) {
        b.a().a(IChatRoomInteract.class, ChatRoomInteract.class);
        b.a().a(IV2ChatRoomInteract.class, V2ChatRoomInteract.class);
        com.netease.nimlib.log.b.z("PluginInteractManager add ChatRoomInteract");
    }
}
