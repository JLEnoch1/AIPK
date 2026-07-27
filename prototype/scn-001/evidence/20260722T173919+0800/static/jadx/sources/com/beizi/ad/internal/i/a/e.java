package com.beizi.ad.internal.i.a;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
abstract class e implements com.beizi.ad.internal.i.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f6673a = Executors.newSingleThreadExecutor();

    private class a implements Callable<Void> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final File f6675b;

        public a(File file) {
            this.f6675b = file;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            e.this.b(this.f6675b);
            return null;
        }
    }

    e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(File file) throws IOException {
        d.c(file);
        a(d.b(file.getParentFile()));
    }

    protected abstract boolean a(File file, long j, int i);

    @Override // com.beizi.ad.internal.i.a.a
    public void a(File file) throws IOException {
        this.f6673a.submit(new a(file));
    }

    private void a(List<File> list) {
        long jB = b(list);
        int size = list.size();
        for (File file : list) {
            if (!a(file, jB, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    jB -= length;
                }
            }
        }
    }

    private long b(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }
}
