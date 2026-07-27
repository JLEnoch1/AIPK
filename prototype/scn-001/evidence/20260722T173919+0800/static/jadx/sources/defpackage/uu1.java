package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class uu1 implements nh3<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BufferedReader f26889a;

    public static final class a implements Iterator<String>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f26890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f26891b;

        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f26890a;
            this.f26890a = null;
            pn1.c(str);
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.f26890a == null && !this.f26891b) {
                String line = uu1.this.f26889a.readLine();
                this.f26890a = line;
                if (line == null) {
                    this.f26891b = true;
                }
            }
            return this.f26890a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public uu1(BufferedReader bufferedReader) {
        pn1.f(bufferedReader, "reader");
        this.f26889a = bufferedReader;
    }

    @Override // defpackage.nh3
    public Iterator<String> iterator() {
        return new a();
    }
}
