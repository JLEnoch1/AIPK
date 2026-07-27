package r4;

import java.util.NoSuchElementException;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13290d;

    public b(int i6, int i7, int i8) {
        this.f13287a = i8;
        this.f13288b = i7;
        boolean z5 = true;
        if (i8 <= 0 ? i6 < i7 : i6 > i7) {
            z5 = false;
        }
        this.f13289c = z5;
        this.f13290d = z5 ? i6 : i7;
    }

    @Override // kotlin.collections.a0
    public int a() {
        int i6 = this.f13290d;
        if (i6 != this.f13288b) {
            this.f13290d = this.f13287a + i6;
        } else {
            if (!this.f13289c) {
                throw new NoSuchElementException();
            }
            this.f13289c = false;
        }
        return i6;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f13289c;
    }
}
