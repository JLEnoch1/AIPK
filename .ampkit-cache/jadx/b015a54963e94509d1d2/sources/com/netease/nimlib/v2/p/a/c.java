package com.netease.nimlib.v2.p.a;

import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import com.netease.nimlib.sdk.msg.model.SystemMessage;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamJoinActionStatus;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamJoinActionType;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamType;
import com.netease.nimlib.sdk.v2.team.model.V2NIMTeamJoinActionInfo;

/* JADX INFO: loaded from: classes4.dex */
public class c implements V2NIMTeamJoinActionInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V2NIMTeamJoinActionType f17506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17507c;
    private V2NIMTeamType d;
    private String e;
    private String f;
    private long g;
    private V2NIMTeamJoinActionStatus h;
    private long i;

    /* JADX INFO: renamed from: com.netease.nimlib.v2.p.a.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17508a;

        static {
            int[] iArr = new int[SystemMessageType.values().length];
            f17508a = iArr;
            try {
                iArr[SystemMessageType.ApplyJoinTeam.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17508a[SystemMessageType.RejectTeamApply.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17508a[SystemMessageType.TeamInvite.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17508a[SystemMessageType.DeclineTeamInvite.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17508a[SystemMessageType.SuperTeamApply.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17508a[SystemMessageType.SuperTeamApplyReject.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17508a[SystemMessageType.SuperTeamInvite.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17508a[SystemMessageType.SuperTeamInviteReject.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public void a(V2NIMTeamJoinActionType v2NIMTeamJoinActionType) {
        this.f17506b = v2NIMTeamJoinActionType;
    }

    public void b(String str) {
        this.e = str;
    }

    public void c(String str) {
        this.f = str;
    }

    public void d(String str) {
        this.f17505a = str;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamJoinActionInfo
    public V2NIMTeamJoinActionStatus getActionStatus() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamJoinActionInfo
    public V2NIMTeamJoinActionType getActionType() {
        return this.f17506b;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamJoinActionInfo
    public String getOperatorAccountId() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamJoinActionInfo
    public String getPostscript() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamJoinActionInfo
    public String getTeamId() {
        return this.f17507c;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamJoinActionInfo
    public V2NIMTeamType getTeamType() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamJoinActionInfo
    public long getTimestamp() {
        return this.g;
    }

    public void a(String str) {
        this.f17507c = str;
    }

    public void b(long j) {
        this.i = j;
    }

    public void a(V2NIMTeamType v2NIMTeamType) {
        this.d = v2NIMTeamType;
    }

    public void a(long j) {
        this.g = j;
    }

    public void a(V2NIMTeamJoinActionStatus v2NIMTeamJoinActionStatus) {
        this.h = v2NIMTeamJoinActionStatus;
    }

    public static c a(SystemMessage systemMessage) {
        V2NIMTeamJoinActionType v2NIMTeamJoinActionType;
        V2NIMTeamType v2NIMTeamType;
        V2NIMTeamJoinActionStatus v2NIMTeamJoinActionStatusA;
        if (systemMessage == null) {
            return null;
        }
        switch (AnonymousClass1.f17508a[systemMessage.getType().ordinal()]) {
            case 1:
                v2NIMTeamJoinActionType = V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_APPLICATION;
                v2NIMTeamType = V2NIMTeamType.V2NIM_TEAM_TYPE_NORMAL;
                break;
            case 2:
                v2NIMTeamJoinActionType = V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_REJECT_APPLICATION;
                v2NIMTeamType = V2NIMTeamType.V2NIM_TEAM_TYPE_NORMAL;
                break;
            case 3:
                v2NIMTeamJoinActionType = V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_INVITATION;
                v2NIMTeamType = V2NIMTeamType.V2NIM_TEAM_TYPE_NORMAL;
                break;
            case 4:
                v2NIMTeamJoinActionType = V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_REJECT_INVITATION;
                v2NIMTeamType = V2NIMTeamType.V2NIM_TEAM_TYPE_NORMAL;
                break;
            case 5:
                v2NIMTeamJoinActionType = V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_APPLICATION;
                v2NIMTeamType = V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER;
                break;
            case 6:
                v2NIMTeamJoinActionType = V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_REJECT_APPLICATION;
                v2NIMTeamType = V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER;
                break;
            case 7:
                v2NIMTeamJoinActionType = V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_INVITATION;
                v2NIMTeamType = V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER;
                break;
            case 8:
                v2NIMTeamJoinActionType = V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_REJECT_INVITATION;
                v2NIMTeamType = V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER;
                break;
            default:
                v2NIMTeamJoinActionType = null;
                v2NIMTeamType = null;
                break;
        }
        if (v2NIMTeamJoinActionType == null || (v2NIMTeamJoinActionStatusA = com.netease.nimlib.v2.p.a.a(systemMessage.getStatus())) == null) {
            return null;
        }
        c cVar = new c();
        cVar.d(systemMessage.getMessageServerId());
        cVar.a(v2NIMTeamJoinActionType);
        cVar.a(systemMessage.getTargetId());
        cVar.a(v2NIMTeamType);
        cVar.b(systemMessage.getFromAccount());
        cVar.c(systemMessage.getContent());
        cVar.a(systemMessage.getTime());
        cVar.b(systemMessage.getMessageId());
        cVar.a(v2NIMTeamJoinActionStatusA);
        return cVar;
    }
}
