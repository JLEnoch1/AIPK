package com.netease.nimlib.avsignalling.b;

import com.netease.nimlib.avsignalling.d.d;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.avsignalling.constant.ChannelStatus;
import com.netease.nimlib.sdk.avsignalling.constant.ChannelType;
import com.netease.nimlib.sdk.avsignalling.constant.InviteAckStatus;
import com.netease.nimlib.sdk.avsignalling.constant.SignallingEventType;
import com.netease.nimlib.sdk.avsignalling.event.CanceledInviteEvent;
import com.netease.nimlib.sdk.avsignalling.event.ChannelCloseEvent;
import com.netease.nimlib.sdk.avsignalling.event.ChannelCommonEvent;
import com.netease.nimlib.sdk.avsignalling.event.ControlEvent;
import com.netease.nimlib.sdk.avsignalling.event.InviteAckEvent;
import com.netease.nimlib.sdk.avsignalling.event.InvitedEvent;
import com.netease.nimlib.sdk.avsignalling.event.UserJoinEvent;
import com.netease.nimlib.sdk.avsignalling.event.UserLeaveEvent;
import com.netease.nimlib.sdk.avsignalling.model.MemberInfo;
import com.netease.nimlib.sdk.avsignalling.model.SignallingPushConfig;
import com.netease.nimlib.session.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: com.netease.nimlib.avsignalling.b.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14259a;

        static {
            int[] iArr = new int[SignallingEventType.values().length];
            f14259a = iArr;
            try {
                iArr[SignallingEventType.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14259a[SignallingEventType.JOIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14259a[SignallingEventType.INVITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14259a[SignallingEventType.CANCEL_INVITE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14259a[SignallingEventType.REJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14259a[SignallingEventType.ACCEPT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14259a[SignallingEventType.LEAVE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14259a[SignallingEventType.CONTROL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static SignallingEventType a(c cVar) {
        int i;
        try {
            i = new JSONObject(cVar.c(19)).getInt("type");
        } catch (JSONException e) {
            e.printStackTrace();
            i = -1;
        }
        return SignallingEventType.retrieval(i);
    }

    private static d b(c cVar, SignallingEventType signallingEventType) {
        ChannelType channelTypeRetrieveType = ChannelType.retrieveType(cVar.d(1));
        String strC = cVar.c(2);
        String strC2 = cVar.c(3);
        long jE = cVar.e(4);
        long jE2 = cVar.e(5);
        String strC3 = cVar.c(6);
        String strC4 = cVar.c(7);
        ChannelStatus channelStatusRetrieve = ChannelStatus.retrieve(cVar.d(8));
        long jE3 = cVar.e(24);
        com.netease.nimlib.avsignalling.d.a aVar = new com.netease.nimlib.avsignalling.d.a();
        aVar.a(channelTypeRetrieveType);
        aVar.a(strC);
        aVar.b(strC2);
        aVar.c(strC4);
        aVar.a(jE);
        aVar.b(jE2);
        aVar.d(strC3);
        aVar.a(channelStatusRetrieve);
        return new d(aVar, cVar.c(10), cVar.c(20), signallingEventType, jE3);
    }

    public static ChannelCommonEvent a(c cVar, SignallingEventType signallingEventType) {
        JSONObject jSONObjectOptJSONObject;
        MemberInfo memberInfo;
        String strC = cVar.c(19);
        d dVarB = b(cVar, signallingEventType);
        String strC2 = cVar.c(11);
        String strC3 = cVar.c(12);
        switch (AnonymousClass1.f14259a[signallingEventType.ordinal()]) {
            case 1:
                return new ChannelCloseEvent(dVarB);
            case 2:
                try {
                    jSONObjectOptJSONObject = new JSONObject(strC).optJSONObject("member");
                    break;
                } catch (Throwable th) {
                    th = th;
                    jSONObjectOptJSONObject = null;
                }
                if (jSONObjectOptJSONObject != null) {
                    try {
                        memberInfo = new MemberInfo(jSONObjectOptJSONObject);
                    } catch (Throwable th2) {
                        th = th2;
                        com.netease.nimlib.log.c.b.a.d("SignallingNotifyHelper", "JOIN event json parse failed,e = " + th, th);
                        memberInfo = null;
                    }
                    break;
                } else {
                    memberInfo = null;
                }
                if (memberInfo == null) {
                    com.netease.nimlib.log.c.b.a.f("SignallingNotifyHelper", " signal notify handler join type , joinMember = null , memberJson =  " + jSONObjectOptJSONObject);
                    return null;
                }
                return new UserJoinEvent(dVarB, memberInfo);
            case 3:
                return new InvitedEvent(dVarB, strC2, strC3, new SignallingPushConfig(cVar.d(13) == 1, cVar.c(14), cVar.c(15), j.b(cVar.c(16))));
            case 4:
                return new CanceledInviteEvent(dVarB, strC2, strC3);
            case 5:
                return new InviteAckEvent(dVarB, strC2, strC3, InviteAckStatus.REJECT);
            case 6:
                return new InviteAckEvent(dVarB, strC2, strC3, InviteAckStatus.ACCEPT);
            case 7:
                return new UserLeaveEvent(dVarB);
            case 8:
                return new ControlEvent(dVarB);
            default:
                return null;
        }
    }
}
