package com.netease.nimlib.session;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.sdk.ModeCode;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.attachment.ImageAttachment;
import com.netease.nimlib.sdk.msg.attachment.VideoAttachment;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.CustomMessageConfig;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.MemberPushOption;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.sdk.msg.model.MessageRobotInfo;
import com.netease.nimlib.sdk.msg.model.MsgThreadOption;
import com.netease.nimlib.sdk.msg.model.NIMAntiSpamOption;
import com.netease.nimlib.sdk.robot.model.RobotAttachment;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: Access modifiers changed from: protected */
    public static class a {
        protected a() {
        }

        public void a(IMMessageImpl iMMessageImpl, AttachStatusEnum attachStatusEnum) {
            com.netease.nimlib.i.c.a(iMMessageImpl);
        }

        public void a(IMMessageImpl iMMessageImpl, long j, long j2) {
            com.netease.nimlib.i.c.a(iMMessageImpl.getUuid(), j, j2);
        }
    }

    private static void b(com.netease.nimlib.push.packet.b.c cVar, IMMessageImpl iMMessageImpl) {
        NIMAntiSpamOption nIMAntiSpamOption = new NIMAntiSpamOption();
        boolean z = true;
        if (cVar.g(25)) {
            nIMAntiSpamOption.enable = cVar.d(25) == 1;
            z = true;
        }
        if (cVar.g(22)) {
            nIMAntiSpamOption.content = cVar.c(22);
            z = true;
        }
        if (cVar.g(23)) {
            nIMAntiSpamOption.antiSpamConfigId = cVar.c(23);
        } else {
            z = z;
        }
        if (z) {
            iMMessageImpl.setNIMAntiSpamOption(nIMAntiSpamOption);
        }
    }

    private static void c(com.netease.nimlib.push.packet.b.c cVar, IMMessageImpl iMMessageImpl) {
        MemberPushOption memberPushOption = new MemberPushOption();
        boolean z = true;
        if (cVar.g(20)) {
            memberPushOption.setForcePush(cVar.d(20) == 1);
            z = true;
        }
        if (cVar.g(19)) {
            memberPushOption.setForcePushContent(cVar.c(19));
            z = true;
        }
        if (cVar.g(18)) {
            String strC = cVar.c(18);
            if (strC.equals("#%@all@%#")) {
                memberPushOption.setForcePushList(null);
            } else {
                memberPushOption.setForcePushList(j.a(strC));
            }
        } else {
            z = z;
        }
        if (z) {
            iMMessageImpl.setMemberPushOption(memberPushOption);
        }
    }

    private static void d(com.netease.nimlib.push.packet.b.c cVar, IMMessageImpl iMMessageImpl) {
        if (cVar.c(37) == null) {
            return;
        }
        MsgThreadOption msgThreadOption = new MsgThreadOption();
        msgThreadOption.setReplyMsgFromAccount(cVar.c(29));
        msgThreadOption.setReplyMsgToAccount(cVar.c(30));
        msgThreadOption.setReplyMsgTime(cVar.e(31));
        msgThreadOption.setReplyMsgIdServer(cVar.e(32));
        msgThreadOption.setReplyMsgIdClient(cVar.c(33));
        msgThreadOption.setThreadMsgFromAccount(cVar.c(34));
        msgThreadOption.setThreadMsgToAccount(cVar.c(35));
        msgThreadOption.setThreadMsgTime(cVar.e(36));
        msgThreadOption.setThreadMsgIdServer(cVar.e(37));
        msgThreadOption.setThreadMsgIdClient(cVar.c(38));
        iMMessageImpl.setThreadOption(msgThreadOption);
    }

    public static IMMessageImpl a(com.netease.nimlib.biz.e.j.ac acVar, String str) {
        IMMessageImpl iMMessageImplQueryMessageByUuid;
        long jQ = acVar.j() != null ? acVar.j().q() : 0L;
        int iS = acVar.s();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.netease.nimlib.push.packet.b.c cVarA = acVar.a();
        boolean zEquals = Objects.equals(cVarA.c(2), str);
        IMMessageImpl iMMessageImplA = a(cVarA, false, !zEquals, str);
        if (iMMessageImplA == null) {
            return null;
        }
        com.netease.nimlib.session.a.d.a().a((com.netease.nimlib.v2.i.a.a) iMMessageImplA);
        if (zEquals && (iMMessageImplQueryMessageByUuid = MsgDBHelper.queryMessageByUuid(iMMessageImplA.getUuid())) != null) {
            MsgStatusEnum msgStatusEnum = MsgStatusEnum.success;
            MsgDBHelper.setMessageStatus(iMMessageImplQueryMessageByUuid.getMessageId(), ((com.netease.nimlib.c.f().fixMsgStatusByBlackList && iMMessageImplA.isInBlackList()) ? MsgStatusEnum.fail : msgStatusEnum).getValue(), iMMessageImplA.getTime(), iMMessageImplA.getServerId());
            MsgDBHelper.setMessageBlacked(iMMessageImplQueryMessageByUuid.getMessageId(), iMMessageImplA.isInBlackList());
            if (iMMessageImplQueryMessageByUuid.getStatus() != msgStatusEnum || iMMessageImplQueryMessageByUuid.isInBlackList() != iMMessageImplA.isInBlackList()) {
                com.netease.nimlib.i.c.a(iMMessageImplA);
            }
            return iMMessageImplA;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(iMMessageImplA);
        if (j.c((ArrayList<IMMessageImpl>) arrayList)) {
            com.netease.nimlib.n.f.a().b(iMMessageImplA, jQ, iS, jElapsedRealtime, str);
            MsgDBHelper.saveMessage(iMMessageImplA);
            com.netease.nimlib.v2.conversation.c.a.a(acVar.j(), acVar.a());
            com.netease.nimlib.i.c.a(a((ArrayList<IMMessageImpl>) arrayList, cVarA.c(6)));
        } else {
            com.netease.nimlib.n.f.a().a(arrayList, jQ, iS, jElapsedRealtime);
        }
        j.a(cVarA);
        return iMMessageImplA;
    }

    public static void b(ArrayList<IMMessageImpl> arrayList) {
        a(arrayList, new a());
    }

    public static com.netease.nimlib.net.a.a.e b(IMMessageImpl iMMessageImpl, boolean z, com.netease.nimlib.i.l lVar) {
        return a(iMMessageImpl, z, lVar, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.netease.nimlib.net.a.a.e eVar) {
        String queryParameter;
        String strB = eVar.b();
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        try {
            queryParameter = Uri.parse(strB).getQueryParameter("token");
        } catch (Throwable th) {
            th.printStackTrace();
            queryParameter = null;
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.d.d.a(queryParameter));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.netease.nimlib.i.l lVar, int i) {
        if (lVar != null) {
            lVar.a(i).o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(a aVar, IMMessageImpl iMMessageImpl, AttachStatusEnum attachStatusEnum) {
        iMMessageImpl.setAttachStatus(attachStatusEnum);
        if (attachStatusEnum == AttachStatusEnum.transferring) {
            d.a().d(iMMessageImpl.getUuid());
        } else {
            d.a().e(iMMessageImpl.getUuid());
            if (com.netease.nimlib.l.e() == ModeCode.IM) {
                MsgDBHelper.updateAttachStatus(iMMessageImpl.getUuid(), attachStatusEnum.getValue());
            }
        }
        aVar.a(iMMessageImpl, attachStatusEnum);
    }

    @Nullable
    public static IMMessageImpl a(com.netease.nimlib.push.packet.b.c cVar, boolean z, String str) {
        return a(cVar, z, true, str);
    }

    @Nullable
    public static IMMessageImpl a(com.netease.nimlib.push.packet.b.c cVar, boolean z, boolean z2, String str) {
        if (z2 && !a(cVar)) {
            return null;
        }
        IMMessageImpl iMMessageImplA = a(cVar, str);
        com.netease.nimlib.log.b.a("toMessage uuid = %s,persist = %s,unique = %s,timeConsumingStatistics = %s", Long.valueOf(iMMessageImplA.getMessageId()), Boolean.valueOf(z), Boolean.valueOf(z2), iMMessageImplA.getTimeConsumingStatistics());
        if (z2 && iMMessageImplA.getMsgFromNick() != null) {
            com.netease.nimlib.log.b.a("toMessage sessionType = %s,account = %s,nick = %s", iMMessageImplA.getSessionType(), iMMessageImplA.getFromAccount(), iMMessageImplA.getMsgFromNick());
            u.c().a(iMMessageImplA.getSessionId(), iMMessageImplA.getSessionType(), iMMessageImplA.getFromAccount(), iMMessageImplA.getMsgFromNick(), true);
        }
        if (z) {
            MsgDBHelper.saveMessage(iMMessageImplA);
        }
        return iMMessageImplA;
    }

    @NonNull
    public static IMMessageImpl a(com.netease.nimlib.push.packet.b.c cVar, String str) {
        String strC = cVar.c(2);
        int iD = cVar.d(0);
        String strA = a(cVar, cVar.c(1), str);
        int iD2 = cVar.d(8);
        IMMessageImpl iMMessageImpl = new IMMessageImpl();
        iMMessageImpl.setUuid(cVar.c(11));
        iMMessageImpl.setServerId(cVar.e(12));
        iMMessageImpl.setFromAccount(strC);
        iMMessageImpl.setSessionId(strA);
        iMMessageImpl.setTime(cVar.e(7));
        iMMessageImpl.setSessionType(SessionTypeEnum.typeOfValue(iD));
        iMMessageImpl.setMsgType(iD2);
        iMMessageImpl.setContent(cVar.c(9));
        iMMessageImpl.setAttachStr(cVar.c(10));
        iMMessageImpl.setRemoteExtensionStr(cVar.c(15));
        iMMessageImpl.setPushContent(cVar.c(17));
        iMMessageImpl.setPushPayloadStr(cVar.c(16));
        iMMessageImpl.setFromClientType(cVar.d(4));
        iMMessageImpl.setInBlackList(cVar.d(106) == 1);
        if (cVar.g(28)) {
            iMMessageImpl.setSessionUpdate(cVar.d(28) == 1);
        } else {
            iMMessageImpl.setSessionUpdate(true);
        }
        if (cVar.g(26) && cVar.d(26) == 1) {
            iMMessageImpl.setMsgAck();
        }
        if (cVar.g(6)) {
            iMMessageImpl.setMsgFromNick(cVar.c(6));
        }
        a(cVar, iMMessageImpl);
        c(cVar, iMMessageImpl);
        b(cVar, iMMessageImpl);
        d(cVar, iMMessageImpl);
        iMMessageImpl.setDeleted(cVar.d(39) == 1);
        iMMessageImpl.setCallbackExtension(cVar.c(40));
        iMMessageImpl.setSubtype(cVar.d(41));
        iMMessageImpl.setYidunAntiCheating(cVar.c(42));
        iMMessageImpl.setEnv(cVar.c(43));
        iMMessageImpl.setYidunAntiSpamExt(cVar.c(44));
        iMMessageImpl.setYidunAntiSpamRes(cVar.c(45));
        if (cVar.g(46)) {
            iMMessageImpl.setTimeConsumingStatistics(ac.a(cVar.c(46)));
        }
        String strC2 = cVar.c(47);
        String strC3 = cVar.c(48);
        String strC4 = cVar.c(49);
        String strC5 = cVar.c(50);
        if (!TextUtils.isEmpty(strC2) || !TextUtils.isEmpty(strC3) || !TextUtils.isEmpty(strC4) || !TextUtils.isEmpty(strC5)) {
            iMMessageImpl.setRobotInfo(new MessageRobotInfo(strC2, strC3, strC4, strC5));
        }
        MsgStatusEnum msgStatusEnum = MsgStatusEnum.success;
        if (com.netease.nimlib.c.f().fixMsgStatusByBlackList && iMMessageImpl.isInBlackList()) {
            msgStatusEnum = MsgStatusEnum.fail;
        }
        iMMessageImpl.setStatus(msgStatusEnum);
        iMMessageImpl.setAttachStatus(AttachStatusEnum.def);
        a(iMMessageImpl, cVar.c(5), str);
        return iMMessageImpl;
    }

    private static void a(com.netease.nimlib.push.packet.b.c cVar, IMMessageImpl iMMessageImpl) {
        CustomMessageConfig customMessageConfig = new CustomMessageConfig();
        if (cVar.g(100)) {
            customMessageConfig.enableHistory = cVar.d(100) == 1;
        }
        if (cVar.g(101)) {
            customMessageConfig.enableRoaming = cVar.d(101) == 1;
        }
        if (cVar.g(102)) {
            customMessageConfig.enableSelfSync = cVar.d(102) == 1;
        }
        if (cVar.g(107)) {
            customMessageConfig.enablePush = cVar.d(107) == 1;
        }
        if (cVar.g(108)) {
            customMessageConfig.enablePersist = cVar.d(108) == 1;
        }
        if (cVar.g(109)) {
            customMessageConfig.enableUnreadCount = cVar.d(109) == 1;
        }
        if (cVar.g(110)) {
            customMessageConfig.enablePushNick = cVar.d(110) == 1;
        }
        if (cVar.g(105)) {
            customMessageConfig.enableRoute = cVar.d(105) == 1;
        }
        iMMessageImpl.setConfig(customMessageConfig);
    }

    protected static void a(ArrayList<IMMessageImpl> arrayList, a aVar) {
        for (IMMessageImpl iMMessageImpl : arrayList) {
            if (com.netease.nimlib.c.f().preloadAttach && (iMMessageImpl.getAttachment() instanceof FileAttachment) && iMMessageImpl.getMsgType() != MsgTypeEnum.custom && iMMessageImpl.getMsgType() != MsgTypeEnum.file) {
                a(iMMessageImpl, true, (com.netease.nimlib.i.l) null, aVar);
            }
        }
    }

    protected static com.netease.nimlib.net.a.a.e a(IMMessageImpl iMMessageImpl, boolean z, com.netease.nimlib.i.l lVar, a aVar) {
        FileAttachment fileAttachment = (FileAttachment) iMMessageImpl.getAttachment();
        String url = fileAttachment.getUrl();
        if (TextUtils.isEmpty(url)) {
            b(lVar, 414);
            return null;
        }
        String pathForSave = fileAttachment.getPathForSave();
        if (z && (iMMessageImpl.getMsgType() == MsgTypeEnum.image || iMMessageImpl.getMsgType() == MsgTypeEnum.video)) {
            pathForSave = fileAttachment.getThumbPathForSave();
            url = j.a(fileAttachment, url);
        }
        String str = url;
        String str2 = pathForSave;
        if (new File(str2).exists()) {
            AttachStatusEnum attachStatus = iMMessageImpl.getAttachStatus();
            AttachStatusEnum attachStatusEnum = AttachStatusEnum.transferred;
            if (attachStatus == attachStatusEnum) {
                b(lVar, 414);
            } else {
                b(aVar, iMMessageImpl, attachStatusEnum);
                b(lVar, 200);
            }
            return null;
        }
        b(aVar, iMMessageImpl, AttachStatusEnum.transferring);
        return a(iMMessageImpl, z, lVar, aVar, fileAttachment, str, str2);
    }

    private static com.netease.nimlib.net.a.a.e a(IMMessageImpl iMMessageImpl, boolean z, final com.netease.nimlib.i.l lVar, a aVar, FileAttachment fileAttachment, final String str, String str2) {
        com.netease.nimlib.net.a.a.e eVarA;
        com.netease.nimlib.net.a.a.d dVar = new com.netease.nimlib.net.a.a.d(new com.netease.nimlib.net.a.a.f(aVar, iMMessageImpl, lVar) { // from class: com.netease.nimlib.session.g.1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f16695b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ IMMessageImpl f16696c;
            final /* synthetic */ com.netease.nimlib.i.l d;
            private long e;

            {
                this.f16695b = aVar;
                this.f16696c = iMMessageImpl;
                this.d = lVar;
                this.e = this.f16694a.getSize();
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onCancel(com.netease.nimlib.net.a.a.e eVar) {
                g.b(this.f16695b, this.f16696c, AttachStatusEnum.fail);
                g.b(eVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onExpire(com.netease.nimlib.net.a.a.e eVar, String str3) {
                g.b(this.f16695b, this.f16696c, AttachStatusEnum.fail);
                g.b(this.d, 4);
                g.b(eVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onFail(com.netease.nimlib.net.a.a.e eVar, String str3) {
                g.b(this.f16695b, this.f16696c, AttachStatusEnum.fail);
                g.b(this.d, 500);
                g.b(eVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onGetLength(com.netease.nimlib.net.a.a.e eVar, long j) {
                this.e = j;
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onOK(com.netease.nimlib.net.a.a.e eVar) {
                a aVar2 = this.f16695b;
                IMMessageImpl iMMessageImpl2 = this.f16696c;
                long j = this.e;
                aVar2.a(iMMessageImpl2, j, j);
                g.b(this.f16695b, this.f16696c, AttachStatusEnum.transferred);
                g.b(this.d, 200);
                g.b(eVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onProgress(com.netease.nimlib.net.a.a.e eVar, long j) {
                this.f16695b.a(this.f16696c, j, this.e);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onStart(com.netease.nimlib.net.a.a.e eVar) {
            }
        });
        if (com.netease.nimlib.biz.b.b.a().b()) {
            int iMin = com.netease.nimlib.c.f().thumbnailSize;
            if (iMin <= 0) {
                DisplayMetrics displayMetrics = com.netease.nimlib.c.b().getApplicationContext().getResources().getDisplayMetrics();
                iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) / 2;
            }
            int i = iMin;
            if (z && (fileAttachment instanceof ImageAttachment)) {
                eVarA = com.netease.nimlib.biz.b.b.a().a(str, str2, i, i, dVar);
            } else if (z && (fileAttachment instanceof VideoAttachment)) {
                eVarA = com.netease.nimlib.biz.b.b.a().b(str, str2, i, i, dVar);
            } else {
                eVarA = com.netease.nimlib.biz.b.b.a().a(str, str2, dVar);
            }
            if (iMMessageImpl.getSessionType() == SessionTypeEnum.ChatRoom) {
                eVarA.b(iMMessageImpl.getSessionId());
            }
            return eVarA;
        }
        final com.netease.nimlib.net.a.a.e eVar = new com.netease.nimlib.net.a.a.e(str, str2, dVar);
        if (iMMessageImpl.getSessionType() == SessionTypeEnum.ChatRoom) {
            eVar.b(iMMessageImpl.getSessionId());
        }
        if (!j.d(str) && (fileAttachment.getNosTokenSceneKey() == null || !fileAttachment.getNosTokenSceneKey().startsWith(NimNosSceneKeyConstant.NIM_SECURITY_PREFIX))) {
            com.netease.nimlib.net.a.a.g.a().a(eVar);
        } else {
            com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.g(str)) { // from class: com.netease.nimlib.session.g.2
                @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                public void a(com.netease.nimlib.biz.e.a aVar2) {
                    super.a(aVar2);
                    if (!aVar2.n() || !(aVar2 instanceof com.netease.nimlib.biz.e.d.f)) {
                        g.b(lVar, 4);
                        return;
                    }
                    String strA = ((com.netease.nimlib.biz.e.d.f) aVar2).a();
                    String str3 = str;
                    if (!TextUtils.isEmpty(strA)) {
                        if (str.contains("?")) {
                            str3 = str3 + "&token=" + strA;
                        } else {
                            str3 = str3 + "?token=" + strA;
                        }
                    }
                    eVar.a(str3);
                    com.netease.nimlib.net.a.a.g.a().a(eVar);
                }
            });
        }
        return eVar;
    }

    public static q a(ArrayList<IMMessageImpl> arrayList, String str) {
        return a(arrayList, str, true);
    }

    public static q a(ArrayList<IMMessageImpl> arrayList, String str, boolean z) {
        IMMessageImpl iMMessageImpl = arrayList.get(arrayList.size() - 1);
        long jQuerySessionReadTimeTag = MsgDBHelper.querySessionReadTimeTag(iMMessageImpl.getSessionId(), iMMessageImpl.getSessionType());
        boolean zEquals = j.a(iMMessageImpl.getSessionId(), iMMessageImpl.getSessionType().getValue()).equals(com.netease.nimlib.l.b());
        b(arrayList);
        int i = 0;
        long jMax = 0;
        for (IMMessageImpl iMMessageImpl2 : arrayList) {
            if (!zEquals && j.a((com.netease.nimlib.v2.i.a.a) iMMessageImpl2, true, jQuerySessionReadTimeTag)) {
                i++;
            }
            if (zEquals && iMMessageImpl2.getDirect() == MsgDirectionEnum.In) {
                jMax = Math.max(iMMessageImpl2.getTime(), jMax);
            }
        }
        if (jMax > 0 && com.netease.nimlib.c.f().sessionReadAck) {
            v.a(iMMessageImpl.getSessionId(), iMMessageImpl.getSessionType(), jMax);
            v.a(iMMessageImpl.getSessionId(), iMMessageImpl.getSessionType(), jMax, null);
        }
        q qVarA = a(iMMessageImpl, i);
        com.netease.nimlib.i.c.b(arrayList);
        if (z) {
            a(arrayList, str, i);
        }
        return qVarA;
    }

    public static String a(com.netease.nimlib.push.packet.b.c cVar, String str, String str2) {
        int iD = cVar.d(0);
        String strC = cVar.c(2);
        if (TextUtils.isEmpty(strC)) {
            com.netease.nimlib.log.c.b.a.f("MessageReceiver", "get fromId from IMMessage Property, fromId is null !!!");
        }
        return ((iD == 0 || iD == 2) && !TextUtils.equals(str2, strC)) ? strC : str;
    }

    public static String a(MessageKey messageKey, String str) {
        SessionTypeEnum sessionType = messageKey.getSessionType();
        String fromAccount = messageKey.getFromAccount();
        String toAccount = messageKey.getToAccount();
        if (TextUtils.isEmpty(fromAccount)) {
            com.netease.nimlib.log.c.b.a.f("MessageReceiver", "get fromId from IMMessage Property, fromId is null !!!");
        }
        return (sessionType != SessionTypeEnum.P2P || TextUtils.equals(str, fromAccount)) ? toAccount : fromAccount;
    }

    public static String a(com.netease.nimlib.v2.i.a.a aVar, String str) {
        return (aVar == null || str == null) ? "" : a(aVar.getSessionId(), aVar.getConversationTypeV1(), aVar.getSenderId(), str);
    }

    public static String a(String str, SessionTypeEnum sessionTypeEnum, String str2, String str3) {
        if (sessionTypeEnum == SessionTypeEnum.None || str3 == null) {
            return "";
        }
        return (!(sessionTypeEnum == SessionTypeEnum.P2P) || str3.equals(str2)) ? str : str3;
    }

    private static void a(ArrayList<IMMessageImpl> arrayList, String str, int i) {
        com.netease.nimlib.l.d.b((List<? extends com.netease.nimlib.v2.i.a.a>) arrayList, str, i, true);
    }

    private static q a(IMMessageImpl iMMessageImpl, int i) {
        return j.a((IMMessage) iMMessageImpl, i);
    }

    public static boolean a(@NonNull com.netease.nimlib.push.packet.b.c cVar) {
        return a(cVar.c(11));
    }

    public static boolean a(@Nullable String str) {
        if (!com.netease.nimlib.o.w.b((CharSequence) str) || MsgDBHelper.queryMessageIdByUuid(str) == 0) {
            return true;
        }
        com.netease.nimlib.log.c.b.a.N("msg has exist, msg_id=" + str);
        return false;
    }

    protected static void a(IMMessageImpl iMMessageImpl, String str, String str2) {
        RobotAttachment robotAttachment;
        boolean zEquals = TextUtils.equals(str2, iMMessageImpl.getFromAccount());
        if (zEquals && iMMessageImpl.getMsgType() == MsgTypeEnum.robot && (robotAttachment = (RobotAttachment) iMMessageImpl.getAttachment()) != null) {
            zEquals = !robotAttachment.isRobotSend();
        }
        if (zEquals && TextUtils.equals(str2, iMMessageImpl.getSessionId())) {
            zEquals = TextUtils.equals(str, com.netease.nimlib.push.c.c());
        }
        iMMessageImpl.setDirect(zEquals ? MsgDirectionEnum.Out : MsgDirectionEnum.In);
    }
}
