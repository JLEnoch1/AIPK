package com.taobao.accs.utl;

import anet.channel.util.ALog;
import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;

/* JADX INFO: loaded from: classes5.dex */
class a implements ILogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ALog.ILog f18056a;

    a(ALog.ILog iLog) {
        this.f18056a = iLog;
    }

    @Override // com.alibaba.sdk.android.logger.ILogger
    public void print(LogLevel logLevel, String str, String str2) {
        try {
            int i = b.f18057a[logLevel.ordinal()];
            if (i == 1) {
                this.f18056a.d(str, str2);
            } else if (i == 2) {
                this.f18056a.i(str, str2);
            } else if (i == 3) {
                this.f18056a.w(str, str2);
            } else if (i == 4) {
                this.f18056a.e(str, str2);
            }
        } catch (Throwable unused) {
        }
    }
}
