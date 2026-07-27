package com.facebook.soloader;

import android.content.Context;
import com.facebook.soloader.i;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends i {

    private final class b extends i.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c[] f9139a;

        private final class a extends i.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f9141a;

            private a() {
            }

            @Override // com.facebook.soloader.i.e
            public boolean h() {
                return this.f9141a < b.this.f9139a.length;
            }

            @Override // com.facebook.soloader.i.e
            public i.d q() throws IOException {
                c[] cVarArr = b.this.f9139a;
                int i = this.f9141a;
                this.f9141a = i + 1;
                c cVar = cVarArr[i];
                FileInputStream fileInputStream = new FileInputStream(cVar.f9143c);
                try {
                    return new i.d(cVar, fileInputStream);
                } catch (Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00e4, code lost:
        
            throw new java.lang.RuntimeException("illegal line in exopackage metadata: [" + r11 + "]");
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        b(i iVar) throws IOException {
            BufferedReader bufferedReader;
            boolean z;
            File file = new File("/data/local/tmp/exopackage/" + d.this.f9150c.getPackageName() + "/native-libs/");
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            String[] strArrG = h.g();
            int length = strArrG.length;
            int i = 0;
            int i2 = 0;
            loop0: while (i2 < length) {
                String str = strArrG[i2];
                File file2 = new File(file, str);
                if (file2.isDirectory()) {
                    linkedHashSet.add(str);
                    File file3 = new File(file2, "metadata.txt");
                    if (file3.isFile()) {
                        FileReader fileReader = new FileReader(file3);
                        try {
                            bufferedReader = new BufferedReader(fileReader);
                        } finally {
                        }
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    bufferedReader.close();
                                    fileReader.close();
                                    break;
                                }
                                if (line.length() != 0) {
                                    int iIndexOf = line.indexOf(32);
                                    if (iIndexOf == -1) {
                                        break loop0;
                                    }
                                    String str2 = line.substring(i, iIndexOf) + ".so";
                                    int size = arrayList.size();
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= size) {
                                            z = false;
                                            break;
                                        } else {
                                            if (((c) arrayList.get(i3)).f9154a.equals(str2)) {
                                                z = true;
                                                break;
                                            }
                                            i3++;
                                        }
                                    }
                                    if (!z) {
                                        String strSubstring = line.substring(iIndexOf + 1);
                                        arrayList.add(new c(str2, strSubstring, new File(file2, strSubstring)));
                                    }
                                    i = 0;
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    try {
                                        bufferedReader.close();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        th.addSuppressed(th3);
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i2++;
                i = 0;
            }
            iVar.p((String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
            this.f9139a = (c[]) arrayList.toArray(new c[arrayList.size()]);
        }

        @Override // com.facebook.soloader.i.f
        protected i.c h() throws IOException {
            return new i.c(this.f9139a);
        }

        @Override // com.facebook.soloader.i.f
        protected i.e q() throws IOException {
            return new a();
        }
    }

    private static final class c extends i.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final File f9143c;

        c(String str, String str2, File file) {
            super(str, str2);
            this.f9143c = file;
        }
    }

    public d(Context context, String str) {
        super(context, str);
    }

    @Override // com.facebook.soloader.i
    protected i.f l() throws IOException {
        return new b(this);
    }
}
