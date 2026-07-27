package com.netease.nimlib.v2.p.a;

import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamMemberRole;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamType;
import com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember;

/* JADX INFO: loaded from: classes4.dex */
public class e implements V2NIMTeamMember {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V2NIMTeamType f17513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17514c;
    private V2NIMTeamMemberRole d;
    private String e;
    private String f;
    private long g;
    private long h;
    private String i;
    private boolean j;
    private boolean k;
    private long l;

    public void a(String str) {
        this.f17512a = str;
    }

    public void b(String str) {
        this.f17514c = str;
    }

    public void c(String str) {
        this.e = str;
    }

    public void d(String str) {
        this.f = str;
    }

    public void e(String str) {
        this.i = str;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember
    public String getAccountId() {
        return this.f17514c;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember
    public String getInvitorAccountId() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember
    public long getJoinTime() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember
    public V2NIMTeamMemberRole getMemberRole() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember
    public String getServerExtension() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember
    public String getTeamId() {
        return this.f17512a;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember
    public String getTeamNick() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember
    public V2NIMTeamType getTeamType() {
        return this.f17513b;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember
    public long getUpdateTime() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember
    public boolean isChatBanned() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember
    public boolean isInTeam() {
        return this.j;
    }

    public String toString() {
        return "V2NIMTeamMember{teamId='" + this.f17512a + "', teamType=" + this.f17513b + ", accountId='" + this.f17514c + "', memberRole=" + this.d + ", teamNick='" + this.e + "', serverExtension='" + this.f + "', joinTime=" + this.g + "', inTeam=" + this.j + ", chatBanned=" + this.k + ", bits=" + this.l + '}';
    }

    public void a(V2NIMTeamType v2NIMTeamType) {
        this.f17513b = v2NIMTeamType;
    }

    public void b(long j) {
        this.h = j;
    }

    public void c(long j) {
        this.l = j;
    }

    public void a(V2NIMTeamMemberRole v2NIMTeamMemberRole) {
        this.d = v2NIMTeamMemberRole;
    }

    public void b(boolean z) {
        this.k = z;
    }

    public void a(long j) {
        this.g = j;
    }

    public void a(boolean z) {
        this.j = z;
    }

    public static e a(com.netease.nimlib.team.f fVar) {
        if (fVar == null) {
            return null;
        }
        e eVar = new e();
        eVar.a(fVar.getTid());
        eVar.a(V2NIMTeamType.V2NIM_TEAM_TYPE_NORMAL);
        eVar.b(fVar.getAccount());
        eVar.a(V2NIMTeamMemberRole.typeOfValue(fVar.getType() != null ? fVar.getType().getValue() : 0));
        eVar.c(fVar.getTeamNick());
        eVar.d(fVar.c());
        eVar.a(fVar.getJoinTime());
        eVar.b(fVar.getUpdateTime());
        eVar.e(fVar.getInvitorAccid());
        eVar.a(fVar.isInTeam());
        eVar.b(fVar.isMute());
        eVar.c(fVar.a());
        return eVar;
    }

    public static e a(com.netease.nimlib.superteam.c cVar) {
        if (cVar == null) {
            return null;
        }
        e eVar = new e();
        eVar.a(cVar.getTid());
        eVar.a(V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER);
        eVar.b(cVar.getAccount());
        eVar.a(V2NIMTeamMemberRole.typeOfValue(cVar.getType() != null ? cVar.getType().getValue() : 0));
        eVar.c(cVar.getTeamNick());
        eVar.d(cVar.getExtension());
        eVar.a(cVar.getJoinTime());
        eVar.b(cVar.getUpdateTime());
        eVar.e(cVar.getInvitorAccid());
        eVar.a(cVar.isInTeam());
        eVar.b(cVar.isMute());
        eVar.c(cVar.a());
        return eVar;
    }
}
