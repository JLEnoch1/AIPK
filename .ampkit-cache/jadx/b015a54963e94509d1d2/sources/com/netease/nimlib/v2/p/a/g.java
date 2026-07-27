package com.netease.nimlib.v2.p.a;

import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamAgreeMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamChatBannedMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamInviteMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamJoinMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamUpdateExtensionMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamUpdateInfoMode;
import com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo;

/* JADX INFO: loaded from: classes4.dex */
public class g implements V2NIMUpdatedTeamInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f17519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17520c;
    private String d;
    private String e;
    private String f;
    private V2NIMTeamJoinMode g;
    private V2NIMTeamAgreeMode h;
    private V2NIMTeamInviteMode i;
    private V2NIMTeamUpdateInfoMode j;
    private V2NIMTeamUpdateExtensionMode k;
    private V2NIMTeamChatBannedMode l;

    public void a(String str) {
        this.f17518a = str;
    }

    public void b(String str) {
        this.f17520c = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.e = str;
    }

    public void e(String str) {
        this.f = str;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public V2NIMTeamAgreeMode getAgreeMode() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public String getAnnouncement() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public String getAvatar() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public V2NIMTeamChatBannedMode getChatBannedMode() {
        return this.l;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public String getIntro() {
        return this.f17520c;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public V2NIMTeamInviteMode getInviteMode() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public V2NIMTeamJoinMode getJoinMode() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public Integer getMemberLimit() {
        return this.f17519b;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public String getName() {
        return this.f17518a;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public String getServerExtension() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public V2NIMTeamUpdateExtensionMode getUpdateExtensionMode() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo
    public V2NIMTeamUpdateInfoMode getUpdateInfoMode() {
        return this.j;
    }

    public void a(int i) {
        this.f17519b = Integer.valueOf(i);
    }

    public void a(V2NIMTeamJoinMode v2NIMTeamJoinMode) {
        this.g = v2NIMTeamJoinMode;
    }

    public void a(V2NIMTeamAgreeMode v2NIMTeamAgreeMode) {
        this.h = v2NIMTeamAgreeMode;
    }

    public void a(V2NIMTeamInviteMode v2NIMTeamInviteMode) {
        this.i = v2NIMTeamInviteMode;
    }

    public void a(V2NIMTeamUpdateInfoMode v2NIMTeamUpdateInfoMode) {
        this.j = v2NIMTeamUpdateInfoMode;
    }

    public void a(V2NIMTeamUpdateExtensionMode v2NIMTeamUpdateExtensionMode) {
        this.k = v2NIMTeamUpdateExtensionMode;
    }

    public void a(V2NIMTeamChatBannedMode v2NIMTeamChatBannedMode) {
        this.l = v2NIMTeamChatBannedMode;
    }
}
