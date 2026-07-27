package com.google.common.base;

import defpackage.dw;
import defpackage.nz2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dw f11030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f11031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f11032c;
    private final int d;

    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ dw f11033a;

        /* JADX INFO: renamed from: com.google.common.base.h$a$a, reason: collision with other inner class name */
        class C0452a extends b {
            C0452a(h hVar, CharSequence charSequence) {
                super(hVar, charSequence);
            }

            @Override // com.google.common.base.h.b
            int e(int i) {
                return i + 1;
            }

            @Override // com.google.common.base.h.b
            int g(int i) {
                return a.this.f11033a.e(this.f11034c, i);
            }
        }

        a(dw dwVar) {
            this.f11033a = dwVar;
        }

        @Override // com.google.common.base.h.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(h hVar, CharSequence charSequence) {
            return new C0452a(hVar, charSequence);
        }
    }

    private static abstract class b extends AbstractIterator<String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final CharSequence f11034c;
        final dw d;
        final boolean e;
        int f = 0;
        int g;

        protected b(h hVar, CharSequence charSequence) {
            this.d = hVar.f11030a;
            this.e = hVar.f11031b;
            this.g = hVar.d;
            this.f11034c = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.AbstractIterator
        @CheckForNull
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a() {
            int iG;
            int i = this.f;
            while (true) {
                int i2 = this.f;
                if (i2 == -1) {
                    return b();
                }
                iG = g(i2);
                if (iG == -1) {
                    iG = this.f11034c.length();
                    this.f = -1;
                } else {
                    this.f = e(iG);
                }
                int i3 = this.f;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.f = i4;
                    if (i4 > this.f11034c.length()) {
                        this.f = -1;
                    }
                } else {
                    while (i < iG && this.d.g(this.f11034c.charAt(i))) {
                        i++;
                    }
                    while (iG > i && this.d.g(this.f11034c.charAt(iG - 1))) {
                        iG--;
                    }
                    if (!this.e || i != iG) {
                        break;
                    }
                    i = this.f;
                }
            }
            int i5 = this.g;
            if (i5 == 1) {
                iG = this.f11034c.length();
                this.f = -1;
                while (iG > i && this.d.g(this.f11034c.charAt(iG - 1))) {
                    iG--;
                }
            } else {
                this.g = i5 - 1;
            }
            return this.f11034c.subSequence(i, iG).toString();
        }

        abstract int e(int i);

        abstract int g(int i);
    }

    private interface c {
        Iterator<String> a(h hVar, CharSequence charSequence);
    }

    private h(c cVar) {
        this(cVar, false, dw.i(), Integer.MAX_VALUE);
    }

    public static h d(char c2) {
        return e(dw.f(c2));
    }

    public static h e(dw dwVar) {
        nz2.p(dwVar);
        return new h(new a(dwVar));
    }

    private Iterator<String> g(CharSequence charSequence) {
        return this.f11032c.a(this, charSequence);
    }

    public List<String> f(CharSequence charSequence) {
        nz2.p(charSequence);
        Iterator<String> itG = g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itG.hasNext()) {
            arrayList.add(itG.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    private h(c cVar, boolean z, dw dwVar, int i) {
        this.f11032c = cVar;
        this.f11031b = z;
        this.f11030a = dwVar;
        this.d = i;
    }
}
