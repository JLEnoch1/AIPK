package com.taobao.accs.utl;

import anet.channel.util.ALog;

/* JADX INFO: loaded from: classes5.dex */
public class k implements ALog.ILog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ALog.ILog f18069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f18070b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public interface a {
        void a(String str);
    }

    public k(ALog.ILog iLog, a aVar) {
        this.f18069a = iLog;
        this.f18070b = aVar;
    }

    @Override // anet.channel.util.ALog.ILog
    public void d(String str, String str2) {
        this.f18069a.d(str, str2);
        this.f18070b.a(str2);
    }

    @Override // anet.channel.util.ALog.ILog
    public void e(String str, String str2) {
        this.f18069a.e(str, str2);
        this.f18070b.a(str2);
    }

    @Override // anet.channel.util.ALog.ILog
    public void i(String str, String str2) {
        this.f18069a.i(str, str2);
        this.f18070b.a(str2);
    }

    @Override // anet.channel.util.ALog.ILog
    public boolean isPrintLog(int i) {
        return true;
    }

    @Override // anet.channel.util.ALog.ILog
    public boolean isValid() {
        return true;
    }

    @Override // anet.channel.util.ALog.ILog
    public void setLogLevel(int i) {
    }

    @Override // anet.channel.util.ALog.ILog
    public void w(String str, String str2) {
        this.f18069a.w(str, str2);
        this.f18070b.a(str2);
    }

    @Override // anet.channel.util.ALog.ILog
    public void e(String str, String str2, Throwable th) {
        this.f18069a.e(str, str2, th);
        this.f18070b.a(str2 + " " + th.getMessage());
    }

    @Override // anet.channel.util.ALog.ILog
    public void w(String str, String str2, Throwable th) {
        this.f18069a.w(str, str2, th);
        this.f18070b.a(str2 + " " + th.getMessage());
    }
}
