package com.netease.nimlib.log.d;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f15391a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f15392b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f15393c;
    private static b d;

    private static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f15397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f15399c;
        private int d;

        public b(byte[] bArr, int i, int i2) {
            this.d = 18;
            this.f15397a = bArr;
            this.f15398b = i2;
            this.f15399c = i;
            this.d = Math.min(18, i2);
        }

        public byte[] a() {
            return this.f15397a;
        }

        public int b() {
            return this.f15398b;
        }

        public int c() {
            return this.f15399c;
        }

        public int d() {
            return this.d;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (bVar == null) {
                return 1;
            }
            if (d() != bVar.d()) {
                return this.d - bVar.d();
            }
            int iC = bVar.c();
            for (int i = 0; i < this.d; i++) {
                byte b2 = this.f15397a[this.f15399c + i];
                byte b3 = bVar.a()[i + iC];
                if (b2 != b3) {
                    return b2 - b3;
                }
            }
            return 0;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(5:77|3|93|4|(4:98|5|96|6))|(5:7|(1:9)(1:100)|76|55|56)|10|81|11|79|15|19|76|55|56|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        r6.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        r6.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0094 -> B:76:0x0097). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(java.lang.String r5, java.lang.String r6, java.lang.String r7) throws java.lang.Throwable {
        /*
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L73
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L73
            java.io.File r5 = new java.io.File     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L73
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L73
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L73
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L73
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L73
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L73
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            java.io.BufferedOutputStream r5 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            com.netease.nimlib.log.d.a$a r6 = new com.netease.nimlib.log.d.a$a     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            com.netease.nimlib.log.d.a$a r0 = new com.netease.nimlib.log.d.a$a     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
        L2e:
            com.netease.nimlib.log.d.a$b r2 = a(r6, r0)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            if (r2 == 0) goto L44
            byte[] r3 = r2.a()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            int r4 = r2.c()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            int r2 = r2.b()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r5.write(r3, r4, r2)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            goto L2e
        L44:
            r5.flush()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r7.close()     // Catch: java.io.IOException -> L4b
            goto L4f
        L4b:
            r6 = move-exception
            r6.printStackTrace()
        L4f:
            r1.close()     // Catch: java.io.IOException -> L53
            goto L57
        L53:
            r6 = move-exception
            r6.printStackTrace()
        L57:
            r5.close()     // Catch: java.io.IOException -> L93
            goto L97
        L5b:
            r6 = move-exception
            goto L68
        L5d:
            r6 = move-exception
            goto L6d
        L5f:
            r6 = move-exception
            r5 = r0
            goto L68
        L62:
            r6 = move-exception
            r5 = r0
            goto L6d
        L65:
            r6 = move-exception
            r5 = r0
            r1 = r5
        L68:
            r0 = r7
            goto L9c
        L6a:
            r6 = move-exception
            r5 = r0
            r1 = r5
        L6d:
            r0 = r7
            goto L76
        L6f:
            r6 = move-exception
            r5 = r0
            r1 = r5
            goto L9c
        L73:
            r6 = move-exception
            r5 = r0
            r1 = r5
        L76:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L83
            r0.close()     // Catch: java.io.IOException -> L7f
            goto L83
        L7f:
            r6 = move-exception
            r6.printStackTrace()
        L83:
            if (r1 == 0) goto L8d
            r1.close()     // Catch: java.io.IOException -> L89
            goto L8d
        L89:
            r6 = move-exception
            r6.printStackTrace()
        L8d:
            if (r5 == 0) goto L97
            r5.close()     // Catch: java.io.IOException -> L93
            goto L97
        L93:
            r5 = move-exception
            r5.printStackTrace()
        L97:
            a()
            return
        L9b:
            r6 = move-exception
        L9c:
            if (r0 == 0) goto La6
            r0.close()     // Catch: java.io.IOException -> La2
            goto La6
        La2:
            r7 = move-exception
            r7.printStackTrace()
        La6:
            if (r1 == 0) goto Lb0
            r1.close()     // Catch: java.io.IOException -> Lac
            goto Lb0
        Lac:
            r7 = move-exception
            r7.printStackTrace()
        Lb0:
            if (r5 == 0) goto Lba
            r5.close()     // Catch: java.io.IOException -> Lb6
            goto Lba
        Lb6:
            r5 = move-exception
            r5.printStackTrace()
        Lba:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.log.d.a.a(java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: renamed from: com.netease.nimlib.log.d.a$a, reason: collision with other inner class name */
    private static class C0555a {
        private InputStream f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f15394a = 8192;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f15395b = new byte[8192];
        private int d = -1;
        private int e = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<Integer> f15396c = new LinkedList();

        public C0555a(InputStream inputStream) {
            this.f = inputStream;
        }

        private int b() throws IOException {
            while (this.f15396c.size() == 0) {
                int iC = c();
                if (iC < 0) {
                    return -1;
                }
                int i = this.f.read(this.f15395b, iC, this.f15394a - iC);
                this.e = i;
                if (i <= 0 || a(iC, i)) {
                    return -1;
                }
                a(iC);
                this.d = -1;
            }
            return this.e;
        }

        private int c() {
            if (this.e <= 0) {
                return 0;
            }
            int i = this.f15394a;
            int i2 = this.d;
            int i3 = (i - i2) - 1;
            if (i2 == -1) {
                if (i >= 131072) {
                    return -1;
                }
                this.f15394a = i << 1;
            }
            byte[] bArr = new byte[this.f15394a];
            System.arraycopy(this.f15395b, i2 + 1, bArr, 0, i3);
            this.f15395b = bArr;
            return i3;
        }

        public b a() {
            byte b2;
            while (b() > 0) {
                try {
                    int iIntValue = this.f15396c.remove(0).intValue();
                    int i = this.d;
                    int i2 = iIntValue - i;
                    if (i2 >= 18) {
                        if (b(i, i2)) {
                            this.d = iIntValue;
                        } else {
                            int i3 = iIntValue + 1;
                            if (i3 == this.f15394a || (b2 = this.f15395b[i3]) == 48 || b2 == 49 || b2 == 0) {
                                b bVar = new b(this.f15395b, this.d + 1, i2);
                                this.d = iIntValue;
                                return bVar;
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
            return null;
        }

        private boolean b(int i, int i2) {
            byte[] bArr = this.f15395b;
            return bArr[i + 1] == 0 || bArr[(i2 / 2) + i] == 0 || bArr[(i + i2) - 1] == 0;
        }

        private void a(int i) {
            int i2 = this.e + i;
            while (i < i2) {
                if (this.f15395b[i] == 10) {
                    this.f15396c.add(Integer.valueOf(i));
                    i += 54;
                }
                i++;
            }
        }

        private boolean a(int i, int i2) {
            byte[] bArr = this.f15395b;
            return bArr[i] == 0 && bArr[(i2 / 2) + i] == 0 && bArr[(this.e + i) - 1] == 0;
        }
    }

    private static void a() {
        d = null;
        f15391a = false;
        f15392b = false;
        f15393c = 0;
    }

    private static b a(C0555a c0555a, C0555a c0555a2) {
        if (f15392b) {
            if (!f15391a) {
                c0555a = c0555a2;
            }
            return c0555a.a();
        }
        if (d == null) {
            b bVarA = c0555a.a();
            b bVarA2 = c0555a2.a();
            boolean z = bVarA.compareTo(bVarA2) <= 0;
            f15391a = z;
            d = z ? bVarA2 : bVarA;
            return z ? bVarA : bVarA2;
        }
        b bVarA3 = f15391a ? c0555a.a() : c0555a2.a();
        if (bVarA3 == null) {
            f15392b = true;
            b bVar = d;
            f15391a = !f15391a;
            return bVar;
        }
        if (f15393c < 25 && bVarA3.compareTo(d) <= 0) {
            f15393c++;
            return bVarA3;
        }
        b bVar2 = d;
        d = bVarA3;
        f15391a = !f15391a;
        f15393c = 0;
        return bVar2;
    }
}
