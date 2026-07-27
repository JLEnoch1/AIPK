package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public interface h22 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h22 f21725a = new a();

    class a implements h22 {
        a() {
        }

        @Override // defpackage.h22
        public long a() {
            throw new NoSuchElementException();
        }

        @Override // defpackage.h22
        public long b() {
            throw new NoSuchElementException();
        }

        @Override // defpackage.h22
        public boolean next() {
            return false;
        }
    }

    long a();

    long b();

    boolean next();
}
