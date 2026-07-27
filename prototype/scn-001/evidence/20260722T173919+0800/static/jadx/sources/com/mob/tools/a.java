package com.mob.tools;

import android.text.TextUtils;
import android.util.Base64;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.MobSDK;
import com.mob.commons.v;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ResHelper;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f13747a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f13748b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile HashSet<String> f13749c = new HashSet<>();
    private File d;
    private int e;
    private String f;

    /* JADX INFO: renamed from: com.mob.tools.a$a, reason: collision with other inner class name */
    public interface InterfaceC0514a {
        void a(String str);

        boolean a(DH.DHResponse dHResponse);
    }

    public a(String str, String str2, int i) {
        this.e = i;
        if (str2 == null) {
            str2 = "null";
        } else if (TextUtils.isDigitsOnly(str2)) {
            str2 = str + str2;
        }
        this.f = str2;
        File dataCacheFile = ResHelper.getDataCacheFile(MobSDK.getContextSafely(), str);
        this.d = dataCacheFile;
        if (dataCacheFile.isDirectory()) {
            return;
        }
        this.d.mkdirs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        synchronized (this.f13749c) {
            this.f13749c.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        synchronized (this.f13749c) {
            if (this.f13749c.contains(str)) {
                return true;
            }
            this.f13749c.add(str);
            return false;
        }
    }

    public void a(String str) throws Throwable {
        a(str, false);
    }

    public void a(String str, boolean z) throws Throwable {
        FileWriter fileWriter;
        String name;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strEncodeToString = Base64.encodeToString(str.getBytes("utf-8"), 2);
        if (TextUtils.isEmpty(strEncodeToString)) {
            return;
        }
        synchronized (f13747a) {
            File fileA = a(z);
            BufferedWriter bufferedWriter = null;
            try {
                fileWriter = new FileWriter(fileA, true);
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(strEncodeToString);
                        v.a(bufferedWriter2, fileWriter);
                        name = fileA.getName();
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        try {
                            MobLog.getInstance().d(th);
                            v.a(bufferedWriter, fileWriter);
                            name = fileA.getName();
                        } catch (Throwable th2) {
                            v.a(bufferedWriter, fileWriter);
                            c(fileA.getName());
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                fileWriter = null;
            }
            c(name);
        }
    }

    private File a(boolean z) {
        File file;
        File[] fileArrListFiles = this.d.listFiles();
        int i = 5;
        int i2 = 3;
        char c2 = 2;
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            int length = fileArrListFiles.length;
            int i3 = 0;
            int i4 = 1;
            while (i3 < length) {
                File file2 = fileArrListFiles[i3];
                String name = file2.getName();
                if (name.startsWith(this.f)) {
                    String[] strArrSplit = name.split(HXBridgeUtil.UNDERLINE_STR);
                    if (!z && strArrSplit.length == i2) {
                        try {
                            int i5 = Integer.parseInt(strArrSplit[c2]);
                            if (i5 < this.e && !b(name)) {
                                File file3 = this.d;
                                Object[] objArr = new Object[i];
                                objArr[0] = this.f;
                                objArr[1] = HXBridgeUtil.UNDERLINE_STR;
                                objArr[2] = Integer.valueOf(i4);
                                objArr[3] = HXBridgeUtil.UNDERLINE_STR;
                                objArr[4] = Integer.valueOf(i5 + 1);
                                File file4 = new File(file3, a(objArr));
                                return file2.renameTo(file4) ? file4 : file2;
                            }
                        } catch (Throwable th) {
                            MobLog.getInstance().d(th);
                        }
                    }
                    if (strArrSplit.length > 1) {
                        try {
                            if (Integer.parseInt(strArrSplit[1]) == i4) {
                                i4++;
                            }
                        } catch (Throwable th2) {
                            MobLog.getInstance().d(th2);
                        }
                    }
                }
                i3++;
                i = 5;
                i2 = 3;
                c2 = 2;
            }
            file = new File(this.d, a(this.f, HXBridgeUtil.UNDERLINE_STR, Integer.valueOf(i4), HXBridgeUtil.UNDERLINE_STR, 0));
        } else {
            file = new File(this.d, a(this.f, HXBridgeUtil.UNDERLINE_STR, 1, HXBridgeUtil.UNDERLINE_STR, 0));
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
        return file;
    }

    public void a(final InterfaceC0514a interfaceC0514a) {
        if (interfaceC0514a == null) {
            return;
        }
        synchronized (f13748b) {
            final File[] fileArrListFiles = this.d.listFiles(new FilenameFilter() { // from class: com.mob.tools.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return !TextUtils.isEmpty(str) && str.startsWith(a.this.f);
                }
            });
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                DH.requester(MobSDK.getContext()).getDetailNetworkTypeForStatic().getAppName().getDeviceKey().getODH().request(new DH.DHResponder() { // from class: com.mob.tools.a.2
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        BufferedReader bufferedReader;
                        for (File file : fileArrListFiles) {
                            String name = file.getName();
                            if (!a.this.b(name)) {
                                FileReader fileReader = null;
                                try {
                                    FileReader fileReader2 = new FileReader(file);
                                    try {
                                        bufferedReader = new BufferedReader(fileReader2);
                                        while (true) {
                                            try {
                                                String line = bufferedReader.readLine();
                                                if (line == null) {
                                                    break;
                                                } else {
                                                    interfaceC0514a.a(new String(Base64.decode(line, 2), "utf-8"));
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                fileReader = fileReader2;
                                                try {
                                                    MobLog.getInstance().d(th);
                                                    v.a(bufferedReader, fileReader);
                                                } catch (Throwable th2) {
                                                    v.a(bufferedReader, fileReader);
                                                    a.this.c(name);
                                                    throw th2;
                                                }
                                            }
                                        }
                                        if (interfaceC0514a.a(dHResponse)) {
                                            MobLog.getInstance().d("[LGSM] D l", new Object[0]);
                                            file.delete();
                                        }
                                        v.a(bufferedReader, fileReader2);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bufferedReader = null;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    bufferedReader = null;
                                }
                                a.this.c(name);
                            }
                        }
                    }
                });
            }
        }
    }

    public void a(long j) {
        synchronized (f13748b) {
            File[] fileArrListFiles = this.d.listFiles(new FilenameFilter() { // from class: com.mob.tools.a.3
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return !TextUtils.isEmpty(str) && str.startsWith(a.this.f);
                }
            });
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                long length = 0;
                for (File file : fileArrListFiles) {
                    length += file.length();
                }
                if (length >= j) {
                    for (File file2 : fileArrListFiles) {
                        file2.delete();
                    }
                }
            }
        }
    }

    private static String a(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(obj);
        }
        return sb.toString();
    }
}
