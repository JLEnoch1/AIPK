package com.facebook.soloader;

import android.content.Context;
import com.facebook.soloader.i;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class e extends i {
    protected final File g;
    protected final String h;

    private static final class b extends i.b implements Comparable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ZipEntry f9144c;
        final int d;

        b(String str, ZipEntry zipEntry, int i) {
            super(str, a(zipEntry));
            this.f9144c = zipEntry;
            this.d = i;
        }

        private static String a(ZipEntry zipEntry) {
            return String.format("pseudo-zip-hash-1-%s-%s-%s-%s", zipEntry.getName(), Long.valueOf(zipEntry.getSize()), Long.valueOf(zipEntry.getCompressedSize()), Long.valueOf(zipEntry.getCrc()));
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f9154a.compareTo(((b) obj).f9154a);
        }
    }

    protected class c extends i.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private b[] f9145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ZipFile f9146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final i f9147c;

        private final class a extends i.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f9148a;

            private a() {
            }

            @Override // com.facebook.soloader.i.e
            public boolean h() {
                c.this.A();
                return this.f9148a < c.this.f9145a.length;
            }

            @Override // com.facebook.soloader.i.e
            public i.d q() throws IOException {
                c.this.A();
                b[] bVarArr = c.this.f9145a;
                int i = this.f9148a;
                this.f9148a = i + 1;
                b bVar = bVarArr[i];
                InputStream inputStream = c.this.f9146b.getInputStream(bVar.f9144c);
                try {
                    return new i.d(bVar, inputStream);
                } catch (Throwable th) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            }
        }

        c(i iVar) throws IOException {
            this.f9146b = new ZipFile(e.this.g);
            this.f9147c = iVar;
        }

        final b[] A() {
            if (this.f9145a == null) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                HashMap map = new HashMap();
                Pattern patternCompile = Pattern.compile(e.this.h);
                String[] strArrG = h.g();
                Enumeration<? extends ZipEntry> enumerationEntries = this.f9146b.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Matcher matcher = patternCompile.matcher(zipEntryNextElement.getName());
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(2);
                        int iD = h.d(strArrG, strGroup);
                        if (iD >= 0) {
                            linkedHashSet.add(strGroup);
                            b bVar = (b) map.get(strGroup2);
                            if (bVar == null || iD < bVar.d) {
                                map.put(strGroup2, new b(strGroup2, zipEntryNextElement, iD));
                            }
                        }
                    }
                }
                this.f9147c.p((String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
                b[] bVarArr = (b[]) map.values().toArray(new b[map.size()]);
                Arrays.sort(bVarArr);
                int i = 0;
                for (int i2 = 0; i2 < bVarArr.length; i2++) {
                    b bVar2 = bVarArr[i2];
                    if (D(bVar2.f9144c, bVar2.f9154a)) {
                        i++;
                    } else {
                        bVarArr[i2] = null;
                    }
                }
                b[] bVarArr2 = new b[i];
                int i3 = 0;
                for (b bVar3 : bVarArr) {
                    if (bVar3 != null) {
                        bVarArr2[i3] = bVar3;
                        i3++;
                    }
                }
                this.f9145a = bVarArr2;
            }
            return this.f9145a;
        }

        protected boolean D(ZipEntry zipEntry, String str) {
            throw null;
        }

        @Override // com.facebook.soloader.i.f, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f9146b.close();
        }

        @Override // com.facebook.soloader.i.f
        protected final i.c h() throws IOException {
            return new i.c(A());
        }

        @Override // com.facebook.soloader.i.f
        protected final i.e q() throws IOException {
            return new a();
        }
    }

    public e(Context context, String str, File file, String str2) {
        super(context, str);
        this.g = file;
        this.h = str2;
    }
}
