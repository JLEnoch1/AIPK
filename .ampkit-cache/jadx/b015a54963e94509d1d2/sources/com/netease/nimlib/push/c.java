package com.netease.nimlib.push;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.o.m;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, String> f15945a = new HashMap();

    public static synchronized boolean a() {
        File file = new File(a("nim_device"));
        if (!file.exists()) {
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "no need to delete old device id file, not exist");
            return true;
        }
        try {
            boolean zDelete = file.delete();
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "delete old device id file result=" + zDelete);
            return zDelete;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.b("DeviceIdStore", "delete old device id file error", th);
            return false;
        }
    }

    public static synchronized String b() {
        FileLock fileLockA = a(a("nim_device"), false);
        FileChannel fileChannelChannel = fileLockA != null ? fileLockA.channel() : null;
        String strA = a(fileChannelChannel, "nim_device");
        a(fileLockA, fileChannelChannel);
        if (strA != null && !strA.isEmpty()) {
            String strA2 = m.a(strA.toLowerCase());
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "old device id tag is " + strA2);
            return strA2;
        }
        com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "old device id is empty");
        return "";
    }

    public static synchronized String c() {
        try {
            String strD = com.netease.nimlib.c.d();
            Map<String, String> map = f15945a;
            String str = map.get(strD);
            if (!TextUtils.isEmpty(str)) {
                com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "read device id from ram: " + str);
                return str;
            }
            FileLock fileLockA = a(a("nim_device2"), true);
            FileChannel fileChannelChannel = fileLockA != null ? fileLockA.channel() : null;
            String strA = a(fileChannelChannel, "nim_device2");
            if (!TextUtils.isEmpty(strA)) {
                a(fileLockA, fileChannelChannel);
                com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "read device id from nim_device2: " + strA);
                map.put(strD, strA);
                return strA;
            }
            String string = UUID.randomUUID().toString();
            a(string, fileChannelChannel);
            a(fileLockA, fileChannelChannel);
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "generate new device id: " + string);
            map.put(strD, string);
            return string;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.f("DeviceIdStore", "getOrCreateDeviceId exception：" + th);
            return "";
        }
    }

    private static String a(String str) {
        return com.netease.nimlib.a.a(com.netease.nimlib.c.d()) + HXBridgeUtil.SPLIT_MARK + str;
    }

    private static String a(FileChannel fileChannel, String str) {
        if (fileChannel == null) {
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "read deviceId from file, channel == null ");
            return null;
        }
        try {
            int length = (int) new File(a(str)).length();
            if (length <= 0) {
                return null;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
            fileChannel.read(byteBufferAllocate);
            return new String(byteBufferAllocate.array());
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "read deviceId from file error, e = " + th);
            return null;
        }
    }

    private static File b(String str) {
        try {
            File file = new File(str);
            Object[] objArr = new Object[2];
            objArr[0] = file.exists() ? "get file succeed" : "dest file no exist";
            objArr[1] = str;
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", String.format("%s, path=%s", objArr));
            if (file.exists()) {
                return file;
            }
            return null;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "get dest file error, path= " + str + " e = " + th);
            return null;
        }
    }

    private static void a(String str, FileChannel fileChannel) {
        if (fileChannel == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            fileChannel.write(ByteBuffer.wrap(str.getBytes()));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "write deviceId to file error, e = " + th);
        }
    }

    private static FileLock a(String str, boolean z) {
        RandomAccessFile randomAccessFile;
        if (z) {
            try {
                if (c(str) == null) {
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                randomAccessFile = null;
                com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "try fileLock error, e = " + th);
                com.netease.nimlib.log.c.a.a.a(randomAccessFile);
                return null;
            }
        }
        if (b(str) == null) {
            return null;
        }
        randomAccessFile = new RandomAccessFile(str, "rw");
        try {
            return randomAccessFile.getChannel().lock();
        } catch (Throwable th2) {
            th = th2;
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "try fileLock error, e = " + th);
            com.netease.nimlib.log.c.a.a.a(randomAccessFile);
            return null;
        }
    }

    private static File c(String str) {
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "file's parent dir is null, path=" + file.getCanonicalPath());
                return null;
            }
            if (!parentFile.exists()) {
                if (parentFile.getParentFile().exists()) {
                    parentFile.mkdir();
                } else {
                    parentFile.mkdirs();
                }
            }
            if (file.exists() || file.createNewFile()) {
                return file;
            }
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "can not create dest file, path=" + str);
            return null;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "create dest file error, path= " + str + " e = " + th);
            return null;
        }
    }

    private static void a(FileLock fileLock, FileChannel fileChannel) {
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "release fileLock error, e = " + th);
            }
        }
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (Throwable th2) {
                com.netease.nimlib.log.c.b.a.d("DeviceIdStore", "close fileChannel error, e = " + th2);
            }
        }
    }
}
