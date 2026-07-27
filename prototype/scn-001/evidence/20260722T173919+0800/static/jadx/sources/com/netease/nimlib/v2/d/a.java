package com.netease.nimlib.v2.d;

import com.netease.nimlib.sdk.msg.constant.SystemMessageStatus;
import com.netease.nimlib.sdk.v2.friend.enums.V2NIMFriendAddApplicationStatus;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: com.netease.nimlib.v2.d.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f17123b;

        static {
            int[] iArr = new int[V2NIMFriendAddApplicationStatus.values().length];
            f17123b = iArr;
            try {
                iArr[V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17123b[V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_AGREED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17123b[V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_REJECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17123b[V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_EXPIRED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17123b[V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_DIRECT_ADD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[SystemMessageStatus.values().length];
            f17122a = iArr2;
            try {
                iArr2[SystemMessageStatus.init.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17122a[SystemMessageStatus.passed.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17122a[SystemMessageStatus.declined.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f17122a[SystemMessageStatus.expired.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f17122a[SystemMessageStatus.directAdd.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static V2NIMFriendAddApplicationStatus a(SystemMessageStatus systemMessageStatus) {
        int i = AnonymousClass1.f17122a[systemMessageStatus.ordinal()];
        if (i == 1) {
            return V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_INIT;
        }
        if (i == 2) {
            return V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_AGREED;
        }
        if (i == 3) {
            return V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_REJECTED;
        }
        if (i == 4) {
            return V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_EXPIRED;
        }
        if (i != 5) {
            return null;
        }
        return V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_DIRECT_ADD;
    }

    public static SystemMessageStatus a(V2NIMFriendAddApplicationStatus v2NIMFriendAddApplicationStatus) {
        int i = AnonymousClass1.f17123b[v2NIMFriendAddApplicationStatus.ordinal()];
        if (i == 1) {
            return SystemMessageStatus.init;
        }
        if (i == 2) {
            return SystemMessageStatus.passed;
        }
        if (i == 3) {
            return SystemMessageStatus.declined;
        }
        if (i == 4) {
            return SystemMessageStatus.expired;
        }
        if (i != 5) {
            return null;
        }
        return SystemMessageStatus.directAdd;
    }
}
