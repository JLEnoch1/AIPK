package com.baidu.vis.unified.license;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class HttpUtils {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0193 A[Catch: IOException -> 0x018f, TryCatch #15 {IOException -> 0x018f, blocks: (B:98:0x018b, B:102:0x0193, B:104:0x0198), top: B:132:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0198 A[Catch: IOException -> 0x018f, TRY_LEAVE, TryCatch #15 {IOException -> 0x018f, blocks: (B:98:0x018b, B:102:0x0193, B:104:0x0198), top: B:132:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b1 A[Catch: IOException -> 0x01ad, TryCatch #4 {IOException -> 0x01ad, blocks: (B:113:0x01a9, B:117:0x01b1, B:119:0x01b6), top: B:126:0x01a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b6 A[Catch: IOException -> 0x01ad, TRY_LEAVE, TryCatch #4 {IOException -> 0x01ad, blocks: (B:113:0x01a9, B:117:0x01b1, B:119:0x01b6), top: B:126:0x01a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0120 A[Catch: IOException -> 0x011c, TryCatch #24 {IOException -> 0x011c, blocks: (B:64:0x0118, B:68:0x0120, B:70:0x0125), top: B:134:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0125 A[Catch: IOException -> 0x011c, TRY_LEAVE, TryCatch #24 {IOException -> 0x011c, blocks: (B:64:0x0118, B:68:0x0120, B:70:0x0125), top: B:134:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015a A[Catch: IOException -> 0x0156, TryCatch #11 {IOException -> 0x0156, blocks: (B:81:0x0152, B:85:0x015a, B:87:0x015f), top: B:130:0x0152 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015f A[Catch: IOException -> 0x0156, TRY_LEAVE, TryCatch #11 {IOException -> 0x0156, blocks: (B:81:0x0152, B:85:0x015a, B:87:0x015f), top: B:130:0x0152 }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HttpStatus requestPost(String str, String str2, String str3, String str4) throws Throwable {
        ?? r7;
        ByteArrayOutputStream byteArrayOutputStream;
        ?? r72;
        Object obj;
        ?? r73;
        Object obj2;
        ?? r74;
        Object obj3;
        ByteArrayOutputStream byteArrayOutputStream2;
        ?? byteArrayOutputStream3;
        ?? r75;
        ?? r0;
        ByteArrayOutputStream byteArrayOutputStream4;
        String str5;
        ?? inputStream = "8000";
        ?? r1 = 0;
        try {
            try {
                str = (HttpURLConnection) new URL(str).openConnection();
            } catch (Throwable th) {
                th = th;
            }
            try {
                System.setProperty("sun.net.client.defaultConnectTimeout", "8000");
                System.setProperty("sun.net.client.defaultReadTimeout", "8000");
                str.setDoOutput(true);
                str.setDoInput(true);
                str.setRequestMethod("POST");
                str.setUseCaches(false);
                str.setInstanceFollowRedirects(true);
                str.setRequestProperty("Content-Type", str3);
                str.connect();
                str3 = str.getOutputStream();
            } catch (MalformedURLException e) {
                e = e;
                obj3 = null;
                r74 = str;
                inputStream = obj3;
                str = r74;
                str3 = obj3;
                byteArrayOutputStream3 = inputStream;
                Log.e(str4, "MalformedURLException " + e.getMessage());
                e.printStackTrace();
                if (str3 != 0) {
                }
                if (byteArrayOutputStream3 != 0) {
                }
                if (inputStream != 0) {
                }
                if (str == 0) {
                }
                str.disconnect();
                return null;
            } catch (IOException e2) {
                e = e2;
                obj2 = null;
                r73 = str;
                inputStream = obj2;
                str = r73;
                str3 = obj2;
                byteArrayOutputStream3 = inputStream;
                Log.e(str4, "IOException " + e.getMessage());
                e.printStackTrace();
                if (str3 != 0) {
                }
                if (byteArrayOutputStream3 != 0) {
                }
                if (inputStream != 0) {
                }
                if (str == 0) {
                }
                str.disconnect();
                return null;
            } catch (Exception e3) {
                e = e3;
                obj = null;
                r72 = str;
                inputStream = obj;
                str = r72;
                str3 = obj;
                byteArrayOutputStream3 = inputStream;
                Log.e(str4, "Exception " + e.getMessage());
                e.printStackTrace();
                if (str3 != 0) {
                }
                if (byteArrayOutputStream3 != 0) {
                }
                if (inputStream != 0) {
                }
                if (str == 0) {
                }
                str.disconnect();
                return null;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
                r7 = str;
                byteArrayOutputStream2 = byteArrayOutputStream;
                r0 = byteArrayOutputStream;
                r75 = r7;
                if (r1 != 0) {
                    try {
                        r1.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        if (r75 == 0) {
                            throw th;
                        }
                        r75.disconnect();
                        throw th;
                    }
                }
                if (byteArrayOutputStream2 != null) {
                    byteArrayOutputStream2.close();
                }
                if (r0 != 0) {
                    r0.close();
                }
                if (r75 == 0) {
                }
            }
        } catch (MalformedURLException e5) {
            e = e5;
            r74 = 0;
            obj3 = null;
        } catch (IOException e6) {
            e = e6;
            r73 = 0;
            obj2 = null;
        } catch (Exception e7) {
            e = e7;
            r72 = 0;
            obj = null;
        } catch (Throwable th3) {
            th = th3;
            r7 = 0;
            byteArrayOutputStream = null;
        }
        try {
            str3.write(str2.getBytes());
            str3.flush();
            str3.close();
            int responseCode = str.getResponseCode();
            Log.e(str4, "request code " + responseCode);
            if (200 == responseCode) {
                inputStream = str.getInputStream();
                try {
                    byte[] bArr = new byte[1024];
                    byteArrayOutputStream3 = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream3.write(bArr, 0, i);
                        } catch (MalformedURLException e8) {
                            e = e8;
                            Log.e(str4, "MalformedURLException " + e.getMessage());
                            e.printStackTrace();
                            if (str3 != 0) {
                                try {
                                    str3.close();
                                } catch (IOException e9) {
                                    e9.printStackTrace();
                                    if (str == 0) {
                                        return null;
                                    }
                                    str.disconnect();
                                    return null;
                                }
                            }
                            if (byteArrayOutputStream3 != 0) {
                                byteArrayOutputStream3.close();
                            }
                            if (inputStream != 0) {
                                inputStream.close();
                            }
                            if (str == 0) {
                            }
                            str.disconnect();
                            return null;
                        } catch (IOException e10) {
                            e = e10;
                            Log.e(str4, "IOException " + e.getMessage());
                            e.printStackTrace();
                            if (str3 != 0) {
                                try {
                                    str3.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                    if (str == 0) {
                                        return null;
                                    }
                                    str.disconnect();
                                    return null;
                                }
                            }
                            if (byteArrayOutputStream3 != 0) {
                                byteArrayOutputStream3.close();
                            }
                            if (inputStream != 0) {
                                inputStream.close();
                            }
                            if (str == 0) {
                            }
                            str.disconnect();
                            return null;
                        } catch (Exception e12) {
                            e = e12;
                            Log.e(str4, "Exception " + e.getMessage());
                            e.printStackTrace();
                            if (str3 != 0) {
                                try {
                                    str3.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                    if (str == 0) {
                                        return null;
                                    }
                                    str.disconnect();
                                    return null;
                                }
                            }
                            if (byteArrayOutputStream3 != 0) {
                                byteArrayOutputStream3.close();
                            }
                            if (inputStream != 0) {
                                inputStream.close();
                            }
                            if (str == 0) {
                            }
                            str.disconnect();
                            return null;
                        }
                    }
                    str5 = new String(byteArrayOutputStream3.toByteArray(), "utf-8");
                    byteArrayOutputStream3.flush();
                    Log.e(str4, "request data " + str5);
                    inputStream = inputStream;
                    byteArrayOutputStream3 = byteArrayOutputStream3;
                } catch (MalformedURLException e14) {
                    e = e14;
                    byteArrayOutputStream3 = 0;
                    Log.e(str4, "MalformedURLException " + e.getMessage());
                    e.printStackTrace();
                    if (str3 != 0) {
                    }
                    if (byteArrayOutputStream3 != 0) {
                    }
                    if (inputStream != 0) {
                    }
                    if (str == 0) {
                    }
                    str.disconnect();
                    return null;
                } catch (IOException e15) {
                    e = e15;
                    byteArrayOutputStream3 = 0;
                    Log.e(str4, "IOException " + e.getMessage());
                    e.printStackTrace();
                    if (str3 != 0) {
                    }
                    if (byteArrayOutputStream3 != 0) {
                    }
                    if (inputStream != 0) {
                    }
                    if (str == 0) {
                    }
                    str.disconnect();
                    return null;
                } catch (Exception e16) {
                    e = e16;
                    byteArrayOutputStream3 = 0;
                    Log.e(str4, "Exception " + e.getMessage());
                    e.printStackTrace();
                    if (str3 != 0) {
                    }
                    if (byteArrayOutputStream3 != 0) {
                    }
                    if (inputStream != 0) {
                    }
                    if (str == 0) {
                    }
                    str.disconnect();
                    return null;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream4 = null;
                    r1 = str3;
                    r0 = inputStream;
                    byteArrayOutputStream2 = byteArrayOutputStream4;
                    r75 = str;
                    if (r1 != 0) {
                    }
                    if (byteArrayOutputStream2 != null) {
                    }
                    if (r0 != 0) {
                    }
                    if (r75 == 0) {
                    }
                }
            } else {
                inputStream = 0;
                str5 = null;
                byteArrayOutputStream3 = 0;
            }
            HttpStatus httpStatus = new HttpStatus(responseCode, str5);
            try {
                str3.close();
                if (byteArrayOutputStream3 != 0) {
                    byteArrayOutputStream3.close();
                }
                if (inputStream != 0) {
                    inputStream.close();
                }
            } catch (IOException e17) {
                e17.printStackTrace();
            }
            str.disconnect();
            return httpStatus;
        } catch (MalformedURLException e18) {
            e = e18;
            inputStream = 0;
            str = str;
            str3 = str3;
            byteArrayOutputStream3 = inputStream;
            Log.e(str4, "MalformedURLException " + e.getMessage());
            e.printStackTrace();
            if (str3 != 0) {
            }
            if (byteArrayOutputStream3 != 0) {
            }
            if (inputStream != 0) {
            }
            if (str == 0) {
            }
            str.disconnect();
            return null;
        } catch (IOException e19) {
            e = e19;
            inputStream = 0;
            str = str;
            str3 = str3;
            byteArrayOutputStream3 = inputStream;
            Log.e(str4, "IOException " + e.getMessage());
            e.printStackTrace();
            if (str3 != 0) {
            }
            if (byteArrayOutputStream3 != 0) {
            }
            if (inputStream != 0) {
            }
            if (str == 0) {
            }
            str.disconnect();
            return null;
        } catch (Exception e20) {
            e = e20;
            inputStream = 0;
            str = str;
            str3 = str3;
            byteArrayOutputStream3 = inputStream;
            Log.e(str4, "Exception " + e.getMessage());
            e.printStackTrace();
            if (str3 != 0) {
            }
            if (byteArrayOutputStream3 != 0) {
            }
            if (inputStream != 0) {
            }
            if (str == 0) {
            }
            str.disconnect();
            return null;
        } catch (Throwable th5) {
            th = th5;
            inputStream = 0;
            byteArrayOutputStream4 = null;
        }
    }
}
