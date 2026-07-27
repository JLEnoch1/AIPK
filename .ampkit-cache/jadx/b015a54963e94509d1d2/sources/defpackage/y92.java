package defpackage;

import com.umeng.analytics.pro.cj;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class y92 {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Boolean f28329a;

        static a a(Map<String, Object> map) {
            a aVar = new a();
            aVar.f28329a = (Boolean) map.get("enabled");
            return aVar;
        }

        public void b(Boolean bool) {
            this.f28329a = bool;
        }

        Map<String, Object> c() {
            HashMap map = new HashMap();
            map.put("enabled", this.f28329a);
            return map;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Boolean f28330a;

        static b a(Map<String, Object> map) {
            b bVar = new b();
            bVar.f28330a = (Boolean) map.get(cj.q);
            return bVar;
        }

        public Boolean b() {
            return this.f28330a;
        }

        Map<String, Object> c() {
            HashMap map = new HashMap();
            map.put(cj.q, this.f28330a);
            return map;
        }
    }

    public interface c {
        void a(b bVar);

        a isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class d extends StandardMessageCodec {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f28331a = new d();

        private d() {
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        protected Object readValueOfType(byte b2, ByteBuffer byteBuffer) {
            return b2 != -128 ? b2 != -127 ? super.readValueOfType(b2, byteBuffer) : b.a((Map) readValue(byteBuffer)) : a.a((Map) readValue(byteBuffer));
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        protected void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            if (obj instanceof a) {
                byteArrayOutputStream.write(128);
                writeValue(byteArrayOutputStream, ((a) obj).c());
            } else if (!(obj instanceof b)) {
                super.writeValue(byteArrayOutputStream, obj);
            } else {
                byteArrayOutputStream.write(129);
                writeValue(byteArrayOutputStream, ((b) obj).c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Object> b(Throwable th) {
        HashMap map = new HashMap();
        map.put("message", th.toString());
        map.put("code", th.getClass().getSimpleName());
        map.put("details", null);
        return map;
    }
}
