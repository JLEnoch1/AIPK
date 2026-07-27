package com.baidu.vis.unified.license;

import android.content.Context;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import org.json.JSONObject;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
class LicenseNewReader {
    public static final String TAG = "License-SDK";

    LicenseNewReader() {
    }

    public static HttpStatus httpPostRequest(Context context, String str, String str2) throws Throwable {
        String str3 = "";
        HttpStatus httpStatusRequestPost = null;
        try {
            if (!"".equals(str2)) {
                JSONObject jSONObject = new JSONObject(str2);
                str3 = String.format("sdk_v=%s&query=%s", jSONObject.getString("sdk_v"), jSONObject.getString("query"));
            }
            Log.e("License-SDK", "request get_remote_license =" + str);
            httpStatusRequestPost = HttpUtils.requestPost(str, str3, Headers.VALUE_APPLICATION_URLENCODED, "License-SDK");
            if (httpStatusRequestPost != null) {
                Log.e("jni", "java result = " + httpStatusRequestPost.responseStr);
            }
        } catch (Exception e) {
            Log.e("License-SDK", "Exception " + e.getMessage());
            e.printStackTrace();
        }
        return httpStatusRequestPost;
    }

    public static int readFile(Context context, String str, ArrayList<String> arrayList) throws Throwable {
        if (context == null || str == null || arrayList == null) {
            return -1;
        }
        ArrayList<String> arrayList2 = new ArrayList();
        ReadStatusCode readStatusCode = new ReadStatusCode();
        readStatusCode.is_from_asset = false;
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStream2 = LicenseReaderUtils.get_local_license_file_inputstream(context, str, readStatusCode);
                Log.e("License-SDK", "open license file path " + str);
                if (inputStream2 == null) {
                    Log.e("License-SDK", "open license file error.");
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    return -1;
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        Log.e("License-SDK", "readLine " + line);
                        arrayList2.add(line);
                    } else {
                        try {
                            break;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
                inputStream2.close();
                if (arrayList2.size() > 0) {
                    if (readStatusCode.is_from_asset) {
                        LicenseReaderUtils.write_license_content(context, str, arrayList2);
                    }
                    for (String str2 : arrayList2) {
                        arrayList.add(str2);
                        Log.e("License-SDK", "license file info =" + str2);
                    }
                }
                return arrayList2.size();
            } catch (FileNotFoundException unused) {
                Log.e("License-SDK", "license file FileNotFoundException " + str);
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                return -1;
            } catch (IOException unused2) {
                Log.e("License-SDK", "license file IOException " + str);
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                return -2;
            } catch (Exception e5) {
                Log.e("License-SDK", "license file Exception " + str + " " + e5.getMessage());
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                return -2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static int writeFile(Context context, String str, String[] strArr) throws Throwable {
        FileOutputStream fileOutputStream;
        if (context == null || str == null || strArr == null) {
            return -1;
        }
        int length = strArr.length;
        File dir = context.getDir(str, 0);
        Log.e("License-SDK", "put_local_license =" + dir.getAbsolutePath());
        dir.delete();
        if (!dir.exists()) {
            try {
                dir.createNewFile();
            } catch (IOException unused) {
                Log.e("License-SDK", "IOException");
                return -2;
            }
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(dir);
                } catch (IOException e) {
                    e.printStackTrace();
                    return -2;
                }
            } catch (FileNotFoundException e2) {
                e = e2;
            } catch (IOException e3) {
                e = e3;
            } catch (Exception unused2) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            for (String str2 : strArr) {
                fileOutputStream.write(str2.getBytes());
                fileOutputStream.write(10);
            }
            fileOutputStream.close();
            return length;
        } catch (FileNotFoundException e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            Log.e("License-SDK", "FileNotFoundException");
            e.printStackTrace();
            if (fileOutputStream2 == null) {
                return -1;
            }
            fileOutputStream2.close();
            return -1;
        } catch (IOException e5) {
            e = e5;
            fileOutputStream2 = fileOutputStream;
            Log.e("License-SDK", "IOException");
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return -2;
        } catch (Exception unused3) {
            fileOutputStream2 = fileOutputStream;
            Log.e("License-SDK", "Exception");
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return -2;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
    }
}
