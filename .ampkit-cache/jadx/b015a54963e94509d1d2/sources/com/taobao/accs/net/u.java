package com.taobao.accs.net;

import android.content.Context;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class u extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ScheduledFuture<?> f18019c;

    protected u(Context context) {
        super(context);
    }

    @Override // com.taobao.accs.net.f
    protected void a(int i) {
        ScheduledFuture<?> scheduledFuture = this.f18019c;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f18019c = null;
        }
        long j = i;
        this.f18019c = ThreadPoolExecutorFactory.getScheduledExecutor().scheduleAtFixedRate(new v(this), j, j, TimeUnit.SECONDS);
    }
}
