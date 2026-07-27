package com.netease.nimlib.biz.c.i;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.CustomMessageConfig;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.team.model.IMMessageFilter;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.biz.c.i {

    public static abstract class a {
        public abstract void a(int i, @Nullable ArrayList<IMMessageImpl> arrayList, boolean z, Throwable th);

        public void a(@Nullable ArrayList<IMMessageImpl> arrayList) {
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(final com.netease.nimlib.biz.e.a aVar) {
        final com.netease.nimlib.biz.d.j.k kVar = (com.netease.nimlib.biz.d.j.k) b(aVar);
        a(aVar, kVar, new a() { // from class: com.netease.nimlib.biz.c.i.b.1
            @Override // com.netease.nimlib.biz.c.i.b.a
            public void a(@Nullable ArrayList<IMMessageImpl> arrayList) {
                super.a(arrayList);
                b.this.a(aVar, arrayList);
            }

            @Override // com.netease.nimlib.biz.c.i.b.a
            public void a(int i, @Nullable ArrayList<IMMessageImpl> arrayList, boolean z, Throwable th) {
                com.netease.nimlib.biz.d.j.k kVar2 = kVar;
                if (kVar2 != null && !kVar2.d() && com.netease.nimlib.o.f.d((Collection) arrayList)) {
                    ArrayList<IMMessageImpl> arrayList2 = new ArrayList<>(arrayList);
                    Collections.reverse(arrayList2);
                    arrayList = arrayList2;
                }
                com.netease.nimlib.session.a.d.a().a(kVar, (com.netease.nimlib.session.a.a) null, arrayList, (com.netease.nimlib.i.l) null);
            }
        }, a());
    }

    public static void a(@NonNull com.netease.nimlib.biz.e.a aVar, @Nullable com.netease.nimlib.biz.d.j.k kVar, @Nullable a aVar2, String str) {
        boolean zSaveMessages;
        int iB = 0;
        if (!aVar.n() || kVar == null) {
            if (aVar2 != null) {
                aVar2.a(null);
                aVar2.a(aVar.r(), null, false, null);
                return;
            }
            return;
        }
        List<com.netease.nimlib.push.packet.b.c> listA = ((com.netease.nimlib.biz.e.j.n) aVar).a();
        ArrayList<IMMessageImpl> arrayList = new ArrayList<>(listA.size());
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet(listA.size());
        Iterator<com.netease.nimlib.push.packet.b.c> it = listA.iterator();
        while (true) {
            zSaveMessages = true;
            if (!it.hasNext()) {
                break;
            }
            com.netease.nimlib.push.packet.b.c next = it.next();
            if (!hashSet.contains(next.c(11))) {
                IMMessageImpl iMMessageImplA = com.netease.nimlib.session.g.a(next, false, false, str);
                IMMessageFilter iMMessageFilterH = kVar.h();
                if (iMMessageImplA != null && (iMMessageFilterH == null || !iMMessageFilterH.shouldIgnore(iMMessageImplA))) {
                    arrayList.add(iMMessageImplA);
                    hashSet.add(iMMessageImplA.getUuid());
                    if (kVar.e() && MsgDBHelper.queryMessageIdByUuid(iMMessageImplA.getUuid()) == 0) {
                        arrayList2.add(iMMessageImplA);
                    } else if (kVar.e()) {
                        iMMessageImplA.setStatus(MsgStatusEnum.statusOfValue(MsgDBHelper.queryStatus(iMMessageImplA.getUuid(), false)));
                        if (iMMessageImplA.getAttachment() instanceof FileAttachment) {
                            iMMessageImplA.setAttachStatus(AttachStatusEnum.statusOfValue(MsgDBHelper.queryStatus(iMMessageImplA.getUuid(), true)));
                        }
                    }
                }
            }
        }
        com.netease.nimlib.session.g.b(arrayList);
        if (com.netease.nimlib.o.f.c((Collection) arrayList)) {
            com.netease.nimlib.log.c.b.a.d("CloudMsgHistoryResponseHandler", "empty result");
        } else {
            IMMessageImpl iMMessageImpl = arrayList.get(0);
            String uuid = iMMessageImpl == null ? "" : iMMessageImpl.getUuid();
            IMMessageImpl iMMessageImpl2 = arrayList.get(arrayList.size() - 1);
            com.netease.nimlib.log.c.b.a.d("CloudMsgHistoryResponseHandler", String.format("first msg is %s; last msg is %s", uuid, iMMessageImpl2 != null ? iMMessageImpl2.getUuid() : ""));
        }
        if (aVar2 != null) {
            aVar2.a(arrayList);
        }
        if (arrayList2.size() > 0) {
            List<IMMessageImpl> listA2 = com.netease.nimlib.session.j.a(arrayList2, kVar.g());
            if (!listA2.isEmpty()) {
                IMMessageImpl iMMessageImpl3 = listA2.get(0);
                String sessionId = iMMessageImpl3.getSessionId();
                SessionTypeEnum sessionType = iMMessageImpl3.getSessionType();
                com.netease.nimlib.session.q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(sessionId, sessionType);
                int unreadCount = qVarQueryRecentContact == null ? 0 : qVarQueryRecentContact.getUnreadCount();
                if (kVar.n()) {
                    iB = v.b(sessionId, sessionType) - unreadCount;
                } else {
                    for (IMMessageImpl iMMessageImpl4 : listA2) {
                        CustomMessageConfig config = iMMessageImpl4.getConfig();
                        if (config == null) {
                            config = new CustomMessageConfig();
                        }
                        config.enableUnreadCount = false;
                        iMMessageImpl4.setConfig(config);
                    }
                }
                zSaveMessages = MsgDBHelper.saveMessages(listA2);
                com.netease.nimlib.i.c.a(com.netease.nimlib.session.j.a((IMMessage) iMMessageImpl3, iB));
                com.netease.nimlib.v2.conversation.cache.a.a().b(V2NIMConversationIdUtil.conversationId(sessionId, sessionType));
            }
        }
        if (aVar2 != null) {
            aVar2.a(aVar.r(), arrayList, zSaveMessages, null);
        }
    }
}
