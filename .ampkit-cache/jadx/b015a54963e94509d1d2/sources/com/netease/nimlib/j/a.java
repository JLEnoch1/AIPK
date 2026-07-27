package com.netease.nimlib.j;

import android.text.TextUtils;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.msg.model.CustomMessageConfig;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.MemberPushOption;
import com.netease.nimlib.sdk.msg.model.MessageRobotInfo;
import com.netease.nimlib.sdk.msg.model.MsgThreadOption;
import com.netease.nimlib.sdk.msg.model.NIMAntiSpamOption;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.ac;
import com.netease.nimlib.session.g;
import com.netease.nimlib.session.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static String a(IMMessage iMMessage, String str) {
        return j.a(a((IMMessageImpl) iMMessage, str));
    }

    public static IMMessageImpl a(String str, String str2) {
        c cVarA = a(str);
        if (cVarA == null) {
            return null;
        }
        return g.a(cVarA, false, false, str2);
    }

    private static HashMap<Integer, Object> a(IMMessageImpl iMMessageImpl, String str) {
        HashMap<Integer, Object> map = new HashMap<>();
        map.put(0, Integer.valueOf(iMMessageImpl.getSessionType().getValue()));
        map.put(1, iMMessageImpl.getSessionId());
        map.put(2, iMMessageImpl.getFromAccount());
        map.put(4, Integer.valueOf(iMMessageImpl.getFromClientType()));
        if (iMMessageImpl.getSessionId().equals(str)) {
            map.put(5, com.netease.nimlib.push.c.c());
        }
        String fromNick = iMMessageImpl.getFromNick();
        if (!TextUtils.isEmpty(fromNick)) {
            map.put(6, fromNick);
        }
        map.put(7, Long.valueOf(iMMessageImpl.getTime()));
        map.put(8, Integer.valueOf(iMMessageImpl.getMsgType().getValue()));
        String content = iMMessageImpl.getContent();
        if (!TextUtils.isEmpty(content)) {
            map.put(9, content);
        }
        String attachStr = iMMessageImpl.getAttachStr(true);
        if (!TextUtils.isEmpty(attachStr)) {
            map.put(10, attachStr);
        }
        map.put(11, iMMessageImpl.getUuid());
        map.put(12, Long.valueOf(iMMessageImpl.getServerId()));
        String remoteExtensionStr = iMMessageImpl.getRemoteExtensionStr();
        if (!TextUtils.isEmpty(remoteExtensionStr)) {
            map.put(15, remoteExtensionStr);
        }
        String pushPayloadStr = iMMessageImpl.getPushPayloadStr();
        if (!TextUtils.isEmpty(pushPayloadStr)) {
            map.put(16, pushPayloadStr);
        }
        String pushContent = iMMessageImpl.getPushContent();
        if (!TextUtils.isEmpty(pushContent)) {
            map.put(17, pushContent);
        }
        MemberPushOption memberPushOption = iMMessageImpl.getMemberPushOption();
        if (memberPushOption != null) {
            List<String> forcePushList = memberPushOption.getForcePushList();
            map.put(18, forcePushList == null ? "#%@all@%#" : j.e(forcePushList));
            map.put(19, memberPushOption.getForcePushContent());
            map.put(20, Integer.valueOf(memberPushOption.isForcePush() ? 1 : 0));
        }
        NIMAntiSpamOption nIMAntiSpamOption = iMMessageImpl.getNIMAntiSpamOption();
        if (nIMAntiSpamOption != null) {
            if (!TextUtils.isEmpty(nIMAntiSpamOption.content)) {
                map.put(21, 1);
                map.put(22, nIMAntiSpamOption.content);
            }
            if (!TextUtils.isEmpty(nIMAntiSpamOption.antiSpamConfigId)) {
                map.put(23, nIMAntiSpamOption.antiSpamConfigId);
            }
            map.put(25, Integer.valueOf(nIMAntiSpamOption.enable ? 1 : 0));
        }
        map.put(106, Integer.valueOf(iMMessageImpl.isInBlackList() ? 1 : 0));
        CustomMessageConfig config = iMMessageImpl.getConfig();
        if (config != null) {
            map.put(107, Integer.valueOf(config.enablePush ? 1 : 0));
            map.put(109, Integer.valueOf(config.enableUnreadCount ? 1 : 0));
            map.put(110, Integer.valueOf(config.enablePushNick ? 1 : 0));
        }
        map.put(28, Integer.valueOf(iMMessageImpl.isSessionUpdate() ? 1 : 0));
        MsgThreadOption threadOption = iMMessageImpl.getThreadOption();
        if (!iMMessageImpl.isThread()) {
            map.put(29, threadOption.getReplyMsgFromAccount());
            map.put(30, threadOption.getReplyMsgToAccount());
            map.put(31, Long.valueOf(threadOption.getReplyMsgTime()));
            map.put(32, Long.valueOf(threadOption.getReplyMsgIdServer()));
            map.put(33, threadOption.getReplyMsgIdClient());
            map.put(34, threadOption.getThreadMsgFromAccount());
            map.put(35, threadOption.getThreadMsgToAccount());
            map.put(36, Long.valueOf(threadOption.getThreadMsgTime()));
            map.put(37, Long.valueOf(threadOption.getThreadMsgIdServer()));
            map.put(38, threadOption.getThreadMsgIdClient());
        }
        map.put(39, Integer.valueOf(iMMessageImpl.isDeleted() ? 1 : 0));
        String callbackExtension = iMMessageImpl.getCallbackExtension();
        if (!TextUtils.isEmpty(callbackExtension)) {
            map.put(40, callbackExtension);
        }
        int subtype = iMMessageImpl.getSubtype();
        if (subtype > 0) {
            map.put(41, Integer.valueOf(subtype));
        }
        String yidunAntiCheating = iMMessageImpl.getYidunAntiCheating();
        if (!TextUtils.isEmpty(yidunAntiCheating)) {
            map.put(42, yidunAntiCheating);
        }
        String env = iMMessageImpl.getEnv();
        if (!TextUtils.isEmpty(env)) {
            map.put(43, env);
        }
        String yidunAntiSpamExt = iMMessageImpl.getYidunAntiSpamExt();
        if (!TextUtils.isEmpty(yidunAntiSpamExt)) {
            map.put(44, yidunAntiSpamExt);
        }
        String yidunAntiSpamRes = iMMessageImpl.getYidunAntiSpamRes();
        if (!TextUtils.isEmpty(yidunAntiSpamRes)) {
            map.put(45, yidunAntiSpamRes);
        }
        ac timeConsumingStatistics = iMMessageImpl.getTimeConsumingStatistics();
        if (timeConsumingStatistics != null) {
            map.put(46, timeConsumingStatistics.d().toString());
        }
        MessageRobotInfo robotInfo = iMMessageImpl.getRobotInfo();
        if (robotInfo != null) {
            map.put(47, robotInfo.getFunction());
            map.put(48, robotInfo.getTopic());
            map.put(49, robotInfo.getCustomContent());
            map.put(50, robotInfo.getAccount());
        }
        return map;
    }

    public static c a(String str) {
        try {
            c cVar = new c();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                cVar.a(Integer.valueOf(next).intValue(), String.valueOf(jSONObject.get(next)));
            }
            return cVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
