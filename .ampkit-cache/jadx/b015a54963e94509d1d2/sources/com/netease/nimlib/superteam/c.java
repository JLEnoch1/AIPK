package com.netease.nimlib.superteam;

import com.netease.nimlib.sdk.superteam.SuperTeamMember;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;

/* JADX INFO: loaded from: classes4.dex */
public class c implements SuperTeamMember {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TeamMemberType f16771c;
    private String d;
    private long e;
    private int f;
    private long g;
    private long h;
    private String i;
    private boolean j;
    private String k;

    public void a(String str) {
        this.f16769a = str;
    }

    public void b(String str) {
        this.f16770b = str;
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

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamMember
    public String getAccount() {
        return this.f16770b;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamMember
    public String getExtension() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamMember
    public String getInvitorAccid() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamMember
    public long getJoinTime() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamMember
    public String getTeamNick() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamMember
    public String getTid() {
        return this.f16769a;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamMember
    public TeamMemberType getType() {
        return this.f16771c;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamMember
    public long getUpdateTime() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamMember
    public boolean isInTeam() {
        return this.f == 1;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamMember
    public boolean isMute() {
        return this.j;
    }

    public String toString() {
        return "SuperTeamMemberImpl{tid='" + this.f16769a + "', account='" + this.f16770b + "', type=" + this.f16771c + ", teamNick='" + this.d + "', bits=" + this.e + ", validFlag=" + this.f + ", joinTime=" + this.g + ", extension='" + this.i + "', mute=" + this.j + ", invitorAccid='" + this.k + "'}";
    }

    public void a(int i) {
        this.f16771c = TeamMemberType.typeOfValue(i);
    }

    public int b() {
        return this.f;
    }

    public void c(long j) {
        this.h = j;
    }

    public void a(TeamMemberType teamMemberType) {
        this.f16771c = teamMemberType;
    }

    public void b(int i) {
        this.f = i;
    }

    public void c(int i) {
        this.j = i == 1;
    }

    public long a() {
        return this.e;
    }

    public void b(long j) {
        this.g = j;
    }

    public void a(long j) {
        this.e = j;
    }

    public static final c a(com.netease.nimlib.push.packet.b.c cVar) {
        c cVar2 = new c();
        if (cVar == null) {
            return cVar2;
        }
        cVar2.a(cVar.c(1));
        cVar2.b(cVar.c(3));
        cVar2.c(cVar.c(5));
        cVar2.a(cVar.d(4));
        cVar2.b(cVar.d(9));
        cVar2.a(cVar.e(7));
        cVar2.b(cVar.e(10));
        cVar2.c(cVar.e(11));
        cVar2.e(cVar.c(12));
        cVar2.c(cVar.d(13));
        cVar2.d(cVar.c(14));
        return cVar2;
    }
}
