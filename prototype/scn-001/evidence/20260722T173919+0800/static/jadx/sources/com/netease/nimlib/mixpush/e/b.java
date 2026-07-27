package com.netease.nimlib.mixpush.e;

import com.netease.nimlib.biz.e;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.i.k;
import com.netease.nimlib.plugin.interact.IQChatInteract;
import com.netease.nimlib.qchat.model.t;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.mixpush.QChatPushService;
import com.netease.nimlib.sdk.qchat.enums.QChatPushMsgType;
import com.netease.nimlib.sdk.qchat.model.QChatPushConfig;
import com.netease.nimlib.sdk.qchat.param.QChatPushConfigParam;
import com.netease.nimlib.sdk.settings.model.NoDisturbConfig;

/* JADX INFO: loaded from: classes4.dex */
public class b extends k implements QChatPushService {
    @Override // com.netease.nimlib.sdk.mixpush.QChatPushService
    public InvocationFuture<Void> enable(boolean z) {
        com.netease.nimlib.mixpush.k.a(z, b());
        return null;
    }

    @Override // com.netease.nimlib.sdk.mixpush.QChatPushService
    public QChatPushConfig getPushConfig() {
        return l.c();
    }

    @Override // com.netease.nimlib.sdk.mixpush.QChatPushService
    public QChatPushMsgType getPushMsgType() {
        return l.c().getPushMsgType();
    }

    @Override // com.netease.nimlib.sdk.mixpush.QChatPushService
    public NoDisturbConfig getPushNoDisturbConfig() {
        t tVarC = l.c();
        e eVar = new e();
        eVar.setOpen(tVarC.isNoDisturbOpen());
        eVar.setStartTime(tVarC.getStartTimeString());
        eVar.setStopTime(tVarC.getStopTimeString());
        eVar.a(tVarC.e());
        return eVar;
    }

    @Override // com.netease.nimlib.sdk.mixpush.QChatPushService
    public boolean isEnable() {
        return l.b();
    }

    @Override // com.netease.nimlib.sdk.mixpush.QChatPushService
    public boolean isPushConfigExist() {
        t tVarC = l.c();
        return tVarC != null && tVarC.e();
    }

    @Override // com.netease.nimlib.sdk.mixpush.QChatPushService
    public boolean isPushShowNoDetail() {
        return l.c().isPushShowNoDetail();
    }

    @Override // com.netease.nimlib.sdk.mixpush.QChatPushService
    public InvocationFuture<Void> setPushConfig(QChatPushConfigParam qChatPushConfigParam) {
        IQChatInteract iQChatInteract = (IQChatInteract) com.netease.nimlib.plugin.interact.b.a().a(IQChatInteract.class);
        if (iQChatInteract == null) {
            com.netease.nimlib.log.c.b.a.N("no plugin qchat dependencies");
            b().a(2).o();
            return null;
        }
        if (qChatPushConfigParam == null) {
            b().a(414).o();
            return null;
        }
        iQChatInteract.updatePushConfig(b(), qChatPushConfigParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.mixpush.QChatPushService
    public InvocationFuture<Void> setPushMsgType(QChatPushMsgType qChatPushMsgType) {
        IQChatInteract iQChatInteract = (IQChatInteract) com.netease.nimlib.plugin.interact.b.a().a(IQChatInteract.class);
        if (iQChatInteract == null) {
            com.netease.nimlib.log.c.b.a.N("no plugin qchat dependencies");
            b().a(2).o();
            return null;
        }
        if (qChatPushMsgType == null) {
            b().a(414).o();
            return null;
        }
        iQChatInteract.updatePushConfig(b(), new QChatPushConfigParam(qChatPushMsgType));
        return null;
    }

    @Override // com.netease.nimlib.sdk.mixpush.QChatPushService
    public InvocationFuture<Void> setPushNoDisturbConfig(boolean z, String str, String str2) {
        IQChatInteract iQChatInteract = (IQChatInteract) com.netease.nimlib.plugin.interact.b.a().a(IQChatInteract.class);
        if (iQChatInteract == null) {
            com.netease.nimlib.log.c.b.a.N("no plugin qchat dependencies");
            b().a(2).o();
            return null;
        }
        iQChatInteract.updatePushConfig(b(), new QChatPushConfigParam(Boolean.valueOf(z), str, str2));
        return null;
    }

    @Override // com.netease.nimlib.sdk.mixpush.QChatPushService
    public InvocationFuture<Void> setPushShowNoDetail(boolean z) {
        IQChatInteract iQChatInteract = (IQChatInteract) com.netease.nimlib.plugin.interact.b.a().a(IQChatInteract.class);
        if (iQChatInteract == null) {
            com.netease.nimlib.log.c.b.a.N("no plugin qchat dependencies");
            b().a(2).o();
            return null;
        }
        iQChatInteract.updatePushConfig(b(), new QChatPushConfigParam(Boolean.valueOf(z)));
        return null;
    }
}
