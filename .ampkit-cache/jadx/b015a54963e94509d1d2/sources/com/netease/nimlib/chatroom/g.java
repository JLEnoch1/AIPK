package com.netease.nimlib.chatroom;

import android.text.TextUtils;
import com.netease.nimlib.chatroom.model.ChatRoomMessageImpl;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMessageExtension;
import com.netease.nimlib.sdk.chatroom.model.CustomChatRoomMessageConfig;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.NIMAntiSpamOption;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.ac;
import com.netease.nimlib.session.g;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.session.g {

    protected static class a extends g.a {
        protected a() {
        }

        @Override // com.netease.nimlib.session.g.a
        public void a(IMMessageImpl iMMessageImpl, AttachStatusEnum attachStatusEnum) {
            l.a(iMMessageImpl);
        }

        @Override // com.netease.nimlib.session.g.a
        public void a(IMMessageImpl iMMessageImpl, long j, long j2) {
            l.a(iMMessageImpl.getUuid(), j, j2);
        }
    }

    public static ChatRoomMessageImpl a(com.netease.nimlib.push.packet.b.c cVar, String str, boolean z) {
        if (!z || b(cVar)) {
            return b(cVar, str);
        }
        return null;
    }

    private static ChatRoomMessageImpl b(com.netease.nimlib.push.packet.b.c cVar, String str) {
        ChatRoomMessageImpl chatRoomMessageImpl = new ChatRoomMessageImpl();
        chatRoomMessageImpl.setUuid(cVar.c(1));
        chatRoomMessageImpl.setMsgType(cVar.d(2));
        chatRoomMessageImpl.setAttachStr(cVar.c(3));
        chatRoomMessageImpl.setRemoteExtensionStr(cVar.c(4));
        ChatRoomMessageExtension chatRoomMessageExtension = new ChatRoomMessageExtension();
        chatRoomMessageExtension.setRoleInfoTimeTag(cVar.e(6));
        chatRoomMessageExtension.setSenderNick(cVar.c(7));
        chatRoomMessageExtension.setSenderAvatar(cVar.c(8));
        String strC = cVar.c(9);
        chatRoomMessageExtension.setSenderExtensionStr(strC);
        chatRoomMessageExtension.setSenderExtension(com.netease.nimlib.session.j.b(strC));
        chatRoomMessageImpl.setChatRoomMessageExtension(chatRoomMessageExtension);
        chatRoomMessageImpl.setTime(cVar.e(20));
        chatRoomMessageImpl.setFromAccount(cVar.c(21));
        chatRoomMessageImpl.setFromClientType(cVar.d(23));
        chatRoomMessageImpl.setSessionId(cVar.c(22));
        chatRoomMessageImpl.setSessionType(SessionTypeEnum.ChatRoom);
        chatRoomMessageImpl.setStatus(MsgStatusEnum.success);
        chatRoomMessageImpl.setAttachStatus(AttachStatusEnum.def);
        if (cVar.g(34)) {
            chatRoomMessageImpl.setLocX(Double.valueOf(cVar.f(34)));
        }
        if (cVar.g(35)) {
            chatRoomMessageImpl.setLocY(Double.valueOf(cVar.f(35)));
        }
        if (cVar.g(36)) {
            chatRoomMessageImpl.setLocZ(Double.valueOf(cVar.f(36)));
        }
        NIMAntiSpamOption nIMAntiSpamOption = new NIMAntiSpamOption();
        if (cVar.g(16)) {
            nIMAntiSpamOption.enable = cVar.d(16) == 1;
            chatRoomMessageImpl.setNIMAntiSpamOption(nIMAntiSpamOption);
        }
        if (cVar.g(11)) {
            nIMAntiSpamOption.content = cVar.c(11);
            chatRoomMessageImpl.setNIMAntiSpamOption(nIMAntiSpamOption);
        }
        if (cVar.g(14)) {
            nIMAntiSpamOption.antiSpamConfigId = cVar.c(14);
            chatRoomMessageImpl.setNIMAntiSpamOption(nIMAntiSpamOption);
        }
        if (chatRoomMessageImpl.getMsgType() == MsgTypeEnum.text || chatRoomMessageImpl.getMsgType() == MsgTypeEnum.tip) {
            chatRoomMessageImpl.setContent(chatRoomMessageImpl.getAttachStr(false));
        } else if (chatRoomMessageImpl.getMsgType() == MsgTypeEnum.robot && cVar.g(13)) {
            chatRoomMessageImpl.setContent(cVar.c(13));
        }
        CustomChatRoomMessageConfig customChatRoomMessageConfig = new CustomChatRoomMessageConfig();
        if (cVar.g(12)) {
            customChatRoomMessageConfig.skipHistory = cVar.d(12) == 1;
        }
        chatRoomMessageImpl.setChatRoomConfig(customChatRoomMessageConfig);
        if (cVar.g(25)) {
            chatRoomMessageImpl.setHighPriorityMessage();
        }
        if (cVar.g(38)) {
            chatRoomMessageImpl.setNeedHighPriorityMsgAck(Boolean.valueOf(cVar.d(38) == 1));
        }
        if (cVar.g(39)) {
            chatRoomMessageImpl.setTimeConsumingStatistics(ac.a(cVar.c(39)));
        }
        if (cVar.g(27)) {
            chatRoomMessageImpl.setCallbackExtension(cVar.c(27));
        }
        if (cVar.g(28)) {
            chatRoomMessageImpl.setSubtype(cVar.d(28));
        }
        if (cVar.g(29)) {
            chatRoomMessageImpl.setYidunAntiCheating(cVar.c(29));
        }
        if (cVar.g(30)) {
            chatRoomMessageImpl.setEnv(cVar.c(30));
        }
        if (cVar.g(100)) {
            chatRoomMessageImpl.setEnableRoute(cVar.d(100) == 1);
        }
        if (cVar.g(31)) {
            chatRoomMessageImpl.setNotifyTargetTags(cVar.c(31));
        }
        if (cVar.g(32)) {
            chatRoomMessageImpl.setYidunAntiSpamExt(cVar.c(32));
        }
        if (cVar.g(33)) {
            chatRoomMessageImpl.setYidunAntiSpamRes(cVar.c(33));
        }
        com.netease.nimlib.session.g.a(chatRoomMessageImpl, cVar.c(-3), str);
        return chatRoomMessageImpl;
    }

    public static ChatRoomMessageImpl a(com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.v2.chatroom.a aVar, boolean z) {
        if (aVar == null) {
            return null;
        }
        if (!z || a(cVar, aVar)) {
            return b(cVar, aVar.n());
        }
        return null;
    }

    public static ChatRoomMessageImpl a(JSONObject jSONObject, String str, boolean z) {
        if (!z || a(jSONObject)) {
            return a(jSONObject, str);
        }
        return null;
    }

    public static ChatRoomMessageImpl a(JSONObject jSONObject, com.netease.nimlib.v2.chatroom.a aVar, boolean z) {
        if (aVar == null) {
            return null;
        }
        if (!z || a(jSONObject, aVar)) {
            return a(jSONObject, aVar.n());
        }
        return null;
    }

    private static ChatRoomMessageImpl a(JSONObject jSONObject, String str) {
        ChatRoomMessageImpl chatRoomMessageImpl = new ChatRoomMessageImpl();
        chatRoomMessageImpl.setUuid(jSONObject.optString(String.valueOf(1)));
        chatRoomMessageImpl.setMsgType(jSONObject.optInt(String.valueOf(2)));
        chatRoomMessageImpl.setAttachStr(jSONObject.optString(String.valueOf(3)));
        chatRoomMessageImpl.setRemoteExtensionStr(jSONObject.optString(String.valueOf(4)));
        ChatRoomMessageExtension chatRoomMessageExtension = new ChatRoomMessageExtension();
        chatRoomMessageExtension.setRoleInfoTimeTag(jSONObject.optLong(String.valueOf(6)));
        chatRoomMessageExtension.setSenderNick(jSONObject.optString(String.valueOf(7)));
        chatRoomMessageExtension.setSenderAvatar(jSONObject.optString(String.valueOf(8)));
        String strOptString = jSONObject.optString(String.valueOf(9));
        chatRoomMessageExtension.setSenderExtensionStr(strOptString);
        chatRoomMessageExtension.setSenderExtension(com.netease.nimlib.session.j.b(strOptString));
        chatRoomMessageImpl.setChatRoomMessageExtension(chatRoomMessageExtension);
        chatRoomMessageImpl.setTime(jSONObject.optLong(String.valueOf(20)));
        chatRoomMessageImpl.setFromAccount(jSONObject.optString(String.valueOf(21)));
        chatRoomMessageImpl.setFromClientType(jSONObject.optInt(String.valueOf(23)));
        chatRoomMessageImpl.setSessionId(jSONObject.optString(String.valueOf(22)));
        chatRoomMessageImpl.setSessionType(SessionTypeEnum.ChatRoom);
        chatRoomMessageImpl.setStatus(MsgStatusEnum.success);
        chatRoomMessageImpl.setAttachStatus(AttachStatusEnum.def);
        if (jSONObject.has(String.valueOf(34))) {
            chatRoomMessageImpl.setLocX(Double.valueOf(jSONObject.optDouble(String.valueOf(34))));
        }
        if (jSONObject.has(String.valueOf(35))) {
            chatRoomMessageImpl.setLocY(Double.valueOf(jSONObject.optDouble(String.valueOf(35))));
        }
        if (jSONObject.has(String.valueOf(36))) {
            chatRoomMessageImpl.setLocZ(Double.valueOf(jSONObject.optDouble(String.valueOf(36))));
        }
        NIMAntiSpamOption nIMAntiSpamOption = new NIMAntiSpamOption();
        if (jSONObject.has(String.valueOf(16))) {
            nIMAntiSpamOption.enable = jSONObject.optInt(String.valueOf(16)) == 1;
            chatRoomMessageImpl.setNIMAntiSpamOption(nIMAntiSpamOption);
        }
        if (jSONObject.has(String.valueOf(11))) {
            nIMAntiSpamOption.content = jSONObject.optString(String.valueOf(11));
            chatRoomMessageImpl.setNIMAntiSpamOption(nIMAntiSpamOption);
        }
        if (jSONObject.has(String.valueOf(14))) {
            nIMAntiSpamOption.antiSpamConfigId = jSONObject.optString(String.valueOf(14));
            chatRoomMessageImpl.setNIMAntiSpamOption(nIMAntiSpamOption);
        }
        if (chatRoomMessageImpl.getMsgType() != MsgTypeEnum.text && chatRoomMessageImpl.getMsgType() != MsgTypeEnum.tip) {
            if (chatRoomMessageImpl.getMsgType() == MsgTypeEnum.robot && jSONObject.has(String.valueOf(13))) {
                chatRoomMessageImpl.setContent(jSONObject.optString(String.valueOf(13)));
            }
        } else {
            chatRoomMessageImpl.setContent(chatRoomMessageImpl.getAttachStr(false));
        }
        CustomChatRoomMessageConfig customChatRoomMessageConfig = new CustomChatRoomMessageConfig();
        if (jSONObject.has(String.valueOf(12))) {
            customChatRoomMessageConfig.skipHistory = jSONObject.optInt(String.valueOf(12)) == 1;
        }
        chatRoomMessageImpl.setChatRoomConfig(customChatRoomMessageConfig);
        if (jSONObject.has(String.valueOf(25))) {
            chatRoomMessageImpl.setHighPriorityMessage();
        }
        if (jSONObject.has(String.valueOf(38))) {
            chatRoomMessageImpl.setNeedHighPriorityMsgAck(Boolean.valueOf(jSONObject.optInt(String.valueOf(38)) == 1));
        }
        if (jSONObject.has(String.valueOf(39))) {
            chatRoomMessageImpl.setTimeConsumingStatistics(ac.a(jSONObject.optString(String.valueOf(39))));
        }
        if (jSONObject.has(String.valueOf(27))) {
            chatRoomMessageImpl.setCallbackExtension(jSONObject.optString(String.valueOf(27)));
        }
        if (jSONObject.has(String.valueOf(28))) {
            chatRoomMessageImpl.setSubtype(jSONObject.optInt(String.valueOf(28)));
        }
        if (jSONObject.has(String.valueOf(29))) {
            chatRoomMessageImpl.setYidunAntiCheating(jSONObject.optString(String.valueOf(29)));
        }
        if (jSONObject.has(String.valueOf(30))) {
            chatRoomMessageImpl.setEnv(jSONObject.optString(String.valueOf(30)));
        }
        if (jSONObject.has(String.valueOf(100))) {
            chatRoomMessageImpl.setEnableRoute(jSONObject.optInt(String.valueOf(100)) == 1);
        }
        if (jSONObject.has(String.valueOf(31))) {
            chatRoomMessageImpl.setNotifyTargetTags(jSONObject.optString(String.valueOf(31)));
        }
        if (jSONObject.has(String.valueOf(32))) {
            chatRoomMessageImpl.setYidunAntiSpamExt(jSONObject.optString(String.valueOf(32)));
        }
        if (jSONObject.has(String.valueOf(33))) {
            chatRoomMessageImpl.setYidunAntiSpamRes(jSONObject.optString(String.valueOf(33)));
        }
        com.netease.nimlib.session.g.a(chatRoomMessageImpl, jSONObject.optString(String.valueOf(-3)), str);
        return chatRoomMessageImpl;
    }

    private static boolean b(com.netease.nimlib.push.packet.b.c cVar) {
        String strC = cVar.c(22);
        String strC2 = cVar.c(1);
        return TextUtils.isEmpty(strC2) || !c.a().u(strC).b(strC2);
    }

    public static void a(ArrayList<IMMessageImpl> arrayList) {
        com.netease.nimlib.session.g.a(arrayList, new a());
    }

    public static com.netease.nimlib.net.a.a.e a(IMMessageImpl iMMessageImpl, boolean z, com.netease.nimlib.i.l lVar) {
        return com.netease.nimlib.session.g.a(iMMessageImpl, z, lVar, new a());
    }

    private static boolean a(com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.v2.chatroom.a aVar) {
        String strC = cVar.c(1);
        com.netease.nimlib.v2.chatroom.h.a aVarH = aVar.h();
        return TextUtils.isEmpty(strC) || aVarH == null || !aVarH.b(strC);
    }

    private static boolean a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(String.valueOf(22));
        String strOptString2 = jSONObject.optString(String.valueOf(1));
        return TextUtils.isEmpty(strOptString2) || !c.a().u(strOptString).b(strOptString2);
    }

    private static boolean a(JSONObject jSONObject, com.netease.nimlib.v2.chatroom.a aVar) {
        String strOptString = jSONObject.optString(String.valueOf(1));
        com.netease.nimlib.v2.chatroom.h.a aVarH = aVar.h();
        return TextUtils.isEmpty(strOptString) || aVarH == null || !aVarH.b(strOptString);
    }
}
