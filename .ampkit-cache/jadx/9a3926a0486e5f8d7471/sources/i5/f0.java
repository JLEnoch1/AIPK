package i5;

import e5.q;
import g5.a;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.DosFileAttributes;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFilePermission;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f11241a = {0, 0, -92, -127};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f11242b = {0, 0, -19, 65};

    class a implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11243a;

        a(String str) {
            this.f11243a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f11243a + ".");
        }
    }

    private static void a(File file) throws a5.a {
        if (file.exists()) {
            return;
        }
        throw new a5.a("File does not exist: " + file);
    }

    public static void b(List list, q.a aVar) throws a5.a {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (!q(file)) {
                a(file);
            } else if (aVar.equals(q.a.INCLUDE_LINK_AND_LINKED_FILE) || aVar.equals(q.a.INCLUDE_LINKED_FILE_ONLY)) {
                c(file);
            }
        }
    }

    private static void c(File file) throws a5.a {
        if (file.exists()) {
            return;
        }
        throw new a5.a("Symlink target '" + u(file) + "' does not exist for link '" + file + "'");
    }

    public static void d(RandomAccessFile randomAccessFile, OutputStream outputStream, long j6, long j7, g5.a aVar, int i6) throws a5.a {
        long j8 = 0;
        if (j6 < 0 || j7 < 0 || j6 > j7) {
            throw new a5.a("invalid offsets");
        }
        if (j6 == j7) {
            return;
        }
        try {
            randomAccessFile.seek(j6);
            long j9 = j7 - j6;
            byte[] bArr = j9 < ((long) i6) ? new byte[(int) j9] : new byte[i6];
            while (true) {
                int i7 = randomAccessFile.read(bArr);
                if (i7 == -1) {
                    return;
                }
                outputStream.write(bArr, 0, i7);
                long j10 = i7;
                aVar.l(j10);
                if (aVar.e()) {
                    aVar.i(a.EnumC0170a.CANCELLED);
                    return;
                }
                j8 += j10;
                if (j8 == j9) {
                    return;
                }
                if (((long) bArr.length) + j8 > j9) {
                    bArr = new byte[(int) (j9 - j8)];
                }
            }
        } catch (IOException e6) {
            throw new a5.a(e6);
        }
    }

    public static File[] e(File file) {
        File[] fileArrListFiles = file.getParentFile().listFiles(new a(i(file.getName())));
        if (fileArrListFiles == null) {
            return new File[0];
        }
        Arrays.sort(fileArrListFiles);
        return fileArrListFiles;
    }

    public static byte[] f(boolean z5) {
        byte[] bArr = new byte[4];
        if (r() || o()) {
            if (z5) {
                System.arraycopy(f11242b, 0, bArr, 0, 4);
            } else {
                System.arraycopy(f11241a, 0, bArr, 0, 4);
            }
        } else if (s() && z5) {
            bArr[0] = i5.a.b(bArr[0], 4);
        }
        return bArr;
    }

    public static byte[] g(File file) {
        if (file != null) {
            try {
                if (Files.isSymbolicLink(file.toPath()) || file.exists()) {
                    Path path = file.toPath();
                    if (s()) {
                        return m(path);
                    }
                    if (!o() && !r()) {
                        return new byte[4];
                    }
                    return k(path);
                }
            } catch (NoSuchMethodError unused) {
                return new byte[4];
            }
        }
        return new byte[4];
    }

    public static String h(File file) {
        String name = file.getName();
        return !name.contains(".") ? HttpUrl.FRAGMENT_ENCODE_SET : name.substring(name.lastIndexOf(".") + 1);
    }

    public static String i(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    private static String j(File file, String str) {
        return i0.d(str) ? str : q(file) ? file.toPath().toRealPath(LinkOption.NOFOLLOW_LINKS).getFileName().toString() : file.getName();
    }

    private static byte[] k(Path path) {
        byte[] bArr = new byte[4];
        try {
            Set setPermissions = q.a(Files.getFileAttributeView(path, PosixFileAttributeView.class, LinkOption.NOFOLLOW_LINKS)).readAttributes().permissions();
            bArr[3] = v(Files.isRegularFile(path, new LinkOption[0]), bArr[3], 7);
            bArr[3] = v(Files.isDirectory(path, new LinkOption[0]), bArr[3], 6);
            bArr[3] = v(Files.isSymbolicLink(path), bArr[3], 5);
            bArr[3] = v(setPermissions.contains(PosixFilePermission.OWNER_READ), bArr[3], 0);
            bArr[2] = v(setPermissions.contains(PosixFilePermission.OWNER_WRITE), bArr[2], 7);
            bArr[2] = v(setPermissions.contains(PosixFilePermission.OWNER_EXECUTE), bArr[2], 6);
            bArr[2] = v(setPermissions.contains(PosixFilePermission.GROUP_READ), bArr[2], 5);
            bArr[2] = v(setPermissions.contains(PosixFilePermission.GROUP_WRITE), bArr[2], 4);
            bArr[2] = v(setPermissions.contains(PosixFilePermission.GROUP_EXECUTE), bArr[2], 3);
            bArr[2] = v(setPermissions.contains(PosixFilePermission.OTHERS_READ), bArr[2], 2);
            bArr[2] = v(setPermissions.contains(PosixFilePermission.OTHERS_WRITE), bArr[2], 1);
            bArr[2] = v(setPermissions.contains(PosixFilePermission.OTHERS_EXECUTE), bArr[2], 0);
        } catch (IOException unused) {
        }
        return bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0196 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String l(File file, e5.q qVar) throws a5.a {
        String strJ;
        StringBuilder sb;
        String strM;
        String strSubstring;
        try {
            String canonicalPath = file.getCanonicalPath();
            if (!i0.d(qVar.e())) {
                File file2 = new File(canonicalPath);
                strJ = j(file2, qVar.k());
                if (file2.isDirectory()) {
                    sb = new StringBuilder();
                    sb.append(strJ);
                    sb.append("/");
                }
                strM = qVar.m();
                if (i0.d(strM)) {
                    if (!strM.endsWith("\\") && !strM.endsWith("/")) {
                        strM = strM + g0.f11244a;
                    }
                    strM = strM.replaceAll("\\\\", "/");
                    strJ = strM + strJ;
                }
                if (!i0.d(strJ)) {
                    return strJ;
                }
                String str = "fileName to add to zip is empty or null. fileName: '" + strJ + "' DefaultFolderPath: '" + qVar.e() + "' FileNameInZip: " + qVar.k();
                if (q(file)) {
                    str = str + "isSymlink: true ";
                }
                if (i0.d(strM)) {
                    str = "rootFolderNameInZip: '" + strM + "' ";
                }
                throw new a5.a(str);
            }
            String canonicalPath2 = new File(qVar.e()).getCanonicalPath();
            String str2 = g0.f11244a;
            if (!canonicalPath2.endsWith(str2)) {
                canonicalPath2 = canonicalPath2 + str2;
            }
            if (q(file)) {
                strSubstring = new File(file.getParentFile().getCanonicalFile().getPath() + File.separator + file.getCanonicalFile().getName()).getPath().substring(canonicalPath2.length());
            } else {
                strSubstring = canonicalPath.substring(canonicalPath2.length());
            }
            if (strSubstring.startsWith(System.getProperty("file.separator"))) {
                strSubstring = strSubstring.substring(1);
            }
            File file3 = new File(canonicalPath);
            if (file3.isDirectory()) {
                String strReplaceAll = strSubstring.replaceAll("\\\\", "/");
                sb = new StringBuilder();
                sb.append(strReplaceAll);
                sb.append("/");
            } else {
                String strReplaceAll2 = strSubstring.substring(0, strSubstring.lastIndexOf(file3.getName())).replaceAll("\\\\", "/");
                sb = new StringBuilder();
                sb.append(strReplaceAll2);
                sb.append(j(file3, qVar.k()));
            }
            strJ = sb.toString();
            strM = qVar.m();
            if (i0.d(strM)) {
            }
            if (!i0.d(strJ)) {
            }
        } catch (IOException e6) {
            throw new a5.a(e6);
        }
    }

    private static byte[] m(Path path) {
        byte[] bArr = new byte[4];
        try {
            DosFileAttributes attributes = d0.a(Files.getFileAttributeView(path, DosFileAttributeView.class, LinkOption.NOFOLLOW_LINKS)).readAttributes();
            bArr[0] = v(attributes.isArchive(), v(attributes.isDirectory(), v(attributes.isSystem(), v(attributes.isHidden(), v(attributes.isReadOnly(), (byte) 0, 0), 1), 2), 4), 5);
        } catch (IOException unused) {
        }
        return bArr;
    }

    public static String n(String str) throws a5.a {
        if (!i0.d(str)) {
            throw new a5.a("zip file name is empty or null, cannot determine zip file name");
        }
        if (str.contains(System.getProperty("file.separator"))) {
            str = str.substring(str.lastIndexOf(System.getProperty("file.separator")) + 1);
        }
        return str.endsWith(".zip") ? str.substring(0, str.lastIndexOf(".")) : str;
    }

    public static boolean o() {
        return System.getProperty("os.name").toLowerCase().contains("mac");
    }

    public static boolean p(File file) {
        return file.getName().endsWith(".zip.001");
    }

    public static boolean q(File file) {
        try {
            return Files.isSymbolicLink(file.toPath());
        } catch (Error | Exception unused) {
            return false;
        }
    }

    public static boolean r() {
        return System.getProperty("os.name").toLowerCase().contains("nux");
    }

    public static boolean s() {
        return System.getProperty("os.name").toLowerCase().contains("win");
    }

    public static boolean t(String str) {
        return str.endsWith("/") || str.endsWith("\\");
    }

    public static String u(File file) {
        try {
            return Files.readSymbolicLink(file.toPath()).toString();
        } catch (Error | Exception unused) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
    }

    private static byte v(boolean z5, byte b6, int i6) {
        return z5 ? i5.a.b(b6, i6) : b6;
    }
}
