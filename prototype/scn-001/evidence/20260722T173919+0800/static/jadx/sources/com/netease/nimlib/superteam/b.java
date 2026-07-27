package com.netease.nimlib.superteam;

import com.netease.nimlib.sdk.superteam.SuperTeam;
import com.netease.nimlib.sdk.team.constant.TeamAllMuteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamBeInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamExtensionUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.VerifyTypeEnum;

/* JADX INFO: loaded from: classes4.dex */
public class b implements SuperTeam {
    private boolean A;
    private TeamMessageNotifyTypeEnum B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16758c;
    private TeamTypeEnum d;
    private String e;
    private int f;
    private String g;
    private String h;
    private String i;
    private VerifyTypeEnum j;
    private int k;
    private long l;
    private int m;
    private int n;
    private long o;
    private long p;
    private String q;
    private String r;
    private long s;
    private boolean t;
    private TeamInviteModeEnum u;
    private TeamBeInviteModeEnum v;
    private TeamUpdateModeEnum w;
    private TeamExtensionUpdateModeEnum x;
    private TeamAllMuteModeEnum y;
    private boolean z;

    public void a(String str) {
        this.f16756a = str;
    }

    public void b(String str) {
        this.f16757b = str;
    }

    public void c(String str) {
        this.e = str;
    }

    public void d(String str) {
        this.g = str;
    }

    public void e(String str) {
        this.h = str;
    }

    public void f(int i) {
        this.n = i;
    }

    public void g(String str) {
        this.r = str;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public String getAnnouncement() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public long getCreateTime() {
        return this.p;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public String getCreator() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public String getExtServer() {
        return this.r;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public String getExtension() {
        return this.q;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public String getIcon() {
        return this.f16758c;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public String getId() {
        return this.f16756a;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public String getIntroduce() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public int getMemberCount() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public int getMemberLimit() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public TeamMessageNotifyTypeEnum getMessageNotifyType() {
        return this.B;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public TeamAllMuteModeEnum getMuteMode() {
        return this.y;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public String getName() {
        return this.f16757b;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public TeamBeInviteModeEnum getTeamBeInviteMode() {
        return this.v;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public TeamExtensionUpdateModeEnum getTeamExtensionUpdateMode() {
        return this.x;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public TeamInviteModeEnum getTeamInviteMode() {
        return this.u;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public TeamUpdateModeEnum getTeamUpdateMode() {
        return this.w;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public TeamTypeEnum getType() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public VerifyTypeEnum getVerifyType() {
        return this.j;
    }

    public void h(String str) {
        this.f16758c = str;
    }

    public void i(int i) {
        this.w = TeamUpdateModeEnum.typeOfValue(i);
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public boolean isAllMute() {
        return this.z;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public boolean isMyTeam() {
        return this.n == 1 && this.m == 1;
    }

    public void j(int i) {
        this.x = TeamExtensionUpdateModeEnum.typeOfValue(i);
    }

    public void k(int i) {
        this.y = TeamAllMuteModeEnum.typeOfValue(i);
        a(i >= TeamAllMuteModeEnum.MuteNormal.getValue());
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeam
    public void setExtension(String str) {
        this.q = str;
    }

    public void a(int i) {
        this.d = TeamTypeEnum.typeOfValue(i);
    }

    public void b(int i) {
        this.f = i;
    }

    public void c(int i) {
        this.m = i;
    }

    public void d(int i) {
        this.k = i;
    }

    public void e(int i) {
        this.j = VerifyTypeEnum.typeOfValue(i);
    }

    public String f() {
        return this.i;
    }

    public long g() {
        return this.s;
    }

    public void h(int i) {
        this.v = TeamBeInviteModeEnum.typeOfValue(i);
    }

    public int a() {
        return this.f;
    }

    public int b() {
        return this.m;
    }

    public long c() {
        return this.o;
    }

    public long d() {
        return this.l;
    }

    public int e() {
        return this.n;
    }

    public void f(String str) {
        this.i = str;
    }

    public void g(int i) {
        this.u = TeamInviteModeEnum.typeOfValue(i);
    }

    public void a(long j) {
        this.o = j;
    }

    public void b(long j) {
        this.l = j;
    }

    public void c(long j) {
        this.p = j;
    }

    public void d(long j) {
        this.s = j;
    }

    public void a(TeamMessageNotifyTypeEnum teamMessageNotifyTypeEnum) {
        this.B = teamMessageNotifyTypeEnum;
    }

    private void a(boolean z) {
        this.z = z;
    }

    public static void a(b bVar, long j) {
        TeamMessageNotifyTypeEnum teamMessageNotifyTypeEnum;
        bVar.t = com.netease.nimlib.team.a.a(j);
        boolean zB = com.netease.nimlib.team.a.b(j);
        bVar.A = zB;
        if (bVar.t) {
            teamMessageNotifyTypeEnum = TeamMessageNotifyTypeEnum.Mute;
        } else if (zB) {
            teamMessageNotifyTypeEnum = TeamMessageNotifyTypeEnum.Manager;
        } else {
            teamMessageNotifyTypeEnum = TeamMessageNotifyTypeEnum.All;
        }
        bVar.a(teamMessageNotifyTypeEnum);
    }

    public static final b a(com.netease.nimlib.push.packet.b.c cVar) {
        b bVar = new b();
        bVar.a(cVar.c(1));
        bVar.d(cVar.d(9));
        bVar.c(cVar.d(8));
        bVar.b(cVar.c(3));
        bVar.c(cVar.c(5));
        bVar.f(cVar.c(7));
        bVar.b(cVar.d(6));
        bVar.b(cVar.e(10));
        bVar.a(cVar.d(4));
        bVar.a(cVar.e(12));
        bVar.d(cVar.c(14));
        bVar.e(cVar.c(15));
        bVar.c(cVar.e(11));
        bVar.f(cVar.d(13));
        bVar.e(cVar.d(16));
        bVar.setExtension(cVar.c(18));
        bVar.g(cVar.c(19));
        bVar.d(cVar.e(17));
        bVar.h(cVar.c(20));
        bVar.g(cVar.d(22));
        bVar.h(cVar.d(21));
        bVar.i(cVar.d(23));
        bVar.j(cVar.d(24));
        bVar.k(cVar.d(101));
        a(bVar, SuperTeamDBHelper.getMemberBits(bVar.getId()));
        return bVar;
    }
}
