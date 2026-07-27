package com.mob.commons.cc;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class x {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected ArrayList<Object> f13404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected DataInputStream f13405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f13406c;

        public void a() throws Throwable {
            this.f13405b.readShort();
        }

        public <T> T b() throws Throwable {
            return (T) this.f13404a.get(this.f13405b.readShort());
        }

        public int c() {
            return this.f13406c;
        }

        private a(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i) {
            this.f13404a = arrayList;
            this.f13405b = dataInputStream;
            this.f13406c = i;
        }

        public void a(y yVar) throws Throwable {
            yVar.f13412b = (String) this.f13404a.get(this.f13405b.readShort());
            yVar.f13413c = this.f13405b.readShort();
        }
    }

    public static class b extends a {
        @Override // com.mob.commons.cc.x.a
        public void a() throws Throwable {
            this.f13405b.readInt();
        }

        @Override // com.mob.commons.cc.x.a
        public <T> T b() throws Throwable {
            return (T) this.f13404a.get(this.f13405b.readInt());
        }

        private b(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i) {
            super(arrayList, dataInputStream, i);
        }

        @Override // com.mob.commons.cc.x.a
        public void a(y yVar) throws Throwable {
            yVar.f13412b = (String) this.f13404a.get(this.f13405b.readInt());
            yVar.f13413c = this.f13405b.readInt();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f13407a;

        public c a(Object obj) {
            this.f13407a.a(obj);
            return this;
        }

        private c(Object obj) {
            this.f13407a = new d(obj);
        }

        public d a(String str, Object obj) {
            return this.f13407a.a(str, obj);
        }

        public d a(String str, Class<?> cls) {
            return this.f13407a.a(str, cls);
        }

        public void a() throws Throwable {
            this.f13407a.a();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayList<Object> f13408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList<Object> f13409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HashMap<String, Object> f13410c;
        private HashMap<String, Object> d;
        private String e;
        private HashMap<Class<?>, Class<? extends t<?>>> f;

        private d(Object obj) {
            ArrayList<Object> arrayList = new ArrayList<>();
            this.f13408a = arrayList;
            arrayList.add(obj);
            this.f13409b = new ArrayList<>();
            this.f13410c = new HashMap<>();
            this.d = new HashMap<>();
            this.f = new HashMap<>();
            this.f13410c.put("t_map", this.d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Object obj) {
            this.f13408a.add(obj);
        }

        public d a(String str, Object obj) {
            this.f13410c.put(str, obj);
            return this;
        }

        public d a(String str, Class<?> cls) {
            w.f13401a.put(str, cls);
            return this;
        }

        public d a(String str) {
            this.e = str;
            return this;
        }

        public <T> d a(Class<T> cls, Class<? extends t<T>> cls2) {
            this.f.put(cls, cls2);
            return this;
        }

        public void a() throws Throwable {
            byte[] bytes;
            InputStream byteArrayInputStream;
            ArrayList<y> arrayList = new ArrayList<>();
            String str = this.e;
            if (str != null) {
                bytes = str.getBytes("UTF-8");
                System.arraycopy(bytes, 0, new byte[16], 0, Math.min(bytes.length, 16));
            } else {
                bytes = null;
            }
            try {
                u uVar = new u();
                for (Object obj : this.f13408a) {
                    if (obj instanceof String) {
                        byteArrayInputStream = new FileInputStream((String) obj);
                    } else if (obj instanceof byte[]) {
                        byteArrayInputStream = new ByteArrayInputStream((byte[]) obj);
                    } else {
                        throw new ClassCastException("program is not string or byte array");
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    a(byteArrayInputStream, arrayList, uVar);
                    this.d.put("l_t", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
                for (Map.Entry<Class<?>, Class<? extends t<?>>> entry : this.f.entrySet()) {
                    uVar.a(entry.getKey(), entry.getValue());
                }
                new w(arrayList, this.f13409b).a(this.f13410c, uVar);
            } catch (Throwable th) {
                th = th;
                if (bytes != null) {
                    String string = th.getMessage() == null ? th.getClass().toString() : th.getMessage();
                    if (th instanceof v) {
                        th = th.getCause();
                    }
                    throw new v(a(bytes, string + " " + a(th)), th);
                }
                throw th;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0013, code lost:
        
            r0 = new java.io.StringWriter();
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
        
            r1 = new java.io.PrintWriter(r0);
            r5.printStackTrace(r1);
            r1.flush();
            r1.close();
            r5 = r0.toString();
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        
            r0.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        
            r5 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        
            r2 = r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private java.lang.String a(java.lang.Throwable r5) {
            /*
                r4 = this;
                java.lang.String r0 = ""
                if (r5 != 0) goto L5
                return r0
            L5:
                r1 = r5
            L6:
                r2 = 0
                if (r1 == 0) goto L13
                boolean r3 = r1 instanceof java.net.UnknownHostException     // Catch: java.lang.Throwable -> L31
                if (r3 == 0) goto Le
                return r0
            Le:
                java.lang.Throwable r1 = r1.getCause()     // Catch: java.lang.Throwable -> L31
                goto L6
            L13:
                java.io.StringWriter r0 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L31
                r0.<init>()     // Catch: java.lang.Throwable -> L31
                java.io.PrintWriter r1 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L2e
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L2e
                r5.printStackTrace(r1)     // Catch: java.lang.Throwable -> L2e
                r1.flush()     // Catch: java.lang.Throwable -> L2e
                r1.close()     // Catch: java.lang.Throwable -> L2e
                java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> L2e
                r0.close()     // Catch: java.lang.Throwable -> L2d
            L2d:
                return r5
            L2e:
                r5 = move-exception
                r2 = r0
                goto L32
            L31:
                r5 = move-exception
            L32:
                boolean r0 = r5 instanceof java.lang.OutOfMemoryError     // Catch: java.lang.Throwable -> L4c
                if (r0 == 0) goto L42
                java.lang.String r5 = "023(glMhk'gn<kfe2gjhefl^fehWgn7k+flfk_gTglkhfmfmfh"
                java.lang.String r5 = com.mob.commons.l.a(r5)     // Catch: java.lang.Throwable -> L4c
                if (r2 == 0) goto L41
                r2.close()     // Catch: java.lang.Throwable -> L41
            L41:
                return r5
            L42:
                java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L4c
                if (r2 == 0) goto L4b
                r2.close()     // Catch: java.lang.Throwable -> L4b
            L4b:
                return r5
            L4c:
                r5 = move-exception
                if (r2 == 0) goto L52
                r2.close()     // Catch: java.lang.Throwable -> L52
            L52:
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.cc.x.d.a(java.lang.Throwable):java.lang.String");
        }

        private String a(byte[] bArr, String str) {
            Cipher cipher;
            if (bArr == null) {
                return str;
            }
            try {
                byte[] bytes = str.getBytes("UTF-8");
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, com.mob.commons.l.a("003+hfikgn"));
                StringBuilder sb = new StringBuilder();
                sb.append(com.mob.commons.l.a("003Uhfikgn"));
                sb.append(com.mob.commons.l.a("003n@ikgf"));
                sb.append(com.mob.commons.l.a("008EhlVnHinkegfgnkmin"));
                sb.append(com.mob.commons.l.a("006f)fefefk0g6gl"));
                Provider provider = Security.getProvider(com.mob.commons.l.a("002+hlgf"));
                if (provider != null) {
                    cipher = Cipher.getInstance(sb.toString(), provider);
                } else {
                    cipher = Cipher.getInstance(sb.toString(), com.mob.commons.l.a("002Qhlgf"));
                }
                cipher.init(1, secretKeySpec);
                byte[] bArr2 = new byte[cipher.getOutputSize(bytes.length)];
                cipher.doFinal(bArr2, cipher.update(bytes, 0, bytes.length, bArr2, 0));
                return new BigInteger(1, bArr2).toString(16);
            } catch (Throwable unused) {
                return "";
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:107:0x01ec A[Catch: all -> 0x01f3, TRY_ENTER, TryCatch #7 {all -> 0x01f3, blocks: (B:107:0x01ec, B:108:0x01f0), top: B:127:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x01f0 A[Catch: all -> 0x01f3, TRY_LEAVE, TryCatch #7 {all -> 0x01f3, blocks: (B:107:0x01ec, B:108:0x01f0), top: B:127:0x01ea }] */
        /* JADX WARN: Type inference failed for: r2v1, types: [com.mob.commons.cc.x$1] */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void a(java.io.InputStream r16, java.util.ArrayList<com.mob.commons.cc.y> r17, com.mob.commons.cc.u r18) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 500
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.cc.x.d.a(java.io.InputStream, java.util.ArrayList, com.mob.commons.cc.u):void");
        }
    }

    private x() {
    }

    public static int a() {
        return 70;
    }

    public static c a(String... strArr) {
        return a((Object[]) strArr);
    }

    public static c a(byte[]... bArr) {
        return a((Object[]) bArr);
    }

    private static c a(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        c cVar = new c(objArr[0]);
        for (int i = 1; i < objArr.length; i++) {
            cVar.a(objArr[i]);
        }
        return cVar;
    }
}
