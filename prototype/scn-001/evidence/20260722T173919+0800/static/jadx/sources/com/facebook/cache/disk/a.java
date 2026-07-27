package com.facebook.cache.disk;

import com.facebook.cache.disk.b;
import defpackage.wo0;

/* JADX INFO: loaded from: classes3.dex */
public class a implements wo0 {

    /* JADX INFO: renamed from: com.facebook.cache.disk.a$a, reason: collision with other inner class name */
    class C0405a implements e {
        C0405a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b.a aVar, b.a aVar2) {
            long timestamp = aVar.getTimestamp();
            long timestamp2 = aVar2.getTimestamp();
            if (timestamp < timestamp2) {
                return -1;
            }
            return timestamp2 == timestamp ? 0 : 1;
        }
    }

    @Override // defpackage.wo0
    public e get() {
        return new C0405a();
    }
}
