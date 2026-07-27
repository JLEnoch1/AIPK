package com.netease.nimlib.session;

import com.netease.nimlib.sdk.msg.model.MessageRobotInfo;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRobotConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    public static MessageRobotInfo a(String str) {
        JSONObject jSONObjectA = com.netease.nimlib.o.l.a(str);
        if (jSONObjectA == null) {
            return null;
        }
        return new MessageRobotInfo(jSONObjectA.has("function") ? jSONObjectA.optString("function") : null, jSONObjectA.has("topic") ? jSONObjectA.optString("topic") : null, jSONObjectA.has("customContent") ? jSONObjectA.optString("customContent") : null, jSONObjectA.has("account") ? jSONObjectA.optString("account") : null);
    }

    public static String a(MessageRobotInfo messageRobotInfo) {
        if (messageRobotInfo == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("function", messageRobotInfo.getFunction());
            jSONObject.put("topic", messageRobotInfo.getTopic());
            jSONObject.put("customContent", messageRobotInfo.getCustomContent());
            jSONObject.put("account", messageRobotInfo.getAccount());
            return jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("MsgJsonHelper", "toJsonString " + messageRobotInfo, e);
            return "";
        }
    }

    public static String a(V2NIMMessageRobotConfig v2NIMMessageRobotConfig) {
        if (v2NIMMessageRobotConfig == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("function", v2NIMMessageRobotConfig.getFunction());
            jSONObject.put("topic", v2NIMMessageRobotConfig.getTopic());
            jSONObject.put("customContent", v2NIMMessageRobotConfig.getCustomContent());
            jSONObject.put("account", v2NIMMessageRobotConfig.getAccountId());
            return jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("MsgJsonHelper", "toJsonString " + v2NIMMessageRobotConfig, e);
            return "";
        }
    }
}
