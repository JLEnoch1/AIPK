package com.alibaba.sdk.android.man.crashreporter.d.a;

import android.content.Context;
import com.alibaba.sdk.android.man.crashreporter.e.f;
import com.alibaba.sdk.android.man.crashreporter.e.i;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static String[] a(final Context context, String str) {
        try {
            if (context == null) {
                com.alibaba.sdk.android.man.crashreporter.b.a.h("Trying to get crash reports but MotuCrashReporter is not initialized.");
                return new String[0];
            }
            File dir = context.getDir(str, 0);
            if (dir == null) {
                com.alibaba.sdk.android.man.crashreporter.b.a.g("Application files directory does not exist! The application may not be installed correctly. Please try reinstalling.");
                return new String[0];
            }
            com.alibaba.sdk.android.man.crashreporter.b.a.e("Looking for error files in " + dir.getAbsolutePath());
            String[] list = dir.list(new FilenameFilter() { // from class: com.alibaba.sdk.android.man.crashreporter.d.a.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    String strA = com.alibaba.sdk.android.man.crashreporter.e.a.a(context);
                    return strA == null ? str2.startsWith("FAILURE") : str2.startsWith(Integer.toString(i.a(i.a(strA, ""))));
                }
            });
            return list == null ? new String[0] : list;
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("find file error.", e);
            return null;
        }
    }

    public static String[] a(Context context, String str, final String str2) {
        try {
            if (context == null) {
                com.alibaba.sdk.android.man.crashreporter.b.a.h("Trying to get crash reports but MotuCrashReporter is not initialized.");
                return new String[0];
            }
            File file = new File(str);
            com.alibaba.sdk.android.man.crashreporter.b.a.e("Looking for error files in " + file.getAbsolutePath());
            String[] list = file.list(new FilenameFilter() { // from class: com.alibaba.sdk.android.man.crashreporter.d.a.a.2
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str3) {
                    return str3.endsWith(str2);
                }
            });
            return list == null ? new String[0] : list;
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("find file error.", e);
            return null;
        }
    }

    public static void a(Object obj, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        ObjectOutputStream objectOutputStream;
        if (obj != null && file != null) {
            ObjectOutputStream objectOutputStream2 = null;
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    try {
                        objectOutputStream = new ObjectOutputStream(fileOutputStream);
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    objectOutputStream.writeObject(obj);
                    f.a(objectOutputStream);
                } catch (Exception e2) {
                    e = e2;
                    objectOutputStream2 = objectOutputStream;
                    com.alibaba.sdk.android.man.crashreporter.b.a.d("store file error.", e);
                    if (objectOutputStream2 != null) {
                        f.a(objectOutputStream2);
                    }
                    if (fileOutputStream == null) {
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    objectOutputStream2 = objectOutputStream;
                    if (objectOutputStream2 != null) {
                        f.a(objectOutputStream2);
                    }
                    if (fileOutputStream != null) {
                        f.a(fileOutputStream);
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
            f.a(fileOutputStream);
            return;
        }
        com.alibaba.sdk.android.man.crashreporter.b.a.h("store file error:object or file is null!");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(InputStream inputStream) throws Throwable {
        ObjectInputStream objectInputStream;
        ObjectInputStream objectInputStream2 = null;
        if (inputStream == null) {
            com.alibaba.sdk.android.man.crashreporter.b.a.h("load file error:input stream is null!");
            return null;
        }
        try {
            objectInputStream = new ObjectInputStream(inputStream);
            try {
                try {
                    Object object = objectInputStream.readObject();
                    if (object != null) {
                        f.a(objectInputStream);
                        return object;
                    }
                } catch (Exception e) {
                    e = e;
                    com.alibaba.sdk.android.man.crashreporter.b.a.d("load reports error.", e);
                    if (objectInputStream != null) {
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                objectInputStream2 = objectInputStream;
                if (objectInputStream2 != null) {
                    f.a(objectInputStream2);
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            objectInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (objectInputStream2 != null) {
            }
            throw th;
        }
        f.a(objectInputStream);
        return null;
    }
}
