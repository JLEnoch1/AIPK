package com.netease.nimlib.biz.f;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.biz.f.g;
import com.netease.nimlib.net.a.b.a;
import com.netease.nimlib.o.f;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.AbortableFuture;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.migration.processor.IMsgExportProcessor;
import com.netease.nimlib.sdk.migration.processor.IMsgImportProcessor;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachmentParser;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.DeleteTypeEnum;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.CollectInfo;
import com.netease.nimlib.sdk.msg.model.CollectInfoPage;
import com.netease.nimlib.sdk.msg.model.CustomNotification;
import com.netease.nimlib.sdk.msg.model.GetMessageDirectionEnum;
import com.netease.nimlib.sdk.msg.model.GetMessagesDynamicallyParam;
import com.netease.nimlib.sdk.msg.model.GetMessagesDynamicallyResult;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.LocalAntiSpamResult;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.sdk.msg.model.MessageReceipt;
import com.netease.nimlib.sdk.msg.model.MsgFullKeywordSearchConfig;
import com.netease.nimlib.sdk.msg.model.MsgPinDbOption;
import com.netease.nimlib.sdk.msg.model.MsgPinSyncResponseOptionWrapper;
import com.netease.nimlib.sdk.msg.model.MsgSearchOption;
import com.netease.nimlib.sdk.msg.model.MsgTimingFullKeywordSearchConfig;
import com.netease.nimlib.sdk.msg.model.QueryDirectionEnum;
import com.netease.nimlib.sdk.msg.model.QueryMySessionOption;
import com.netease.nimlib.sdk.msg.model.QueryThreadTalkHistoryOption;
import com.netease.nimlib.sdk.msg.model.QuickCommentOptionWrapper;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.netease.nimlib.sdk.msg.model.RecentSession;
import com.netease.nimlib.sdk.msg.model.RecentSessionList;
import com.netease.nimlib.sdk.msg.model.RoamMsgHasMoreOption;
import com.netease.nimlib.sdk.msg.model.SessionAckInfo;
import com.netease.nimlib.sdk.msg.model.ShowNotificationWhenRevokeFilter;
import com.netease.nimlib.sdk.msg.model.StickTopSessionInfo;
import com.netease.nimlib.sdk.msg.model.ThreadTalkHistory;
import com.netease.nimlib.sdk.search.model.MsgIndexRecord;
import com.netease.nimlib.sdk.team.model.IMMessageFilter;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMLastMessageState;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.a.d;
import com.netease.nimlib.session.u;
import com.netease.nimlib.session.v;
import com.netease.nimlib.session.y;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.team.TeamDBHelper;
import defpackage.ab5;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.i.k implements MsgService {

    /* JADX INFO: renamed from: com.netease.nimlib.biz.f.g$9, reason: invalid class name */
    static /* synthetic */ class AnonymousClass9 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14783a;

        static {
            int[] iArr = new int[y.values().length];
            f14783a = iArr;
            try {
                iArr[y.DYNAMIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14783a[y.REMOTE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14783a[y.LOCAL_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private int a(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i > 100) {
            return 100;
        }
        return i;
    }

    private boolean b(String str, SessionTypeEnum sessionTypeEnum) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        SessionTypeEnum sessionTypeEnum2 = SessionTypeEnum.P2P;
        if (sessionTypeEnum != sessionTypeEnum2 && sessionTypeEnum != SessionTypeEnum.Team) {
            return false;
        }
        if (sessionTypeEnum == sessionTypeEnum2) {
            return true;
        }
        return str.matches("[0-9]+");
    }

    private void c(List<IMMessage> list) {
        Iterator<IMMessage> it = list.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    private void d(List<RecentContact> list) {
        Iterator<RecentContact> it = list.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.session.j.a((com.netease.nimlib.session.q) it.next());
        }
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<CollectInfo> addCollect(int i, String str, String str2, String str3) {
        com.netease.nimlib.biz.d.k.a aVar = new com.netease.nimlib.biz.d.k.a(i, str, str2, str3);
        aVar.a(b());
        com.netease.nimlib.biz.i.a().a(aVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Long> addMsgPin(IMMessage iMMessage, String str) {
        if (!(iMMessage instanceof IMMessageImpl)) {
            b().a(414).o();
            return null;
        }
        if (str == null) {
            str = "";
        }
        com.netease.nimlib.biz.d.k.b bVar = new com.netease.nimlib.biz.d.k.b(iMMessage.getSessionType(), iMMessage.getFromAccount(), com.netease.nimlib.session.g.a(iMMessage, com.netease.nimlib.e.b()), iMMessage.getTime(), iMMessage.getServerId(), iMMessage.getUuid(), str);
        bVar.a(b());
        com.netease.nimlib.biz.i.a().a(bVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> addQuickComment(IMMessage iMMessage, long j, String str) {
        a(iMMessage, j, str, false, false, "", "", null);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<StickTopSessionInfo> addStickTopSession(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        if (sessionTypeEnum == null || sessionTypeEnum == SessionTypeEnum.None || TextUtils.isEmpty(str)) {
            b().a(414).o();
            return null;
        }
        com.netease.nimlib.biz.d.k.d dVar = new com.netease.nimlib.biz.d.k.d(str, sessionTypeEnum, str2);
        dVar.a(b());
        com.netease.nimlib.biz.i.a().a(dVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> cancelUploadAttachment(IMMessage iMMessage) {
        com.netease.nimlib.i.l lVarB = b();
        a.c cVarG = com.netease.nimlib.session.d.a().g(iMMessage.getUuid());
        if (cVarG == null) {
            lVarB.a(-1).o();
            return null;
        }
        com.netease.nimlib.net.a.b.a.a().c(cVarG);
        lVarB.a(200).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public LocalAntiSpamResult checkLocalAntiSpam(String str, String str2) {
        return com.netease.nimlib.b.c.a(str, str2);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void clearAllUnreadCount() {
        List<RecentContact> listQueryAllUnreadRecentContact = MsgDBHelper.queryAllUnreadRecentContact();
        if (listQueryAllUnreadRecentContact == null || listQueryAllUnreadRecentContact.isEmpty()) {
            return;
        }
        ArrayList<com.netease.nimlib.session.q> arrayList = new ArrayList();
        Iterator<RecentContact> it = listQueryAllUnreadRecentContact.iterator();
        while (it.hasNext()) {
            arrayList.add((com.netease.nimlib.session.q) it.next());
        }
        for (com.netease.nimlib.session.q qVar : arrayList) {
            String contactId = qVar.getContactId();
            SessionTypeEnum sessionType = qVar.getSessionType();
            long jA = com.netease.nimlib.c.f().sessionReadAck ? v.a(contactId, sessionType) : -1L;
            MsgDBHelper.setRecentRead(contactId, sessionType.getValue());
            qVar.a(0);
            com.netease.nimlib.session.j.a(qVar);
            v.a(contactId, sessionType, jA, null);
        }
        com.netease.nimlib.i.c.g(arrayList);
        com.netease.nimlib.l.a.a(com.netease.nimlib.l.h.f15367c);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void clearChattingHistory(String str, SessionTypeEnum sessionTypeEnum) {
        clearChattingHistory(str, sessionTypeEnum, true);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> clearMsgDatabase(boolean z) {
        com.netease.nimlib.session.a.d.a().d();
        if (z) {
            c();
        }
        MsgDBHelper.clearAllMessages(z);
        if (z) {
            com.netease.nimlib.i.c.b((com.netease.nimlib.session.q) null);
        }
        b().a(200).o();
        com.netease.nimlib.v2.conversation.cache.a.a().b(false);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void clearServerHistory(String str, boolean z) {
        a(str, SessionTypeEnum.P2P, z, false, (String) null);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> clearUnreadCount(String str, SessionTypeEnum sessionTypeEnum) {
        com.netease.nimlib.i.l lVarB = b();
        if (TextUtils.isEmpty(str)) {
            lVarB.a(414).o();
            return null;
        }
        a(str, sessionTypeEnum, true, true, lVarB);
        com.netease.nimlib.l.a.a(com.netease.nimlib.l.h.MESSAGE);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public RecentContact createEmptyRecentContact(String str, SessionTypeEnum sessionTypeEnum, long j, long j2, boolean z) {
        return a(str, sessionTypeEnum, j, j2, z, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void deleteChattingHistory(IMMessage iMMessage) {
        deleteChattingHistory(iMMessage, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Long> deleteMsgSelf(IMMessage iMMessage, String str) {
        if (!a(b(), iMMessage)) {
            return null;
        }
        a(b(), (com.netease.nimlib.v2.i.a.a) iMMessage, str, false);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> deleteMySession(String[] strArr) {
        com.netease.nimlib.biz.d.j.g gVar = new com.netease.nimlib.biz.d.j.g(strArr);
        gVar.a(b());
        com.netease.nimlib.biz.i.a().a(gVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void deleteRangeHistory(String str, SessionTypeEnum sessionTypeEnum, long j, long j2) {
        long j3;
        long j4;
        if (j == j2) {
            throw new IllegalArgumentException("time set error: startTime equals endTime");
        }
        if (j > j2) {
            j4 = j;
            j3 = j2;
        } else {
            j3 = j;
            j4 = j2;
        }
        MsgDBHelper.deleteRangeHistory(str, sessionTypeEnum, j3, j4);
        com.netease.nimlib.session.j.a(str, sessionTypeEnum);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void deleteRecentContact(RecentContact recentContact) {
        deleteRecentContact(recentContact.getContactId(), recentContact.getSessionType(), DeleteTypeEnum.LOCAL_AND_REMOTE, true);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void deleteRecentContact2(String str, SessionTypeEnum sessionTypeEnum) {
        if (a(str, sessionTypeEnum)) {
            throw new IllegalArgumentException("Invalid param");
        }
        deleteRecentContact(str, sessionTypeEnum, DeleteTypeEnum.LOCAL_AND_REMOTE, true);
        com.netease.nimlib.session.q qVar = new com.netease.nimlib.session.q();
        qVar.a(str);
        qVar.a(sessionTypeEnum);
        com.netease.nimlib.i.c.b(qVar);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void deleteRoamMsgHasMoreTag(String str, SessionTypeEnum sessionTypeEnum) {
        com.netease.nimlib.log.c.b.a.d("MsgServiceRemote", String.format("deleteRoamMsgHasMoreTag, sessionId=%s, sessionType=%s", str, sessionTypeEnum));
        MsgDBHelper.deleteRoamMsgHasMoreTime(str, sessionTypeEnum);
        b().o();
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> deleteRoamingRecentContact(String str, SessionTypeEnum sessionTypeEnum) {
        if (a(str, sessionTypeEnum)) {
            throw new IllegalArgumentException("Invalid param");
        }
        if (sessionTypeEnum == SessionTypeEnum.SUPER_TEAM) {
            return null;
        }
        com.netease.nimlib.biz.d.j.h hVar = new com.netease.nimlib.biz.d.j.h();
        hVar.a(b());
        hVar.a(str, sessionTypeEnum);
        com.netease.nimlib.biz.i.a().a(hVar, com.netease.nimlib.biz.g.a.f14840b);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public AbortableFuture downloadAttachment(IMMessage iMMessage, boolean z) {
        com.netease.nimlib.net.a.a.e eVarB = com.netease.nimlib.session.g.b((IMMessageImpl) iMMessage, z, b());
        if (eVarB == null) {
            return null;
        }
        return new com.netease.nimlib.i.i<com.netease.nimlib.net.a.a.e>(eVarB) { // from class: com.netease.nimlib.biz.f.g.10
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.netease.nimlib.sdk.AbortableFuture
            public boolean abort() {
                if (com.netease.nimlib.biz.b.b.a().b()) {
                    com.netease.nimlib.biz.b.b.a().a((com.netease.nimlib.net.a.a.e) this.f15179c);
                    return false;
                }
                com.netease.nimlib.net.a.a.g.a().b((com.netease.nimlib.net.a.a.e) this.f15179c);
                return false;
            }
        };
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public boolean everBeenDeleted(IMMessage iMMessage) {
        long time = iMMessage.getTime();
        if (time > 0 && com.netease.nimlib.biz.l.E() > time) {
            return true;
        }
        SessionTypeEnum sessionType = iMMessage.getSessionType();
        String sessionId = iMMessage.getSessionId();
        if (time > 0 && sessionType != null && !TextUtils.isEmpty(sessionId) && MsgDBHelper.isRemovedWhileClearingSession(sessionId, sessionType, time)) {
            com.netease.nimlib.log.c.b.a.c("MsgServiceRemote", "deleted by session, sessionId=" + sessionId + ", content=" + iMMessage.getContent());
            return true;
        }
        String uuid = iMMessage.getUuid();
        if (TextUtils.isEmpty(uuid) || !MsgDBHelper.hasDeleteTag(iMMessage.getUuid())) {
            return false;
        }
        com.netease.nimlib.log.c.b.a.c("MsgServiceRemote", "deleted by id, uuid=" + uuid + ", content=" + iMMessage.getContent());
        return true;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public AbortableFuture<Void> exportAllMessage(IMsgExportProcessor iMsgExportProcessor, boolean z) {
        if (iMsgExportProcessor == null) {
            throw new IllegalArgumentException("exportProcessor must not null");
        }
        com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.j.b.a().a(iMsgExportProcessor, lVarB, null, null, z);
        return new com.netease.nimlib.i.i<com.netease.nimlib.i.l>(lVarB) { // from class: com.netease.nimlib.biz.f.g.6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.netease.nimlib.sdk.AbortableFuture
            public boolean abort() {
                com.netease.nimlib.j.b.a().a((com.netease.nimlib.i.l) this.f15179c);
                return false;
            }
        };
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<GetMessagesDynamicallyResult> getMessagesDynamically(GetMessagesDynamicallyParam getMessagesDynamicallyParam) {
        com.netease.nimlib.log.c.b.a.c("MsgServiceRemote", String.format("getMessagesDynamically with %s", getMessagesDynamicallyParam));
        final com.netease.nimlib.i.l lVarB = b();
        if (getMessagesDynamicallyParam == null || !getMessagesDynamicallyParam.isValid()) {
            lVarB.a(414).o();
            return null;
        }
        final com.netease.nimlib.session.a.a aVar = new com.netease.nimlib.session.a.a(getMessagesDynamicallyParam.createStandardizedParam(), false);
        final String strA = aVar.a();
        final SessionTypeEnum sessionTypeEnumB = aVar.b();
        long jC = aVar.c();
        long jD = aVar.d();
        final int iG = aVar.g();
        GetMessageDirectionEnum getMessageDirectionEnumH = aVar.h();
        if (getMessageDirectionEnumH == null) {
            getMessageDirectionEnumH = GetMessageDirectionEnum.FORWARD;
        }
        GetMessageDirectionEnum getMessageDirectionEnum = GetMessageDirectionEnum.BACKWARD;
        if (getMessageDirectionEnumH != getMessageDirectionEnum) {
            jC = jD;
        }
        int i = AnonymousClass9.f14783a[y.a(com.netease.nimlib.push.g.b()).ordinal()];
        if (i != 1) {
            if (i != 2) {
                lVarB.b(new com.netease.nimlib.session.c(false, com.netease.nimlib.session.a.d.a().c(aVar))).o();
                return null;
            }
            com.netease.nimlib.session.a.d.a().a(aVar, lVarB);
            return null;
        }
        if (getMessageDirectionEnumH == getMessageDirectionEnum && jC <= 0) {
            com.netease.nimlib.session.a.d.a().a(aVar, lVarB);
            return null;
        }
        com.netease.nimlib.session.a.e eVarB = com.netease.nimlib.session.a.d.a().b(aVar);
        if (eVarB == null) {
            if (com.netease.nimlib.session.a.d.a().a(aVar)) {
                com.netease.nimlib.session.a.d.a().a(strA, sessionTypeEnumB, new d.a() { // from class: z55
                    @Override // com.netease.nimlib.session.a.d.a
                    public final Object onCallback(Object obj) {
                        return g.a(aVar, lVarB, strA, sessionTypeEnumB, iG, (IMMessage) obj);
                    }
                });
                return null;
            }
            com.netease.nimlib.session.a.d.a().a(aVar, lVarB);
            return null;
        }
        ArrayList<IMMessage> arrayListA = com.netease.nimlib.session.a.d.a().a(aVar, eVarB);
        com.netease.nimlib.session.a.e eVarA = com.netease.nimlib.session.a.e.a(aVar);
        if (com.netease.nimlib.o.f.e(arrayListA) >= iG || eVarB.a(eVarA)) {
            lVarB.b(new com.netease.nimlib.session.c(true, arrayListA)).o();
            return null;
        }
        com.netease.nimlib.session.a.d.a().a(aVar, lVarB);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public int getTotalUnreadCount() {
        return MsgDBHelper.queryUnreadMsgCount();
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public int getUnreadCountBySessionType(SessionTypeEnum sessionTypeEnum) {
        int unreadCount = 0;
        if (sessionTypeEnum == null) {
            com.netease.nimlib.log.c.b.a.e("MsgServiceRemote", "get unread count by session type with null");
            return 0;
        }
        List<RecentContact> listQueryUnreadRecentContactBySessionType = MsgDBHelper.queryUnreadRecentContactBySessionType(sessionTypeEnum);
        if (com.netease.nimlib.o.f.c((Collection) listQueryUnreadRecentContactBySessionType)) {
            return 0;
        }
        Iterator<RecentContact> it = listQueryUnreadRecentContactBySessionType.iterator();
        while (it.hasNext()) {
            unreadCount += it.next().getUnreadCount();
        }
        return unreadCount;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public AbortableFuture<Void> importAllMessage(IMsgImportProcessor iMsgImportProcessor, boolean z) {
        if (iMsgImportProcessor == null) {
            throw new IllegalArgumentException("importProcessor must not null");
        }
        com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.j.b.a().a(lVarB, iMsgImportProcessor, z);
        return new com.netease.nimlib.i.i<com.netease.nimlib.i.l>(lVarB) { // from class: com.netease.nimlib.biz.f.g.7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.netease.nimlib.sdk.AbortableFuture
            public boolean abort() {
                com.netease.nimlib.j.b.a().a((com.netease.nimlib.i.l) this.f15179c);
                return false;
            }
        };
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> importRecentSessions(List<Pair<String, SessionTypeEnum>> list) {
        com.netease.nimlib.i.l lVarB = b();
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Pair<String, SessionTypeEnum> pair : list) {
                if (pair != null && !TextUtils.isEmpty((CharSequence) pair.first)) {
                    com.netease.nimlib.session.q qVar = new com.netease.nimlib.session.q();
                    qVar.a((String) pair.first);
                    qVar.a((SessionTypeEnum) pair.second);
                    arrayList.add(qVar);
                }
            }
            MsgDBHelper.importRecentContactByUnionKey(arrayList);
        }
        lVarB.b((Object) null).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> insertLocalMessage(IMMessage iMMessage, String str) {
        IMMessageImpl iMMessageImplDeepClone = ((IMMessageImpl) iMMessage).deepClone();
        iMMessageImplDeepClone.setFromAccount(str);
        iMMessageImplDeepClone.setDirect(MsgDirectionEnum.In);
        iMMessageImplDeepClone.setStatus(MsgStatusEnum.success);
        return saveMessageToLocal(iMMessageImplDeepClone, true);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public boolean isStickTopSession(String str, SessionTypeEnum sessionTypeEnum) {
        if (TextUtils.isEmpty(str) || sessionTypeEnum == null) {
            return false;
        }
        return MsgDBHelper.isStickTopSession(str, sessionTypeEnum);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void migrateMessages(String str, String str2, boolean z) {
        if (TextUtils.equals(str, str2)) {
            return;
        }
        MsgDBHelper.migrateMessages(com.netease.nimlib.c.b(), str, str2, z);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> pullHistoryById(List<MessageKey> list, boolean z) {
        com.netease.nimlib.biz.d.k.h hVar = new com.netease.nimlib.biz.d.k.h(list, z);
        hVar.a(b());
        com.netease.nimlib.biz.i.a().a(hVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> pullMessageHistory(IMMessage iMMessage, int i, boolean z) {
        return a(iMMessage, 0L, i, QueryDirectionEnum.QUERY_OLD, z, (MsgTypeEnum[]) null, true, (IMMessageFilter) null, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> pullMessageHistoryEx(IMMessage iMMessage, long j, int i, QueryDirectionEnum queryDirectionEnum, boolean z) {
        return a(iMMessage, j, i, queryDirectionEnum, z, (MsgTypeEnum[]) null, true, (IMMessageFilter) null, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> pullMessageHistoryExType(IMMessage iMMessage, long j, int i, QueryDirectionEnum queryDirectionEnum, MsgTypeEnum[] msgTypeEnumArr) {
        return a(iMMessage, j, i, queryDirectionEnum, false, msgTypeEnumArr, true, (IMMessageFilter) null, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> pullMessageHistoryOrderByTime(MsgTimingFullKeywordSearchConfig msgTimingFullKeywordSearchConfig) {
        com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.biz.d.j.n nVarA = com.netease.nimlib.biz.d.j.n.a(msgTimingFullKeywordSearchConfig);
        if (nVarA != null) {
            nVarA.a(lVarB);
            com.netease.nimlib.biz.i.a().a(nVarA);
            return null;
        }
        com.netease.nimlib.log.c.b.a.d("MsgServiceRemote", "pullMessageHistoryOrderByTime failed: " + msgTimingFullKeywordSearchConfig);
        lVarB.a(414).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<CollectInfoPage> queryCollect(int i) {
        a((CollectInfo) null, 0L, i, QueryDirectionEnum.QUERY_OLD, (Integer) null, true);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public IMMessage queryLastMessage(String str, SessionTypeEnum sessionTypeEnum) {
        return MsgDBHelper.queryLatestMessage(str, sessionTypeEnum.getValue());
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> queryMessageList(String str, SessionTypeEnum sessionTypeEnum, long j, int i) {
        return b(MsgDBHelper.queryMessageList(str, sessionTypeEnum.getValue(), j, i));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<IMMessage> queryMessageListByServerIdBlock(List<String> list) {
        ArrayList arrayListC = com.netease.nimlib.o.f.c(MsgDBHelper.queryMsgListByServerId(list), new f.b<IMMessageImpl, IMMessage>() { // from class: com.netease.nimlib.biz.f.g.12
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IMMessage transform(IMMessageImpl iMMessageImpl) {
                return iMMessageImpl;
            }
        });
        c(arrayListC);
        return arrayListC;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> queryMessageListBySubtype(MsgTypeEnum msgTypeEnum, IMMessage iMMessage, int i, int i2) {
        b(MsgDBHelper.queryMessageListBySubtype(msgTypeEnum, iMMessage, i, i2));
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<IMMessage> queryMessageListBySubtypeBlock(MsgTypeEnum msgTypeEnum, IMMessage iMMessage, int i, int i2) {
        return com.netease.nimlib.o.f.c(MsgDBHelper.queryMessageListBySubtype(msgTypeEnum, iMMessage, i, i2), new f.b<IMMessageImpl, IMMessage>() { // from class: com.netease.nimlib.biz.f.g.14
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IMMessage transform(IMMessageImpl iMMessageImpl) {
                return iMMessageImpl;
            }
        });
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> queryMessageListByType(MsgTypeEnum msgTypeEnum, IMMessage iMMessage, int i) {
        return b(MsgDBHelper.queryMessageListByType(msgTypeEnum, iMMessage, i));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> queryMessageListByTypes(List<MsgTypeEnum> list, IMMessage iMMessage, long j, QueryDirectionEnum queryDirectionEnum, int i, boolean z) {
        return b(MsgDBHelper.queryMessageListExWrapper(list, (IMMessageImpl) iMMessage, j, queryDirectionEnum, i, z, false));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> queryMessageListByTypesV2(List<MsgTypeEnum> list, IMMessage iMMessage, long j, QueryDirectionEnum queryDirectionEnum, int i, boolean z) {
        return b(MsgDBHelper.queryMessageListExWrapper(list, (IMMessageImpl) iMMessage, j, queryDirectionEnum, i, z, true));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> queryMessageListByUuid(List<String> list) {
        return b(MsgDBHelper.queryMsgListByUuid(list));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<IMMessage> queryMessageListByUuidBlock(List<String> list) {
        ArrayList arrayListC = com.netease.nimlib.o.f.c(MsgDBHelper.queryMsgListByUuid(list), new f.b<IMMessageImpl, IMMessage>() { // from class: com.netease.nimlib.biz.f.g.11
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IMMessage transform(IMMessageImpl iMMessageImpl) {
                return iMMessageImpl;
            }
        });
        c(arrayListC);
        return arrayListC;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> queryMessageListEx(IMMessage iMMessage, QueryDirectionEnum queryDirectionEnum, int i, boolean z) {
        return b(MsgDBHelper.queryMessageListEx((IMMessageImpl) iMMessage, queryDirectionEnum, i, z));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<IMMessage> queryMessageListExBlock(IMMessage iMMessage, QueryDirectionEnum queryDirectionEnum, int i, boolean z) {
        return com.netease.nimlib.o.f.c(MsgDBHelper.queryMessageListEx((IMMessageImpl) iMMessage, queryDirectionEnum, i, z), new f.b<IMMessageImpl, IMMessage>() { // from class: com.netease.nimlib.biz.f.g.15
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IMMessage transform(IMMessageImpl iMMessageImpl) {
                return iMMessageImpl;
            }
        });
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> queryMessageListExTime(IMMessage iMMessage, long j, QueryDirectionEnum queryDirectionEnum, int i) {
        return b(MsgDBHelper.queryMessageListEx(null, (IMMessageImpl) iMMessage, j, queryDirectionEnum, i, false));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<MsgPinDbOption> queryMsgPinBlock(String str, SessionTypeEnum sessionTypeEnum) {
        return MsgDBHelper.queryMsgPin(str);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<RecentSession> queryMySession(@NonNull String str) {
        com.netease.nimlib.biz.d.j.j jVar = new com.netease.nimlib.biz.d.j.j(str);
        jVar.a(b());
        com.netease.nimlib.biz.i.a().a(jVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<RecentSessionList> queryMySessionList(long j, Long l, Integer num, Integer num2, Integer num3) {
        com.netease.nimlib.biz.d.j.i iVar = new com.netease.nimlib.biz.d.j.i(j, l, num, num2);
        iVar.a(b());
        com.netease.nimlib.biz.i.a().a(iVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<QuickCommentOptionWrapper>> queryQuickComment(List<IMMessage> list) {
        com.netease.nimlib.i.l lVarB = b();
        if (list == null || list.isEmpty()) {
            lVarB.b(new ArrayList()).o();
            return null;
        }
        Iterator<IMMessage> it = list.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof IMMessageImpl)) {
                b().a(414).o();
                return null;
            }
        }
        com.netease.nimlib.biz.d.k.i iVar = new com.netease.nimlib.biz.d.k.i(new ArrayList(list));
        iVar.a(b());
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(iVar) { // from class: com.netease.nimlib.biz.f.g.8
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                super.a(aVar);
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public RecentContact queryRecentContact(String str, SessionTypeEnum sessionTypeEnum) {
        return MsgDBHelper.queryRecentContact(str, sessionTypeEnum);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture queryRecentContacts() {
        com.netease.nimlib.i.l lVarB = b();
        List<RecentContact> listQueryRecentContacts = MsgDBHelper.queryRecentContacts();
        d(listQueryRecentContacts);
        lVarB.b(listQueryRecentContacts).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<RecentContact> queryRecentContactsBlock() {
        List<RecentContact> listQueryRecentContacts = MsgDBHelper.queryRecentContacts();
        d(listQueryRecentContacts);
        return listQueryRecentContacts;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public int queryReplyCountInThreadTalkBlock(IMMessage iMMessage) {
        if (!(iMMessage instanceof IMMessageImpl)) {
            b().a(1000).o();
        }
        return MsgDBHelper.queryReplyCount(iMMessage.isThread() ? iMMessage.getUuid() : iMMessage.getThreadOption().getThreadMsgIdClient(), iMMessage.getSessionId(), iMMessage.getSessionType());
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Long> queryRoamMsgHasMoreTagServerId(String str, SessionTypeEnum sessionTypeEnum) {
        b().b(Long.valueOf(MsgDBHelper.queryRoamMsgHasMoreServerId(str, sessionTypeEnum))).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public long queryRoamMsgHasMoreTagServerIdBlock(String str, SessionTypeEnum sessionTypeEnum) {
        return MsgDBHelper.queryRoamMsgHasMoreServerId(str, sessionTypeEnum);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Long> queryRoamMsgHasMoreTime(String str, SessionTypeEnum sessionTypeEnum) {
        b().b(Long.valueOf(MsgDBHelper.queryRoamMsgHasMoreTime(str, sessionTypeEnum))).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public long queryRoamMsgHasMoreTimeBlock(String str, SessionTypeEnum sessionTypeEnum) {
        return MsgDBHelper.queryRoamMsgHasMoreTime(str, sessionTypeEnum);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<StickTopSessionInfo> queryStickTopSessionBlock() {
        return new ArrayList(MsgDBHelper.queryStickTopSession());
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<ThreadTalkHistory> queryThreadTalkHistory(IMMessage iMMessage, long j, long j2, int i, QueryDirectionEnum queryDirectionEnum, boolean z) {
        if (!(iMMessage instanceof IMMessageImpl)) {
            b().a(1000).o();
            return null;
        }
        com.netease.nimlib.biz.d.k.j jVar = new com.netease.nimlib.biz.d.k.j((IMMessageImpl) iMMessage, j, j2, i, queryDirectionEnum, z, com.netease.nimlib.e.b());
        jVar.a(b());
        com.netease.nimlib.biz.i.a().a(jVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> queryUnreadMessageList(String str, SessionTypeEnum sessionTypeEnum) {
        return a(queryUnreadMessageListBlock(str, sessionTypeEnum));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<IMMessage> queryUnreadMessageListBlock(String str, SessionTypeEnum sessionTypeEnum) {
        if (MsgDBHelper.queryRecentContact(str, sessionTypeEnum) == null) {
            return new ArrayList();
        }
        long jQuerySessionReadTimeTag = MsgDBHelper.querySessionReadTimeTag(str, sessionTypeEnum);
        ArrayList<IMMessageImpl> arrayListQueryUnreadMessages = MsgDBHelper.queryUnreadMessages(str, sessionTypeEnum, jQuerySessionReadTimeTag);
        if (arrayListQueryUnreadMessages.isEmpty()) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList();
        for (IMMessageImpl iMMessageImpl : arrayListQueryUnreadMessages) {
            if (com.netease.nimlib.session.j.a((com.netease.nimlib.v2.i.a.a) iMMessageImpl, false, jQuerySessionReadTimeTag)) {
                arrayList.add(iMMessageImpl);
            }
        }
        return arrayList;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void registerCustomAttachmentParser(MsgAttachmentParser msgAttachmentParser) {
        com.netease.nimlib.session.i.a().a(MsgTypeEnum.custom.getValue(), msgAttachmentParser);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void registerIMMessageFilter(IMMessageFilter iMMessageFilter) {
        com.netease.nimlib.session.j.a(iMMessageFilter);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void registerShouldShowNotificationWhenRevokeFilter(ShowNotificationWhenRevokeFilter showNotificationWhenRevokeFilter) {
        com.netease.nimlib.session.j.a(showNotificationWhenRevokeFilter);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Integer> removeCollect(List<Pair<Long, Long>> list) {
        com.netease.nimlib.biz.d.k.k kVar = new com.netease.nimlib.biz.d.k.k(list);
        kVar.a(b());
        com.netease.nimlib.biz.i.a().a(kVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Long> removeMsgPin(IMMessage iMMessage, String str) {
        if (!(iMMessage instanceof IMMessageImpl)) {
            b().a(414).o();
            return null;
        }
        if (str == null) {
            str = "";
        }
        com.netease.nimlib.biz.d.k.l lVar = new com.netease.nimlib.biz.d.k.l(iMMessage.getSessionType(), iMMessage.getFromAccount(), com.netease.nimlib.session.g.a(iMMessage, com.netease.nimlib.e.b()), iMMessage.getTime(), iMMessage.getServerId(), iMMessage.getUuid(), str);
        lVar.a(b());
        com.netease.nimlib.biz.i.a().a(lVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> removeQuickComment(IMMessage iMMessage, long j, String str) {
        a(iMMessage, j, str, false, false, "", "", (Map<String, Object>) null, com.netease.nimlib.e.b());
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> removeStickTopSession(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        if (sessionTypeEnum == null || sessionTypeEnum == SessionTypeEnum.None || TextUtils.isEmpty(str)) {
            b().a(414).o();
            return null;
        }
        com.netease.nimlib.biz.d.k.n nVar = new com.netease.nimlib.biz.d.k.n(str, sessionTypeEnum, str2);
        nVar.a(b());
        com.netease.nimlib.biz.i.a().a(nVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> replyMessage(IMMessage iMMessage, IMMessage iMMessage2, boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.netease.nimlib.i.l lVarB = b();
        if (!com.netease.nimlib.session.h.a(iMMessage, iMMessage2)) {
            lVarB.a(414).o();
            return null;
        }
        IMMessageImpl iMMessageImpl = (IMMessageImpl) iMMessage;
        iMMessageImpl.setThreadOption(iMMessage2);
        com.netease.nimlib.session.h.a(iMMessageImpl, z, b(), jElapsedRealtime);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> revokeMessage(IMMessage iMMessage) {
        a((com.netease.nimlib.v2.i.a.a) iMMessage, (String) null, (Map<String, Object>) null, true, (String) null, (String) null);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> revokeMessageEx(IMMessage iMMessage, String str, Map<String, Object> map) {
        a((com.netease.nimlib.v2.i.a.a) iMMessage, str, map, true, (String) null, (String) null);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> saveMessageToLocal(IMMessage iMMessage, boolean z) {
        IMMessageImpl iMMessageImpl = (IMMessageImpl) iMMessage;
        if (iMMessageImpl != null) {
            String sessionId = iMMessage.getSessionId();
            SessionTypeEnum sessionType = iMMessageImpl.getSessionType();
            String fromAccount = iMMessageImpl.getFromAccount();
            String strB = com.netease.nimlib.friend.c.b(fromAccount);
            if (TextUtils.isEmpty(strB)) {
                strB = u.c().b(sessionId, sessionType, fromAccount);
            }
            if (TextUtils.isEmpty(strB) && fromAccount != null && !fromAccount.equals(com.netease.nimlib.e.b())) {
                String strA = u.c().a(sessionId, sessionType, fromAccount);
                if (!TextUtils.isEmpty(strA)) {
                    u.c().a(sessionId, sessionType, fromAccount, strA, true);
                }
            }
        }
        MsgDBHelper.saveMessage(iMMessageImpl);
        com.netease.nimlib.i.c.a(com.netease.nimlib.session.j.b((com.netease.nimlib.v2.i.a.a) iMMessageImpl));
        b().a(200).o();
        com.netease.nimlib.v2.conversation.cache.a.a().a(iMMessageImpl, V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL);
        if (!z) {
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(iMMessageImpl);
        com.netease.nimlib.i.c.b(arrayList);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> saveMessageToLocalEx(IMMessage iMMessage, boolean z, long j) {
        if (iMMessage == null) {
            return null;
        }
        IMMessageImpl iMMessageImpl = (IMMessageImpl) iMMessage;
        if (j >= 0) {
            iMMessageImpl.setTime(j);
        }
        String sessionId = iMMessage.getSessionId();
        SessionTypeEnum sessionType = iMMessageImpl.getSessionType();
        String fromAccount = iMMessageImpl.getFromAccount();
        String strB = com.netease.nimlib.friend.c.b(fromAccount);
        if (TextUtils.isEmpty(strB)) {
            strB = u.c().b(sessionId, sessionType, fromAccount);
        }
        if (TextUtils.isEmpty(strB) && fromAccount != null && !fromAccount.equals(com.netease.nimlib.e.b())) {
            String strA = u.c().a(sessionId, sessionType, fromAccount);
            if (!TextUtils.isEmpty(strA)) {
                u.c().a(sessionId, sessionType, fromAccount, strA, true);
            }
        }
        MsgDBHelper.saveMessage(iMMessageImpl);
        com.netease.nimlib.session.q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(iMMessage.getSessionId(), iMMessage.getSessionType());
        if (qVarQueryRecentContact == null) {
            com.netease.nimlib.i.c.a(com.netease.nimlib.session.j.b((com.netease.nimlib.v2.i.a.a) iMMessageImpl));
        } else if (qVarQueryRecentContact.getTime() <= j) {
            com.netease.nimlib.session.q qVarB = com.netease.nimlib.session.j.b((com.netease.nimlib.v2.i.a.a) iMMessageImpl);
            qVarB.a(j);
            com.netease.nimlib.i.c.a(qVarB);
        }
        b().a(200).o();
        com.netease.nimlib.v2.conversation.cache.a.a().a(iMMessageImpl, V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL);
        if (z) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(iMMessageImpl);
            com.netease.nimlib.i.c.b(arrayList);
        }
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> searchAllMessage(MsgSearchOption msgSearchOption) {
        if (msgSearchOption == null) {
            msgSearchOption = new MsgSearchOption();
        }
        return b(MsgDBHelper.searchAllMessage(msgSearchOption));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> searchAllMessageHistory(String str, List<String> list, long j, int i) {
        return b(MsgDBHelper.searchAllMessageHistory(str, list, j, i));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<MsgIndexRecord>> searchAllSession(String str, int i) {
        b().b(searchAllSessionBlock(str, i)).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<MsgIndexRecord> searchAllSessionBlock(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return com.netease.nimlib.search.a.a.a(com.netease.nimlib.search.a.a(str, i), str);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> searchMessage(SessionTypeEnum sessionTypeEnum, String str, MsgSearchOption msgSearchOption) {
        if (msgSearchOption == null) {
            msgSearchOption = new MsgSearchOption();
        }
        return b(MsgDBHelper.searchMessage(sessionTypeEnum, str, msgSearchOption));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> searchMessageHistory(String str, List<String> list, IMMessage iMMessage, int i) {
        return b(MsgDBHelper.searchMessageHistory(str, list, iMMessage, QueryDirectionEnum.QUERY_OLD, i));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<ArrayList<IMMessage>> searchRoamingMsg(String str, long j, long j2, String str2, int i, boolean z) {
        com.netease.nimlib.biz.d.j.p pVar = new com.netease.nimlib.biz.d.j.p(str, j, j2, str2, i, z);
        pVar.a(b());
        com.netease.nimlib.biz.i.a().a(pVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<MsgIndexRecord>> searchSession(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        b().b(searchSessionBlock(str, sessionTypeEnum, str2)).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<MsgIndexRecord> searchSessionBlock(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return com.netease.nimlib.search.a.a.a(com.netease.nimlib.search.a.a(sessionTypeEnum, str2, str, -1), str);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> sendCustomNotification(CustomNotification customNotification) {
        if (TextUtils.isEmpty(customNotification.getSessionId()) || customNotification.getSessionType() == null) {
            throw new IllegalArgumentException("illegal receiver");
        }
        final com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(2, customNotification.getSessionId());
        int i = customNotification.getSessionType() == SessionTypeEnum.P2P ? 100 : customNotification.getSessionType() == SessionTypeEnum.Team ? 101 : customNotification.getSessionType() == SessionTypeEnum.SUPER_TEAM ? 103 : customNotification.getSessionType() == SessionTypeEnum.Ysf ? 102 : 0;
        if (i != 0) {
            cVar.a(1, i);
        }
        cVar.a(5, customNotification.getContent());
        if (!customNotification.isSendToOnlineUserOnly()) {
            cVar.a(7, 1);
        }
        if (!TextUtils.isEmpty(customNotification.getApnsText())) {
            cVar.a(8, customNotification.getApnsText());
        }
        String strA = com.netease.nimlib.session.j.a(customNotification.getPushPayload());
        if (!TextUtils.isEmpty(strA)) {
            cVar.a(9, strA);
        }
        if (customNotification.getConfig() != null) {
            if (!customNotification.getConfig().enablePush) {
                cVar.a(107, 0);
            }
            if (customNotification.getConfig().enablePushNick) {
                cVar.a(110, 1);
            }
            if (!customNotification.getConfig().enableUnreadCount) {
                cVar.a(109, 0);
            }
        }
        if (customNotification.getNIMAntiSpamOption() != null) {
            cVar.a(12, customNotification.getNIMAntiSpamOption().enable ? 1 : 0);
            cVar.a(13, customNotification.getNIMAntiSpamOption().content);
        }
        cVar.a(21, customNotification.getEnv());
        com.netease.nimlib.biz.d.j.d dVar = new com.netease.nimlib.biz.d.j.d(i);
        dVar.a(cVar);
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(dVar, com.netease.nimlib.biz.g.a.f14839a) { // from class: com.netease.nimlib.biz.f.g.3
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                lVarB.a(aVar.r()).o();
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public AbortableFuture<FileAttachment> sendFile(FileAttachment fileAttachment) {
        final a.c cVarA = com.netease.nimlib.session.h.a(fileAttachment, b());
        return new com.netease.nimlib.i.i<FileAttachment>(null) { // from class: com.netease.nimlib.biz.f.g.1
            @Override // com.netease.nimlib.sdk.AbortableFuture
            public boolean abort() {
                com.netease.nimlib.net.a.b.a.a().c(cVarA);
                return false;
            }
        };
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> sendMessage(IMMessage iMMessage, boolean z) {
        com.netease.nimlib.session.h.a((IMMessageImpl) iMMessage, z, b(), SystemClock.elapsedRealtime());
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> sendMessageReceipt(String str, IMMessage iMMessage) {
        a(b(), str, (com.netease.nimlib.v2.i.a.a) iMMessage, false);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void setChattingAccount(String str, SessionTypeEnum sessionTypeEnum) {
        if ("all".equals(str)) {
            com.netease.nimlib.l.a(str);
            com.netease.nimlib.l.a.a(com.netease.nimlib.l.h.f15367c);
            return;
        }
        if (str == null) {
            str = "";
        }
        com.netease.nimlib.l.a(com.netease.nimlib.session.j.a(str, sessionTypeEnum.getValue()));
        if (w.b((CharSequence) str)) {
            clearUnreadCount(str, sessionTypeEnum);
        }
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<MsgPinSyncResponseOptionWrapper> syncMsgPin(SessionTypeEnum sessionTypeEnum, String str, long j) {
        if (sessionTypeEnum == null || sessionTypeEnum == SessionTypeEnum.None || TextUtils.isEmpty(str)) {
            b().a(414).o();
            return null;
        }
        com.netease.nimlib.biz.d.k.f fVar = new com.netease.nimlib.biz.d.k.f(str, sessionTypeEnum, j);
        fVar.a(b());
        com.netease.nimlib.biz.i.a().a(fVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public AbortableFuture<String> transVoiceToText(String str, String str2, long j) {
        return transVoiceToTextEnableForce(str, str2, j, NimNosSceneKeyConstant.NIM_DEFAULT_IM, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public AbortableFuture<String> transVoiceToTextAtScene(String str, String str2, long j, String str3) {
        return transVoiceToTextEnableForce(str, str2, j, str3, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public AbortableFuture<String> transVoiceToTextEnableForce(String str, String str2, final long j, String str3, boolean z) {
        if (str2 == null || !new File(str2).exists()) {
            throw new IllegalArgumentException("Invalid audio path.");
        }
        int iB = com.netease.share.media.b.a(str2) ? com.netease.share.media.b.b(str2) : 16000;
        final com.netease.nimlib.i.l lVarB = b();
        if (!TextUtils.isEmpty(str)) {
            a(str, j, iB, lVarB, false);
            return null;
        }
        final int i = iB;
        com.netease.nimlib.net.a.b.a.a().a(str2, com.netease.nimlib.o.m.b(str2), lVarB, str3, z, new com.netease.nimlib.net.a.b.c() { // from class: com.netease.nimlib.biz.f.g.2
            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, long j2, long j3) {
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, String str4) {
                g.a(str4, j, i, lVarB, false);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, int i2, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str4) {
                lVarB.a(i2).o();
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj) {
                a(obj, 400, null, null);
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<CollectInfo> updateCollect(CollectInfo collectInfo, String str) {
        if (!(collectInfo instanceof com.netease.nimlib.session.a)) {
            b().a(414).o();
        }
        return updateCollect(collectInfo.getId(), collectInfo.getCreateTime(), str);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void updateIMMessage(IMMessage iMMessage) {
        MsgDBHelper.updateMessageLocalExt(iMMessage);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void updateIMMessageStatus(IMMessage iMMessage) {
        MsgDBHelper.updateMessageStatus((IMMessageImpl) iMMessage);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Long> updateMsgPin(IMMessage iMMessage, String str) {
        if (!(iMMessage instanceof IMMessageImpl)) {
            b().a(414).o();
            return null;
        }
        if (str == null) {
            str = "";
        }
        com.netease.nimlib.biz.d.k.p pVar = new com.netease.nimlib.biz.d.k.p(iMMessage.getSessionType(), iMMessage.getFromAccount(), com.netease.nimlib.session.g.a(iMMessage, com.netease.nimlib.e.b()), iMMessage.getTime(), iMMessage.getServerId(), iMMessage.getUuid(), str);
        pVar.a(b());
        com.netease.nimlib.biz.i.a().a(pVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> updateMySession(String str, String str2) {
        com.netease.nimlib.biz.d.b bVar = new com.netease.nimlib.biz.d.b(str, str2);
        bVar.a(b());
        com.netease.nimlib.biz.i.a().a(bVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void updateRecent(RecentContact recentContact) {
        MsgDBHelper.updateRecent(recentContact);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void updateRecentAndNotify(RecentContact recentContact) {
        MsgDBHelper.updateRecent(recentContact);
        com.netease.nimlib.i.c.a((com.netease.nimlib.session.q) recentContact);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void updateRecentByMessage(IMMessage iMMessage, boolean z) {
        com.netease.nimlib.session.q qVarG = com.netease.nimlib.session.j.g((IMMessageImpl) iMMessage);
        if (z) {
            com.netease.nimlib.i.c.a(qVarG);
        }
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void updateRoamMsgHasMoreTag(IMMessage iMMessage) {
        if (iMMessage == null) {
            com.netease.nimlib.log.c.b.a.d("MsgServiceRemote", "updateRoamMsgHasMoreTag error, tag is null");
            return;
        }
        RoamMsgHasMoreOption roamMsgHasMoreOption = new RoamMsgHasMoreOption(iMMessage.getSessionId(), iMMessage.getSessionType(), iMMessage.getTime(), iMMessage.getServerId());
        com.netease.nimlib.log.c.b.a.d("MsgServiceRemote", "updateRoamMsgHasMoreTag, option is " + roamMsgHasMoreOption);
        MsgDBHelper.updateRoamMsgHasMoreTime(roamMsgHasMoreOption);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<StickTopSessionInfo> updateStickTopSession(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        if (sessionTypeEnum == null || sessionTypeEnum == SessionTypeEnum.None || TextUtils.isEmpty(str)) {
            b().a(414).o();
            return null;
        }
        com.netease.nimlib.biz.d.k.q qVar = new com.netease.nimlib.biz.d.k.q(str, sessionTypeEnum, str2);
        qVar.a(b());
        com.netease.nimlib.biz.i.a().a(qVar);
        return null;
    }

    private InvocationFuture<List<IMMessage>> a(IMMessage iMMessage, long j, int i, QueryDirectionEnum queryDirectionEnum, boolean z, MsgTypeEnum[] msgTypeEnumArr, boolean z2, IMMessageFilter iMMessageFilter, boolean z3) {
        if (!(iMMessage instanceof IMMessageImpl)) {
            com.netease.nimlib.log.c.b.a.d("MsgServiceRemote", "cancel pull msg history, anchor is " + iMMessage);
            return null;
        }
        IMMessageImpl iMMessageImpl = (IMMessageImpl) iMMessage;
        if (iMMessageImpl.getSessionType() == SessionTypeEnum.Team || iMMessageImpl.getSessionType() == SessionTypeEnum.SUPER_TEAM) {
            try {
                Long.valueOf(iMMessageImpl.getSessionId());
            } catch (Exception unused) {
                throw new IllegalArgumentException("sessionID cast to long exception, team sessionID must be Long value String");
            }
        }
        if (msgTypeEnumArr != null) {
            for (MsgTypeEnum msgTypeEnum : msgTypeEnumArr) {
                if (msgTypeEnum == MsgTypeEnum.undef) {
                    throw new IllegalArgumentException("typeEnum params of this method have illegal value");
                }
            }
        }
        boolean z4 = queryDirectionEnum != QueryDirectionEnum.QUERY_OLD;
        com.netease.nimlib.biz.d.j.k kVar = new com.netease.nimlib.biz.d.j.k(iMMessageImpl.getSessionId(), iMMessageImpl.getSessionType(), z4 ? iMMessage.getTime() : j, z4 ? j : iMMessage.getTime(), iMMessageImpl.getServerId(), i, z4, z, msgTypeEnumArr, z2, iMMessageFilter, z3);
        kVar.a(b());
        com.netease.nimlib.biz.i.a().a(kVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Long> addQuickComment(IMMessage iMMessage, long j, String str, boolean z, boolean z2, String str2, String str3, Map<String, Object> map) {
        a(iMMessage, j, str, z, z2, str2, str3, map);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void clearChattingHistory(String str, SessionTypeEnum sessionTypeEnum, boolean z) {
        com.netease.nimlib.session.a.d.a().b(str, sessionTypeEnum);
        MsgDBHelper.clearMessage(str, sessionTypeEnum, !z);
        com.netease.nimlib.session.q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(str, sessionTypeEnum);
        if (qVarQueryRecentContact != null) {
            com.netease.nimlib.i.c.a(com.netease.nimlib.session.j.a(str, sessionTypeEnum, qVarQueryRecentContact));
        }
        com.netease.nimlib.v2.conversation.cache.a.a().a(V2NIMConversationIdUtil.conversationId(str, sessionTypeEnum), false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void clearServerHistory(String str, SessionTypeEnum sessionTypeEnum) {
        clearServerHistory(str, sessionTypeEnum, false, null);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public RecentContact createEmptyRecentContact(String str, SessionTypeEnum sessionTypeEnum, long j, long j2, boolean z, boolean z2) {
        return a(str, sessionTypeEnum, j, j2, z, z2);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void deleteChattingHistory(IMMessage iMMessage, boolean z) {
        a(iMMessage, z);
        com.netease.nimlib.v2.conversation.cache.a.a().a((com.netease.nimlib.v2.i.a.a) iMMessage, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> deleteRecentContact(String str, SessionTypeEnum sessionTypeEnum, DeleteTypeEnum deleteTypeEnum, boolean z) {
        if (z) {
            a(str, sessionTypeEnum, false, true, (com.netease.nimlib.i.l) null);
            com.netease.nimlib.l.a.a(com.netease.nimlib.l.h.MESSAGE);
        }
        if (DeleteTypeEnum.deleteLocal(deleteTypeEnum)) {
            MsgDBHelper.deleteRecentContact(str, sessionTypeEnum);
        }
        com.netease.nimlib.i.l lVarB = b();
        if (!DeleteTypeEnum.deleteRemote(deleteTypeEnum)) {
            lVarB.b((Object) null).o();
            return null;
        }
        if (!b(str, sessionTypeEnum)) {
            lVarB.a(414).o();
            return null;
        }
        com.netease.nimlib.biz.d.j.h hVar = new com.netease.nimlib.biz.d.j.h();
        hVar.a(lVarB);
        hVar.a(str, sessionTypeEnum);
        com.netease.nimlib.biz.i.a().a(hVar, com.netease.nimlib.biz.g.a.f14840b);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public int getTotalUnreadCount(boolean z) {
        int unreadCount = 0;
        for (RecentContact recentContact : queryRecentContactsBlock()) {
            if (z == a(recentContact)) {
                unreadCount += recentContact.getUnreadCount();
            }
        }
        return unreadCount;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> pullMessageHistory(IMMessage iMMessage, int i, boolean z, boolean z2) {
        return a(iMMessage, 0L, i, QueryDirectionEnum.QUERY_OLD, z, (MsgTypeEnum[]) null, z2, (IMMessageFilter) null, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> pullMessageHistoryExType(IMMessage iMMessage, long j, int i, QueryDirectionEnum queryDirectionEnum, MsgTypeEnum[] msgTypeEnumArr, boolean z) {
        return a(iMMessage, j, i, queryDirectionEnum, z, msgTypeEnumArr, true, (IMMessageFilter) null, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<CollectInfoPage> queryCollect(CollectInfo collectInfo, long j, int i, QueryDirectionEnum queryDirectionEnum) {
        a(collectInfo, j, i, queryDirectionEnum, (Integer) null, true);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> queryMessageListByType(MsgTypeEnum msgTypeEnum, Long l, int i) {
        com.netease.nimlib.i.l lVarB = b();
        if (i <= 0 && l != null) {
            lVarB.a(414).o();
            return null;
        }
        ArrayList arrayListC = com.netease.nimlib.o.f.c(MsgDBHelper.queryMessageListByType(msgTypeEnum, l, i), new f.b<IMMessageImpl, IMMessage>() { // from class: com.netease.nimlib.biz.f.g.13
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IMMessage transform(IMMessageImpl iMMessageImpl) {
                return iMMessageImpl;
            }
        });
        if (arrayListC == null || arrayListC.size() == 0) {
            lVarB.b((Object) null).o();
        } else {
            c(arrayListC);
            lVarB.b(arrayListC).o();
        }
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Long> removeQuickComment(IMMessage iMMessage, long j, String str, boolean z, boolean z2, String str2, String str3, Map<String, Object> map) {
        a(iMMessage, j, str, z, z2, str2, str3, map, com.netease.nimlib.e.b());
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> revokeMessage(IMMessage iMMessage, String str, Map<String, Object> map, boolean z) {
        a(iMMessage, str, map, z, (String) null, (String) null);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> searchMessageHistory(String str, List<String> list, IMMessage iMMessage, QueryDirectionEnum queryDirectionEnum, int i) {
        return b(MsgDBHelper.searchMessageHistory(str, list, iMMessage, queryDirectionEnum, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Pair b(RecentContact recentContact) {
        if (recentContact == null) {
            return null;
        }
        return new Pair(recentContact.getContactId(), recentContact.getSessionType());
    }

    private void c() {
        List<RecentContact> listQueryRecentContacts = MsgDBHelper.queryRecentContacts();
        if (listQueryRecentContacts.size() == 0) {
            return;
        }
        com.netease.nimlib.biz.d.j.h hVar = new com.netease.nimlib.biz.d.j.h();
        for (RecentContact recentContact : listQueryRecentContacts) {
            if (recentContact.getSessionType() != SessionTypeEnum.SUPER_TEAM && recentContact.getSessionType() != SessionTypeEnum.System) {
                hVar.a(recentContact.getContactId(), recentContact.getSessionType());
            }
        }
        if (hVar.d()) {
            return;
        }
        com.netease.nimlib.biz.i.a().a(hVar, com.netease.nimlib.biz.g.a.f14840b);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void clearServerHistory(String str, SessionTypeEnum sessionTypeEnum, boolean z) {
        a(str, sessionTypeEnum, z, false, (String) null);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Long> deleteMsgSelf(List<IMMessage> list, String str) {
        if (!a(b(), list)) {
            return null;
        }
        a(b(), (List<com.netease.nimlib.v2.i.a.a>) new ArrayList(list), str, true, false);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> pullMessageHistory(MsgFullKeywordSearchConfig msgFullKeywordSearchConfig) {
        com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.biz.d.j.m mVarA = com.netease.nimlib.biz.d.j.m.a(msgFullKeywordSearchConfig);
        if (mVarA == null) {
            com.netease.nimlib.log.c.b.a.d("MsgServiceRemote", "pullMessageHistory failed: " + msgFullKeywordSearchConfig);
            lVarB.a(414).o();
            return null;
        }
        mVarA.a(lVarB);
        com.netease.nimlib.biz.i.a().a(mVarA);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> pullMessageHistoryExType(IMMessage iMMessage, long j, int i, QueryDirectionEnum queryDirectionEnum, MsgTypeEnum[] msgTypeEnumArr, boolean z, boolean z2) {
        return a(iMMessage, j, i, queryDirectionEnum, z, msgTypeEnumArr, z2, (IMMessageFilter) null, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<CollectInfoPage> queryCollect(CollectInfo collectInfo, long j, int i, QueryDirectionEnum queryDirectionEnum, int i2, boolean z) {
        a(collectInfo, j, i, queryDirectionEnum, Integer.valueOf(i2), z);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<RecentContact> queryRecentContactsBlock(int i) {
        List<RecentContact> listQueryRecentContacts = MsgDBHelper.queryRecentContacts(a(i));
        d(listQueryRecentContacts);
        return listQueryRecentContacts;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> revokeMessage(IMMessage iMMessage, String str, Map<String, Object> map, boolean z, String str2) {
        a(iMMessage, str, map, z, str2, (String) null);
        return null;
    }

    private InvocationFuture<List<IMMessage>> b(List<IMMessageImpl> list) {
        return a((List<IMMessage>) com.netease.nimlib.o.f.c(list, new f.b<IMMessageImpl, IMMessage>() { // from class: com.netease.nimlib.biz.f.g.5
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IMMessage transform(IMMessageImpl iMMessageImpl) {
                return iMMessageImpl;
            }
        }));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void clearServerHistory(String str, SessionTypeEnum sessionTypeEnum, boolean z, String str2) {
        a(str, sessionTypeEnum, true, z, str2);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public void deleteChattingHistory(List<IMMessage> list, boolean z) {
        if (a(b(), list)) {
            com.netease.nimlib.session.j.b(new ArrayList(list), z);
            com.netease.nimlib.v2.conversation.cache.a.a().a((List<? extends com.netease.nimlib.v2.i.a.a>) list, false);
        }
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> pullMessageHistoryExType(IMMessage iMMessage, long j, int i, QueryDirectionEnum queryDirectionEnum, MsgTypeEnum[] msgTypeEnumArr, boolean z, boolean z2, IMMessageFilter iMMessageFilter) {
        return a(iMMessage, j, i, queryDirectionEnum, z, msgTypeEnumArr, z2, iMMessageFilter, false);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<Void> revokeMessage(IMMessage iMMessage, String str, Map<String, Object> map, boolean z, String str2, String str3) {
        a(iMMessage, str, map, z, str2, str3);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<CollectInfo> updateCollect(long j, long j2, String str) {
        com.netease.nimlib.biz.d.k.o oVar = new com.netease.nimlib.biz.d.k.o(j, j2, str);
        oVar.a(b());
        com.netease.nimlib.biz.i.a().a(oVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<IMMessage>> pullMessageHistoryExType(IMMessage iMMessage, long j, int i, QueryDirectionEnum queryDirectionEnum, MsgTypeEnum[] msgTypeEnumArr, boolean z, boolean z2, IMMessageFilter iMMessageFilter, boolean z3) {
        return a(iMMessage, j, i, queryDirectionEnum, z, msgTypeEnumArr, z2, iMMessageFilter, z3);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<RecentSessionList> queryMySessionList(QueryMySessionOption queryMySessionOption) {
        if (queryMySessionOption == null) {
            queryMySessionOption = new QueryMySessionOption();
        }
        com.netease.nimlib.biz.d.j.i iVar = new com.netease.nimlib.biz.d.j.i(queryMySessionOption.getMinTimestamp(), Long.valueOf(queryMySessionOption.getMaxTimestamp()), Integer.valueOf(queryMySessionOption.isNeedLastMsg() ? 1 : 0), Integer.valueOf(queryMySessionOption.getLimit()));
        iVar.a(b());
        com.netease.nimlib.biz.i.a().a(iVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<RecentContact>> queryRecentContacts(int i) {
        com.netease.nimlib.i.l lVarB = b();
        List<RecentContact> listQueryRecentContacts = MsgDBHelper.queryRecentContacts(a(i));
        d(listQueryRecentContacts);
        lVarB.b(listQueryRecentContacts).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<RecentContact> queryRecentContactsBlock(RecentContact recentContact, QueryDirectionEnum queryDirectionEnum, int i) {
        List<RecentContact> listQueryRecentContacts = MsgDBHelper.queryRecentContacts(recentContact, queryDirectionEnum, a(i));
        d(listQueryRecentContacts);
        return listQueryRecentContacts;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<SessionAckInfo>> clearUnreadCount(List<Pair<String, SessionTypeEnum>> list) {
        com.netease.nimlib.i.l lVarB = b();
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            lVarB.b(new ArrayList(0)).o();
            return null;
        }
        a(list, lVarB);
        com.netease.nimlib.l.a.a(com.netease.nimlib.l.h.MESSAGE);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<RecentContact> queryRecentContactsBlock(MsgTypeEnum msgTypeEnum) {
        return a((Set<MsgTypeEnum>) com.netease.nimlib.o.f.b(msgTypeEnum));
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<ThreadTalkHistory> queryThreadTalkHistory(MessageKey messageKey, QueryThreadTalkHistoryOption queryThreadTalkHistoryOption) {
        if (messageKey != null && queryThreadTalkHistoryOption != null && messageKey.isValid() && queryThreadTalkHistoryOption.isValid()) {
            com.netease.nimlib.biz.d.k.j jVar = new com.netease.nimlib.biz.d.k.j(messageKey, queryThreadTalkHistoryOption);
            jVar.a(b());
            com.netease.nimlib.biz.i.a().a(jVar);
            return null;
        }
        b().a(414).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public List<RecentContact> queryRecentContactsBlock(Set<MsgTypeEnum> set) {
        return a(set);
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<RecentContact>> queryRecentContacts(RecentContact recentContact, QueryDirectionEnum queryDirectionEnum, int i) {
        com.netease.nimlib.i.l lVarB = b();
        List<RecentContact> listQueryRecentContacts = MsgDBHelper.queryRecentContacts(recentContact, queryDirectionEnum, a(i));
        d(listQueryRecentContacts);
        lVarB.b(listQueryRecentContacts).o();
        return null;
    }

    /* JADX INFO: renamed from: com.netease.nimlib.biz.f.g$4, reason: invalid class name */
    class AnonymousClass4 extends com.netease.nimlib.biz.g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.netease.nimlib.biz.d.j.a f14776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f14777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f14778c;
        final /* synthetic */ com.netease.nimlib.i.l d;
        final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(com.netease.nimlib.biz.d.a aVar, com.netease.nimlib.biz.g.a aVar2, com.netease.nimlib.biz.d.j.a aVar3, ArrayList arrayList, List list, com.netease.nimlib.i.l lVar, int i) {
            super(aVar, aVar2);
            this.f14776a = aVar3;
            this.f14777b = arrayList;
            this.f14778c = list;
            this.d = lVar;
            this.e = i;
        }

        @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
        public void a(com.netease.nimlib.biz.e.a aVar) {
            if (aVar instanceof com.netease.nimlib.biz.e.j.a) {
                List<com.netease.nimlib.push.packet.b.c> listD = this.f14776a.d();
                com.netease.nimlib.biz.e.j.a aVar2 = (com.netease.nimlib.biz.e.j.a) aVar;
                int iR = aVar.r();
                final ArrayList arrayListC = com.netease.nimlib.o.f.c((iR == 200 || iR == 700) ? aVar2.a() : listD, new ab5());
                this.f14777b.addAll(arrayListC);
                com.netease.nimlib.o.f.f(com.netease.nimlib.o.f.d(listD, new f.b() { // from class: com.netease.nimlib.biz.f.p
                    @Override // com.netease.nimlib.o.f.b
                    public final Object transform(Object obj) {
                        return g.AnonymousClass4.a(arrayListC, (com.netease.nimlib.push.packet.b.c) obj);
                    }
                }), new f.b() { // from class: com.netease.nimlib.biz.f.q
                    @Override // com.netease.nimlib.o.f.b
                    public final Object transform(Object obj) {
                        return g.AnonymousClass4.a((com.netease.nimlib.push.packet.b.c) obj);
                    }
                });
            }
            g.this.a((List<Pair<String, SessionTypeEnum>>) this.f14778c, this.d, this.e, (ArrayList<SessionAckInfo>) this.f14777b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean a(ArrayList arrayList, com.netease.nimlib.push.packet.b.c cVar) {
            if (cVar == null) {
                return null;
            }
            com.netease.nimlib.session.w wVarA = com.netease.nimlib.session.w.a(cVar);
            final String sessionId = wVarA.getSessionId();
            final SessionTypeEnum sessionType = wVarA.getSessionType();
            return Boolean.valueOf(!com.netease.nimlib.o.f.b(arrayList, new f.b() { // from class: com.netease.nimlib.biz.f.r
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return g.AnonymousClass4.a(sessionId, sessionType, (SessionAckInfo) obj);
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean a(String str, SessionTypeEnum sessionTypeEnum, SessionAckInfo sessionAckInfo) {
            return Boolean.valueOf(sessionAckInfo != null && str.equals(sessionAckInfo.getSessionId()) && sessionTypeEnum == sessionAckInfo.getSessionType());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean a(com.netease.nimlib.push.packet.b.c cVar) {
            if (cVar == null) {
                return Boolean.TRUE;
            }
            com.netease.nimlib.session.w wVarA = com.netease.nimlib.session.w.a(cVar);
            v.b(wVarA.getSessionId(), wVarA.getSessionType(), wVarA.getTime());
            return Boolean.TRUE;
        }
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<SessionAckInfo>> clearUnreadCount(SessionTypeEnum sessionTypeEnum) {
        com.netease.nimlib.i.l lVarB = b();
        if (sessionTypeEnum == null) {
            lVarB.a(414).o();
            return null;
        }
        ArrayList arrayListB = com.netease.nimlib.o.f.b(MsgDBHelper.queryUnreadRecentContactBySessionType(sessionTypeEnum), true, new f.b() { // from class: y55
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return g.b((RecentContact) obj);
            }
        });
        if (com.netease.nimlib.o.f.c((Collection) arrayListB)) {
            lVarB.b(new ArrayList(0)).o();
            return null;
        }
        a(arrayListB, lVarB);
        com.netease.nimlib.l.a.a(com.netease.nimlib.l.h.MESSAGE);
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<RecentContact>> queryRecentContacts(MsgTypeEnum msgTypeEnum) {
        b().b(a((Set<MsgTypeEnum>) com.netease.nimlib.o.f.b(msgTypeEnum))).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.MsgService
    public InvocationFuture<List<RecentContact>> queryRecentContacts(Set<MsgTypeEnum> set) {
        b().b(a(set)).o();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void a(com.netease.nimlib.session.a.a aVar, com.netease.nimlib.i.l lVar, String str, SessionTypeEnum sessionTypeEnum, int i, IMMessage iMMessage) {
        if (iMMessage == null) {
            com.netease.nimlib.log.c.b.a.c("MsgServiceRemote", "on getLastMessage calllback, lastMessage: null");
            com.netease.nimlib.session.a.d.a().a(aVar, lVar);
            return null;
        }
        com.netease.nimlib.log.c.b.a.c("MsgServiceRemote", String.format("on getLastMessage calllback, lastMessage: (uuid: %s, serverId: %s, time: %s, content: %s)", iMMessage.getUuid(), Long.valueOf(iMMessage.getServerId()), Long.valueOf(iMMessage.getTime()), iMMessage.getContent()));
        ArrayList<IMMessage> arrayListA = com.netease.nimlib.session.a.d.a().a(aVar, com.netease.nimlib.session.a.d.a().c(str, sessionTypeEnum));
        if (com.netease.nimlib.o.f.e(arrayListA) >= i) {
            lVar.b(new com.netease.nimlib.session.c(true, arrayListA)).o();
            return null;
        }
        com.netease.nimlib.session.a.d.a().a(aVar, lVar);
        return null;
    }

    public static void a(com.netease.nimlib.v2.i.a.a aVar, boolean z) {
        if (MsgDBHelper.deleteMessage(aVar, z ^ true) > 0 && com.netease.nimlib.session.j.a(aVar, true)) {
            com.netease.nimlib.session.q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(aVar.getSessionId(), aVar.getConversationTypeV1());
            if (qVarQueryRecentContact == null) {
                return;
            }
            qVarQueryRecentContact.a(Math.max(0, qVarQueryRecentContact.getUnreadCount() - 1));
            MsgDBHelper.saveRecent(qVarQueryRecentContact);
        }
        com.netease.nimlib.session.j.e(aVar);
    }

    public static void a(com.netease.nimlib.i.l lVar, final com.netease.nimlib.v2.i.a.a aVar, final String str, final boolean z) {
        com.netease.nimlib.biz.d.j.f fVar = new com.netease.nimlib.biz.d.j.f(aVar, str, com.netease.nimlib.e.b());
        fVar.a(lVar);
        com.netease.nimlib.biz.g.c cVar = new com.netease.nimlib.biz.g.c(fVar, com.netease.nimlib.biz.g.a.f14840b) { // from class: com.netease.nimlib.biz.f.g.16
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar2) {
                if (aVar2.n()) {
                    g.a(aVar, z);
                    com.netease.nimlib.v2.conversation.cache.a.a().a(aVar, false);
                    if (z) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new com.netease.nimlib.v2.i.b.c(com.netease.nimlib.v2.i.b.i.a(aVar), com.netease.nimlib.o.y.a(), str));
                        com.netease.nimlib.i.c.p(arrayList);
                    }
                }
            }
        };
        fVar.b(z);
        com.netease.nimlib.biz.i.a().a(cVar);
    }

    public static void a(com.netease.nimlib.i.l lVar, final List<com.netease.nimlib.v2.i.a.a> list, final String str, final boolean z, final boolean z2) {
        List<com.netease.nimlib.v2.i.a.a> arrayList = new ArrayList<>();
        if (z2) {
            for (com.netease.nimlib.v2.i.a.a aVar : list) {
                if (aVar.getServerIdV1() != 0) {
                    arrayList.add(aVar);
                }
            }
            if (arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (com.netease.nimlib.v2.i.a.a aVar2 : list) {
                    list.add(aVar2);
                    arrayList2.add(new com.netease.nimlib.v2.i.b.c(com.netease.nimlib.v2.i.b.i.a(aVar2), com.netease.nimlib.o.y.a(), str));
                }
                com.netease.nimlib.session.j.b(list, false);
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS).o();
                com.netease.nimlib.v2.conversation.cache.a.a().a((List<? extends com.netease.nimlib.v2.i.a.a>) list, false);
                com.netease.nimlib.i.c.p(arrayList2);
                return;
            }
        } else {
            arrayList = list;
        }
        com.netease.nimlib.biz.d.j.e eVar = new com.netease.nimlib.biz.d.j.e(arrayList, str, com.netease.nimlib.e.b());
        eVar.a(lVar);
        com.netease.nimlib.biz.g.c cVar = new com.netease.nimlib.biz.g.c(eVar, com.netease.nimlib.biz.g.a.f14840b) { // from class: com.netease.nimlib.biz.f.g.17
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar3) {
                if (aVar3.n()) {
                    com.netease.nimlib.session.j.b((List<com.netease.nimlib.v2.i.a.a>) list, z);
                    com.netease.nimlib.v2.conversation.cache.a.a().a(list, false);
                    if (z2) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(new com.netease.nimlib.v2.i.b.c(com.netease.nimlib.v2.i.b.i.a((com.netease.nimlib.v2.i.a.a) it.next()), com.netease.nimlib.o.y.a(), str));
                        }
                        com.netease.nimlib.i.c.p(arrayList3);
                    }
                }
            }
        };
        eVar.b(z2);
        com.netease.nimlib.biz.i.a().a(cVar);
    }

    private boolean a(String str, SessionTypeEnum sessionTypeEnum) {
        return !TextUtils.isEmpty(str) && (sessionTypeEnum == SessionTypeEnum.Team || sessionTypeEnum == SessionTypeEnum.SUPER_TEAM) && !str.matches("[0-9]+");
    }

    public static void a(String str, long j, int i, com.netease.nimlib.i.l lVar, boolean z) {
        a(str, j, String.valueOf(i), lVar, z);
    }

    public static void a(String str, long j, String str2, com.netease.nimlib.i.l lVar, boolean z) {
        com.netease.nimlib.biz.d.d.o oVar = new com.netease.nimlib.biz.d.d.o();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(0, "AAC");
        cVar.a(1, str2);
        cVar.a(2, str);
        cVar.a(3, j);
        oVar.a(cVar);
        oVar.a(lVar);
        oVar.b(z);
        com.netease.nimlib.biz.i.a().a(oVar);
    }

    private boolean a(RecentContact recentContact) {
        if (recentContact.getSessionType() == SessionTypeEnum.P2P) {
            return com.netease.nimlib.user.c.c(recentContact.getContactId());
        }
        if (recentContact.getSessionType() == SessionTypeEnum.Team) {
            return !com.netease.nimlib.team.a.a(TeamDBHelper.getMemberBits(recentContact.getContactId()));
        }
        if (recentContact.getSessionType() == SessionTypeEnum.SUPER_TEAM) {
            return !com.netease.nimlib.team.a.a(SuperTeamDBHelper.getMemberBits(recentContact.getContactId()));
        }
        return true;
    }

    public static void a(com.netease.nimlib.i.l lVar, String str, com.netease.nimlib.v2.i.a.a aVar, boolean z) {
        if (aVar != null && aVar.getConversationTypeV1() == SessionTypeEnum.P2P && aVar.getDirect() == MsgDirectionEnum.In) {
            long createTime = aVar.getCreateTime();
            String messageClientId = aVar.getMessageClientId();
            if (createTime > 0 && com.netease.nimlib.session.e.b().a(new MessageReceipt(str, createTime))) {
                com.netease.nimlib.biz.d.j.q qVar = new com.netease.nimlib.biz.d.j.q(str, messageClientId, createTime);
                qVar.a(lVar);
                qVar.b(z);
                com.netease.nimlib.biz.i.a().a(qVar, com.netease.nimlib.biz.g.a.f14840b);
                return;
            }
            lVar.b((Object) null).o();
            return;
        }
        lVar.a((Throwable) new IllegalArgumentException("input message is illegal")).o();
    }

    private void a(@NonNull List<Pair<String, SessionTypeEnum>> list, com.netease.nimlib.i.l lVar) {
        SessionTypeEnum sessionTypeEnum;
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        for (Pair<String, SessionTypeEnum> pair : list) {
            if (pair != null) {
                String str = (String) pair.first;
                if (!TextUtils.isEmpty(str) && (sessionTypeEnum = (SessionTypeEnum) pair.second) != null) {
                    com.netease.nimlib.session.q qVarA = a(str, sessionTypeEnum, false, false, (com.netease.nimlib.i.l) null);
                    if (qVarA != null) {
                        arrayList.add(qVarA);
                    }
                    if (com.netease.nimlib.c.f().sessionReadAck) {
                        long jA = v.a(str, sessionTypeEnum);
                        if (jA > 0 && v.c(str, sessionTypeEnum, jA)) {
                            arrayList2.add(pair);
                        }
                    }
                }
            }
        }
        a(arrayList2, lVar, 0, new ArrayList<>());
        if (com.netease.nimlib.o.f.d((Collection) arrayList)) {
            com.netease.nimlib.i.c.g(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Pair<String, SessionTypeEnum>> list, com.netease.nimlib.i.l lVar, int i, @NonNull ArrayList<SessionAckInfo> arrayList) {
        int iMin = Math.min(i + 50, list.size());
        if (iMin <= i) {
            lVar.b(arrayList).o();
        } else {
            com.netease.nimlib.biz.d.j.a aVar = new com.netease.nimlib.biz.d.j.a(list.subList(i, iMin));
            com.netease.nimlib.biz.i.a().a(new AnonymousClass4(aVar, new com.netease.nimlib.biz.g.a(1, 10), aVar, arrayList, list, lVar, iMin));
        }
    }

    @Nullable
    private com.netease.nimlib.session.q a(@Nullable String str, @Nullable SessionTypeEnum sessionTypeEnum, boolean z, boolean z2, @Nullable com.netease.nimlib.i.l lVar) {
        com.netease.nimlib.session.q qVar = null;
        if (!w.a((CharSequence) str) && sessionTypeEnum != null) {
            long jA = com.netease.nimlib.c.f().sessionReadAck ? v.a(str, sessionTypeEnum) : -1L;
            com.netease.nimlib.session.q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(str, sessionTypeEnum);
            if (qVarQueryRecentContact != null && qVarQueryRecentContact.getUnreadCount() > 0) {
                MsgDBHelper.setRecentRead(str, sessionTypeEnum.getValue());
                qVarQueryRecentContact.a(0);
                com.netease.nimlib.session.j.a(qVarQueryRecentContact);
                if (z) {
                    com.netease.nimlib.i.c.a(qVarQueryRecentContact);
                }
                qVar = qVarQueryRecentContact;
            }
            if (z2) {
                v.a(str, sessionTypeEnum, jA, lVar);
            }
        }
        return qVar;
    }

    private InvocationFuture<List<IMMessage>> a(List<IMMessage> list) {
        com.netease.nimlib.i.l lVarB = b();
        c(list);
        lVarB.b(list).o();
        return null;
    }

    private void a(IMMessage iMMessage) {
        String uuid = iMMessage.getUuid();
        if (iMMessage.getStatus() == MsgStatusEnum.fail) {
            if (com.netease.nimlib.session.d.a().c(uuid)) {
                iMMessage.setStatus(MsgStatusEnum.sending);
            }
            if (com.netease.nimlib.session.d.a().h(uuid)) {
                iMMessage.setAttachStatus(AttachStatusEnum.transferring);
                return;
            }
            return;
        }
        if (com.netease.nimlib.session.d.a().f(uuid)) {
            iMMessage.setAttachStatus(AttachStatusEnum.transferring);
        }
    }

    private void a(com.netease.nimlib.v2.i.a.a aVar, String str, Map<String, Object> map, boolean z, String str2, String str3) {
        a(b(), aVar, str, com.netease.nimlib.session.j.a(map), z, str2, str3, "", false);
    }

    public static void a(com.netease.nimlib.i.l lVar, com.netease.nimlib.v2.i.a.a aVar, String str, String str2, boolean z, String str3, String str4, String str5, boolean z2) {
        String str6;
        com.netease.nimlib.biz.d.j.o oVar;
        String strB = com.netease.nimlib.e.b();
        if (aVar != null && aVar.getServerIdV1() != 0) {
            if (!TextUtils.equals(aVar.getSenderId(), strB)) {
                if (a(aVar)) {
                    oVar = new com.netease.nimlib.biz.d.j.o(aVar, strB, str, str2, z, str3, str4, str5, z2);
                } else {
                    com.netease.nimlib.log.c.b.a.d("MsgServiceRemote", "from account = " + aVar.getSenderId() + " , self account = " + strB + ", session type = " + aVar.getConversationTypeV1());
                    lVar.a(com.netease.nimlib.v2.f.b(z2)).o();
                    return;
                }
            } else {
                oVar = new com.netease.nimlib.biz.d.j.o(aVar, null, str, str2, z, str3, str4, str5, z2);
            }
            oVar.a(lVar);
            oVar.b(z2);
            com.netease.nimlib.biz.i.a().a(oVar);
            return;
        }
        if (aVar == null) {
            str6 = " msg == null";
        } else {
            str6 = "serverId = " + aVar.getSenderId() + " , sessionId = " + aVar.getSessionId() + " , self account = " + strB;
        }
        com.netease.nimlib.log.c.b.a.d("MsgServiceRemote", str6);
        lVar.a(com.netease.nimlib.v2.f.b(z2)).o();
    }

    public static boolean a(com.netease.nimlib.v2.i.a.a aVar) {
        return aVar.getConversationTypeV1() == SessionTypeEnum.Team || aVar.getConversationTypeV1() == SessionTypeEnum.SUPER_TEAM;
    }

    private RecentContact a(String str, SessionTypeEnum sessionTypeEnum, long j, long j2, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str) || sessionTypeEnum == null || j2 <= 0) {
            return null;
        }
        com.netease.nimlib.session.q qVar = new com.netease.nimlib.session.q();
        qVar.a(str);
        qVar.a(sessionTypeEnum);
        qVar.setTag(j);
        qVar.a(j2);
        qVar.setMsgStatus(MsgStatusEnum.success);
        if (z2) {
            qVar.setLastMsg(MsgDBHelper.queryLatestMessage(str, sessionTypeEnum.getValue()));
        }
        if (z && MsgDBHelper.queryRecentContact(str, sessionTypeEnum) == null) {
            MsgDBHelper.saveRecent(qVar);
            com.netease.nimlib.i.c.a(qVar);
        }
        return qVar;
    }

    private void a(String str, SessionTypeEnum sessionTypeEnum, boolean z, boolean z2, String str2) {
        com.netease.nimlib.session.a.d.a().b(str, sessionTypeEnum);
        MsgDBHelper.clearMessage(str, sessionTypeEnum, false);
        com.netease.nimlib.session.q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(str, sessionTypeEnum);
        if (qVarQueryRecentContact != null) {
            com.netease.nimlib.i.c.a(com.netease.nimlib.session.j.a(str, sessionTypeEnum, qVarQueryRecentContact));
        }
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.j.c(str, sessionTypeEnum, z, z2, str2)));
    }

    private List<RecentContact> a(Set<MsgTypeEnum> set) {
        List<RecentContact> listQueryRecentContactsBlock = queryRecentContactsBlock();
        if (com.netease.nimlib.o.f.c((Collection) listQueryRecentContactsBlock) || com.netease.nimlib.o.f.c((Collection) set)) {
            return listQueryRecentContactsBlock;
        }
        ArrayList arrayList = new ArrayList(listQueryRecentContactsBlock.size());
        for (RecentContact recentContact : listQueryRecentContactsBlock) {
            if (recentContact instanceof com.netease.nimlib.session.q) {
                com.netease.nimlib.session.q qVarA = a((com.netease.nimlib.session.q) recentContact, set);
                if (qVarA != null) {
                    recentContact = qVarA;
                }
                arrayList.add(recentContact);
            }
        }
        return arrayList;
    }

    private com.netease.nimlib.session.q a(com.netease.nimlib.session.q qVar, Set<MsgTypeEnum> set) {
        if (qVar == null || com.netease.nimlib.o.f.c((Collection) set)) {
            return qVar;
        }
        String contactId = qVar.getContactId();
        SessionTypeEnum sessionType = qVar.getSessionType();
        MsgTypeEnum msgType = qVar.getMsgType();
        if (TextUtils.isEmpty(contactId) || sessionType == null) {
            return null;
        }
        if (msgType == null || !set.contains(msgType)) {
            return qVar;
        }
        IMMessage iMMessageQueryLatestMessageFilterMsgType = MsgDBHelper.queryLatestMessageFilterMsgType(contactId, sessionType.getValue(), com.netease.nimlib.o.f.c(set, new f.b() { // from class: w55
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return Integer.valueOf(((MsgTypeEnum) obj).getValue());
            }
        }));
        if (iMMessageQueryLatestMessageFilterMsgType == null) {
            qVar.b("");
            qVar.c("");
            qVar.b(MsgTypeEnum.text.getValue());
            qVar.setMsgStatus(MsgStatusEnum.success);
            qVar.d("");
            return qVar;
        }
        com.netease.nimlib.session.q qVarH = com.netease.nimlib.session.j.h(iMMessageQueryLatestMessageFilterMsgType);
        qVarH.a(qVar.getUnreadCount());
        qVarH.setTag(qVar.getTag());
        qVarH.f(qVar.c());
        return qVarH;
    }

    private void a(IMMessage iMMessage, long j, String str, boolean z, boolean z2, String str2, String str3, Map<String, Object> map) {
        if (!(iMMessage instanceof IMMessageImpl)) {
            b().a(414).o();
            return;
        }
        com.netease.nimlib.biz.d.k.c cVar = new com.netease.nimlib.biz.d.k.c(iMMessage, j, str, z, z2, str2, str3, map, com.netease.nimlib.e.b());
        cVar.a(b());
        com.netease.nimlib.biz.i.a().a(cVar);
    }

    private void a(IMMessage iMMessage, long j, String str, boolean z, boolean z2, String str2, String str3, Map<String, Object> map, String str4) {
        if (!(iMMessage instanceof IMMessageImpl)) {
            b().a(414).o();
            return;
        }
        com.netease.nimlib.biz.d.k.m mVar = new com.netease.nimlib.biz.d.k.m(iMMessage, j, str, z, z2, str2, str3, map, str4);
        mVar.a(b());
        com.netease.nimlib.biz.i.a().a(mVar);
    }

    private void a(CollectInfo collectInfo, long j, int i, QueryDirectionEnum queryDirectionEnum, Integer num, boolean z) {
        com.netease.nimlib.biz.d.k.g gVar;
        boolean z2 = queryDirectionEnum != QueryDirectionEnum.QUERY_OLD;
        if (collectInfo == null) {
            gVar = new com.netease.nimlib.biz.d.k.g(null, null, null, i, z2, num, z);
        } else {
            Long lValueOf = Long.valueOf(z2 ? collectInfo.getCreateTime() : j);
            if (!z2) {
                j = collectInfo.getCreateTime();
            }
            gVar = new com.netease.nimlib.biz.d.k.g(lValueOf, Long.valueOf(j), Long.valueOf(collectInfo.getId()), i, z2, num, z);
        }
        gVar.a(b());
        com.netease.nimlib.biz.i.a().a(gVar);
    }

    public static boolean a(com.netease.nimlib.i.l lVar, IMMessage iMMessage) {
        if (iMMessage instanceof IMMessageImpl) {
            return true;
        }
        lVar.a(414, "Message is not IMMessageImpl: " + iMMessage);
        return false;
    }

    public static boolean a(com.netease.nimlib.i.l lVar, List<IMMessage> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<IMMessage> it = list.iterator();
            while (it.hasNext()) {
                if (!a(lVar, it.next())) {
                    return false;
                }
            }
            return true;
        }
        lVar.a(414, "List<IMMessage> msgList is empty: " + list);
        return false;
    }
}
