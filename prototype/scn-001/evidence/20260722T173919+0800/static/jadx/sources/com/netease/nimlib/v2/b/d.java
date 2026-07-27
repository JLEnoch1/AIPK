package com.netease.nimlib.v2.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachmentWithExtension;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment;
import com.netease.nimlib.session.MsgDBHelperB;
import com.netease.nimlib.session.MsgDBHelperConstants;
import com.netease.nimlib.session.MsgDBHelperInternal;
import com.netease.nimlib.session.MsgDBHelperUtils;
import com.netease.nimlib.session.j;
import com.netease.nimlib.session.m;
import com.netease.nimlib.team.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.netease.nimlib.v2.i.b.d r8, boolean r9) {
        /*
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            r1 = 0
            java.lang.String r3 = "msghistory"
            r4 = 1
            if (r9 == 0) goto L27
            java.lang.String[] r9 = new java.lang.String[r4]
            java.lang.String r5 = r8.getMessageClientId()
            r9[r0] = r5
            com.netease.nimlib.database.d r5 = com.netease.nimlib.session.MsgDBHelperUtils.database()
            android.content.ContentValues r6 = a(r8)
            java.lang.String r7 = "uuid = ?"
            long r5 = r5.a(r3, r6, r7, r9)
            int r9 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r9 <= 0) goto L3c
        L25:
            r0 = 1
            goto L3c
        L27:
            com.netease.nimlib.database.d r9 = com.netease.nimlib.session.MsgDBHelperUtils.database()
            r5 = 0
            android.content.ContentValues r6 = a(r8)
            long r5 = r9.c(r3, r5, r6)
            r8.b(r5)
            int r9 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r9 < 0) goto L3c
            goto L25
        L3c:
            com.netease.nimlib.session.MsgDBHelperInternal.updateIndex(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.v2.b.d.a(com.netease.nimlib.v2.i.b.d, boolean):boolean");
    }

    public static void a(String str, MsgStatusEnum msgStatusEnum) {
        com.netease.nimlib.database.d dVarDatabase = MsgDBHelperUtils.database();
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", Integer.valueOf(msgStatusEnum.getValue()));
        dVarDatabase.a("msghistory", contentValues, "uuid = ?", new String[]{str});
    }

    public static void a(String str, V2NIMMessageAttachment v2NIMMessageAttachment) {
        com.netease.nimlib.database.d dVarDatabase = MsgDBHelperUtils.database();
        ContentValues contentValues = new ContentValues();
        contentValues.put(NotificationAttachmentWithExtension.TAG_ATTACH, v2NIMMessageAttachment.getRaw());
        dVarDatabase.a("msghistory", contentValues, "uuid = ?", new String[]{str});
    }

    static ContentValues a(com.netease.nimlib.v2.i.b.d dVar) {
        ContentValues contentValues = new ContentValues(25);
        contentValues.put("uuid", dVar.getMessageClientId());
        contentValues.put("serverid", dVar.getMessageServerId());
        contentValues.put("time", Long.valueOf(dVar.getCreateTime()));
        contentValues.put("content", dVar.getText());
        contentValues.put("msgtype", Integer.valueOf(dVar.getMessageType().getValue()));
        contentValues.put("sessiontype", Integer.valueOf(dVar.getConversationTypeV1().getValue()));
        contentValues.put("fromid", dVar.getSenderId());
        contentValues.put("id", dVar.getSessionId());
        contentValues.put("direct", Integer.valueOf(dVar.getDirect().getValue()));
        contentValues.put("status", Integer.valueOf(dVar.getStatus().getValue()));
        contentValues.put("status2", Integer.valueOf(dVar.d().getValue()));
        if (dVar.getAttachment() != null) {
            contentValues.put(NotificationAttachmentWithExtension.TAG_ATTACH, dVar.getAttachment().getRaw());
        }
        contentValues.put("remoteext", dVar.getServerExtension());
        contentValues.put("localext", dVar.getLocalExtension());
        if (dVar.getPushConfig() != null) {
            contentValues.put("push", dVar.getPushConfig().getPushContent());
            contentValues.put("payload", dVar.getPushConfig().getPushPayload());
        }
        contentValues.put("config", j.a(com.netease.nimlib.v2.i.a.b.b(dVar), dVar.getRouteConfig() == null ? null : dVar.getRouteConfig().getRouteEnvironment(), Boolean.valueOf(dVar.getMessageConfig() != null && dVar.getMessageConfig().isLastMessageUpdateEnabled())));
        contentValues.put("pushoption", j.a(com.netease.nimlib.v2.i.a.b.c(dVar)));
        contentValues.put("fromclient", Integer.valueOf(dVar.a()));
        contentValues.put("antispamoption", j.a(com.netease.nimlib.v2.i.a.b.d(dVar), dVar.getAntispamConfig() != null ? dVar.getAntispamConfig().getAntispamCheating() : null, dVar.getAntispamConfig() != null ? dVar.getAntispamConfig().getAntispamExtension() : null));
        contentValues.put("msgack", Integer.valueOf(dVar.needMsgAck() ? 1 : 0));
        contentValues.put("acksend", Integer.valueOf(dVar.c() ? 1 : 0));
        contentValues.put("ackcount", Integer.valueOf(g.c().b(dVar.getMessageClientId())));
        contentValues.put("unackcount", Integer.valueOf(g.c().c(dVar.getMessageClientId())));
        contentValues.put("isblacked", Integer.valueOf(dVar.isInBlackList() ? 1 : 0));
        if (dVar.getThreadReply() != null) {
            contentValues.put("replymsgfromaccount", dVar.getThreadReply().getSenderId());
            contentValues.put("replymsgtoaccount", dVar.getThreadReply().getReceiverId());
            contentValues.put("replymsgtime", Long.valueOf(dVar.getThreadReply().getCreateTime()));
            contentValues.put("replymsgidserver", dVar.getThreadReply().getMessageServerId());
            contentValues.put("replymsgidclient", dVar.getThreadReply().getMessageClientId());
        }
        if (dVar.getThreadRoot() != null) {
            contentValues.put("threadmsgfromaccount", dVar.getThreadRoot().getSenderId());
            contentValues.put("threadmsgtoaccount", dVar.getThreadRoot().getReceiverId());
            contentValues.put("threadmsgtime", Long.valueOf(dVar.getThreadRoot().getCreateTime()));
            contentValues.put("threadmsgidserver", dVar.getThreadRoot().getMessageServerId());
            contentValues.put("threadmsgidclient", dVar.getThreadRoot().getMessageClientId());
        }
        contentValues.put("quickcommentupdatetime", Long.valueOf(dVar.getQuickCommentUpdateTime()));
        contentValues.put("isdelete", Integer.valueOf(dVar.e() ? 1 : 0));
        contentValues.put("callbackext", dVar.getCallbackExtension());
        contentValues.put("subtype", Integer.valueOf(dVar.getSubType()));
        contentValues.put("robotinfo", m.a(dVar.getRobotConfig()));
        return contentValues;
    }

    public static List<com.netease.nimlib.v2.i.b.d> a(List<String> list) {
        if (list != null && !list.isEmpty()) {
            com.netease.nimlib.database.d dVarDatabase = MsgDBHelperUtils.database();
            String str = String.format("SELECT %s FROM msghistory WHERE uuid IN (%s)", MsgDBHelperConstants.msgHistoryColumnStr(), MsgDBHelperB.repeatPlaceholders(list.size()));
            String[] strArr = (String[]) list.toArray(new String[0]);
            ArrayList arrayList = new ArrayList();
            Cursor cursorA = dVarDatabase.a(str, strArr);
            while (cursorA.moveToNext()) {
                try {
                    arrayList.add(a(cursorA));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        if (cursorA != null) {
                            try {
                                cursorA.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
            }
            cursorA.close();
            return arrayList;
        }
        return new ArrayList();
    }

    public static com.netease.nimlib.v2.i.b.d a(Cursor cursor) {
        return com.netease.nimlib.v2.i.a.b.a(MsgDBHelperInternal.fromCursor(cursor));
    }
}
