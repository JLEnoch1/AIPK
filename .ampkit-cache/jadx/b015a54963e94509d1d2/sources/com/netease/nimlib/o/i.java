package com.netease.nimlib.o;

import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class i {

    private static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected long f15876a;

        private a() {
        }

        public long a() {
            return this.f15876a;
        }

        protected abstract void a(File file);

        public void a(List<String> list, long j, long j2) {
            if (list == null) {
                return;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                File[] fileArrListFiles = new File(it.next()).listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        long jLastModified = file.lastModified();
                        if ((j == 0 || jLastModified >= j) && (j2 == 0 || jLastModified <= j2)) {
                            a(file);
                        }
                    }
                }
            }
        }
    }

    public static long a(List<String> list, long j, long j2) {
        a aVar = new a() { // from class: com.netease.nimlib.o.i.1
            @Override // com.netease.nimlib.o.i.a
            protected void a(File file) {
                this.f15876a += file.length();
            }
        };
        aVar.a(list, j, j2);
        return aVar.a();
    }

    public static void b(List<String> list, long j, long j2) {
        new a() { // from class: com.netease.nimlib.o.i.2
            @Override // com.netease.nimlib.o.i.a
            protected void a(File file) {
                file.delete();
            }
        }.a(list, j, j2);
    }
}
