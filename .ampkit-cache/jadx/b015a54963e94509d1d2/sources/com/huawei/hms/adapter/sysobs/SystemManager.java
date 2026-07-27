package com.huawei.hms.adapter.sysobs;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class SystemManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SystemManager f12099a = new SystemManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f12100b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static SystemNotifier f12101c = new a();

    public static SystemManager getInstance() {
        return f12099a;
    }

    public static SystemNotifier getSystemNotifier() {
        return f12101c;
    }

    public void notifyNoticeResult(int i) {
        f12101c.notifyNoticeObservers(i);
    }

    public void notifyResolutionResult(Intent intent, String str) {
        f12101c.notifyObservers(intent, str);
    }

    public void notifyUpdateResult(int i) {
        f12101c.notifyObservers(i);
    }

    public static class a implements SystemNotifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<SystemObserver> f12102a = new ArrayList();

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyNoticeObservers(int i) {
            synchronized (SystemManager.f12100b) {
                Iterator<SystemObserver> it = this.f12102a.iterator();
                while (it.hasNext()) {
                    if (it.next().onNoticeResult(i)) {
                        it.remove();
                    }
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(Intent intent, String str) {
            synchronized (SystemManager.f12100b) {
                Iterator<SystemObserver> it = this.f12102a.iterator();
                while (it.hasNext()) {
                    if (it.next().onSolutionResult(intent, str)) {
                        it.remove();
                    }
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void registerObserver(SystemObserver systemObserver) {
            if (systemObserver == null || this.f12102a.contains(systemObserver)) {
                return;
            }
            synchronized (SystemManager.f12100b) {
                this.f12102a.add(systemObserver);
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void unRegisterObserver(SystemObserver systemObserver) {
            synchronized (SystemManager.f12100b) {
                this.f12102a.remove(systemObserver);
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(int i) {
            synchronized (SystemManager.f12100b) {
                Iterator<SystemObserver> it = this.f12102a.iterator();
                while (it.hasNext()) {
                    if (it.next().onUpdateResult(i)) {
                        it.remove();
                    }
                }
            }
        }
    }
}
