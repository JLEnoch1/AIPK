package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class dt {

    public static final class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f388a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f389b;
        private boolean d;
        private boolean e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19390a = 0;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f390c = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19391b = 0;
        private boolean f = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<String> f387a = Collections.emptyList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f19392c = -1;

        public static a a(byte[] bArr) {
            return (a) new a().a(bArr);
        }

        public static a b(b bVar) {
            return new a().a(bVar);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f19392c < 0) {
                b();
            }
            return this.f19392c;
        }

        public a a(int i) {
            this.f388a = true;
            this.f19390a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public a a(b bVar) throws d {
            while (true) {
                int iM236a = bVar.m236a();
                if (iM236a == 0) {
                    return this;
                }
                if (iM236a == 8) {
                    a(bVar.c());
                } else if (iM236a == 16) {
                    a(bVar.m242a());
                } else if (iM236a == 24) {
                    b(bVar.m245b());
                } else if (iM236a == 32) {
                    b(bVar.m242a());
                } else if (iM236a == 42) {
                    a(bVar.m239a());
                } else if (!a(bVar, iM236a)) {
                    return this;
                }
            }
        }

        public a a(String str) {
            str.getClass();
            if (this.f387a.isEmpty()) {
                this.f387a = new ArrayList();
            }
            this.f387a.add(str);
            return this;
        }

        public a a(boolean z) {
            this.f389b = true;
            this.f390c = z;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public List<String> m332a() {
            return this.f387a;
        }

        @Override // com.xiaomi.push.e
        public void a(c cVar) {
            if (m333a()) {
                cVar.m287b(1, c());
            }
            if (m335c()) {
                cVar.m279a(2, m334b());
            }
            if (m336d()) {
                cVar.m274a(3, d());
            }
            if (f()) {
                cVar.m279a(4, m337e());
            }
            Iterator<String> it = m332a().iterator();
            while (it.hasNext()) {
                cVar.m278a(5, it.next());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m333a() {
            return this.f388a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            int iB = m333a() ? c.b(1, c()) + 0 : 0;
            if (m335c()) {
                iB += c.a(2, m334b());
            }
            if (m336d()) {
                iB += c.a(3, d());
            }
            if (f()) {
                iB += c.a(4, m337e());
            }
            Iterator<String> it = m332a().iterator();
            while (it.hasNext()) {
                iA += c.a(it.next());
            }
            int size = iB + iA + (m332a().size() * 1);
            this.f19392c = size;
            return size;
        }

        public a b(int i) {
            this.d = true;
            this.f19391b = i;
            return this;
        }

        public a b(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m334b() {
            return this.f390c;
        }

        public int c() {
            return this.f19390a;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m335c() {
            return this.f389b;
        }

        public int d() {
            return this.f19391b;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m336d() {
            return this.d;
        }

        public int e() {
            return this.f387a.size();
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m337e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }
    }
}
