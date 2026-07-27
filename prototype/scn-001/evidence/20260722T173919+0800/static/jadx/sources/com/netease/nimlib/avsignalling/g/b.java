package com.netease.nimlib.avsignalling.g;

import android.text.TextUtils;
import com.netease.nimlib.avsignalling.e.d;
import com.netease.nimlib.avsignalling.e.e;
import com.netease.nimlib.avsignalling.e.f;
import com.netease.nimlib.avsignalling.e.h;
import com.netease.nimlib.avsignalling.e.j;
import com.netease.nimlib.avsignalling.e.m;
import com.netease.nimlib.biz.g.c;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.i.k;
import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.avsignalling.SignallingService;
import com.netease.nimlib.sdk.avsignalling.builder.CallParamBuilder;
import com.netease.nimlib.sdk.avsignalling.builder.InviteParamBuilder;
import com.netease.nimlib.sdk.avsignalling.constant.ChannelType;
import com.netease.nimlib.sdk.avsignalling.model.CallExParam;
import com.netease.nimlib.sdk.avsignalling.model.CallExResult;
import com.netease.nimlib.sdk.avsignalling.model.ChannelBaseInfo;
import com.netease.nimlib.sdk.avsignalling.model.ChannelFullInfo;
import com.netease.nimlib.sdk.avsignalling.model.JoinAndAcceptParam;
import com.netease.nimlib.sdk.avsignalling.model.JoinAndAcceptResult;
import com.netease.nimlib.sdk.avsignalling.model.MemberInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b extends k implements SignallingService {
    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<Void> acceptInvite(InviteParamBuilder inviteParamBuilder) {
        com.netease.nimlib.avsignalling.e.a aVar = new com.netease.nimlib.avsignalling.e.a(inviteParamBuilder.build());
        aVar.a(b());
        i.a().a(aVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<ChannelFullInfo> acceptInviteAndJoin(InviteParamBuilder inviteParamBuilder, long j) {
        return acceptInviteAndJoin(inviteParamBuilder, j, null, null);
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<ChannelFullInfo> call(CallParamBuilder callParamBuilder) {
        final com.netease.nimlib.avsignalling.d.b bVarBuild = callParamBuilder.build();
        final l lVarB = b();
        i.a().a(new c(new f(bVarBuild.a().getValue(), bVarBuild.d(), bVarBuild.e())) { // from class: com.netease.nimlib.avsignalling.g.b.3
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (aVar.n()) {
                    b.this.a(bVarBuild, ((com.netease.nimlib.avsignalling.f.a) aVar).a().getChannelId(), lVarB);
                } else {
                    lVarB.a(aVar.r()).o();
                }
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<CallExResult> callEx(CallExParam callExParam) {
        final l lVarB = b();
        i.a().a(new c(new com.netease.nimlib.avsignalling.e.b(callExParam)) { // from class: com.netease.nimlib.avsignalling.g.b.4
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (!aVar.n()) {
                    lVarB.a(aVar.r()).o();
                    return;
                }
                com.netease.nimlib.avsignalling.f.a aVar2 = (com.netease.nimlib.avsignalling.f.a) aVar;
                lVarB.a(new CallExResult(aVar2.a(), aVar2.b(), aVar2.c())).a(aVar.r()).o();
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<Void> cancelInvite(InviteParamBuilder inviteParamBuilder) {
        com.netease.nimlib.avsignalling.e.c cVar = new com.netease.nimlib.avsignalling.e.c(inviteParamBuilder.build());
        cVar.a(b());
        i.a().a(cVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<Void> close(String str, boolean z, String str2) {
        a(TextUtils.isEmpty(str), "channelId must not be null");
        d dVar = new d(str, z, str2);
        dVar.a(b());
        i.a().a(dVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<ChannelBaseInfo> create(ChannelType channelType, String str, String str2) {
        a(channelType == null, "room type must not be null");
        f fVar = new f(channelType.getValue(), str, str2);
        fVar.a(b());
        i.a().a(fVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<Void> invite(InviteParamBuilder inviteParamBuilder) {
        h hVar = new h(inviteParamBuilder.build());
        hVar.a(b());
        i.a().a(hVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<ChannelFullInfo> join(String str, long j, String str2, boolean z) {
        return join(str, j, str2, z, null, null);
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<JoinAndAcceptResult> joinAndAccept(JoinAndAcceptParam joinAndAcceptParam) {
        final l lVarB = b();
        i.a().a(new c(new com.netease.nimlib.avsignalling.e.i(joinAndAcceptParam)) { // from class: com.netease.nimlib.avsignalling.g.b.5
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (!aVar.n()) {
                    lVarB.a(aVar.r()).o();
                    return;
                }
                com.netease.nimlib.avsignalling.f.a aVar2 = (com.netease.nimlib.avsignalling.f.a) aVar;
                lVarB.a(new JoinAndAcceptResult(aVar2.a(), aVar2.b(), aVar2.c())).a(aVar.r()).o();
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<Void> leave(String str, boolean z, String str2) {
        a(TextUtils.isEmpty(str), "channelId not be null");
        com.netease.nimlib.avsignalling.e.k kVar = new com.netease.nimlib.avsignalling.e.k(str, z, str2);
        kVar.a(b());
        i.a().a(kVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<ChannelFullInfo> queryChannelFullInfo(String str) {
        com.netease.nimlib.avsignalling.e.l lVar = new com.netease.nimlib.avsignalling.e.l(str);
        final l lVarB = b();
        i.a().a(new c(lVar) { // from class: com.netease.nimlib.avsignalling.g.b.9
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                super.a(aVar);
                if (!aVar.n()) {
                    lVarB.a(aVar.r()).o();
                    return;
                }
                com.netease.nimlib.avsignalling.f.a aVar2 = (com.netease.nimlib.avsignalling.f.a) aVar;
                lVarB.b(new ChannelFullInfo(aVar2.a(), aVar2.b())).o();
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<ChannelBaseInfo> queryChannelInfo(String str) {
        com.netease.nimlib.avsignalling.e.l lVar = new com.netease.nimlib.avsignalling.e.l(str);
        lVar.a(b());
        i.a().a(lVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<Integer> queryChannelMemberCount(String str) {
        com.netease.nimlib.avsignalling.e.l lVar = new com.netease.nimlib.avsignalling.e.l(str);
        final l lVarB = b();
        i.a().a(new c(lVar) { // from class: com.netease.nimlib.avsignalling.g.b.10
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                super.a(aVar);
                if (!aVar.n()) {
                    lVarB.a(aVar.r()).o();
                } else {
                    ArrayList<MemberInfo> arrayListB = ((com.netease.nimlib.avsignalling.f.a) aVar).b();
                    lVarB.b(Integer.valueOf(arrayListB != null ? arrayListB.size() : 0)).o();
                }
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<List<MemberInfo>> queryChannelMemberList(String str) {
        com.netease.nimlib.avsignalling.e.l lVar = new com.netease.nimlib.avsignalling.e.l(str);
        final l lVarB = b();
        i.a().a(new c(lVar) { // from class: com.netease.nimlib.avsignalling.g.b.2
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                super.a(aVar);
                if (!aVar.n()) {
                    lVarB.a(aVar.r()).o();
                } else {
                    lVarB.b(((com.netease.nimlib.avsignalling.f.a) aVar).b()).o();
                }
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<Void> rejectInvite(InviteParamBuilder inviteParamBuilder) {
        m mVar = new m(inviteParamBuilder.build());
        mVar.a(b());
        i.a().a(mVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<Void> sendControl(String str, String str2, String str3) {
        a(TextUtils.isEmpty(str), "channelId not be null");
        e eVar = new e(str, str2, str3);
        eVar.a(b());
        i.a().a(eVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<ChannelFullInfo> acceptInviteAndJoin(InviteParamBuilder inviteParamBuilder, final long j, final String str, final Long l) {
        final com.netease.nimlib.avsignalling.d.c cVarBuild = inviteParamBuilder.build();
        com.netease.nimlib.avsignalling.e.a aVar = new com.netease.nimlib.avsignalling.e.a(cVarBuild);
        final l lVarB = b();
        i.a().a(new c(aVar) { // from class: com.netease.nimlib.avsignalling.g.b.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar2) {
                if (aVar2.n()) {
                    b.this.a(lVarB, cVarBuild, j, str, l, null);
                } else {
                    lVarB.a(aVar2.r()).o();
                }
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<ChannelFullInfo> join(String str, long j, String str2, boolean z, String str3, Long l) {
        join(str, j, str2, z, str3, l, null);
        return null;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.SignallingService
    public InvocationFuture<ChannelFullInfo> join(String str, long j, String str2, boolean z, String str3, Long l, String str4) {
        a(TextUtils.isEmpty(str), "channelId must not be null");
        j jVar = new j(str, str2, j, z, str3, l, str4);
        jVar.a(b());
        i.a().a(jVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.netease.nimlib.avsignalling.d.b bVar, final String str, final l lVar) {
        i.a().a(new c(new j(str, bVar.h(), bVar.f(), bVar.g(), bVar.j(), bVar.k(), null)) { // from class: com.netease.nimlib.avsignalling.g.b.6
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (!aVar.n()) {
                    b.this.a(str, aVar.r());
                    lVar.a(aVar.r()).o();
                } else {
                    com.netease.nimlib.avsignalling.f.a aVar2 = (com.netease.nimlib.avsignalling.f.a) aVar;
                    b.this.a(bVar, new ChannelFullInfo(aVar2.a(), aVar2.b()), lVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.netease.nimlib.avsignalling.d.b bVar, final ChannelFullInfo channelFullInfo, final l lVar) {
        InviteParamBuilder inviteParamBuilder = new InviteParamBuilder(channelFullInfo.getChannelId(), bVar.b(), bVar.c());
        inviteParamBuilder.customInfo(bVar.h());
        inviteParamBuilder.offlineEnabled(bVar.g());
        inviteParamBuilder.pushConfig(bVar.i());
        i.a().a(new c(new h(inviteParamBuilder.build())) { // from class: com.netease.nimlib.avsignalling.g.b.7
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (aVar.n() || aVar.r() == 10201) {
                    lVar.a(channelFullInfo).a(aVar.r()).o();
                } else {
                    b.this.a(channelFullInfo.getChannelId(), aVar.r());
                    lVar.a(aVar.r()).o();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final l lVar, com.netease.nimlib.avsignalling.d.c cVar, long j, String str, Long l, String str2) {
        i.a().a(new c(new j(cVar.a(), cVar.d(), j, cVar.e(), str, l, str2)) { // from class: com.netease.nimlib.avsignalling.g.b.8
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (!aVar.n()) {
                    lVar.a(aVar.r()).o();
                    return;
                }
                com.netease.nimlib.avsignalling.f.a aVar2 = (com.netease.nimlib.avsignalling.f.a) aVar;
                lVar.a(new ChannelFullInfo(aVar2.a(), aVar2.b())).a(aVar.r()).o();
            }
        });
    }

    private void a(boolean z, String str) {
        if (z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i) {
        if (i == 200 || i == 10202 || i == 10201) {
            return;
        }
        i.a().a(new d(str, false, null));
        com.netease.nimlib.log.c.b.a.d("SignallingServiceRemote", "close channel for call err , channelID = " + str + ", responseCode = " + i);
    }
}
