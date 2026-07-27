package com.netease.nimlib.chatroom;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.litepal_n.crud.LitePalSupport;
import com.netease.nimlib.chatroom.model.ChatRoomMessageImpl;
import com.netease.nimlib.o.v;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.antispam.model.AntiSpamConfig;
import com.netease.nimlib.sdk.auth.ChatRoomAuthProvider;
import com.netease.nimlib.sdk.auth.ChatRoomLoginExtProvider;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.chatroom.constant.MemberType;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomCdnInfo;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomInfo;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMember;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomSpatialLocation;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomData;
import com.netease.nimlib.sdk.util.NIMUtil;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    static boolean a(String str, int i) {
        if (i == 398 || i == 399 || i == 408 || i == 415 || i == 500 || i == 1001) {
            return !c.a().q(str);
        }
        return false;
    }

    static com.netease.nimlib.push.packet.b.c b(EnterChatRoomData enterChatRoomData) {
        com.netease.nimlib.push.packet.b.c cVarA = a();
        if (com.netease.nimlib.e.n() != null) {
            cVarA.a(1, com.netease.nimlib.e.n().intValue());
        }
        cVarA.a(18, com.netease.nimlib.c.d());
        LoginInfo loginInfoA = com.netease.nimlib.e.a();
        if (loginInfoA != null) {
            String account = loginInfoA.getAccount();
            cVarA.a(19, account);
            if (!a(enterChatRoomData, cVarA, com.netease.nimlib.c.d(), account, enterChatRoomData.getRoomId())) {
                String token = loginInfoA.getToken();
                if (!w.a((CharSequence) token)) {
                    a(cVarA, token, "from LoginInfo getToken");
                }
            }
        }
        cVarA.a(26, com.netease.nimlib.e.o());
        return cVarA;
    }

    static com.netease.nimlib.push.packet.b.c c(EnterChatRoomData enterChatRoomData) {
        com.netease.nimlib.push.packet.b.c cVarA = a();
        String appKey = enterChatRoomData.getAppKey();
        if (TextUtils.isEmpty(appKey)) {
            appKey = com.netease.nimlib.c.d();
        }
        String account = enterChatRoomData.getAccount();
        String roomId = enterChatRoomData.getRoomId();
        cVarA.a(18, appKey);
        cVarA.a(19, account);
        if (!a(enterChatRoomData, cVarA, appKey, account, roomId)) {
            String token = enterChatRoomData.getToken();
            if (!w.a((CharSequence) token)) {
                a(cVarA, token, "from EnterChatRoomData getToken");
            }
        }
        return cVarA;
    }

    static com.netease.nimlib.push.packet.b.c a(EnterChatRoomData enterChatRoomData) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(3, com.netease.nimlib.push.c.c());
        cVar.a(5, enterChatRoomData.getRoomId());
        cVar.a(8, !c.a().q(enterChatRoomData.getRoomId()) ? 1 : 0);
        if (!TextUtils.isEmpty(enterChatRoomData.getNick())) {
            cVar.a(20, enterChatRoomData.getNick());
        }
        if (!TextUtils.isEmpty(enterChatRoomData.getAvatar())) {
            cVar.a(21, enterChatRoomData.getAvatar());
        }
        if (enterChatRoomData.getExtension() != null) {
            cVar.a(22, com.netease.nimlib.session.j.a(enterChatRoomData.getExtension()));
        }
        if (enterChatRoomData.getNotifyExtension() != null) {
            cVar.a(23, com.netease.nimlib.session.j.a(enterChatRoomData.getNotifyExtension()));
        }
        com.netease.nimlib.log.c.b.a.d("ChatRoomHelper", "onConnectionEstablished, appLogin=" + cVar.d(8));
        return cVar;
    }

    public static ChatRoomCdnInfo c(com.netease.nimlib.push.packet.b.c cVar) {
        ChatRoomCdnInfo chatRoomCdnInfo = new ChatRoomCdnInfo();
        chatRoomCdnInfo.setEnable(cVar.d(1) > 0);
        String strC = cVar.c(2);
        if (!w.a((CharSequence) strC)) {
            chatRoomCdnInfo.setCdnUrlArray(strC.split("\\|"));
        }
        chatRoomCdnInfo.setTimestamp(cVar.e(3));
        chatRoomCdnInfo.setPollingInterval(((long) cVar.d(4)) * 1000);
        chatRoomCdnInfo.setDecryptKey(cVar.c(6));
        chatRoomCdnInfo.setTimeOut(cVar.d(7));
        return chatRoomCdnInfo;
    }

    public static ChatRoomInfo b(com.netease.nimlib.push.packet.b.c cVar) {
        ChatRoomInfo chatRoomInfo = new ChatRoomInfo();
        chatRoomInfo.setRoomId(cVar.c(1));
        chatRoomInfo.setName(cVar.c(3));
        chatRoomInfo.setAnnouncement(cVar.c(4));
        chatRoomInfo.setBroadcastUrl(cVar.c(5));
        chatRoomInfo.setCreator(cVar.c(100));
        chatRoomInfo.setValidFlag(cVar.d(9));
        chatRoomInfo.setExtensionStr(cVar.c(12));
        chatRoomInfo.setOnlineUserCount(cVar.d(101));
        chatRoomInfo.setMute(cVar.d(102));
        chatRoomInfo.setQueueLevel(cVar.d(16));
        return chatRoomInfo;
    }

    static com.netease.nimlib.push.packet.b.c a(EnterChatRoomData enterChatRoomData, boolean z) {
        String strD;
        String strB;
        String loginExt;
        ChatRoomSpatialLocation chatRoomSpatialLocation;
        com.netease.nimlib.push.packet.b.c cVarA = a(enterChatRoomData);
        if (z) {
            strD = enterChatRoomData.getAppKey();
            if (TextUtils.isEmpty(strD)) {
                strD = com.netease.nimlib.c.d();
            }
            cVarA.a(1, strD);
            strB = enterChatRoomData.getAccount();
            cVarA.a(2, strB);
            if (enterChatRoomData.isAnonymousMode()) {
                cVarA.a(38, 1);
            }
        } else {
            strD = com.netease.nimlib.c.d();
            cVarA.a(1, strD);
            strB = com.netease.nimlib.e.b();
            cVarA.a(2, strB);
            cVarA.a(26, com.netease.nimlib.e.o());
        }
        if (!TextUtils.isEmpty(enterChatRoomData.getTags())) {
            cVarA.a(39, enterChatRoomData.getTags());
        }
        if (!TextUtils.isEmpty(enterChatRoomData.getNotifyTargetTags())) {
            cVarA.a(40, enterChatRoomData.getNotifyTargetTags());
        }
        AntiSpamConfig antiSpamConfig = enterChatRoomData.getAntiSpamConfig();
        if (antiSpamConfig != null) {
            String antiSpamBusinessId = antiSpamConfig.getAntiSpamBusinessId();
            if (!TextUtils.isEmpty(antiSpamBusinessId)) {
                cVarA.a(47, antiSpamBusinessId);
            }
        }
        Integer loginAuthType = enterChatRoomData.getLoginAuthType();
        if (loginAuthType != null) {
            cVarA.a(41, loginAuthType.intValue());
        }
        ChatRoomLoginExtProvider chatRoomLoginExtProvider = com.netease.nimlib.c.f().chatroomLoginExtProvider;
        String str = "";
        if (chatRoomLoginExtProvider != null) {
            loginExt = chatRoomLoginExtProvider.getLoginExt(strB, enterChatRoomData.getRoomId(), strD);
            if (loginExt != null && !loginExt.isEmpty()) {
                str = "from ChatRoomLoginExtProvider";
            }
        } else {
            loginExt = null;
        }
        if ((loginExt == null || loginExt.isEmpty()) && (loginExt = enterChatRoomData.getLoginExt()) != null && !loginExt.isEmpty()) {
            str = "from EnterChatRoomData";
        }
        if (loginExt != null && !loginExt.isEmpty()) {
            com.netease.nimlib.log.c.b.a.d("ChatRoomHelper", "loginExt " + str + " length:" + loginExt.length());
            cVarA.a(42, loginExt);
        }
        if (com.netease.nimlib.c.f().enableChatRoomLocation && (chatRoomSpatialLocation = enterChatRoomData.getChatRoomSpatialLocation()) != null) {
            Double x = chatRoomSpatialLocation.getX();
            if (x != null) {
                cVarA.a(43, x.doubleValue());
            }
            Double y = chatRoomSpatialLocation.getY();
            if (y != null) {
                cVarA.a(44, y.doubleValue());
            }
            Double z2 = chatRoomSpatialLocation.getZ();
            if (z2 != null) {
                cVarA.a(45, z2.doubleValue());
            }
            Double distance = chatRoomSpatialLocation.getDistance();
            if (distance != null) {
                cVarA.a(46, distance.doubleValue());
            }
        }
        String strA = com.netease.nimlib.biz.a.a(com.netease.nimlib.c.b());
        if (!TextUtils.isEmpty(strA)) {
            cVarA.a(48, strA);
        }
        return cVarA;
    }

    public static com.netease.nimlib.push.packet.b.c a() {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(3, 1);
        cVar.a(6, 100206);
        cVar.a(25, com.netease.nimlib.c.c());
        cVar.a(9, 1);
        cVar.a(4, v.b());
        cVar.a(13, com.netease.nimlib.push.c.c());
        if (com.netease.nimlib.c.f().customClientType != null) {
            cVar.a(39, com.netease.nimlib.c.f().customClientType.intValue());
        }
        return cVar;
    }

    private static boolean a(EnterChatRoomData enterChatRoomData, com.netease.nimlib.push.packet.b.c cVar, String str, String str2, String str3) {
        String token;
        ChatRoomAuthProvider chatRoomAuthProvider;
        int iIntValue = enterChatRoomData.getLoginAuthType() != null ? enterChatRoomData.getLoginAuthType().intValue() : 0;
        String str4 = "";
        if (!NIMUtil.isEnableDynamicLoginToken(iIntValue) || (chatRoomAuthProvider = com.netease.nimlib.c.f().chatroomAuthProvider) == null) {
            token = null;
        } else {
            token = chatRoomAuthProvider.getToken(str2, str3, str);
            if (!w.a((CharSequence) token)) {
                str4 = "from ChatRoomAuthProvider of SDKOptions";
            }
        }
        if (w.a((CharSequence) token) && iIntValue == 1) {
            token = enterChatRoomData.getChatRoomAuthProvider().getToken(str3, str2);
            if (!w.a((CharSequence) token)) {
                str4 = "from ChatRoomAuthProvider of EnterChatRoomData";
            }
        }
        if (w.a((CharSequence) token)) {
            return false;
        }
        a(cVar, token, str4);
        return true;
    }

    public static void a(com.netease.nimlib.push.packet.b.c cVar, @NonNull String str, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = str2;
        objArr[1] = Integer.valueOf(str != null ? str.length() : 0);
        com.netease.nimlib.log.c.b.a.d("ChatRoomHelper", String.format("loginToken %s length: %s", objArr));
        cVar.a(1000, str);
    }

    public static ChatRoomMember a(com.netease.nimlib.push.packet.b.c cVar) {
        ChatRoomMember chatRoomMember = new ChatRoomMember();
        chatRoomMember.setRoomId(cVar.c(1));
        chatRoomMember.setAccount(cVar.c(2));
        if (cVar.d(9) == 1 && cVar.d(3) != MemberType.ANONYMOUS.getValue()) {
            chatRoomMember.setMemberType(MemberType.GUEST);
        } else if (cVar.g(3)) {
            chatRoomMember.setMemberType(MemberType.typeOfValue(cVar.d(3)));
        }
        chatRoomMember.setMemberLevel(cVar.d(4));
        chatRoomMember.setNick(cVar.c(5));
        chatRoomMember.setAvatar(cVar.c(6));
        chatRoomMember.setExtensionStr(cVar.c(7));
        chatRoomMember.setEnterTime(cVar.e(10));
        chatRoomMember.setOnline(cVar.d(8) == 1);
        chatRoomMember.setInBlackList(cVar.d(12) == 1);
        chatRoomMember.setMuted(cVar.d(13) == 1);
        chatRoomMember.setValid(cVar.d(14) == 1);
        chatRoomMember.setUpdateTime(cVar.e(15));
        chatRoomMember.setTempMuted(cVar.d(16) == 1);
        chatRoomMember.setTempMuteDuration(cVar.e(17));
        chatRoomMember.setTags(cVar.c(113));
        chatRoomMember.setNotifyTargetTags(cVar.c(114));
        return chatRoomMember;
    }

    public static void a(ChatRoomMessageImpl chatRoomMessageImpl, int i) {
        StringBuilder sb = new StringBuilder();
        if (i == 200) {
            sb.append("send room message ack: ");
        } else {
            sb.append("send room message failed: ");
            sb.append("[");
            sb.append("response code = ");
            sb.append(i);
            sb.append("] ");
        }
        sb.append("[");
        sb.append(chatRoomMessageImpl.getSessionId());
        sb.append(" ");
        sb.append(chatRoomMessageImpl.getUuid());
        sb.append("]");
        com.netease.nimlib.log.b.g(sb.toString());
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length == 0 || bArr2.length == 0) {
            return bArr;
        }
        try {
            String strA = com.netease.nimlib.o.g.a("QUVTL0VDQi9QS0NTNVBhZGRpbmc=");
            com.netease.nimlib.log.b.I("ChatRoomHelper#decryptByAES transformation = " + strA);
            Cipher cipher = Cipher.getInstance(strA);
            cipher.init(2, new SecretKeySpec(bArr2, LitePalSupport.AES));
            return cipher.doFinal(bArr);
        } catch (InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            e.printStackTrace();
            return null;
        }
    }
}
