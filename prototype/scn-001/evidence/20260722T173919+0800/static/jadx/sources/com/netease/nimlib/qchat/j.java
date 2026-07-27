package com.netease.nimlib.qchat;

import android.text.TextUtils;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.o.w;
import com.netease.nimlib.qchat.d.b.cn;
import com.netease.nimlib.sdk.msg.attachment.AudioAttachment;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.attachment.ImageAttachment;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.attachment.VideoAttachment;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.param.QChatSendMessageParam;
import com.netease.nimlib.sdk.util.UriUtils;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class j {
    public static void a(QChatSendMessageParam qChatSendMessageParam, com.netease.nimlib.i.l lVar) {
        QChatMessage qChatMessage = qChatSendMessageParam.toQChatMessage();
        qChatMessage.setStatus(MsgStatusEnum.sending);
        if (d(qChatMessage, lVar)) {
            return;
        }
        c(qChatMessage, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(QChatMessage qChatMessage, com.netease.nimlib.i.l lVar) {
        cn cnVar = new cn(qChatMessage);
        cnVar.a(lVar);
        a(cnVar);
    }

    private static boolean d(QChatMessage qChatMessage, com.netease.nimlib.i.l lVar) {
        MsgAttachment attachment = qChatMessage.getAttachment();
        if (!(attachment instanceof FileAttachment)) {
            return false;
        }
        FileAttachment fileAttachment = (FileAttachment) attachment;
        if (!TextUtils.isEmpty(fileAttachment.getUrl())) {
            return false;
        }
        qChatMessage.setAttachStatus(AttachStatusEnum.transferring);
        if (TextUtils.isEmpty(fileAttachment.getExtension())) {
            fileAttachment.setExtension(a(fileAttachment));
        }
        if (TextUtils.isEmpty(fileAttachment.getMd5())) {
            a(qChatMessage);
        }
        e(qChatMessage, lVar);
        return true;
    }

    private static void e(final QChatMessage qChatMessage, final com.netease.nimlib.i.l lVar) {
        final FileAttachment fileAttachment = (FileAttachment) qChatMessage.getAttachment();
        com.netease.nimlib.net.a.b.a aVarA = com.netease.nimlib.net.a.b.a.a();
        final String uuid = qChatMessage.getUuid();
        com.netease.nimlib.session.d.a().a(uuid, aVarA.a(fileAttachment, lVar, new com.netease.nimlib.net.a.b.c<com.netease.nimlib.i.l>() { // from class: com.netease.nimlib.qchat.j.1
            private boolean e = false;

            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2, long j, long j2) {
                if (j == j2) {
                    this.e = true;
                }
                k.a(uuid, j, j2);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2, String str) {
                if (!this.e) {
                    k.a(uuid, fileAttachment.getSize(), fileAttachment.getSize());
                }
                fileAttachment.setUrl(str);
                qChatMessage.setAttachment(fileAttachment);
                qChatMessage.setAttachStatus(AttachStatusEnum.transferred);
                j.c(qChatMessage, lVar);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str) {
                com.netease.nimlib.session.d.a().g(uuid);
                com.netease.nimlib.session.d.a().b(uuid);
                qChatMessage.setStatus(MsgStatusEnum.fail);
                qChatMessage.setServerStatus(-1);
                qChatMessage.setAttachStatus(AttachStatusEnum.fail);
                k.a(qChatMessage);
                com.netease.nimlib.qchat.cache.a.a(qChatMessage);
                if (lVar2 != null) {
                    lVar2.a(7).o();
                }
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2) {
                com.netease.nimlib.session.d.a().g(uuid);
                com.netease.nimlib.session.d.a().b(uuid);
                qChatMessage.setStatus(MsgStatusEnum.fail);
                qChatMessage.setServerStatus(-1);
                qChatMessage.setAttachStatus(AttachStatusEnum.cancel);
                k.a(qChatMessage);
                com.netease.nimlib.qchat.cache.a.a(qChatMessage);
                if (lVar2 != null) {
                    lVar2.a(400).o();
                }
            }
        }));
    }

    public static void a(QChatMessage qChatMessage, com.netease.nimlib.i.l lVar) {
        qChatMessage.setStatus(MsgStatusEnum.sending);
        if (d(qChatMessage, lVar)) {
            return;
        }
        c(qChatMessage, lVar);
    }

    private static void a(com.netease.nimlib.biz.d.a aVar) {
        e.j().a(new com.netease.nimlib.qchat.f.b("Default_QChat_Id", aVar, com.netease.nimlib.biz.g.a.f14840b));
    }

    protected static void a(QChatMessage qChatMessage) {
        String strB;
        FileAttachment fileAttachment = (FileAttachment) qChatMessage.getAttachment();
        if (fileAttachment == null) {
            com.netease.nimlib.log.c.b.a.d("QChatMessageSender", "calculateMd5 FileAttachment == null");
            return;
        }
        String extension = fileAttachment.getExtension();
        if (fileAttachment.getUri() != null) {
            strB = com.netease.nimlib.o.m.a(com.netease.nimlib.c.b(), fileAttachment.getUri());
            if (TextUtils.isEmpty(extension)) {
                extension = UriUtils.getFileExtensionFromUri(com.netease.nimlib.c.b(), fileAttachment.getUri());
            }
        } else if (TextUtils.isEmpty(fileAttachment.getPath())) {
            strB = null;
        } else {
            strB = com.netease.nimlib.o.m.b(fileAttachment.getPath());
            if (TextUtils.isEmpty(extension)) {
                extension = w.c(fileAttachment.getPath());
            }
        }
        fileAttachment.setMd5(strB);
        com.netease.nimlib.o.b.b bVar = com.netease.nimlib.o.b.b.TYPE_FILE;
        if (fileAttachment instanceof AudioAttachment) {
            bVar = com.netease.nimlib.o.b.b.TYPE_AUDIO;
        } else if (fileAttachment instanceof ImageAttachment) {
            bVar = com.netease.nimlib.o.b.b.TYPE_IMAGE;
        } else if (fileAttachment instanceof VideoAttachment) {
            bVar = com.netease.nimlib.o.b.b.TYPE_VIDEO;
        }
        String str = com.netease.nimlib.o.b.c.a(strB, bVar) + "." + extension;
        if (!com.netease.nimlib.net.a.c.a.d(str)) {
            if (fileAttachment.getUri() != null) {
                com.netease.nimlib.net.a.c.a.a(com.netease.nimlib.c.b(), fileAttachment.getUri(), str);
            } else if (!TextUtils.isEmpty(fileAttachment.getPath())) {
                com.netease.nimlib.net.a.c.a.a(fileAttachment.getPath(), str);
            }
            fileAttachment.setSize(new File(str).length());
        }
        fileAttachment.setPath(str);
    }

    protected static String a(FileAttachment fileAttachment) {
        return fileAttachment instanceof ImageAttachment ? "jpg" : fileAttachment instanceof VideoAttachment ? "mp4" : "";
    }
}
