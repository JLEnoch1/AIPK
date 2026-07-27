package com.netease.nimlib.sdk.v2.message;

import android.text.TextUtils;
import com.netease.nimlib.e;
import com.netease.nimlib.log.c.b.a;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageAntispamConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessagePushConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRobotConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRouteConfig;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageType;
import com.netease.nimlib.session.ac;
import com.netease.nimlib.session.j;
import com.netease.nimlib.v2.i.a.b;
import com.netease.nimlib.v2.i.b.d;
import com.netease.nimlib.v2.i.b.i;
import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.List;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.message.MessageService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class V2NIMMessageConverter {
    private static final String TAG = "V2NIMMessageConverter";

    public static V2NIMMessage messageDeserialization(String str) throws JSONException {
        int i;
        V2NIMConversationType v2NIMConversationType;
        String string;
        String string2;
        V2NIMMessageType v2NIMMessageTypeTypeOfValue;
        String string3;
        boolean z;
        String string4;
        long j;
        long j2;
        String string5;
        String string6;
        boolean z2;
        String string7;
        long j3;
        long j4;
        String string8;
        String string9;
        boolean z3;
        String string10;
        String string11;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            d dVar = new d();
            try {
                if (jSONObject.has("0")) {
                    int i2 = jSONObject.getInt("0");
                    V2NIMConversationType v2NIMConversationTypeA = b.a(SessionTypeEnum.typeOfValue(i2));
                    dVar.a(v2NIMConversationTypeA);
                    v2NIMConversationType = v2NIMConversationTypeA;
                    i = i2;
                } else {
                    i = -1;
                    v2NIMConversationType = null;
                }
                try {
                    V2NIMConversationType v2NIMConversationType2 = v2NIMConversationType;
                    if (jSONObject.has("1")) {
                        string = jSONObject.getString("1");
                        dVar.e(string);
                    } else {
                        string = null;
                    }
                    try {
                        if (jSONObject.has("2")) {
                            string2 = jSONObject.getString("2");
                            dVar.d(string2);
                        } else {
                            string2 = null;
                        }
                        dVar.a(sessionIdOfMsg(i, string2, string, e.b()));
                        try {
                            if (jSONObject.has("4")) {
                                dVar.a(jSONObject.getInt("4"));
                            }
                            try {
                                if (jSONObject.has(GlobalSetting.NATIVE_UNIFIED_AD)) {
                                    dVar.b(jSONObject.getString(GlobalSetting.NATIVE_UNIFIED_AD));
                                }
                                try {
                                    if (jSONObject.has(GlobalSetting.UNIFIED_BANNER_AD)) {
                                        dVar.d(jSONObject.getLong(GlobalSetting.UNIFIED_BANNER_AD));
                                    }
                                    try {
                                        if (jSONObject.has("8")) {
                                            v2NIMMessageTypeTypeOfValue = V2NIMMessageType.typeOfValue(jSONObject.getInt("8"));
                                            dVar.a(v2NIMMessageTypeTypeOfValue);
                                        } else {
                                            v2NIMMessageTypeTypeOfValue = null;
                                        }
                                        try {
                                            if (jSONObject.has("9")) {
                                                dVar.setText(jSONObject.getString("9"));
                                            }
                                            try {
                                                if (jSONObject.has(AgooConstants.ACK_REMOVE_PACKAGE)) {
                                                    dVar.setAttachment(b.a(v2NIMMessageTypeTypeOfValue, jSONObject.getString(AgooConstants.ACK_REMOVE_PACKAGE)));
                                                }
                                                try {
                                                    if (jSONObject.has(AgooConstants.ACK_BODY_NULL)) {
                                                        dVar.c(jSONObject.getString(AgooConstants.ACK_BODY_NULL));
                                                    }
                                                    try {
                                                        if (jSONObject.has(AgooConstants.ACK_PACK_NULL)) {
                                                            dVar.c(jSONObject.getLong(AgooConstants.ACK_PACK_NULL));
                                                        }
                                                        try {
                                                            if (jSONObject.has(AgooConstants.ACK_PACK_ERROR)) {
                                                                dVar.setServerExtension(jSONObject.getString(AgooConstants.ACK_PACK_ERROR));
                                                            }
                                                            V2NIMMessagePushConfig.V2NIMMessagePushConfigBuilder v2NIMMessagePushConfigBuilderBuilder = V2NIMMessagePushConfig.V2NIMMessagePushConfigBuilder.builder();
                                                            try {
                                                                if (jSONObject.has("107")) {
                                                                    v2NIMMessagePushConfigBuilderBuilder.withPushEnabled(jSONObject.getInt("107") == 1);
                                                                }
                                                                try {
                                                                    if (jSONObject.has("16")) {
                                                                        v2NIMMessagePushConfigBuilderBuilder.withPayload(jSONObject.getString("16"));
                                                                    }
                                                                    try {
                                                                        if (jSONObject.has("17")) {
                                                                            v2NIMMessagePushConfigBuilderBuilder.withContent(jSONObject.getString("17"));
                                                                        }
                                                                        try {
                                                                            if (jSONObject.has("110")) {
                                                                                v2NIMMessagePushConfigBuilderBuilder.withPushNickEnabled(jSONObject.getInt("110") == 1);
                                                                            }
                                                                            try {
                                                                                if (jSONObject.has("19")) {
                                                                                    v2NIMMessagePushConfigBuilderBuilder.withForcePushContent(jSONObject.getString("19"));
                                                                                }
                                                                                try {
                                                                                    if (jSONObject.has("20")) {
                                                                                        v2NIMMessagePushConfigBuilderBuilder.withForcePush(jSONObject.getInt("20") == 1);
                                                                                    }
                                                                                    try {
                                                                                        if (jSONObject.has("18")) {
                                                                                            String strOptString = jSONObject.optString("18");
                                                                                            if (!TextUtils.isEmpty(strOptString)) {
                                                                                                v2NIMMessagePushConfigBuilderBuilder.withForcePushAccountIds(j.a(strOptString));
                                                                                            }
                                                                                        }
                                                                                        dVar.a(v2NIMMessagePushConfigBuilderBuilder.build());
                                                                                        V2NIMMessageAntispamConfig.V2NIMMessageAntispamConfigBuilder v2NIMMessageAntispamConfigBuilderBuilder = V2NIMMessageAntispamConfig.V2NIMMessageAntispamConfigBuilder.builder();
                                                                                        try {
                                                                                            if (jSONObject.has(AgooConstants.REPORT_ENCRYPT_FAIL)) {
                                                                                                v2NIMMessageAntispamConfigBuilderBuilder.withAntispamCustomMessage(jSONObject.getString(AgooConstants.REPORT_ENCRYPT_FAIL));
                                                                                            }
                                                                                            try {
                                                                                                if (jSONObject.has("25")) {
                                                                                                    v2NIMMessageAntispamConfigBuilderBuilder.withAntispamEnabled(jSONObject.getInt("25") == 1);
                                                                                                }
                                                                                                try {
                                                                                                    if (jSONObject.has(AgooConstants.REPORT_DUPLICATE_FAIL)) {
                                                                                                        v2NIMMessageAntispamConfigBuilderBuilder.withAntispamBusinessId(jSONObject.getString(AgooConstants.REPORT_DUPLICATE_FAIL));
                                                                                                    }
                                                                                                    try {
                                                                                                        if (jSONObject.has("42")) {
                                                                                                            v2NIMMessageAntispamConfigBuilderBuilder.withAntispamCheating(jSONObject.getString("42"));
                                                                                                        }
                                                                                                        try {
                                                                                                            if (jSONObject.has("44")) {
                                                                                                                v2NIMMessageAntispamConfigBuilderBuilder.withAntispamExtension(jSONObject.getString("44"));
                                                                                                            }
                                                                                                            dVar.a(v2NIMMessageAntispamConfigBuilderBuilder.build());
                                                                                                            V2NIMMessageConfig.V2NIMMessageConfigBuilder v2NIMMessageConfigBuilderBuilder = V2NIMMessageConfig.V2NIMMessageConfigBuilder.builder();
                                                                                                            try {
                                                                                                                if (jSONObject.has("26")) {
                                                                                                                    v2NIMMessageConfigBuilderBuilder.withReadReceiptEnabled(jSONObject.getInt("26") == 1);
                                                                                                                }
                                                                                                                try {
                                                                                                                    if (jSONObject.has("28")) {
                                                                                                                        v2NIMMessageConfigBuilderBuilder.withLastMessageUpdateEnabled(jSONObject.getInt("28") == 1);
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        if (jSONObject.has(MessageService.MSG_DB_COMPLETE)) {
                                                                                                                            v2NIMMessageConfigBuilderBuilder.withHistoryEnabled(jSONObject.getInt(MessageService.MSG_DB_COMPLETE) == 1);
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            if (jSONObject.has("101")) {
                                                                                                                                v2NIMMessageConfigBuilderBuilder.withRoamingEnabled(jSONObject.getInt("101") == 1);
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                if (jSONObject.has("102")) {
                                                                                                                                    v2NIMMessageConfigBuilderBuilder.withOnlineSyncEnabled(jSONObject.getInt("102") == 1);
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    if (jSONObject.has("108")) {
                                                                                                                                        v2NIMMessageConfigBuilderBuilder.withOfflineEnabled(jSONObject.getInt("108") == 1);
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        if (jSONObject.has("109")) {
                                                                                                                                            v2NIMMessageConfigBuilderBuilder.withUnreadEnabled(jSONObject.getInt("109") == 1);
                                                                                                                                        }
                                                                                                                                        dVar.a(v2NIMMessageConfigBuilderBuilder.build());
                                                                                                                                        try {
                                                                                                                                            if (jSONObject.has("34")) {
                                                                                                                                                string3 = jSONObject.getString("34");
                                                                                                                                                z = true;
                                                                                                                                            } else {
                                                                                                                                                string3 = null;
                                                                                                                                                z = false;
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                if (jSONObject.has("35")) {
                                                                                                                                                    string4 = jSONObject.getString("35");
                                                                                                                                                    z = true;
                                                                                                                                                } else {
                                                                                                                                                    string4 = null;
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    if (jSONObject.has("36")) {
                                                                                                                                                        j = jSONObject.getLong("36");
                                                                                                                                                        z = true;
                                                                                                                                                    } else {
                                                                                                                                                        j = 0;
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        if (jSONObject.has("37")) {
                                                                                                                                                            j2 = jSONObject.getLong("37");
                                                                                                                                                            z = true;
                                                                                                                                                        } else {
                                                                                                                                                            j2 = 0;
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            if (jSONObject.has("38")) {
                                                                                                                                                                string5 = jSONObject.getString("38");
                                                                                                                                                                z = true;
                                                                                                                                                            } else {
                                                                                                                                                                string5 = null;
                                                                                                                                                            }
                                                                                                                                                            if (z) {
                                                                                                                                                                dVar.a(new i(string3, string4, string5, j2, v2NIMConversationType2, null, j));
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                if (jSONObject.has("29")) {
                                                                                                                                                                    string6 = jSONObject.getString("29");
                                                                                                                                                                    z2 = true;
                                                                                                                                                                } else {
                                                                                                                                                                    string6 = null;
                                                                                                                                                                    z2 = false;
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    if (jSONObject.has("30")) {
                                                                                                                                                                        string7 = jSONObject.getString("30");
                                                                                                                                                                        z2 = true;
                                                                                                                                                                    } else {
                                                                                                                                                                        string7 = null;
                                                                                                                                                                    }
                                                                                                                                                                    try {
                                                                                                                                                                        if (jSONObject.has("31")) {
                                                                                                                                                                            j3 = jSONObject.getLong("31");
                                                                                                                                                                            z2 = true;
                                                                                                                                                                        } else {
                                                                                                                                                                            j3 = 0;
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            if (jSONObject.has("32")) {
                                                                                                                                                                                j4 = jSONObject.getLong("32");
                                                                                                                                                                                z2 = true;
                                                                                                                                                                            } else {
                                                                                                                                                                                j4 = 0;
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                if (jSONObject.has("33")) {
                                                                                                                                                                                    string8 = jSONObject.getString("33");
                                                                                                                                                                                    z2 = true;
                                                                                                                                                                                } else {
                                                                                                                                                                                    string8 = null;
                                                                                                                                                                                }
                                                                                                                                                                                if (z2) {
                                                                                                                                                                                    dVar.b(new i(string6, string7, string8, j4, v2NIMConversationType2, null, j3));
                                                                                                                                                                                }
                                                                                                                                                                                try {
                                                                                                                                                                                    if (jSONObject.has("39")) {
                                                                                                                                                                                        dVar.b(jSONObject.getInt("39") == 1);
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (jSONObject.has("40")) {
                                                                                                                                                                                            dVar.setCallbackExtension(jSONObject.getString("40"));
                                                                                                                                                                                        }
                                                                                                                                                                                        try {
                                                                                                                                                                                            if (jSONObject.has("41")) {
                                                                                                                                                                                                dVar.setSubType(jSONObject.getInt("41"));
                                                                                                                                                                                            }
                                                                                                                                                                                            try {
                                                                                                                                                                                                if (jSONObject.has("46")) {
                                                                                                                                                                                                    dVar.setTimeConsumingStatistics(ac.a(jSONObject.getString("46")));
                                                                                                                                                                                                }
                                                                                                                                                                                                try {
                                                                                                                                                                                                    if (jSONObject.has("47")) {
                                                                                                                                                                                                        string9 = jSONObject.getString("47");
                                                                                                                                                                                                        z3 = true;
                                                                                                                                                                                                    } else {
                                                                                                                                                                                                        string9 = null;
                                                                                                                                                                                                        z3 = false;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        if (jSONObject.has("48")) {
                                                                                                                                                                                                            string10 = jSONObject.getString("48");
                                                                                                                                                                                                            z3 = true;
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            string10 = null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            if (jSONObject.has("49")) {
                                                                                                                                                                                                                string11 = jSONObject.getString("49");
                                                                                                                                                                                                                z3 = true;
                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                string11 = null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                String string12 = jSONObject.has("50") ? jSONObject.getString("50") : null;
                                                                                                                                                                                                                if (z3) {
                                                                                                                                                                                                                    V2NIMMessageRobotConfig.V2NIMMessageRobotConfigBuilder v2NIMMessageRobotConfigBuilderBuilder = V2NIMMessageRobotConfig.V2NIMMessageRobotConfigBuilder.builder();
                                                                                                                                                                                                                    v2NIMMessageRobotConfigBuilderBuilder.withFunction(string9);
                                                                                                                                                                                                                    v2NIMMessageRobotConfigBuilderBuilder.withTopic(string10);
                                                                                                                                                                                                                    v2NIMMessageRobotConfigBuilderBuilder.withCustomContent(string11);
                                                                                                                                                                                                                    v2NIMMessageRobotConfigBuilderBuilder.withAccountId(string12);
                                                                                                                                                                                                                    dVar.a(v2NIMMessageRobotConfigBuilderBuilder.build());
                                                                                                                                                                                                                }
                                                                                                                                                                                                                V2NIMMessageRouteConfig.V2NIMMessageRouteConfigBuilder v2NIMMessageRouteConfigBuilderBuilder = V2NIMMessageRouteConfig.V2NIMMessageRouteConfigBuilder.builder();
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    if (jSONObject.has("105")) {
                                                                                                                                                                                                                        v2NIMMessageRouteConfigBuilderBuilder.withRouteEnabled(jSONObject.getInt("105") == 1);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        if (jSONObject.has("43")) {
                                                                                                                                                                                                                            v2NIMMessageRouteConfigBuilderBuilder.withRouteEnvironment(jSONObject.getString("43"));
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        dVar.a(v2NIMMessageRouteConfigBuilderBuilder.build());
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            if (jSONObject.has("106")) {
                                                                                                                                                                                                                                dVar.setInBlackList(jSONObject.getInt("106") == 1);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            return dVar;
                                                                                                                                                                                                                        } catch (Throwable th) {
                                                                                                                                                                                                                            a.d(TAG, "messageDeserialization exception, isBlackListed error, isBlackListed = " + jSONObject.opt("106"), th);
                                                                                                                                                                                                                            return null;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    } catch (Throwable th2) {
                                                                                                                                                                                                                        a.d(TAG, "messageDeserialization exception, routeConfig error, routeEnvironment = " + jSONObject.opt("43"), th2);
                                                                                                                                                                                                                        return null;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                } catch (Throwable th3) {
                                                                                                                                                                                                                    a.d(TAG, "messageDeserialization exception, routeConfig error, routeEnable = " + jSONObject.opt("105"), th3);
                                                                                                                                                                                                                    return null;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            } catch (Throwable th4) {
                                                                                                                                                                                                                a.d(TAG, "messageDeserialization exception, robotConfig error, accountId = " + jSONObject.opt("50"), th4);
                                                                                                                                                                                                                return null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                        } catch (Throwable th5) {
                                                                                                                                                                                                            a.d(TAG, "messageDeserialization exception, robotConfig error, customContent = " + jSONObject.opt("49"), th5);
                                                                                                                                                                                                            return null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                    } catch (Throwable th6) {
                                                                                                                                                                                                        a.d(TAG, "messageDeserialization exception, robotConfig error, topic = " + jSONObject.opt("48"), th6);
                                                                                                                                                                                                        return null;
                                                                                                                                                                                                    }
                                                                                                                                                                                                } catch (Throwable th7) {
                                                                                                                                                                                                    a.d(TAG, "messageDeserialization exception, robotConfig error, function = " + jSONObject.opt("47"), th7);
                                                                                                                                                                                                    return null;
                                                                                                                                                                                                }
                                                                                                                                                                                            } catch (Throwable th8) {
                                                                                                                                                                                                a.d(TAG, "messageDeserialization exception, clientExt error, clientExt = " + jSONObject.opt("46"), th8);
                                                                                                                                                                                                return null;
                                                                                                                                                                                            }
                                                                                                                                                                                        } catch (Throwable th9) {
                                                                                                                                                                                            a.d(TAG, "messageDeserialization exception, subtype error, subtype = " + jSONObject.opt("41"), th9);
                                                                                                                                                                                            return null;
                                                                                                                                                                                        }
                                                                                                                                                                                    } catch (Throwable th10) {
                                                                                                                                                                                        a.d(TAG, "messageDeserialization exception, callbackExt error, callbackExt = " + jSONObject.opt("40"), th10);
                                                                                                                                                                                        return null;
                                                                                                                                                                                    }
                                                                                                                                                                                } catch (Throwable th11) {
                                                                                                                                                                                    a.d(TAG, "messageDeserialization exception, delete error, delete = " + jSONObject.opt("39"), th11);
                                                                                                                                                                                    return null;
                                                                                                                                                                                }
                                                                                                                                                                            } catch (Throwable th12) {
                                                                                                                                                                                a.d(TAG, "messageDeserialization exception, threadReplyMessageClientId error, threadReply messageClientId = " + jSONObject.opt("33"), th12);
                                                                                                                                                                                return null;
                                                                                                                                                                            }
                                                                                                                                                                        } catch (Throwable th13) {
                                                                                                                                                                            a.d(TAG, "messageDeserialization exception, threadReplyMessageServerId error, threadReply messageServerId = " + jSONObject.opt("32"), th13);
                                                                                                                                                                            return null;
                                                                                                                                                                        }
                                                                                                                                                                    } catch (Throwable th14) {
                                                                                                                                                                        a.d(TAG, "messageDeserialization exception, threadReplyCreateTime error, threadReply createTime = " + jSONObject.opt("31"), th14);
                                                                                                                                                                        return null;
                                                                                                                                                                    }
                                                                                                                                                                } catch (Throwable th15) {
                                                                                                                                                                    a.d(TAG, "messageDeserialization exception, threadReplyReceiverId error, threadReply receiverId = " + jSONObject.opt("30"), th15);
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                            } catch (Throwable th16) {
                                                                                                                                                                a.d(TAG, "messageDeserialization exception, threadReplySenderId error, threadReply senderId = " + jSONObject.opt("29"), th16);
                                                                                                                                                                return null;
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th17) {
                                                                                                                                                            a.d(TAG, "messageDeserialization exception, threadRootMessageClientId error, threadRoot messageClientId = " + jSONObject.opt("38"), th17);
                                                                                                                                                            return null;
                                                                                                                                                        }
                                                                                                                                                    } catch (Throwable th18) {
                                                                                                                                                        a.d(TAG, "messageDeserialization exception, threadRootMessageServerId error, threadRoot messageServerId = " + jSONObject.opt("37"), th18);
                                                                                                                                                        return null;
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable th19) {
                                                                                                                                                    a.d(TAG, "messageDeserialization exception, threadRootCreateTime error, threadRoot createTime = " + jSONObject.opt("36"), th19);
                                                                                                                                                    return null;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th20) {
                                                                                                                                                a.d(TAG, "messageDeserialization exception, threadRootReceiverId error, threadRoot receiverId = " + jSONObject.opt("35"), th20);
                                                                                                                                                return null;
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th21) {
                                                                                                                                            a.d(TAG, "messageDeserialization exception, threadRootSenderId error, threadRoot senderId = " + jSONObject.opt("34"), th21);
                                                                                                                                            return null;
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th22) {
                                                                                                                                        a.d(TAG, "messageDeserialization exception, messageConfig error, unreadEnabled = " + jSONObject.opt("109"), th22);
                                                                                                                                        return null;
                                                                                                                                    }
                                                                                                                                } catch (Throwable th23) {
                                                                                                                                    a.d(TAG, "messageDeserialization exception, messageConfig error, offlineEnabled = " + jSONObject.opt("108"), th23);
                                                                                                                                    return null;
                                                                                                                                }
                                                                                                                            } catch (Throwable th24) {
                                                                                                                                a.d(TAG, "messageDeserialization exception, messageConfig error, onlineSyncEnabled = " + jSONObject.opt("102"), th24);
                                                                                                                                return null;
                                                                                                                            }
                                                                                                                        } catch (Throwable th25) {
                                                                                                                            a.d(TAG, "messageDeserialization exception, messageConfig error, roamingEnable = " + jSONObject.opt("101"), th25);
                                                                                                                            return null;
                                                                                                                        }
                                                                                                                    } catch (Throwable th26) {
                                                                                                                        a.d(TAG, "messageDeserialization exception, messageConfig error, historyEnable = " + jSONObject.opt(MessageService.MSG_DB_COMPLETE), th26);
                                                                                                                        return null;
                                                                                                                    }
                                                                                                                } catch (Throwable th27) {
                                                                                                                    a.d(TAG, "messageDeserialization exception, messageConfig error, lastMessageUpdateEnabled = " + jSONObject.opt("28"), th27);
                                                                                                                    return null;
                                                                                                                }
                                                                                                            } catch (Throwable th28) {
                                                                                                                a.d(TAG, "messageDeserialization exception, messageConfig error, readReceiptEnabled = " + jSONObject.opt("26"), th28);
                                                                                                                return null;
                                                                                                            }
                                                                                                        } catch (Throwable th29) {
                                                                                                            a.d(TAG, "messageDeserialization exception, antispamConfig error, antispamExtension = " + jSONObject.opt("44"), th29);
                                                                                                            return null;
                                                                                                        }
                                                                                                    } catch (Throwable th30) {
                                                                                                        a.d(TAG, "messageDeserialization exception, antispamConfig error, antispamCheating = " + jSONObject.opt("42"), th30);
                                                                                                        return null;
                                                                                                    }
                                                                                                } catch (Throwable th31) {
                                                                                                    a.d(TAG, "messageDeserialization exception, antispamConfig error, antispamBusinessId = " + jSONObject.opt(AgooConstants.REPORT_DUPLICATE_FAIL), th31);
                                                                                                    return null;
                                                                                                }
                                                                                            } catch (Throwable th32) {
                                                                                                a.d(TAG, "messageDeserialization exception, antispamConfig error, antispamEnabled = " + jSONObject.opt("25"), th32);
                                                                                                return null;
                                                                                            }
                                                                                        } catch (Throwable th33) {
                                                                                            a.d(TAG, "messageDeserialization exception, antispamConfig error, antispamCustomMessage = " + jSONObject.opt(AgooConstants.REPORT_ENCRYPT_FAIL), th33);
                                                                                            return null;
                                                                                        }
                                                                                    } catch (Throwable th34) {
                                                                                        a.d(TAG, "messageDeserialization exception, pushConfig error, forcePushList = " + jSONObject.opt("18"), th34);
                                                                                        return null;
                                                                                    }
                                                                                } catch (Throwable th35) {
                                                                                    a.d(TAG, "messageDeserialization exception, pushConfig error, isForcePush = " + jSONObject.opt("20"), th35);
                                                                                    return null;
                                                                                }
                                                                            } catch (Throwable th36) {
                                                                                a.d(TAG, "messageDeserialization exception, pushConfig error, forcePushContent = " + jSONObject.opt("19"), th36);
                                                                                return null;
                                                                            }
                                                                        } catch (Throwable th37) {
                                                                            a.d(TAG, "messageDeserialization exception, pushConfig error, needPushNick = " + jSONObject.opt("110"), th37);
                                                                            return null;
                                                                        }
                                                                    } catch (Throwable th38) {
                                                                        a.d(TAG, "messageDeserialization exception, pushConfig error, pushContent = " + jSONObject.opt("17"), th38);
                                                                        return null;
                                                                    }
                                                                } catch (Throwable th39) {
                                                                    a.d(TAG, "messageDeserialization exception, pushConfig error, pushPayload = " + jSONObject.opt("16"), th39);
                                                                    return null;
                                                                }
                                                            } catch (Throwable th40) {
                                                                a.d(TAG, "messageDeserialization exception, pushConfig error, pushEnable = " + jSONObject.opt("107"), th40);
                                                                return null;
                                                            }
                                                        } catch (Throwable th41) {
                                                            a.d(TAG, "messageDeserialization exception, serverExtension error, serverExtension = " + jSONObject.opt(AgooConstants.ACK_PACK_ERROR), th41);
                                                            return null;
                                                        }
                                                    } catch (Throwable th42) {
                                                        a.d(TAG, "messageDeserialization exception, messageServerId error, messageServerId = " + jSONObject.opt(AgooConstants.ACK_PACK_NULL), th42);
                                                        return null;
                                                    }
                                                } catch (Throwable th43) {
                                                    a.d(TAG, "messageDeserialization exception, messageClientId error, messageClientId = " + jSONObject.opt(AgooConstants.ACK_BODY_NULL), th43);
                                                    return null;
                                                }
                                            } catch (Throwable th44) {
                                                a.d(TAG, "messageDeserialization exception, attachment error, attachment = " + jSONObject.opt(AgooConstants.ACK_REMOVE_PACKAGE), th44);
                                                return null;
                                            }
                                        } catch (Throwable th45) {
                                            a.d(TAG, "messageDeserialization exception, text error, text = " + jSONObject.opt("9"), th45);
                                            return null;
                                        }
                                    } catch (Throwable th46) {
                                        a.d(TAG, "messageDeserialization exception, messageType error, messageType = " + jSONObject.opt("8"), th46);
                                        return null;
                                    }
                                } catch (Throwable th47) {
                                    a.d(TAG, "messageDeserialization exception, createTime error, createTime = " + jSONObject.opt(GlobalSetting.UNIFIED_BANNER_AD), th47);
                                    return null;
                                }
                            } catch (Throwable th48) {
                                a.d(TAG, "messageDeserialization exception, fromNick error, fromNick = " + jSONObject.opt(GlobalSetting.NATIVE_UNIFIED_AD), th48);
                                return null;
                            }
                        } catch (Throwable th49) {
                            a.d(TAG, "messageDeserialization exception, fromClientType error, fromClientType = " + jSONObject.opt("4"), th49);
                            return null;
                        }
                    } catch (Throwable th50) {
                        a.d(TAG, "messageDeserialization exception, senderId error,senderId = " + jSONObject.opt("2"), th50);
                        return null;
                    }
                } catch (Throwable th51) {
                    a.d(TAG, "messageDeserialization exception, receiverId error, receiverId = " + jSONObject.opt("1"), th51);
                    return null;
                }
            } catch (Throwable th52) {
                a.d(TAG, "messageDeserialization exception, conversationType error, conversationType = " + jSONObject.opt("0"), th52);
                return null;
            }
        } catch (Throwable th53) {
            a.d(TAG, "messageDeserialization exception, msg format error, msg = " + str, th53);
            return null;
        }
    }

    public static String messageSerialization(V2NIMMessage v2NIMMessage) {
        if (v2NIMMessage == null) {
            return null;
        }
        d dVar = (d) v2NIMMessage;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0", dVar.getConversationTypeV1().getValue());
            jSONObject.put("1", dVar.getReceiverId());
            jSONObject.put("2", dVar.getSenderId());
            jSONObject.put("4", dVar.a());
            jSONObject.put(GlobalSetting.NATIVE_UNIFIED_AD, dVar.f());
            jSONObject.put(GlobalSetting.UNIFIED_BANNER_AD, dVar.getCreateTime());
            if (dVar.getMessageType() != null) {
                jSONObject.put("8", dVar.getMessageType().getValue());
            }
            jSONObject.put("9", dVar.getText());
            String attachmentText = dVar.getAttachmentText();
            if (!TextUtils.isEmpty(attachmentText)) {
                jSONObject.put(AgooConstants.ACK_REMOVE_PACKAGE, attachmentText);
            }
            jSONObject.put(AgooConstants.ACK_BODY_NULL, dVar.getMessageClientId());
            jSONObject.put(AgooConstants.ACK_PACK_NULL, dVar.g());
            jSONObject.put(AgooConstants.ACK_PACK_ERROR, dVar.getServerExtension());
            V2NIMMessagePushConfig pushConfig = dVar.getPushConfig();
            if (pushConfig != null) {
                jSONObject.put("107", pushConfig.isPushEnabled() ? 1 : 0);
                jSONObject.put("16", pushConfig.getPushPayload());
                jSONObject.put("17", pushConfig.getPushContent());
                jSONObject.put("110", pushConfig.isPushNickEnabled() ? 1 : 0);
                List<String> forcePushAccountIds = pushConfig.getForcePushAccountIds();
                if (forcePushAccountIds != null) {
                    jSONObject.put("18", j.e(forcePushAccountIds));
                }
                jSONObject.put("19", pushConfig.getForcePushContent());
                jSONObject.put("20", pushConfig.isForcePush() ? 1 : 0);
            }
            V2NIMMessageAntispamConfig antispamConfig = dVar.getAntispamConfig();
            if (antispamConfig != null) {
                if (antispamConfig.getAntispamCustomMessage() != null) {
                    jSONObject.put(AgooConstants.REPORT_MESSAGE_NULL, 1);
                    jSONObject.put(AgooConstants.REPORT_ENCRYPT_FAIL, antispamConfig.getAntispamCustomMessage());
                } else {
                    jSONObject.put(AgooConstants.REPORT_MESSAGE_NULL, 0);
                }
                jSONObject.put(AgooConstants.REPORT_DUPLICATE_FAIL, antispamConfig.getAntispamBusinessId());
                jSONObject.put("25", antispamConfig.isAntispamEnabled() ? 1 : 0);
                jSONObject.put("42", antispamConfig.getAntispamCheating());
                jSONObject.put("44", antispamConfig.getAntispamExtension());
            }
            V2NIMMessageConfig messageConfig = dVar.getMessageConfig();
            if (messageConfig != null) {
                if (messageConfig.isReadReceiptEnabled()) {
                    jSONObject.put("26", 1);
                }
                jSONObject.put("28", messageConfig.isLastMessageUpdateEnabled() ? 1 : 0);
                jSONObject.put(MessageService.MSG_DB_COMPLETE, messageConfig.isHistoryEnabled() ? 1 : 0);
                jSONObject.put("101", messageConfig.isRoamingEnabled() ? 1 : 0);
                jSONObject.put("102", messageConfig.isOnlineSyncEnabled() ? 1 : 0);
                jSONObject.put("108", messageConfig.isOfflineEnabled() ? 1 : 0);
                jSONObject.put("109", messageConfig.isUnreadEnabled() ? 1 : 0);
            }
            i iVar = (i) dVar.getThreadReply();
            if (iVar != null) {
                jSONObject.put("29", iVar.getSenderId());
                jSONObject.put("30", iVar.getReceiverId());
                jSONObject.put("31", iVar.getCreateTime());
                jSONObject.put("32", iVar.g());
                jSONObject.put("33", iVar.getMessageClientId());
            }
            i iVar2 = (i) dVar.getThreadRoot();
            if (iVar2 != null) {
                jSONObject.put("34", iVar2.getSenderId());
                jSONObject.put("35", iVar2.getReceiverId());
                jSONObject.put("36", iVar2.getCreateTime());
                jSONObject.put("37", iVar2.g());
                jSONObject.put("38", iVar2.getMessageClientId());
            }
            jSONObject.put("39", dVar.e() ? 1 : 0);
            jSONObject.put("40", dVar.getCallbackExtension());
            jSONObject.put("41", dVar.getSubType());
            ac timeConsumingStatistics = dVar.getTimeConsumingStatistics();
            if (timeConsumingStatistics != null) {
                jSONObject.put("46", timeConsumingStatistics.d().toString());
            }
            V2NIMMessageRobotConfig robotConfig = dVar.getRobotConfig();
            if (robotConfig != null) {
                jSONObject.put("47", robotConfig.getFunction());
                jSONObject.put("48", robotConfig.getTopic());
                jSONObject.put("49", robotConfig.getCustomContent());
                jSONObject.put("50", robotConfig.getAccountId());
            }
            V2NIMMessageRouteConfig routeConfig = dVar.getRouteConfig();
            if (routeConfig != null) {
                jSONObject.put("105", routeConfig.isRouteEnabled() ? 1 : 0);
                jSONObject.put("43", routeConfig.getRouteEnvironment());
            }
            jSONObject.put("106", dVar.isInBlackList() ? 1 : 0);
        } catch (JSONException e) {
            a.f(TAG, "messageSerialization JSONException: " + e.getMessage());
        }
        return jSONObject.toString();
    }

    private static String sessionIdOfMsg(int i, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        if (i != 0 && i != 2) {
            return str2;
        }
        if (str3.equals(str) || str3.equals(str2)) {
            return TextUtils.equals(str3, str) ? str2 : str;
        }
        return null;
    }
}
