package com.netease.nimlib.qchat;

import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.o.f;
import com.netease.nimlib.qchat.i;
import com.netease.nimlib.qchat.model.QChatMessageImpl;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.attachment.ImageAttachment;
import com.netease.nimlib.sdk.msg.attachment.VideoAttachment;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.session.IMMessageImpl;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class i {

    protected static class a {
        protected a() {
        }

        public void a(QChatMessage qChatMessage, AttachStatusEnum attachStatusEnum) {
            k.a(qChatMessage);
        }

        public void a(QChatMessage qChatMessage, long j, long j2) {
            k.a(qChatMessage.getUuid(), j, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ QChatMessage a(QChatMessageImpl qChatMessageImpl) {
        return qChatMessageImpl;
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
        e.j().b(new com.netease.nimlib.biz.d.d.a(queryParameter));
    }

    public static void a(List<QChatMessageImpl> list, String str) {
        a(list);
        k.a(com.netease.nimlib.o.f.c(list, new f.b() { // from class: n75
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return i.a((QChatMessageImpl) obj);
            }
        }));
        ArrayList arrayList = new ArrayList(list.size());
        for (QChatMessageImpl qChatMessageImpl : list) {
            arrayList.add(h.a(qChatMessageImpl));
            d.a().a(qChatMessageImpl);
        }
        com.netease.nimlib.l.d.a((List<? extends IMMessageImpl>) arrayList, str, list.size(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.netease.nimlib.i.l lVar, int i) {
        if (lVar != null) {
            lVar.a(i).o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(a aVar, QChatMessage qChatMessage, AttachStatusEnum attachStatusEnum) {
        qChatMessage.setAttachStatus(attachStatusEnum);
        if (attachStatusEnum == AttachStatusEnum.transferring) {
            com.netease.nimlib.session.d.a().d(qChatMessage.getUuid());
        } else {
            com.netease.nimlib.session.d.a().e(qChatMessage.getUuid());
        }
        aVar.a(qChatMessage, attachStatusEnum);
    }

    public static void a(List<QChatMessageImpl> list) {
        a(list, new a());
    }

    public static com.netease.nimlib.net.a.a.e a(QChatMessage qChatMessage, boolean z, com.netease.nimlib.i.l lVar) {
        return a(qChatMessage, z, lVar, new a());
    }

    protected static void a(List<QChatMessageImpl> list, a aVar) {
        for (QChatMessageImpl qChatMessageImpl : list) {
            if (com.netease.nimlib.c.f().preloadAttach && (qChatMessageImpl.getAttachment() instanceof FileAttachment) && qChatMessageImpl.getMsgType() != MsgTypeEnum.custom && qChatMessageImpl.getMsgType() != MsgTypeEnum.file) {
                a(qChatMessageImpl, true, null, aVar);
            }
        }
    }

    protected static com.netease.nimlib.net.a.a.e a(QChatMessage qChatMessage, boolean z, com.netease.nimlib.i.l lVar, a aVar) {
        FileAttachment fileAttachment = (FileAttachment) qChatMessage.getAttachment();
        String url = fileAttachment.getUrl();
        if (TextUtils.isEmpty(url)) {
            b(lVar, 414);
            return null;
        }
        String pathForSave = fileAttachment.getPathForSave();
        if (z && (qChatMessage.getMsgType() == MsgTypeEnum.image || qChatMessage.getMsgType() == MsgTypeEnum.video)) {
            pathForSave = fileAttachment.getThumbPathForSave();
            url = com.netease.nimlib.session.j.a(fileAttachment, url);
        }
        String str = url;
        String str2 = pathForSave;
        if (new File(str2).exists()) {
            AttachStatusEnum attachStatus = qChatMessage.getAttachStatus();
            AttachStatusEnum attachStatusEnum = AttachStatusEnum.transferred;
            if (attachStatus == attachStatusEnum) {
                b(lVar, 414);
            } else {
                b(aVar, qChatMessage, attachStatusEnum);
                b(lVar, 200);
            }
            return null;
        }
        b(aVar, qChatMessage, AttachStatusEnum.transferring);
        return a(qChatMessage, z, lVar, aVar, fileAttachment, str, str2);
    }

    private static com.netease.nimlib.net.a.a.e a(QChatMessage qChatMessage, boolean z, final com.netease.nimlib.i.l lVar, a aVar, FileAttachment fileAttachment, final String str, String str2) {
        com.netease.nimlib.net.a.a.f fVar = new com.netease.nimlib.net.a.a.f(aVar, qChatMessage, lVar) { // from class: com.netease.nimlib.qchat.i.1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f16516b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ QChatMessage f16517c;
            final /* synthetic */ com.netease.nimlib.i.l d;
            private long e;

            {
                this.f16516b = aVar;
                this.f16517c = qChatMessage;
                this.d = lVar;
                this.e = this.f16515a.getSize();
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onCancel(com.netease.nimlib.net.a.a.e eVar) {
                i.b(this.f16516b, this.f16517c, AttachStatusEnum.fail);
                i.b(eVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onExpire(com.netease.nimlib.net.a.a.e eVar, String str3) {
                i.b(this.f16516b, this.f16517c, AttachStatusEnum.fail);
                i.b(this.d, 4);
                i.b(eVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onFail(com.netease.nimlib.net.a.a.e eVar, String str3) {
                i.b(this.f16516b, this.f16517c, AttachStatusEnum.fail);
                i.b(this.d, 500);
                i.b(eVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onGetLength(com.netease.nimlib.net.a.a.e eVar, long j) {
                this.e = j;
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onOK(com.netease.nimlib.net.a.a.e eVar) {
                a aVar2 = this.f16516b;
                QChatMessage qChatMessage2 = this.f16517c;
                long j = this.e;
                aVar2.a(qChatMessage2, j, j);
                i.b(this.f16516b, this.f16517c, AttachStatusEnum.transferred);
                i.b(this.d, 200);
                i.b(eVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onProgress(com.netease.nimlib.net.a.a.e eVar, long j) {
                this.f16516b.a(this.f16517c, j, this.e);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onStart(com.netease.nimlib.net.a.a.e eVar) {
            }
        };
        if (com.netease.nimlib.biz.b.b.a().b()) {
            int iMin = com.netease.nimlib.c.f().thumbnailSize;
            if (iMin <= 0) {
                DisplayMetrics displayMetrics = com.netease.nimlib.c.b().getApplicationContext().getResources().getDisplayMetrics();
                iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) / 2;
            }
            int i = iMin;
            if (z && (fileAttachment instanceof ImageAttachment)) {
                return com.netease.nimlib.biz.b.b.a().a(str, str2, i, i, fVar);
            }
            if (z && (fileAttachment instanceof VideoAttachment)) {
                return com.netease.nimlib.biz.b.b.a().b(str, str2, i, i, fVar);
            }
            return com.netease.nimlib.biz.b.b.a().a(str, str2, fVar);
        }
        final com.netease.nimlib.net.a.a.e eVar = new com.netease.nimlib.net.a.a.e(str, str2, fVar);
        if (!com.netease.nimlib.session.j.d(str) && (fileAttachment.getNosTokenSceneKey() == null || !fileAttachment.getNosTokenSceneKey().startsWith(NimNosSceneKeyConstant.NIM_SECURITY_PREFIX))) {
            com.netease.nimlib.net.a.a.g.a().a(eVar);
        } else {
            e.j().a(new com.netease.nimlib.qchat.f.b(new com.netease.nimlib.biz.d.d.g(str)) { // from class: com.netease.nimlib.qchat.i.2
                @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                public void a(com.netease.nimlib.biz.e.a aVar2) {
                    super.a(aVar2);
                    if (!aVar2.n() || !(aVar2 instanceof com.netease.nimlib.biz.e.d.f)) {
                        i.b(lVar, 4);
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
}
