package com.taobao.accs.messenger;

import android.app.Service;
import android.os.Messenger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MessengerService extends Service {
    public static final String INTENT = "intent";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f17963a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Messenger f17964b = new Messenger(new b(this));

    static /* synthetic */ void a() {
    }
}
