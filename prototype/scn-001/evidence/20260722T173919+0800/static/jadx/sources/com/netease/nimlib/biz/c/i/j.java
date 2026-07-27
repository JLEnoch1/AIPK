package com.netease.nimlib.biz.c.i;

import android.text.TextUtils;
import com.netease.nimlib.biz.e.j.t;
import com.netease.nimlib.biz.e.j.u;
import com.netease.nimlib.biz.e.j.z;
import com.netease.nimlib.sdk.msg.MessageBuilder;
import com.netease.nimlib.sdk.msg.constant.RevokeType;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.RevokeMsgNotification;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.umeng.analytics.pro.ei;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class j extends com.netease.nimlib.biz.c.i {
    private void b(z zVar) {
        IMMessageImpl iMMessageImplA;
        a(zVar);
        List<com.netease.nimlib.push.packet.b.c> listB = zVar.b();
        ArrayList<RevokeMsgNotification> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        byte bC = zVar.c();
        Iterator<com.netease.nimlib.push.packet.b.c> it = listB.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.push.packet.b.c next = it.next();
            String strC = next.c(10);
            if (TextUtils.isEmpty(MsgDBHelper.queryRevokeMessage(strC))) {
                long jE = next.e(6);
                long jE2 = next.e(14);
                SessionTypeEnum sessionTypeEnumA = a(next);
                IMMessageImpl iMMessageImplQueryMessageByUuid = MsgDBHelper.queryMessageByUuid(strC);
                if (iMMessageImplQueryMessageByUuid == null) {
                    iMMessageImplA = a(next, jE2, sessionTypeEnumA);
                } else {
                    if (MsgDBHelper.deleteMessage(iMMessageImplQueryMessageByUuid) > 0 && com.netease.nimlib.session.j.a((com.netease.nimlib.v2.i.a.a) iMMessageImplQueryMessageByUuid, true)) {
                        hashSet.add(strC);
                    }
                    iMMessageImplA = iMMessageImplQueryMessageByUuid;
                }
                MsgDBHelper.saveRevokeMessage(strC);
                String strC2 = next.c(16);
                if (strC2 == null) {
                    strC2 = next.c(3);
                }
                String str = strC2;
                String strC3 = next.c(4);
                String strC4 = next.c(5);
                int iD = next.d(1);
                Iterator<com.netease.nimlib.push.packet.b.c> it2 = it;
                arrayList.add(new RevokeMsgNotification(iMMessageImplA, strC4, str, strC3, bC, RevokeType.typeOfValue(iD), next.c(22)));
                if (jE > 0) {
                    arrayList2.add(Long.valueOf(jE));
                }
                it = it2;
            }
        }
        a(bC, arrayList2);
        for (RevokeMsgNotification revokeMsgNotification : arrayList) {
            String messageClientId = revokeMsgNotification.getMessage().getMessageClientId();
            a(revokeMsgNotification, !TextUtils.isEmpty(messageClientId) && hashSet.contains(messageClientId));
        }
    }

    private void d(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.biz.d.j.o oVar = (com.netease.nimlib.biz.d.j.o) b(aVar);
            com.netease.nimlib.v2.i.a.a aVarD = oVar != null ? oVar.d() : null;
            if (aVarD != null) {
                MsgDBHelper.saveRevokeMessage(aVarD.getMessageClientId());
                if (MsgDBHelper.deleteMessage(aVarD, oVar.m() ^ true) > 0 && com.netease.nimlib.session.j.a(aVarD, true)) {
                    com.netease.nimlib.session.j.d(aVarD);
                }
                com.netease.nimlib.session.j.e(aVarD);
                com.netease.nimlib.v2.conversation.cache.a.a().a(aVarD, oVar.e());
                if (oVar.e() != null) {
                    com.netease.nimlib.i.c.a(aVarD, oVar.e().c(5), oVar.e().c(3), oVar.e().c(4), com.netease.nimlib.v2.i.a.b.a(RevokeType.typeOfValue(oVar.e().d(1))), null);
                }
            }
        }
        a(aVar, (Object) null);
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof u) {
            d(aVar);
        } else if (aVar instanceof t) {
            a((t) aVar);
        } else if (aVar instanceof z) {
            b((z) aVar);
        }
    }

    protected void a(z zVar) {
        com.netease.nimlib.biz.l.h(zVar.a());
    }

    private void a(t tVar) {
        com.netease.nimlib.push.packet.b.c cVarA = tVar.a();
        String strC = cVarA.c(10);
        if (TextUtils.isEmpty(MsgDBHelper.queryRevokeMessage(strC))) {
            IMMessageImpl iMMessageImplQueryMessageByUuid = MsgDBHelper.queryMessageByUuid(strC);
            long jE = cVarA.e(14);
            SessionTypeEnum sessionTypeEnumA = a(cVarA);
            boolean z = false;
            if (iMMessageImplQueryMessageByUuid == null) {
                iMMessageImplQueryMessageByUuid = a(cVarA, jE, sessionTypeEnumA);
            } else if (MsgDBHelper.deleteMessage(iMMessageImplQueryMessageByUuid) > 0 && com.netease.nimlib.session.j.a((com.netease.nimlib.v2.i.a.a) iMMessageImplQueryMessageByUuid, true)) {
                z = true;
            }
            MsgDBHelper.saveRevokeMessage(strC);
            String strC2 = cVarA.c(5);
            String strC3 = cVarA.c(16);
            if (strC3 == null) {
                strC3 = cVarA.c(3);
            }
            String str = strC3;
            int iD = cVarA.d(1);
            IMMessageImpl iMMessageImpl = iMMessageImplQueryMessageByUuid;
            a(new RevokeMsgNotification(iMMessageImpl, strC2, str, cVarA.c(4), 0, RevokeType.typeOfValue(iD), cVarA.c(22)), z);
            com.netease.nimlib.v2.conversation.cache.a.a().a(iMMessageImplQueryMessageByUuid, cVarA);
        }
    }

    private SessionTypeEnum a(com.netease.nimlib.push.packet.b.c cVar) {
        SessionTypeEnum sessionTypeEnum = SessionTypeEnum.None;
        int iD = cVar.d(1);
        if (iD != 7) {
            if (iD != 8) {
                switch (iD) {
                    case 12:
                        return SessionTypeEnum.SUPER_TEAM;
                    case 13:
                        break;
                    case 14:
                        break;
                    default:
                        return sessionTypeEnum;
                }
            }
            return SessionTypeEnum.Team;
        }
        return SessionTypeEnum.P2P;
    }

    private IMMessageImpl a(com.netease.nimlib.push.packet.b.c cVar, long j, SessionTypeEnum sessionTypeEnum) {
        String strC = cVar.c(2);
        String strC2 = cVar.c(3);
        String strC3 = cVar.c(10);
        String strC4 = cVar.c(11);
        if (!TextUtils.isEmpty(strC) && strC.equals(a())) {
            strC = strC2;
        }
        IMMessageImpl iMMessageImpl = (IMMessageImpl) MessageBuilder.createEmptyMessage(strC, sessionTypeEnum, j);
        iMMessageImpl.setFromAccount(strC2);
        iMMessageImpl.setUuid(strC3);
        try {
            iMMessageImpl.setServerId(Long.parseLong(strC4));
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("RevokeMessageResponseHandler", "createEmptyMessage messageServerId:" + strC4, e);
        }
        return iMMessageImpl;
    }

    private void a(RevokeMsgNotification revokeMsgNotification, boolean z) {
        IMMessage message = revokeMsgNotification.getMessage();
        if (z) {
            com.netease.nimlib.session.j.d(message);
        }
        com.netease.nimlib.l.d.a(revokeMsgNotification, true);
        com.netease.nimlib.session.j.e(message);
        com.netease.nimlib.i.c.a(revokeMsgNotification);
    }

    protected void a(int i, List<Long> list) {
        if (i != 1) {
            return;
        }
        com.netease.nimlib.biz.d.e.a aVar = new com.netease.nimlib.biz.d.e.a();
        aVar.a((byte) 7);
        aVar.b(ei.m);
        aVar.a(list);
        com.netease.nimlib.biz.i.a().a(aVar, com.netease.nimlib.biz.g.a.d);
    }
}
