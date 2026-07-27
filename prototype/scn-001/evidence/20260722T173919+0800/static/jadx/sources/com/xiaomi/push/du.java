package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class du {

    public static final class a extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f393a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f395b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f397c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f399d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f401e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f402f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19393a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private long f391a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f392a = "";

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f394b = "";

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private String f396c = "";

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private String f398d = "";

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private String f400e = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19394b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f19395c = 0;
        private int d = 0;
        private String f = "";
        private int e = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.e < 0) {
                b();
            }
            return this.e;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public long m338a() {
            return this.f391a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public a m339a() {
            this.f402f = false;
            this.f398d = "";
            return this;
        }

        public a a(int i) {
            this.f393a = true;
            this.f19393a = i;
            return this;
        }

        public a a(long j) {
            this.f395b = true;
            this.f391a = j;
            return this;
        }

        @Override // com.xiaomi.push.e
        public a a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM236a = bVar.m236a();
                switch (iM236a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.m245b());
                        break;
                    case 16:
                        a(bVar.m246b());
                        break;
                    case 26:
                        a(bVar.m239a());
                        break;
                    case 34:
                        b(bVar.m239a());
                        break;
                    case 42:
                        c(bVar.m239a());
                        break;
                    case 50:
                        d(bVar.m239a());
                        break;
                    case 58:
                        e(bVar.m239a());
                        break;
                    case 64:
                        b(bVar.m245b());
                        break;
                    case 72:
                        c(bVar.m245b());
                        break;
                    case 80:
                        d(bVar.m245b());
                        break;
                    case 90:
                        f(bVar.m239a());
                        break;
                    default:
                        if (!a(bVar, iM236a)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        public a a(String str) {
            this.f397c = true;
            this.f392a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m340a() {
            return this.f392a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m341a()) {
                cVar.m274a(1, c());
            }
            if (m343b()) {
                cVar.m288b(2, m338a());
            }
            if (m345c()) {
                cVar.m278a(3, m340a());
            }
            if (m347d()) {
                cVar.m278a(4, m342b());
            }
            if (m349e()) {
                cVar.m278a(5, m344c());
            }
            if (m351f()) {
                cVar.m278a(6, m346d());
            }
            if (g()) {
                cVar.m278a(7, m348e());
            }
            if (h()) {
                cVar.m274a(8, d());
            }
            if (i()) {
                cVar.m274a(9, e());
            }
            if (j()) {
                cVar.m274a(10, f());
            }
            if (k()) {
                cVar.m278a(11, m350f());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m341a() {
            return this.f393a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m341a() ? 0 + com.xiaomi.push.c.a(1, c()) : 0;
            if (m343b()) {
                iA += com.xiaomi.push.c.b(2, m338a());
            }
            if (m345c()) {
                iA += com.xiaomi.push.c.a(3, m340a());
            }
            if (m347d()) {
                iA += com.xiaomi.push.c.a(4, m342b());
            }
            if (m349e()) {
                iA += com.xiaomi.push.c.a(5, m344c());
            }
            if (m351f()) {
                iA += com.xiaomi.push.c.a(6, m346d());
            }
            if (g()) {
                iA += com.xiaomi.push.c.a(7, m348e());
            }
            if (h()) {
                iA += com.xiaomi.push.c.a(8, d());
            }
            if (i()) {
                iA += com.xiaomi.push.c.a(9, e());
            }
            if (j()) {
                iA += com.xiaomi.push.c.a(10, f());
            }
            if (k()) {
                iA += com.xiaomi.push.c.a(11, m350f());
            }
            this.e = iA;
            return iA;
        }

        public a b(int i) {
            this.h = true;
            this.f19394b = i;
            return this;
        }

        public a b(String str) {
            this.f399d = true;
            this.f394b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m342b() {
            return this.f394b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m343b() {
            return this.f395b;
        }

        public int c() {
            return this.f19393a;
        }

        public a c(int i) {
            this.i = true;
            this.f19395c = i;
            return this;
        }

        public a c(String str) {
            this.f401e = true;
            this.f396c = str;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public String m344c() {
            return this.f396c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m345c() {
            return this.f397c;
        }

        public int d() {
            return this.f19394b;
        }

        public a d(int i) {
            this.j = true;
            this.d = i;
            return this;
        }

        public a d(String str) {
            this.f402f = true;
            this.f398d = str;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public String m346d() {
            return this.f398d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m347d() {
            return this.f399d;
        }

        public int e() {
            return this.f19395c;
        }

        public a e(String str) {
            this.g = true;
            this.f400e = str;
            return this;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public String m348e() {
            return this.f400e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m349e() {
            return this.f401e;
        }

        public int f() {
            return this.d;
        }

        public a f(String str) {
            this.k = true;
            this.f = str;
            return this;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public String m350f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m351f() {
            return this.f402f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }

        public boolean k() {
            return this.k;
        }
    }

    public static final class b extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f403a;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f405c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f406d;
        private boolean e;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f404b = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19396a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19397b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f19398c = 0;
        private int d = -1;

        public static b a(byte[] bArr) {
            return (b) new b().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d < 0) {
                b();
            }
            return this.d;
        }

        public b a(int i) {
            this.f405c = true;
            this.f19396a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public b a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM236a = bVar.m236a();
                if (iM236a == 0) {
                    return this;
                }
                if (iM236a == 8) {
                    a(bVar.m242a());
                } else if (iM236a == 24) {
                    a(bVar.m245b());
                } else if (iM236a == 32) {
                    b(bVar.m245b());
                } else if (iM236a == 40) {
                    c(bVar.m245b());
                } else if (!a(bVar, iM236a)) {
                    return this;
                }
            }
        }

        public b a(boolean z) {
            this.f403a = true;
            this.f404b = z;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m353b()) {
                cVar.m279a(1, m352a());
            }
            if (m354c()) {
                cVar.m274a(3, c());
            }
            if (m355d()) {
                cVar.m274a(4, d());
            }
            if (m356e()) {
                cVar.m274a(5, e());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m352a() {
            return this.f404b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m353b() ? 0 + com.xiaomi.push.c.a(1, m352a()) : 0;
            if (m354c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            if (m355d()) {
                iA += com.xiaomi.push.c.a(4, d());
            }
            if (m356e()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            this.d = iA;
            return iA;
        }

        public b b(int i) {
            this.f406d = true;
            this.f19397b = i;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m353b() {
            return this.f403a;
        }

        public int c() {
            return this.f19396a;
        }

        public b c(int i) {
            this.e = true;
            this.f19398c = i;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m354c() {
            return this.f405c;
        }

        public int d() {
            return this.f19397b;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m355d() {
            return this.f406d;
        }

        public int e() {
            return this.f19398c;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m356e() {
            return this.e;
        }
    }

    public static final class c extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f408a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f409b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f410c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f411d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f412e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f413f;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f407a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f19400b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f19401c = "";
        private String d = "";
        private String e = "";
        private String f = "";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19399a = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f19399a < 0) {
                b();
            }
            return this.f19399a;
        }

        @Override // com.xiaomi.push.e
        public c a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM236a = bVar.m236a();
                if (iM236a == 0) {
                    return this;
                }
                if (iM236a == 10) {
                    a(bVar.m239a());
                } else if (iM236a == 18) {
                    b(bVar.m239a());
                } else if (iM236a == 26) {
                    c(bVar.m239a());
                } else if (iM236a == 34) {
                    d(bVar.m239a());
                } else if (iM236a == 42) {
                    e(bVar.m239a());
                } else if (iM236a == 50) {
                    f(bVar.m239a());
                } else if (!a(bVar, iM236a)) {
                    return this;
                }
            }
        }

        public c a(String str) {
            this.f408a = true;
            this.f407a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m357a() {
            return this.f407a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m358a()) {
                cVar.m278a(1, m357a());
            }
            if (m360b()) {
                cVar.m278a(2, m359b());
            }
            if (m361c()) {
                cVar.m278a(3, c());
            }
            if (m362d()) {
                cVar.m278a(4, d());
            }
            if (m363e()) {
                cVar.m278a(5, e());
            }
            if (m364f()) {
                cVar.m278a(6, f());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m358a() {
            return this.f408a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m358a() ? 0 + com.xiaomi.push.c.a(1, m357a()) : 0;
            if (m360b()) {
                iA += com.xiaomi.push.c.a(2, m359b());
            }
            if (m361c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            if (m362d()) {
                iA += com.xiaomi.push.c.a(4, d());
            }
            if (m363e()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            if (m364f()) {
                iA += com.xiaomi.push.c.a(6, f());
            }
            this.f19399a = iA;
            return iA;
        }

        public c b(String str) {
            this.f409b = true;
            this.f19400b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m359b() {
            return this.f19400b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m360b() {
            return this.f409b;
        }

        public c c(String str) {
            this.f410c = true;
            this.f19401c = str;
            return this;
        }

        public String c() {
            return this.f19401c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m361c() {
            return this.f410c;
        }

        public c d(String str) {
            this.f411d = true;
            this.d = str;
            return this;
        }

        public String d() {
            return this.d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m362d() {
            return this.f411d;
        }

        public c e(String str) {
            this.f412e = true;
            this.e = str;
            return this;
        }

        public String e() {
            return this.e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m363e() {
            return this.f412e;
        }

        public c f(String str) {
            this.f413f = true;
            this.f = str;
            return this;
        }

        public String f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m364f() {
            return this.f413f;
        }
    }

    public static final class d extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f415a;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f417c;
        private boolean d;
        private boolean e;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f416b = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f414a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f19403b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f19404c = "";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19402a = -1;

        public static d a(byte[] bArr) {
            return (d) new d().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f19402a < 0) {
                b();
            }
            return this.f19402a;
        }

        @Override // com.xiaomi.push.e
        public d a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM236a = bVar.m236a();
                if (iM236a == 0) {
                    return this;
                }
                if (iM236a == 8) {
                    a(bVar.m242a());
                } else if (iM236a == 18) {
                    a(bVar.m239a());
                } else if (iM236a == 26) {
                    b(bVar.m239a());
                } else if (iM236a == 34) {
                    c(bVar.m239a());
                } else if (!a(bVar, iM236a)) {
                    return this;
                }
            }
        }

        public d a(String str) {
            this.f417c = true;
            this.f414a = str;
            return this;
        }

        public d a(boolean z) {
            this.f415a = true;
            this.f416b = z;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m365a() {
            return this.f414a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m368b()) {
                cVar.m279a(1, m366a());
            }
            if (m369c()) {
                cVar.m278a(2, m365a());
            }
            if (d()) {
                cVar.m278a(3, m367b());
            }
            if (e()) {
                cVar.m278a(4, c());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m366a() {
            return this.f416b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m368b() ? 0 + com.xiaomi.push.c.a(1, m366a()) : 0;
            if (m369c()) {
                iA += com.xiaomi.push.c.a(2, m365a());
            }
            if (d()) {
                iA += com.xiaomi.push.c.a(3, m367b());
            }
            if (e()) {
                iA += com.xiaomi.push.c.a(4, c());
            }
            this.f19402a = iA;
            return iA;
        }

        public d b(String str) {
            this.d = true;
            this.f19403b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m367b() {
            return this.f19403b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m368b() {
            return this.f415a;
        }

        public d c(String str) {
            this.e = true;
            this.f19404c = str;
            return this;
        }

        public String c() {
            return this.f19404c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m369c() {
            return this.f417c;
        }

        public boolean d() {
            return this.d;
        }

        public boolean e() {
            return this.e;
        }
    }

    public static final class e extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f420a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f422b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f424c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f426d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f427e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f428f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19405a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f419a = "";

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f421b = "";

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private String f423c = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19406b = 0;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private String f425d = "";
        private String e = "";
        private String f = "";

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f418a = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f19407c = 0;
        private int d = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d < 0) {
                b();
            }
            return this.d;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m370a() {
            return this.f418a;
        }

        public e a(int i) {
            this.f420a = true;
            this.f19405a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM236a = bVar.m236a();
                switch (iM236a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.c());
                        break;
                    case 18:
                        a(bVar.m239a());
                        break;
                    case 26:
                        b(bVar.m239a());
                        break;
                    case 34:
                        c(bVar.m239a());
                        break;
                    case 40:
                        b(bVar.m245b());
                        break;
                    case 50:
                        d(bVar.m239a());
                        break;
                    case 58:
                        e(bVar.m239a());
                        break;
                    case 66:
                        f(bVar.m239a());
                        break;
                    case 74:
                        b bVar2 = new b();
                        bVar.a(bVar2);
                        a(bVar2);
                        break;
                    case 80:
                        c(bVar.m245b());
                        break;
                    default:
                        if (!a(bVar, iM236a)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        public e a(b bVar) {
            bVar.getClass();
            this.i = true;
            this.f418a = bVar;
            return this;
        }

        public e a(String str) {
            this.f422b = true;
            this.f419a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m371a() {
            return this.f419a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m372a()) {
                cVar.m287b(1, c());
            }
            if (m374b()) {
                cVar.m278a(2, m371a());
            }
            if (m376c()) {
                cVar.m278a(3, m373b());
            }
            if (m378d()) {
                cVar.m278a(4, m375c());
            }
            if (m380e()) {
                cVar.m274a(5, d());
            }
            if (m381f()) {
                cVar.m278a(6, m377d());
            }
            if (g()) {
                cVar.m278a(7, m379e());
            }
            if (h()) {
                cVar.m278a(8, f());
            }
            if (i()) {
                cVar.m277a(9, (com.xiaomi.push.e) m370a());
            }
            if (j()) {
                cVar.m274a(10, e());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m372a() {
            return this.f420a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iB = m372a() ? 0 + com.xiaomi.push.c.b(1, c()) : 0;
            if (m374b()) {
                iB += com.xiaomi.push.c.a(2, m371a());
            }
            if (m376c()) {
                iB += com.xiaomi.push.c.a(3, m373b());
            }
            if (m378d()) {
                iB += com.xiaomi.push.c.a(4, m375c());
            }
            if (m380e()) {
                iB += com.xiaomi.push.c.a(5, d());
            }
            if (m381f()) {
                iB += com.xiaomi.push.c.a(6, m377d());
            }
            if (g()) {
                iB += com.xiaomi.push.c.a(7, m379e());
            }
            if (h()) {
                iB += com.xiaomi.push.c.a(8, f());
            }
            if (i()) {
                iB += com.xiaomi.push.c.a(9, (com.xiaomi.push.e) m370a());
            }
            if (j()) {
                iB += com.xiaomi.push.c.a(10, e());
            }
            this.d = iB;
            return iB;
        }

        public e b(int i) {
            this.f427e = true;
            this.f19406b = i;
            return this;
        }

        public e b(String str) {
            this.f424c = true;
            this.f421b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m373b() {
            return this.f421b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m374b() {
            return this.f422b;
        }

        public int c() {
            return this.f19405a;
        }

        public e c(int i) {
            this.j = true;
            this.f19407c = i;
            return this;
        }

        public e c(String str) {
            this.f426d = true;
            this.f423c = str;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public String m375c() {
            return this.f423c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m376c() {
            return this.f424c;
        }

        public int d() {
            return this.f19406b;
        }

        public e d(String str) {
            this.f428f = true;
            this.f425d = str;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public String m377d() {
            return this.f425d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m378d() {
            return this.f426d;
        }

        public int e() {
            return this.f19407c;
        }

        public e e(String str) {
            this.g = true;
            this.e = str;
            return this;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public String m379e() {
            return this.e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m380e() {
            return this.f427e;
        }

        public e f(String str) {
            this.h = true;
            this.f = str;
            return this;
        }

        public String f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m381f() {
            return this.f428f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }
    }

    public static final class f extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f431a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f19410c;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f430a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f19409b = "";

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f429a = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19408a = -1;

        public static f a(byte[] bArr) {
            return (f) new f().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f19408a < 0) {
                b();
            }
            return this.f19408a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m382a() {
            return this.f429a;
        }

        @Override // com.xiaomi.push.e
        public f a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM236a = bVar.m236a();
                if (iM236a == 0) {
                    return this;
                }
                if (iM236a == 10) {
                    a(bVar.m239a());
                } else if (iM236a == 18) {
                    b(bVar.m239a());
                } else if (iM236a == 26) {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                } else if (!a(bVar, iM236a)) {
                    return this;
                }
            }
        }

        public f a(b bVar) {
            bVar.getClass();
            this.f19410c = true;
            this.f429a = bVar;
            return this;
        }

        public f a(String str) {
            this.f431a = true;
            this.f430a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m383a() {
            return this.f430a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m384a()) {
                cVar.m278a(1, m383a());
            }
            if (m386b()) {
                cVar.m278a(2, m385b());
            }
            if (c()) {
                cVar.m277a(3, (com.xiaomi.push.e) m382a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m384a() {
            return this.f431a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m384a() ? 0 + com.xiaomi.push.c.a(1, m383a()) : 0;
            if (m386b()) {
                iA += com.xiaomi.push.c.a(2, m385b());
            }
            if (c()) {
                iA += com.xiaomi.push.c.a(3, (com.xiaomi.push.e) m382a());
            }
            this.f19408a = iA;
            return iA;
        }

        public f b(String str) {
            this.f432b = true;
            this.f19409b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m385b() {
            return this.f19409b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m386b() {
            return this.f432b;
        }

        public boolean c() {
            return this.f19410c;
        }
    }

    public static final class g extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f434a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f435b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f436c;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f433a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f19412b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f19413c = "";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19411a = -1;

        public static g a(byte[] bArr) {
            return (g) new g().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f19411a < 0) {
                b();
            }
            return this.f19411a;
        }

        @Override // com.xiaomi.push.e
        public g a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM236a = bVar.m236a();
                if (iM236a == 0) {
                    return this;
                }
                if (iM236a == 10) {
                    a(bVar.m239a());
                } else if (iM236a == 18) {
                    b(bVar.m239a());
                } else if (iM236a == 26) {
                    c(bVar.m239a());
                } else if (!a(bVar, iM236a)) {
                    return this;
                }
            }
        }

        public g a(String str) {
            this.f434a = true;
            this.f433a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m387a() {
            return this.f433a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m388a()) {
                cVar.m278a(1, m387a());
            }
            if (m390b()) {
                cVar.m278a(2, m389b());
            }
            if (m391c()) {
                cVar.m278a(3, c());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m388a() {
            return this.f434a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m388a() ? 0 + com.xiaomi.push.c.a(1, m387a()) : 0;
            if (m390b()) {
                iA += com.xiaomi.push.c.a(2, m389b());
            }
            if (m391c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            this.f19411a = iA;
            return iA;
        }

        public g b(String str) {
            this.f435b = true;
            this.f19412b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m389b() {
            return this.f19412b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m390b() {
            return this.f435b;
        }

        public g c(String str) {
            this.f436c = true;
            this.f19413c = str;
            return this;
        }

        public String c() {
            return this.f19413c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m391c() {
            return this.f436c;
        }
    }

    public static final class h extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f438a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f439b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19414a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f437a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19415b = -1;

        public static h a(byte[] bArr) {
            return (h) new h().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f19415b < 0) {
                b();
            }
            return this.f19415b;
        }

        public h a(int i) {
            this.f438a = true;
            this.f19414a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public h a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM236a = bVar.m236a();
                if (iM236a == 0) {
                    return this;
                }
                if (iM236a == 8) {
                    a(bVar.m245b());
                } else if (iM236a == 18) {
                    a(bVar.m239a());
                } else if (!a(bVar, iM236a)) {
                    return this;
                }
            }
        }

        public h a(String str) {
            this.f439b = true;
            this.f437a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m392a() {
            return this.f437a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m393a()) {
                cVar.m274a(1, c());
            }
            if (m394b()) {
                cVar.m278a(2, m392a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m393a() {
            return this.f438a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m393a() ? 0 + com.xiaomi.push.c.a(1, c()) : 0;
            if (m394b()) {
                iA += com.xiaomi.push.c.a(2, m392a());
            }
            this.f19415b = iA;
            return iA;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m394b() {
            return this.f439b;
        }

        public int c() {
            return this.f19414a;
        }
    }

    public static final class i extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f441a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f440a = com.xiaomi.push.a.f19261a;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19416a = -1;

        public static i a(byte[] bArr) {
            return (i) new i().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f19416a < 0) {
                b();
            }
            return this.f19416a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m395a() {
            return this.f440a;
        }

        public i a(com.xiaomi.push.a aVar) {
            this.f441a = true;
            this.f440a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public i a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM236a = bVar.m236a();
                if (iM236a == 0) {
                    return this;
                }
                if (iM236a == 10) {
                    a(bVar.m238a());
                } else if (!a(bVar, iM236a)) {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m396a()) {
                cVar.m276a(1, m395a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m396a() {
            return this.f441a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m396a() ? 0 + com.xiaomi.push.c.a(1, m395a()) : 0;
            this.f19416a = iA;
            return iA;
        }
    }

    public static final class j extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f19418b;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f442a = com.xiaomi.push.a.f19261a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f443a = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19417a = -1;

        public static j a(byte[] bArr) {
            return (j) new j().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f19417a < 0) {
                b();
            }
            return this.f19417a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m397a() {
            return this.f442a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m398a() {
            return this.f443a;
        }

        public j a(com.xiaomi.push.a aVar) {
            this.f444a = true;
            this.f442a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public j a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM236a = bVar.m236a();
                if (iM236a == 0) {
                    return this;
                }
                if (iM236a == 10) {
                    a(bVar.m238a());
                } else if (iM236a == 18) {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                } else if (!a(bVar, iM236a)) {
                    return this;
                }
            }
        }

        public j a(b bVar) {
            bVar.getClass();
            this.f19418b = true;
            this.f443a = bVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m399a()) {
                cVar.m276a(1, m397a());
            }
            if (m400b()) {
                cVar.m277a(2, (com.xiaomi.push.e) m398a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m399a() {
            return this.f444a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m399a() ? 0 + com.xiaomi.push.c.a(1, m397a()) : 0;
            if (m400b()) {
                iA += com.xiaomi.push.c.a(2, (com.xiaomi.push.e) m398a());
            }
            this.f19417a = iA;
            return iA;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m400b() {
            return this.f19418b;
        }
    }

    public static final class k extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f447a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f19421c;
        private boolean d;
        private boolean e;
        private boolean g;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f446a = "";

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f449b = "";

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private long f445a = 0;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private long f448b = 0;
        private boolean f = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19419a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19420b = -1;

        public static k a(byte[] bArr) {
            return (k) new k().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f19420b < 0) {
                b();
            }
            return this.f19420b;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public long m401a() {
            return this.f445a;
        }

        public k a(int i) {
            this.g = true;
            this.f19419a = i;
            return this;
        }

        public k a(long j) {
            this.f19421c = true;
            this.f445a = j;
            return this;
        }

        @Override // com.xiaomi.push.e
        public k a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM236a = bVar.m236a();
                if (iM236a == 0) {
                    return this;
                }
                if (iM236a == 10) {
                    a(bVar.m239a());
                } else if (iM236a == 18) {
                    b(bVar.m239a());
                } else if (iM236a == 24) {
                    a(bVar.m237a());
                } else if (iM236a == 32) {
                    b(bVar.m237a());
                } else if (iM236a == 40) {
                    a(bVar.m242a());
                } else if (iM236a == 48) {
                    a(bVar.m245b());
                } else if (!a(bVar, iM236a)) {
                    return this;
                }
            }
        }

        public k a(String str) {
            this.f447a = true;
            this.f446a = str;
            return this;
        }

        public k a(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m402a() {
            return this.f446a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m403a()) {
                cVar.m278a(1, m402a());
            }
            if (m406b()) {
                cVar.m278a(2, m405b());
            }
            if (m407c()) {
                cVar.m275a(3, m401a());
            }
            if (d()) {
                cVar.m275a(4, m404b());
            }
            if (f()) {
                cVar.m279a(5, e());
            }
            if (g()) {
                cVar.m274a(6, c());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m403a() {
            return this.f447a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m403a() ? 0 + com.xiaomi.push.c.a(1, m402a()) : 0;
            if (m406b()) {
                iA += com.xiaomi.push.c.a(2, m405b());
            }
            if (m407c()) {
                iA += com.xiaomi.push.c.a(3, m401a());
            }
            if (d()) {
                iA += com.xiaomi.push.c.a(4, m404b());
            }
            if (f()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            if (g()) {
                iA += com.xiaomi.push.c.a(6, c());
            }
            this.f19420b = iA;
            return iA;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public long m404b() {
            return this.f448b;
        }

        public k b(long j) {
            this.d = true;
            this.f448b = j;
            return this;
        }

        public k b(String str) {
            this.f450b = true;
            this.f449b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m405b() {
            return this.f449b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m406b() {
            return this.f450b;
        }

        public int c() {
            return this.f19419a;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m407c() {
            return this.f19421c;
        }

        public boolean d() {
            return this.d;
        }

        public boolean e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }

        public boolean g() {
            return this.g;
        }
    }
}
