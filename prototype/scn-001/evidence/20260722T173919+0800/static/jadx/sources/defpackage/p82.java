package defpackage;

import com.taobao.accs.common.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class p82 {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f25153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f25154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f25155c;
        private String d;
        private HashMap e;

        static a a(HashMap map) {
            a aVar = new a();
            aVar.f25153a = (String) map.get("asset");
            aVar.f25154b = (String) map.get("uri");
            aVar.f25155c = (String) map.get(Constants.KEY_PACKAGE_NAME);
            aVar.d = (String) map.get("formatHint");
            aVar.e = (HashMap) map.get("httpHeaders");
            return aVar;
        }

        public String b() {
            return this.f25153a;
        }

        public String c() {
            return this.d;
        }

        public HashMap d() {
            return this.e;
        }

        public String e() {
            return this.f25155c;
        }

        public String f() {
            return this.f25154b;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f25156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Boolean f25157b;

        static b a(HashMap map) {
            Long lValueOf;
            b bVar = new b();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            bVar.f25156a = lValueOf;
            bVar.f25157b = (Boolean) map.get("isLooping");
            return bVar;
        }

        public Boolean b() {
            return this.f25157b;
        }

        public Long c() {
            return this.f25156a;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Boolean f25158a;

        static c a(HashMap map) {
            c cVar = new c();
            cVar.f25158a = (Boolean) map.get("mixWithOthers");
            return cVar;
        }

        public Boolean b() {
            return this.f25158a;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f25159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Double f25160b;

        static d a(HashMap map) {
            Long lValueOf;
            d dVar = new d();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            dVar.f25159a = lValueOf;
            dVar.f25160b = (Double) map.get("speed");
            return dVar;
        }

        public Double b() {
            return this.f25160b;
        }

        public Long c() {
            return this.f25159a;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f25161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f25162b;

        static e a(HashMap map) {
            Long lValueOf;
            e eVar = new e();
            Object obj = map.get("textureId");
            Long lValueOf2 = null;
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            eVar.f25161a = lValueOf;
            Object obj2 = map.get("position");
            if (obj2 != null) {
                lValueOf2 = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
            }
            eVar.f25162b = lValueOf2;
            return eVar;
        }

        public Long b() {
            return this.f25162b;
        }

        public Long c() {
            return this.f25161a;
        }

        public void d(Long l) {
            this.f25162b = l;
        }

        HashMap e() {
            HashMap map = new HashMap();
            map.put("textureId", this.f25161a);
            map.put("position", this.f25162b);
            return map;
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f25163a;

        static f a(HashMap map) {
            Long lValueOf;
            f fVar = new f();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            fVar.f25163a = lValueOf;
            return fVar;
        }

        public Long b() {
            return this.f25163a;
        }

        public void c(Long l) {
            this.f25163a = l;
        }

        HashMap d() {
            HashMap map = new HashMap();
            map.put("textureId", this.f25163a);
            return map;
        }
    }

    public interface g {
        void a(b bVar);

        void b(e eVar);

        void c(f fVar);

        void d(d dVar);

        void e(h hVar);

        void f(f fVar);

        e g(f fVar);

        f h(a aVar);

        void i(c cVar);

        void initialize();

        void j(f fVar);
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f25164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Double f25165b;

        static h a(HashMap map) {
            Long lValueOf;
            h hVar = new h();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            hVar.f25164a = lValueOf;
            hVar.f25165b = (Double) map.get("volume");
            return hVar;
        }

        public Long b() {
            return this.f25164a;
        }

        public Double c() {
            return this.f25165b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HashMap b(Exception exc) {
        HashMap map = new HashMap();
        map.put("message", exc.toString());
        map.put("code", exc.getClass().getSimpleName());
        map.put("details", null);
        return map;
    }
}
