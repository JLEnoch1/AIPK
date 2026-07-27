package com.netease.nimlib.qchat.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.w;
import com.netease.nimlib.qchat.model.QChatMessageImpl;
import com.netease.nimlib.qchat.model.r;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatMessageCache;
import com.netease.nimlib.sdk.qchat.model.QChatMessageQuickCommentDetail;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class b implements QChatMessageCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16222c;
    private com.netease.nimlib.push.packet.b.c d;

    public b(@NonNull com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.push.packet.b.c cVar2, com.netease.nimlib.push.packet.b.c cVar3, com.netease.nimlib.push.packet.b.c cVar4) {
        this.f16220a = cVar;
        this.f16221b = cVar2;
        this.f16222c = cVar3;
        this.d = cVar4;
    }

    @Nullable
    public String a() {
        return this.f16220a.c(13);
    }

    @Nullable
    public String b() {
        return this.f16220a.c(30);
    }

    @Nullable
    public String c() {
        return this.f16220a.c(26);
    }

    public void d(@Nullable com.netease.nimlib.push.packet.b.c cVar) {
        this.d = cVar;
    }

    public boolean e() {
        return getThreadMessage() == null && w.b((CharSequence) b());
    }

    @Nullable
    public com.netease.nimlib.push.packet.b.c f() {
        return this.f16220a;
    }

    @Nullable
    public com.netease.nimlib.push.packet.b.c g() {
        return this.f16221b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageCache
    public QChatMessage getMessage() {
        com.netease.nimlib.push.packet.b.c cVar = this.f16220a;
        if (cVar == null) {
            return null;
        }
        return QChatMessageImpl.fromProperty(cVar);
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageCache
    public QChatMessageQuickCommentDetail getMessageQuickCommentDetail() {
        com.netease.nimlib.push.packet.b.c cVar = this.d;
        if (cVar == null) {
            return null;
        }
        return r.a(cVar);
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageCache
    public QChatMessage getReplyMessage() {
        com.netease.nimlib.push.packet.b.c cVar = this.f16222c;
        if (cVar == null) {
            return null;
        }
        return QChatMessageImpl.fromProperty(cVar);
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageCache
    public QChatMessage getThreadMessage() {
        com.netease.nimlib.push.packet.b.c cVar = this.f16221b;
        if (cVar == null) {
            return null;
        }
        return QChatMessageImpl.fromProperty(cVar);
    }

    @Nullable
    public com.netease.nimlib.push.packet.b.c h() {
        return this.f16222c;
    }

    @Nullable
    public com.netease.nimlib.push.packet.b.c i() {
        return this.d;
    }

    @Nullable
    public com.netease.nimlib.push.packet.b.c a(String str) {
        if (Objects.equals(str, a())) {
            return this.f16220a;
        }
        if (Objects.equals(str, c())) {
            return this.f16222c;
        }
        if (Objects.equals(str, b())) {
            return this.f16221b;
        }
        return null;
    }

    public boolean b(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return false;
        }
        String strC = c();
        if (w.a((CharSequence) strC) || !Objects.equals(cVar.c(13), strC)) {
            return false;
        }
        this.f16222c = cVar;
        return true;
    }

    public boolean c(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return false;
        }
        String strB = b();
        if (w.a((CharSequence) strB) || !Objects.equals(cVar.c(13), strB)) {
            return false;
        }
        this.f16221b = cVar;
        return true;
    }

    public boolean d() {
        return getReplyMessage() == null && w.b((CharSequence) c());
    }

    public boolean a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return false;
        }
        this.f16220a = cVar;
        return true;
    }
}
