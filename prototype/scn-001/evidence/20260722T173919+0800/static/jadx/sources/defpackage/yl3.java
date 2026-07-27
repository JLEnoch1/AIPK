package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class yl3 implements t13 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f28454a;

    private static class b implements c {
        private b() {
        }

        @Override // yl3.c
        public List<Integer> a() {
            return Collections.EMPTY_LIST;
        }

        @Override // yl3.c
        public int b() {
            return 0;
        }
    }

    public interface c {
        List<Integer> a();

        int b();
    }

    public yl3() {
        this(new b());
    }

    @Override // defpackage.t13
    public int a(int i) {
        List<Integer> listA = this.f28454a.a();
        if (listA == null || listA.isEmpty()) {
            return i + 1;
        }
        for (int i2 = 0; i2 < listA.size(); i2++) {
            if (listA.get(i2).intValue() > i) {
                return listA.get(i2).intValue();
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override // defpackage.t13
    public b33 b(int i) {
        return mk1.d(i, i >= this.f28454a.b(), false);
    }

    public yl3(c cVar) {
        this.f28454a = (c) kz2.g(cVar);
    }
}
