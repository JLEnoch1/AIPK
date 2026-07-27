package com.netease.nimlib.sdk.v2.utils;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.netease.nimlib.c;
import com.netease.nimlib.e;
import com.netease.nimlib.log.c.b.a;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class V2NIMConversationIdUtil {
    private static final String CONVERSATION_ID_FORMAT = "%s|%d|%s";
    private static final String CONVERSATION_ID_SPLIT = "\\|";
    private static final String TAG = "V2NIMConversationIdUtil";

    /* JADX INFO: renamed from: com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$netease$nimlib$sdk$msg$constant$SessionTypeEnum;
        static final /* synthetic */ int[] $SwitchMap$com$netease$nimlib$sdk$v2$conversation$enums$V2NIMConversationType;

        static {
            int[] iArr = new int[V2NIMConversationType.values().length];
            $SwitchMap$com$netease$nimlib$sdk$v2$conversation$enums$V2NIMConversationType = iArr;
            try {
                iArr[V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$netease$nimlib$sdk$v2$conversation$enums$V2NIMConversationType[V2NIMConversationType.V2NIM_CONVERSATION_TYPE_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$netease$nimlib$sdk$v2$conversation$enums$V2NIMConversationType[V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[SessionTypeEnum.values().length];
            $SwitchMap$com$netease$nimlib$sdk$msg$constant$SessionTypeEnum = iArr2;
            try {
                iArr2[SessionTypeEnum.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$netease$nimlib$sdk$msg$constant$SessionTypeEnum[SessionTypeEnum.Team.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$netease$nimlib$sdk$msg$constant$SessionTypeEnum[SessionTypeEnum.SUPER_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private V2NIMConversationIdUtil() {
    }

    public static String conversationId(String str, V2NIMConversationType v2NIMConversationType) {
        if (!c.m() || TextUtils.isEmpty(str) || v2NIMConversationType == null) {
            return null;
        }
        String strB = e.b();
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return String.format(Locale.ENGLISH, CONVERSATION_ID_FORMAT, strB, Integer.valueOf(v2NIMConversationType.getValue()), str);
    }

    public static String conversationTargetId(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(CONVERSATION_ID_SPLIT);
        if (strArrSplit.length != 3 || TextUtils.isEmpty(strArrSplit[0]) || TextUtils.isEmpty(strArrSplit[2])) {
            return null;
        }
        return strArrSplit[2];
    }

    public static V2NIMConversationType conversationType(String str) {
        if (TextUtils.isEmpty(str)) {
            return V2NIMConversationType.V2NIM_CONVERSATION_TYPE_UNKNOWN;
        }
        String[] strArrSplit = str.split(CONVERSATION_ID_SPLIT);
        if (strArrSplit.length != 3) {
            return V2NIMConversationType.V2NIM_CONVERSATION_TYPE_UNKNOWN;
        }
        if (TextUtils.isEmpty(strArrSplit[0]) || TextUtils.isEmpty(strArrSplit[2])) {
            return V2NIMConversationType.V2NIM_CONVERSATION_TYPE_UNKNOWN;
        }
        try {
            return V2NIMConversationType.typeOfValue(Integer.parseInt(strArrSplit[1]));
        } catch (Throwable th) {
            a.f(TAG, "conversationType error, conversationId=" + str + ", e=" + th.getMessage());
            return V2NIMConversationType.V2NIM_CONVERSATION_TYPE_UNKNOWN;
        }
    }

    public static boolean isConversationIdValid(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArrSplit = str.split(CONVERSATION_ID_SPLIT);
        if (strArrSplit.length != 3) {
            return false;
        }
        String strB = e.b();
        if ((strB != null && !strB.equals(strArrSplit[0])) || TextUtils.isEmpty(strArrSplit[0])) {
            return false;
        }
        try {
            return (V2NIMConversationType.typeOfValue(Integer.parseInt(strArrSplit[1])) == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_UNKNOWN || TextUtils.isEmpty(strArrSplit[2])) ? false : true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static String p2pConversationId(String str) {
        return conversationId(str, V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P);
    }

    @Nullable
    public static SessionTypeEnum sessionTypeV1(@Nullable V2NIMConversationType v2NIMConversationType) {
        if (v2NIMConversationType == null) {
            return null;
        }
        int i = AnonymousClass1.$SwitchMap$com$netease$nimlib$sdk$v2$conversation$enums$V2NIMConversationType[v2NIMConversationType.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? SessionTypeEnum.None : SessionTypeEnum.SUPER_TEAM : SessionTypeEnum.Team : SessionTypeEnum.P2P;
    }

    public static String superTeamConversationId(String str) {
        return conversationId(str, V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM);
    }

    public static String teamConversationId(String str) {
        return conversationId(str, V2NIMConversationType.V2NIM_CONVERSATION_TYPE_TEAM);
    }

    public static String conversationId(String str, SessionTypeEnum sessionTypeEnum) {
        int i = AnonymousClass1.$SwitchMap$com$netease$nimlib$sdk$msg$constant$SessionTypeEnum[sessionTypeEnum.ordinal()];
        if (i == 1) {
            return p2pConversationId(str);
        }
        if (i == 2) {
            return teamConversationId(str);
        }
        if (i != 3) {
            return null;
        }
        return superTeamConversationId(str);
    }
}
