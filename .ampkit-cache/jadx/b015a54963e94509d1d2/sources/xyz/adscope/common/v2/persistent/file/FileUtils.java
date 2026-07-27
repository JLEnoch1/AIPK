package xyz.adscope.common.v2.persistent.file;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mapapi.http.HttpClient;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import xyz.adscope.common.v2.log.SDKLog;
import xyz.adscope.common.v2.persistent.file.FileUtils;
import xyz.adscope.common.v2.tool.io.IOUtils;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class FileUtils {
    private FileUtils() {
    }

    public static File createNewFile(String str) {
        File file = new File(str);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                SDKLog.stack(e);
            }
        }
        return file;
    }

    public static void deleteDirWithIgnore(File file, Set<String> set) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (set == null || !set.contains(name)) {
                try {
                    file2.delete();
                } catch (Throwable th) {
                    SDKLog.stack(th);
                }
            }
        }
    }

    public static File[] filterFileByExpire(File file, final long j) {
        if (file != null && file.exists() && file.isDirectory()) {
            return file.listFiles(new FileFilter() { // from class: kw0
                @Override // java.io.FileFilter
                public final boolean accept(File file2) {
                    return FileUtils.lambda$filterFileByExpire$0(j, file2);
                }
            });
        }
        return null;
    }

    public static File[] filterFileByName(File file, final String str) {
        if (file == null || !file.exists() || !file.isDirectory() || TextUtils.isEmpty(str)) {
            return null;
        }
        return file.listFiles(new FilenameFilter() { // from class: jw0
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                return FileUtils.lambda$filterFileByName$1(str, file2, str2);
            }
        });
    }

    public static List<File> getAllFile(String str) {
        return getAllFile(new File(str));
    }

    public static File getAppRootDir(Context context) {
        return context.getFilesDir();
    }

    public static File getCacheFileDir(Context context) {
        return context.getCacheDir();
    }

    public static long getFolderSizeByte(File file) {
        long folderSizeByte;
        File[] fileArrListFiles = file.listFiles();
        long j = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    folderSizeByte = file2.length();
                } else if (file2.isDirectory()) {
                    folderSizeByte = getFolderSizeByte(file2);
                }
                j += folderSizeByte;
            }
        }
        return j;
    }

    public static boolean hasFile(File file, String str) {
        File[] fileArrFilterFileByName = filterFileByName(file, str);
        return fileArrFilterFileByName != null && fileArrFilterFileByName.length > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$filterFileByExpire$0(long j, File file) {
        return file.lastModified() < j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$filterFileByName$1(String str, File file, String str2) {
        return str2.equals(str);
    }

    public static String readFileContent(File file) throws Throwable {
        FileInputStream fileInputStream;
        String str = null;
        str = null;
        FileInputStream fileInputStream2 = null;
        str = null;
        if (file.exists() && file.canRead()) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    str = IOUtils.read(fileInputStream);
                    IOUtils.closeQuietly(fileInputStream);
                } catch (IOException e) {
                    e = e;
                    try {
                        SDKLog.stack(e);
                        IOUtils.closeQuietly(fileInputStream);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        fileInputStream = fileInputStream2;
                        IOUtils.closeQuietly(fileInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    IOUtils.closeQuietly(fileInputStream);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = fileInputStream2;
                IOUtils.closeQuietly(fileInputStream);
                throw th;
            }
        }
        return str;
    }

    public static boolean storeCrashFormatFile(String str, long j, String str2) throws Throwable {
        Throwable th;
        Writer writer;
        BufferedWriter bufferedWriter;
        Writer fileWriter;
        Writer writer2 = null;
        try {
            fileWriter = new FileWriter(createNewFile(str), true);
            try {
                bufferedWriter = new BufferedWriter(fileWriter);
            } catch (IOException e) {
                e = e;
                bufferedWriter = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
            bufferedWriter = null;
        } catch (Throwable th3) {
            th = th3;
            writer = null;
            fileWriter = writer;
            IOUtils.closeQuietly(writer2);
            IOUtils.closeQuietly(fileWriter);
            throw th;
        }
        try {
            bufferedWriter.write(StringUtil.formatCrashLogDate(j));
            bufferedWriter.write(HttpClient.NEWLINE);
            bufferedWriter.write("------------------crash----------------------");
            bufferedWriter.write(HttpClient.NEWLINE);
            bufferedWriter.write(str2);
            bufferedWriter.write(HttpClient.NEWLINE);
            bufferedWriter.write("-------------------end-----------------------");
            bufferedWriter.newLine();
            IOUtils.closeQuietly(bufferedWriter);
            IOUtils.closeQuietly(fileWriter);
            return true;
        } catch (IOException e3) {
            e = e3;
            writer2 = fileWriter;
            try {
                SDKLog.stack(e);
                IOUtils.closeQuietly(bufferedWriter);
                IOUtils.closeQuietly(writer2);
                return false;
            } catch (Throwable th4) {
                th = th4;
                Writer writer3 = writer2;
                writer2 = bufferedWriter;
                writer = writer3;
                fileWriter = writer;
                IOUtils.closeQuietly(writer2);
                IOUtils.closeQuietly(fileWriter);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            writer2 = bufferedWriter;
            IOUtils.closeQuietly(writer2);
            IOUtils.closeQuietly(fileWriter);
            throw th;
        }
    }

    public static void storeToFile(String str, String str2) throws Throwable {
        storeToFile(createNewFile(str), str2);
    }

    public static List<File> getAllFile(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return null;
        }
        return Arrays.asList(fileArrListFiles);
    }

    public static void storeToFile(File file, String str) throws Throwable {
        FileWriter fileWriter;
        if (file != null) {
            FileWriter fileWriter2 = null;
            try {
                try {
                    fileWriter = new FileWriter(file, true);
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                }
            } catch (IOException e) {
                e = e;
            }
            try {
                IOUtils.write(fileWriter, str.getBytes(StandardCharsets.UTF_8));
                IOUtils.closeQuietly(fileWriter);
            } catch (IOException e2) {
                e = e2;
                fileWriter2 = fileWriter;
                SDKLog.stack(e);
                IOUtils.closeQuietly(fileWriter2);
            } catch (Throwable th2) {
                th = th2;
                IOUtils.closeQuietly(fileWriter);
                throw th;
            }
        }
    }
}
