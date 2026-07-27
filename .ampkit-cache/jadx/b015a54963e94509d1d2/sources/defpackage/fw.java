package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class fw extends cw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21382c;
    private int d;

    public fw(char c2, char c3, int i) {
        this.f21380a = i;
        this.f21381b = c3;
        boolean z = true;
        if (i <= 0 ? pn1.h(c2, c3) < 0 : pn1.h(c2, c3) > 0) {
            z = false;
        }
        this.f21382c = z;
        this.d = z ? c2 : c3;
    }

    @Override // defpackage.cw
    public char a() {
        int i = this.d;
        if (i != this.f21381b) {
            this.d = this.f21380a + i;
        } else {
            if (!this.f21382c) {
                throw new NoSuchElementException();
            }
            this.f21382c = false;
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f21382c;
    }
}
