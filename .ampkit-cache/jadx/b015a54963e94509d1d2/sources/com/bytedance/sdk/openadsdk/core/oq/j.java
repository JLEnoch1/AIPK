package com.bytedance.sdk.openadsdk.core.oq;

import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.oq.tl;
import com.bytedance.sdk.component.utils.m;
import com.bytedance.sdk.component.utils.vl;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.oq.j$j, reason: collision with other inner class name */
    private class CallableC0345j implements Callable<Void> {
        private final File xt;

        private CallableC0345j(File file) {
            this.xt = file;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            j.this.xt(this.xt);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(File file) throws IOException {
        try {
            m.xt(file);
        } catch (Throwable unused) {
        }
        List<File> listJ = m.j(file.getParentFile());
        vl.r("splashLoadAd", "LruDiskFile touchInBackground files.size() " + listJ.size());
        j(listJ);
    }

    protected abstract void j(List<File> list);

    protected abstract boolean j(long j, int i);

    protected abstract boolean j(File file, long j, int i);

    public void j(File file) throws IOException {
        final tl tlVar = new tl(new CallableC0345j(file), 1, 2);
        ae.xt(new g("touch", tlVar.j()) { // from class: com.bytedance.sdk.openadsdk.core.oq.j.1
            @Override // java.lang.Runnable
            public void run() {
                tlVar.run();
            }
        });
    }

    long xt(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }
}
