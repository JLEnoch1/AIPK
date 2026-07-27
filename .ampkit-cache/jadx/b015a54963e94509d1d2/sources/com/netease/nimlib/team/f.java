package com.netease.nimlib.team;

import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.model.TeamMember;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class f implements TeamMember {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TeamMemberType f16808c;
    private String d;
    private long e;
    private int f;
    private long g;
    private long h;
    private String i;
    private boolean j;
    private String k;

    public void a(String str) {
        this.f16806a = str;
    }

    public void b(String str) {
        this.f16807b = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.k = str;
    }

    public void e(String str) {
        this.i = str;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamMember
    public String getAccount() {
        return this.f16807b;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamMember
    public Map<String, Object> getExtension() {
        return com.netease.nimlib.session.j.b(this.i);
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamMember
    public String getInvitorAccid() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamMember
    public long getJoinTime() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamMember
    public String getTeamNick() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamMember
    public String getTid() {
        return this.f16806a;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamMember
    public TeamMemberType getType() {
        return this.f16808c;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamMember
    public long getUpdateTime() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamMember
    public boolean isInTeam() {
        return this.f == 1;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamMember
    public boolean isMute() {
        return this.j;
    }

    public String toString() {
        return "TeamMemberImpl{tid='" + this.f16806a + "', account='" + this.f16807b + "', type=" + this.f16808c + ", teamNick='" + this.d + "', bits=" + this.e + ", validFlag=" + this.f + ", joinTime=" + this.g + ", updateTime=" + this.h + ", extension='" + this.i + "', mute=" + this.j + ", invitorAccid='" + this.k + "'}";
    }

    public void a(int i) {
        this.f16808c = TeamMemberType.typeOfValue(i);
    }

    public int b() {
        return this.f;
    }

    public void c(long j) {
        this.h = j;
    }

    public void a(TeamMemberType teamMemberType) {
        this.f16808c = teamMemberType;
    }

    public void b(int i) {
        this.f = i;
    }

    public String c() {
        return this.i;
    }

    public long a() {
        return this.e;
    }

    public void b(long j) {
        this.g = j;
    }

    public void c(int i) {
        this.j = i == 1;
    }

    public void a(long j) {
        this.e = j;
    }

    public static final f a(com.netease.nimlib.push.packet.b.c cVar) {
        f fVar = new f();
        fVar.a(cVar.c(1));
        fVar.b(cVar.c(3));
        fVar.c(cVar.c(5));
        fVar.a(cVar.d(4));
        fVar.b(cVar.d(9));
        fVar.a(cVar.e(7));
        fVar.b(cVar.e(10));
        fVar.c(cVar.e(11));
        fVar.e(cVar.c(12));
        fVar.c(cVar.d(13));
        fVar.d(cVar.c(14));
        return fVar;
    }
}
