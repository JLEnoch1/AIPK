package com.netease.nimlib.team;

import com.netease.nimlib.sdk.team.constant.TeamAllMuteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamBeInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamExtensionUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.VerifyTypeEnum;
import com.netease.nimlib.sdk.team.model.Team;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Team {
    private boolean A;
    private TeamMessageNotifyTypeEnum B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16800c;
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
        this.f16798a = str;
    }

    public void b(String str) {
        this.f16799b = str;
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

    @Override // com.netease.nimlib.sdk.team.model.Team
    public String getAnnouncement() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public long getCreateTime() {
        return this.p;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public String getCreator() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public String getExtServer() {
        return this.r;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public String getExtension() {
        return this.q;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public String getIcon() {
        return this.f16800c;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public String getId() {
        return this.f16798a;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public String getIntroduce() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public int getMemberCount() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public int getMemberLimit() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public TeamMessageNotifyTypeEnum getMessageNotifyType() {
        return this.B;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public TeamAllMuteModeEnum getMuteMode() {
        return this.y;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public String getName() {
        return this.f16799b;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public TeamBeInviteModeEnum getTeamBeInviteMode() {
        return this.v;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public TeamExtensionUpdateModeEnum getTeamExtensionUpdateMode() {
        return this.x;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public TeamInviteModeEnum getTeamInviteMode() {
        return this.u;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public TeamUpdateModeEnum getTeamUpdateMode() {
        return this.w;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public TeamTypeEnum getType() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public VerifyTypeEnum getVerifyType() {
        return this.j;
    }

    public void h(String str) {
        this.f16800c = str;
    }

    public void i(int i) {
        this.w = TeamUpdateModeEnum.typeOfValue(i);
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
    public boolean isAllMute() {
        return this.z;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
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

    @Override // com.netease.nimlib.sdk.team.model.Team
    public boolean mute() {
        return this.t;
    }

    @Override // com.netease.nimlib.sdk.team.model.Team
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

    public static void a(c cVar, long j) {
        TeamMessageNotifyTypeEnum teamMessageNotifyTypeEnum;
        cVar.t = a.a(j);
        boolean zB = a.b(j);
        cVar.A = zB;
        if (cVar.t) {
            teamMessageNotifyTypeEnum = TeamMessageNotifyTypeEnum.Mute;
        } else if (zB) {
            teamMessageNotifyTypeEnum = TeamMessageNotifyTypeEnum.Manager;
        } else {
            teamMessageNotifyTypeEnum = TeamMessageNotifyTypeEnum.All;
        }
        cVar.a(teamMessageNotifyTypeEnum);
    }

    public static final c a(com.netease.nimlib.push.packet.b.c cVar) {
        c cVar2 = new c();
        cVar2.a(cVar.c(1));
        cVar2.d(cVar.d(9));
        cVar2.c(cVar.d(8));
        cVar2.b(cVar.c(3));
        cVar2.c(cVar.c(5));
        cVar2.f(cVar.c(7));
        cVar2.b(cVar.d(6));
        cVar2.b(cVar.e(10));
        cVar2.a(cVar.d(4));
        cVar2.a(cVar.e(12));
        cVar2.d(cVar.c(14));
        cVar2.e(cVar.c(15));
        cVar2.c(cVar.e(11));
        cVar2.f(cVar.d(13));
        cVar2.e(cVar.d(16));
        cVar2.setExtension(cVar.c(18));
        cVar2.g(cVar.c(19));
        cVar2.d(cVar.e(17));
        cVar2.h(cVar.c(20));
        cVar2.g(cVar.d(22));
        cVar2.h(cVar.d(21));
        cVar2.i(cVar.d(23));
        cVar2.j(cVar.d(24));
        cVar2.k(cVar.d(101));
        a(cVar2, TeamDBHelper.getMemberBits(cVar2.getId()));
        return cVar2;
    }
}
