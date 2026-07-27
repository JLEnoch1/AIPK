package com.baidu.vis.unified.license;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class LicenseReaderUtils {
    public static final String TAG = "License-SDK";

    LicenseReaderUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0026 -> B:34:0x008a). Please report as a decompilation issue!!! */
    public static String getSuccessInfo(Context context, String str) {
        String line = null;
        if (context != null && !TextUtils.isEmpty(str)) {
            ?? r5 = read_license_from_data(context, str);
            try {
            } catch (IOException e) {
                e.printStackTrace();
                r5 = e;
            }
            if (r5 != 0) {
                try {
                    try {
                        try {
                            try {
                                line = new BufferedReader(new InputStreamReader(r5)).readLine();
                                r5.close();
                                r5 = r5;
                            } catch (Exception e2) {
                                Log.e("License-SDK", "reade_success_content Exception " + str + " " + e2.getMessage());
                                r5.close();
                                r5 = r5;
                            }
                        } catch (IOException unused) {
                            Log.e("License-SDK", "reade_success_content IOException " + str);
                            r5.close();
                            r5 = r5;
                        }
                    } catch (FileNotFoundException unused2) {
                        Log.e("License-SDK", "reade_success_content FileNotFoundException " + str);
                        r5.close();
                        r5 = r5;
                    }
                } catch (Throwable th) {
                    try {
                        r5.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    throw th;
                }
            }
        }
        return line;
    }

    public static InputStream get_local_license_file_inputstream(Context context, String str, ReadStatusCode readStatusCode) {
        if (context == null) {
            return null;
        }
        readStatusCode.is_from_asset = false;
        FileInputStream fileInputStream = read_license_from_data(context, str);
        Log.e("License-SDK", "read_license_from_data");
        if (fileInputStream != null) {
            return fileInputStream;
        }
        Log.e("License-SDK", "read_license_from_asset");
        InputStream inputStream = read_license_from_asset(context, str);
        readStatusCode.is_from_asset = true;
        return inputStream;
    }

    private static ArrayList<String> read_license_content(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayList<String> arrayList = new ArrayList<>();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return arrayList;
            }
            arrayList.add(line);
        }
    }

    private static InputStream read_license_from_asset(Context context, String str) {
        if (context == null) {
            Log.e("License-SDK", "read_license_from_asset context is null");
            return null;
        }
        try {
            return context.getAssets().open(str);
        } catch (IOException e) {
            Log.e("License-SDK", "read_license_from_asset IOException");
            e.printStackTrace();
            return null;
        } catch (Exception e2) {
            Log.e("License-SDK", "read_license_from_asset Exception " + e2.getMessage());
            e2.printStackTrace();
            return null;
        }
    }

    private static FileInputStream read_license_from_data(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            File dir = context.getDir(str, 0);
            if (dir != null && dir.exists() && dir.isFile()) {
                if (dir.length() != 0) {
                    return new FileInputStream(dir);
                }
                Log.e("License-SDK", "read_license_from_data file is empty");
                return null;
            }
            Log.e("License-SDK", "read_license_from_data file not found");
            return null;
        } catch (FileNotFoundException e) {
            Log.e("License-SDK", "read_license_from_data FileNotFoundException");
            e.printStackTrace();
            return null;
        } catch (Exception e2) {
            Log.e("License-SDK", "read_license_from_data Exception " + e2.getMessage());
            e2.printStackTrace();
            return null;
        }
    }

    public static int setSuccessInfo(Context context, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        int i = -1;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return -1;
        }
        File dir = context.getDir(str, 0);
        if (dir != null && dir.exists()) {
            dir.delete();
        }
        if (dir != null && !dir.exists()) {
            try {
                dir.createNewFile();
            } catch (IOException e) {
                Log.e("License-SDK", "write_success_info_content IOException");
                e.printStackTrace();
            }
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(dir);
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (FileNotFoundException e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(str2.getBytes());
            fileOutputStream.write(10);
            fileOutputStream.close();
            i = 0;
        } catch (FileNotFoundException e5) {
            e = e5;
            fileOutputStream2 = fileOutputStream;
            Log.e("License-SDK", "write_success_content FileNotFoundException");
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return i;
        } catch (IOException e6) {
            e = e6;
            fileOutputStream2 = fileOutputStream;
            Log.e("License-SDK", "write_success_content IOException");
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return i;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
        return i;
    }

    public static boolean write_license_content(Context context, String str, ArrayList<String> arrayList) throws Throwable {
        FileOutputStream fileOutputStream;
        Log.e("License-SDK", "write_license_content");
        boolean z = false;
        if (arrayList == null || arrayList.size() == 0 || context == null) {
            return false;
        }
        File dir = context.getDir(str, 0);
        if (dir != null && dir.exists()) {
            dir.delete();
        }
        if (dir != null && !dir.exists()) {
            try {
                dir.createNewFile();
            } catch (IOException e) {
                Log.e("License-SDK", "write_license_content IOException");
                e.printStackTrace();
            }
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(dir);
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (FileNotFoundException e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                fileOutputStream.write(it.next().getBytes());
                fileOutputStream.write(10);
            }
            fileOutputStream.close();
            z = true;
        } catch (FileNotFoundException e5) {
            e = e5;
            fileOutputStream2 = fileOutputStream;
            Log.e("License-SDK", "write_license_content FileNotFoundException");
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return z;
        } catch (IOException e6) {
            e = e6;
            fileOutputStream2 = fileOutputStream;
            Log.e("License-SDK", "write_license_content IOException");
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return z;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
        return z;
    }
}
