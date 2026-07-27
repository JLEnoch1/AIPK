package com.netease.nimlib.log.d;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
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
    */
    public static void a(String str, String str2, String str3) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        C0555a c0555a;
        C0555a c0555a2;
        FileInputStream fileInputStream3 = null;
        try {
            try {
                File file = new File(str);
                File file2 = new File(str2);
                File file3 = new File(str3);
                fileInputStream2 = new FileInputStream(file);
                try {
                    fileInputStream = new FileInputStream(file2);
                    try {
                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3));
                        try {
                            c0555a = new C0555a(fileInputStream2);
                            c0555a2 = new C0555a(fileInputStream);
                        } catch (Exception e) {
                            e = e;
                            fileInputStream3 = fileInputStream2;
                            try {
                                e.printStackTrace();
                                if (fileInputStream3 != null) {
                                    try {
                                        fileInputStream3.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                if (bufferedOutputStream != null) {
                                    bufferedOutputStream.close();
                                }
                                a();
                            } catch (Throwable th) {
                                th = th;
                                if (fileInputStream3 != null) {
                                    try {
                                        fileInputStream3.close();
                                    } catch (IOException e4) {
                                        e4.printStackTrace();
                                    }
                                }
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                if (bufferedOutputStream != null) {
                                    throw th;
                                }
                                try {
                                    bufferedOutputStream.close();
                                    throw th;
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream3 = fileInputStream2;
                            if (fileInputStream3 != null) {
                            }
                            if (fileInputStream != null) {
                            }
                            if (bufferedOutputStream != null) {
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        bufferedOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = null;
                    }
                } catch (Exception e8) {
                    e = e8;
                    bufferedOutputStream = null;
                    fileInputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedOutputStream = null;
                    fileInputStream = null;
                }
            } catch (IOException e9) {
                e9.printStackTrace();
            }
        } catch (Exception e10) {
            e = e10;
            bufferedOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedOutputStream = null;
            fileInputStream = null;
        }
        while (true) {
            b bVarA = a(c0555a, c0555a2);
            if (bVarA == null) {
                break;
            } else {
                bufferedOutputStream.write(bVarA.a(), bVarA.c(), bVarA.b());
            }
            a();
        }
        bufferedOutputStream.flush();
        fileInputStream2.close();
        fileInputStream.close();
        bufferedOutputStream.close();
        a();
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
