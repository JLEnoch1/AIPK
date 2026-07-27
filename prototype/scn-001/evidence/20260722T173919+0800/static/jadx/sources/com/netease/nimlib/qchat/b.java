package com.netease.nimlib.qchat;

import android.os.Handler;
import android.text.TextUtils;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.qchat.param.QChatLoginParam;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StatusCode f16183a = StatusCode.INVALID;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16185c;
    private com.netease.nimlib.i.l d;
    private com.netease.nimlib.i.l e;
    private boolean f;
    private QChatLoginParam g;
    private Runnable h;
    private boolean i;
    private com.netease.nimlib.qchat.f.a j;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16186a = new b();
    }

    public static b a() {
        return a.f16186a;
    }

    public String b() {
        if (TextUtils.isEmpty(this.f16184b)) {
            this.f16184b = UUID.randomUUID().toString();
        }
        return this.f16184b;
    }

    synchronized void c() {
        this.f16183a = StatusCode.INVALID;
        this.f16185c = 0;
        this.d = null;
        this.g = null;
        this.h = null;
        this.i = false;
        this.f = false;
        this.f16184b = null;
        com.netease.nimlib.qchat.f.a aVar = this.j;
        if (aVar != null) {
            aVar.a();
            this.j = null;
        }
    }

    public boolean d() {
        return this.f16183a != StatusCode.INVALID;
    }

    void e() {
        this.f16183a = StatusCode.UNLOGIN;
        this.f16185c = 200;
        this.f = false;
    }

    public StatusCode f() {
        return this.f16183a;
    }

    void g() {
        this.f = true;
    }

    boolean h() {
        return Boolean.TRUE.equals(Boolean.valueOf(this.f));
    }

    com.netease.nimlib.i.l i() {
        return this.d;
    }

    void j() {
        this.d = null;
    }

    com.netease.nimlib.i.l k() {
        return this.e;
    }

    public QChatLoginParam l() {
        return this.g;
    }

    public String m() {
        QChatLoginParam qChatLoginParam = this.g;
        if (qChatLoginParam == null) {
            return null;
        }
        return qChatLoginParam.getAppKey();
    }

    public String n() {
        QChatLoginParam qChatLoginParam = this.g;
        return qChatLoginParam == null ? "" : qChatLoginParam.getAccount();
    }

    public boolean o() {
        return this.i;
    }

    com.netease.nimlib.qchat.f.a p() {
        return this.j;
    }

    void q() {
        com.netease.nimlib.qchat.f.a aVar = this.j;
        if (aVar != null) {
            aVar.a();
        }
    }

    void r() {
        com.netease.nimlib.qchat.f.a aVar = this.j;
        if (aVar != null) {
            aVar.b();
            this.j = null;
        }
    }

    Runnable s() {
        return this.h;
    }

    void a(StatusCode statusCode) {
        this.f16183a = statusCode;
    }

    void a(int i) {
        this.f16185c = i;
    }

    void a(com.netease.nimlib.i.l lVar) {
        this.d = lVar;
    }

    void b(com.netease.nimlib.i.l lVar) {
        this.e = lVar;
    }

    void a(QChatLoginParam qChatLoginParam) {
        this.g = qChatLoginParam;
    }

    void a(boolean z) {
        this.i = z;
    }

    void a(Handler handler) {
        q();
        this.j = new com.netease.nimlib.qchat.f.a(handler);
    }

    void a(Runnable runnable) {
        this.h = runnable;
    }
}
