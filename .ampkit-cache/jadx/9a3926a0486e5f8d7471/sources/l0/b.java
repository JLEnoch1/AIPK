package l0;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes.dex */
final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f11615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f11617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RandomAccessFile f11618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FileChannel f11619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FileLock f11620f;

    class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    /* JADX INFO: renamed from: l0.b$b, reason: collision with other inner class name */
    private static class C0189b extends File {
        public long crc;

        public C0189b(File file, String str) {
            super(file, str);
            this.crc = -1L;
        }
    }

    b(File file, File file2) {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f11615a = file;
        this.f11617c = file2;
        this.f11616b = f(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f11618d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f11619e = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f11620f = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e6) {
                e = e6;
                b(this.f11619e);
                throw e;
            } catch (Error e7) {
                e = e7;
                b(this.f11619e);
                throw e;
            } catch (RuntimeException e8) {
                e = e8;
                b(this.f11619e);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e9) {
            b(this.f11618d);
            throw e9;
        }
    }

    private void a() {
        File[] fileArrListFiles = this.f11617c.listFiles(new a());
        if (fileArrListFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.f11617c.getPath() + ").");
            return;
        }
        for (File file : fileArrListFiles) {
            Log.i("MultiDex", "Trying to delete old file " + file.getPath() + " of size " + file.length());
            if (file.delete()) {
                Log.i("MultiDex", "Deleted old file " + file.getPath());
            } else {
                Log.w("MultiDex", "Failed to delete old file " + file.getPath());
            }
        }
    }

    private static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e6) {
            Log.w("MultiDex", "Failed to close resource", e6);
        }
    }

    private static void c(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        Log.i("MultiDex", "Extracting " + fileCreateTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
                while (true) {
                    int i6 = inputStream.read(bArr);
                    if (i6 == -1) {
                        break;
                    } else {
                        zipOutputStream.write(bArr, 0, i6);
                    }
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + file.getPath());
                if (fileCreateTempFile.renameTo(file)) {
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } finally {
            b(inputStream);
            fileCreateTempFile.delete();
        }
    }

    private static SharedPreferences d(Context context) {
        return context.getSharedPreferences("multidex.version", 4);
    }

    private static long e(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    private static long f(File file) throws IOException {
        long jC = c.c(file);
        return jC == -1 ? jC - 1 : jC;
    }

    private static boolean g(Context context, File file, long j6, String str) {
        SharedPreferences sharedPreferencesD = d(context);
        if (sharedPreferencesD.getLong(str + "timestamp", -1L) == e(file)) {
            if (sharedPreferencesD.getLong(str + "crc", -1L) == j6) {
                return false;
            }
        }
        return true;
    }

    private List i(Context context, String str) throws IOException {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f11615a.getName() + ".classes";
        SharedPreferences sharedPreferencesD = d(context);
        int i6 = sharedPreferencesD.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i6 + (-1));
        int i7 = 2;
        while (i7 <= i6) {
            C0189b c0189b = new C0189b(this.f11617c, str2 + i7 + ".zip");
            if (!c0189b.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + c0189b.getPath() + "'");
            }
            c0189b.crc = f(c0189b);
            long j6 = sharedPreferencesD.getLong(str + "dex.crc." + i7, -1L);
            long j7 = sharedPreferencesD.getLong(str + "dex.time." + i7, -1L);
            long jLastModified = c0189b.lastModified();
            if (j7 == jLastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = sharedPreferencesD;
                if (j6 == c0189b.crc) {
                    arrayList.add(c0189b);
                    i7++;
                    sharedPreferencesD = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + c0189b + " (key \"" + str + "\"), expected modification time: " + j7 + ", modification time: " + jLastModified + ", expected crc: " + j6 + ", file crc: " + c0189b.crc);
        }
        return arrayList;
    }

    private List j() {
        boolean z5;
        String str = this.f11615a.getName() + ".classes";
        a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f11615a);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i6 = 2;
            while (entry != null) {
                C0189b c0189b = new C0189b(this.f11617c, str + i6 + ".zip");
                arrayList.add(c0189b);
                Log.i("MultiDex", "Extraction is needed for file " + c0189b);
                int i7 = 0;
                boolean z6 = false;
                while (i7 < 3 && !z6) {
                    int i8 = i7 + 1;
                    c(zipFile, entry, c0189b, str);
                    try {
                        c0189b.crc = f(c0189b);
                        z5 = true;
                    } catch (IOException e6) {
                        Log.w("MultiDex", "Failed to read crc from " + c0189b.getAbsolutePath(), e6);
                        z5 = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z5 ? "succeeded" : "failed");
                    sb.append(" '");
                    sb.append(c0189b.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(c0189b.length());
                    sb.append(" - crc: ");
                    sb.append(c0189b.crc);
                    Log.i("MultiDex", sb.toString());
                    if (!z5) {
                        c0189b.delete();
                        if (c0189b.exists()) {
                            Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + c0189b.getPath() + "'");
                        }
                    }
                    z6 = z5;
                    i7 = i8;
                }
                if (!z6) {
                    throw new IOException("Could not create zip file " + c0189b.getAbsolutePath() + " for secondary dex (" + i6 + ")");
                }
                i6++;
                entry = zipFile.getEntry("classes" + i6 + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException e7) {
                Log.w("MultiDex", "Failed to close resource", e7);
            }
            return arrayList;
        } finally {
        }
    }

    private static void k(Context context, String str, long j6, long j7, List list) {
        SharedPreferences.Editor editorEdit = d(context).edit();
        editorEdit.putLong(str + "timestamp", j6);
        editorEdit.putLong(str + "crc", j7);
        editorEdit.putInt(str + "dex.number", list.size() + 1);
        Iterator it = list.iterator();
        int i6 = 2;
        while (it.hasNext()) {
            C0189b c0189b = (C0189b) it.next();
            editorEdit.putLong(str + "dex.crc." + i6, c0189b.crc);
            editorEdit.putLong(str + "dex.time." + i6, c0189b.lastModified());
            i6++;
        }
        editorEdit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11620f.release();
        this.f11619e.close();
        this.f11618d.close();
    }

    List h(Context context, String str, boolean z5) {
        List listI;
        Log.i("MultiDex", "MultiDexExtractor.load(" + this.f11615a.getPath() + ", " + z5 + ", " + str + ")");
        if (!this.f11620f.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z5 && !g(context, this.f11615a, this.f11616b, str)) {
            try {
                listI = i(context, str);
            } catch (IOException e6) {
                Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e6);
                List listJ = j();
                k(context, str, e(this.f11615a), this.f11616b, listJ);
                listI = listJ;
            }
            Log.i("MultiDex", "load found " + listI.size() + " secondary dex files");
            return listI;
        }
        Log.i("MultiDex", z5 ? "Forced extraction must be performed." : "Detected that extraction must be performed.");
        List listJ2 = j();
        k(context, str, e(this.f11615a), this.f11616b, listJ2);
        listI = listJ2;
        Log.i("MultiDex", "load found " + listI.size() + " secondary dex files");
        return listI;
    }
}
