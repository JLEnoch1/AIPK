package com.baidu.idl.face.platform.network;

import android.os.Handler;
import android.os.Message;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes.dex */
public class NoMotionRequest extends BaseRequest {
    private static final String TAG = "NoMotionRequest";
    public static final String URL_POST_NOMOTION_LIVENESS = "http://face.baidu.com/gate/api/userverifydemo";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(3:208|3|(5:220|4|217|5|6))|(8:215|8|9|211|10|(5:213|11|(1:13)(1:222)|178|179)|14|15)(1:50)|202|51|(1:53)|(1:55)|56|(1:223)|178|179|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fe, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ff, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0159 A[Catch: IOException -> 0x0150, TryCatch #29 {IOException -> 0x0150, blocks: (B:94:0x014c, B:98:0x0154, B:100:0x0159, B:102:0x015e), top: B:204:0x014c }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x015e A[Catch: IOException -> 0x0150, TRY_LEAVE, TryCatch #29 {IOException -> 0x0150, blocks: (B:94:0x014c, B:98:0x0154, B:100:0x0159, B:102:0x015e), top: B:204:0x014c }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x017d A[Catch: IOException -> 0x0179, TryCatch #0 {IOException -> 0x0179, blocks: (B:112:0x0175, B:116:0x017d, B:118:0x0182, B:120:0x0187), top: B:196:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0182 A[Catch: IOException -> 0x0179, TryCatch #0 {IOException -> 0x0179, blocks: (B:112:0x0175, B:116:0x017d, B:118:0x0182, B:120:0x0187), top: B:196:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0187 A[Catch: IOException -> 0x0179, TRY_LEAVE, TryCatch #0 {IOException -> 0x0179, blocks: (B:112:0x0175, B:116:0x017d, B:118:0x0182, B:120:0x0187), top: B:196:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a6 A[Catch: IOException -> 0x01a2, TryCatch #35 {IOException -> 0x01a2, blocks: (B:130:0x019e, B:134:0x01a6, B:136:0x01ab, B:138:0x01b0), top: B:206:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ab A[Catch: IOException -> 0x01a2, TryCatch #35 {IOException -> 0x01a2, blocks: (B:130:0x019e, B:134:0x01a6, B:136:0x01ab, B:138:0x01b0), top: B:206:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b0 A[Catch: IOException -> 0x01a2, TRY_LEAVE, TryCatch #35 {IOException -> 0x01a2, blocks: (B:130:0x019e, B:134:0x01a6, B:136:0x01ab, B:138:0x01b0), top: B:206:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ce A[Catch: IOException -> 0x01ca, TryCatch #12 {IOException -> 0x01ca, blocks: (B:148:0x01c6, B:152:0x01ce, B:154:0x01d3, B:156:0x01d8), top: B:200:0x01c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d3 A[Catch: IOException -> 0x01ca, TryCatch #12 {IOException -> 0x01ca, blocks: (B:148:0x01c6, B:152:0x01ce, B:154:0x01d3, B:156:0x01d8), top: B:200:0x01c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d8 A[Catch: IOException -> 0x01ca, TRY_LEAVE, TryCatch #12 {IOException -> 0x01ca, blocks: (B:148:0x01c6, B:152:0x01ce, B:154:0x01d3, B:156:0x01d8), top: B:200:0x01c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f6 A[Catch: IOException -> 0x01f2, TryCatch #4 {IOException -> 0x01f2, blocks: (B:166:0x01ee, B:170:0x01f6, B:172:0x01fb, B:174:0x0200), top: B:198:0x01ee }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01fb A[Catch: IOException -> 0x01f2, TryCatch #4 {IOException -> 0x01f2, blocks: (B:166:0x01ee, B:170:0x01f6, B:172:0x01fb, B:174:0x0200), top: B:198:0x01ee }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0200 A[Catch: IOException -> 0x01f2, TRY_LEAVE, TryCatch #4 {IOException -> 0x01f2, blocks: (B:166:0x01ee, B:170:0x01f6, B:172:0x01fb, B:174:0x0200), top: B:198:0x01ee }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0224 A[Catch: IOException -> 0x0220, TryCatch #39 {IOException -> 0x0220, blocks: (B:182:0x021c, B:186:0x0224, B:188:0x0229, B:190:0x022e), top: B:209:0x021c }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0229 A[Catch: IOException -> 0x0220, TryCatch #39 {IOException -> 0x0220, blocks: (B:182:0x021c, B:186:0x0224, B:188:0x0229, B:190:0x022e), top: B:209:0x021c }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x022e A[Catch: IOException -> 0x0220, TRY_LEAVE, TryCatch #39 {IOException -> 0x0220, blocks: (B:182:0x021c, B:186:0x0224, B:188:0x0229, B:190:0x022e), top: B:209:0x021c }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x021c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0154 A[Catch: IOException -> 0x0150, TryCatch #29 {IOException -> 0x0150, blocks: (B:94:0x014c, B:98:0x0154, B:100:0x0159, B:102:0x015e), top: B:204:0x014c }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [int] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26, types: [int] */
    /* JADX WARN: Type inference failed for: r9v43, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void httpUrlConnectionPost(String str, Handler handler) throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        ?? r7;
        ?? byteArrayOutputStream;
        Exception e;
        IOException e2;
        ProtocolException e3;
        MalformedURLException e4;
        UnsupportedEncodingException e5;
        byte[] bArr;
        ?? outputStream = "8000";
        StringBuilder sb = new StringBuilder("");
        ?? r2 = 0;
        try {
            try {
                String str2 = "pic_file=" + URLEncoder.encode((String) str, "UTF-8");
                httpURLConnection = (HttpURLConnection) new URL(URL_POST_NOMOTION_LIVENESS).openConnection();
                try {
                    System.setProperty("sun.net.client.defaultConnectTimeout", "8000");
                    System.setProperty("sun.net.client.defaultReadTimeout", "8000");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setRequestProperty("Content-Type", Headers.VALUE_APPLICATION_URLENCODED);
                    httpURLConnection.connect();
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(str2.getBytes());
                        outputStream.flush();
                        outputStream.close();
                        str = httpURLConnection.getResponseCode();
                    } catch (UnsupportedEncodingException e6) {
                        e = e6;
                        inputStream = null;
                        outputStream = outputStream;
                        byteArrayOutputStream = inputStream;
                        e5 = e;
                        str = 0;
                        e5.printStackTrace();
                        if (outputStream != 0) {
                        }
                        if (byteArrayOutputStream != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        if (handler == null) {
                        }
                        Message messageObtainMessage = handler.obtainMessage(0);
                        messageObtainMessage.arg1 = str;
                        messageObtainMessage.obj = sb.toString();
                        handler.sendMessage(messageObtainMessage);
                    } catch (MalformedURLException e7) {
                        e = e7;
                        inputStream = null;
                        outputStream = outputStream;
                        byteArrayOutputStream = inputStream;
                        e4 = e;
                        str = 0;
                        e4.printStackTrace();
                        if (outputStream != 0) {
                        }
                        if (byteArrayOutputStream != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        if (handler == null) {
                        }
                        Message messageObtainMessage2 = handler.obtainMessage(0);
                        messageObtainMessage2.arg1 = str;
                        messageObtainMessage2.obj = sb.toString();
                        handler.sendMessage(messageObtainMessage2);
                    } catch (ProtocolException e8) {
                        e = e8;
                        inputStream = null;
                        outputStream = outputStream;
                        byteArrayOutputStream = inputStream;
                        e3 = e;
                        str = 0;
                        e3.printStackTrace();
                        if (outputStream != 0) {
                        }
                        if (byteArrayOutputStream != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        if (handler == null) {
                        }
                        Message messageObtainMessage22 = handler.obtainMessage(0);
                        messageObtainMessage22.arg1 = str;
                        messageObtainMessage22.obj = sb.toString();
                        handler.sendMessage(messageObtainMessage22);
                    } catch (IOException e9) {
                        e = e9;
                        inputStream = null;
                        outputStream = outputStream;
                        byteArrayOutputStream = inputStream;
                        e2 = e;
                        str = 0;
                        e2.printStackTrace();
                        if (outputStream != 0) {
                        }
                        if (byteArrayOutputStream != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        if (handler == null) {
                        }
                        Message messageObtainMessage222 = handler.obtainMessage(0);
                        messageObtainMessage222.arg1 = str;
                        messageObtainMessage222.obj = sb.toString();
                        handler.sendMessage(messageObtainMessage222);
                    } catch (Exception e10) {
                        e = e10;
                        inputStream = null;
                        outputStream = outputStream;
                        byteArrayOutputStream = inputStream;
                        e = e;
                        str = 0;
                        e.printStackTrace();
                        if (outputStream != 0) {
                        }
                        if (byteArrayOutputStream != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        if (handler == null) {
                        }
                        Message messageObtainMessage2222 = handler.obtainMessage(0);
                        messageObtainMessage2222.arg1 = str;
                        messageObtainMessage2222.obj = sb.toString();
                        handler.sendMessage(messageObtainMessage2222);
                    } catch (Throwable th) {
                        th = th;
                        inputStream = null;
                        outputStream = outputStream;
                        r7 = inputStream;
                        th = th;
                        str = 0;
                        if (outputStream != 0) {
                        }
                        if (r7 != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        if (handler == null) {
                        }
                    }
                } catch (UnsupportedEncodingException e11) {
                    e = e11;
                    outputStream = 0;
                    inputStream = null;
                } catch (MalformedURLException e12) {
                    e = e12;
                    outputStream = 0;
                    inputStream = null;
                } catch (ProtocolException e13) {
                    e = e13;
                    outputStream = 0;
                    inputStream = null;
                } catch (IOException e14) {
                    e = e14;
                    outputStream = 0;
                    inputStream = null;
                } catch (Exception e15) {
                    e = e15;
                    outputStream = 0;
                    inputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = 0;
                    inputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (UnsupportedEncodingException e16) {
            e = e16;
            outputStream = 0;
            httpURLConnection = null;
            inputStream = null;
        } catch (MalformedURLException e17) {
            e = e17;
            outputStream = 0;
            httpURLConnection = null;
            inputStream = null;
        } catch (ProtocolException e18) {
            e = e18;
            outputStream = 0;
            httpURLConnection = null;
            inputStream = null;
        } catch (IOException e19) {
            e = e19;
            outputStream = 0;
            httpURLConnection = null;
            inputStream = null;
        } catch (Exception e20) {
            e = e20;
            outputStream = 0;
            httpURLConnection = null;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            outputStream = 0;
            httpURLConnection = null;
            inputStream = null;
        }
        if (200 == str) {
            try {
                inputStream = httpURLConnection.getInputStream();
                try {
                    bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (UnsupportedEncodingException e21) {
                    byteArrayOutputStream = 0;
                    e5 = e21;
                } catch (MalformedURLException e22) {
                    byteArrayOutputStream = 0;
                    e4 = e22;
                } catch (ProtocolException e23) {
                    byteArrayOutputStream = 0;
                    e3 = e23;
                } catch (IOException e24) {
                    byteArrayOutputStream = 0;
                    e2 = e24;
                } catch (Exception e25) {
                    byteArrayOutputStream = 0;
                    e = e25;
                } catch (Throwable th5) {
                    r7 = 0;
                    th = th5;
                    if (outputStream != 0) {
                        try {
                            outputStream.close();
                        } catch (IOException e26) {
                            e26.printStackTrace();
                            if (handler == null) {
                                throw th;
                            }
                            Message messageObtainMessage3 = handler.obtainMessage(0);
                            messageObtainMessage3.arg1 = str;
                            messageObtainMessage3.obj = sb.toString();
                            handler.sendMessage(messageObtainMessage3);
                            throw th;
                        }
                    }
                    if (r7 != 0) {
                        r7.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (handler == null) {
                    }
                }
            } catch (UnsupportedEncodingException e27) {
                byteArrayOutputStream = 0;
                e5 = e27;
                inputStream = null;
            } catch (MalformedURLException e28) {
                byteArrayOutputStream = 0;
                e4 = e28;
                inputStream = null;
            } catch (ProtocolException e29) {
                byteArrayOutputStream = 0;
                e3 = e29;
                inputStream = null;
            } catch (IOException e30) {
                byteArrayOutputStream = 0;
                e2 = e30;
                inputStream = null;
            } catch (Exception e31) {
                byteArrayOutputStream = 0;
                e = e31;
                inputStream = null;
            } catch (Throwable th6) {
                r7 = 0;
                th = th6;
                inputStream = null;
            }
            while (true) {
                try {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                } catch (UnsupportedEncodingException e32) {
                    e5 = e32;
                    e5.printStackTrace();
                    if (outputStream != 0) {
                        try {
                            outputStream.close();
                        } catch (IOException e33) {
                            e33.printStackTrace();
                            if (handler == null) {
                                return;
                            }
                            Message messageObtainMessage22222 = handler.obtainMessage(0);
                            messageObtainMessage22222.arg1 = str;
                            messageObtainMessage22222.obj = sb.toString();
                            handler.sendMessage(messageObtainMessage22222);
                        }
                    }
                    if (byteArrayOutputStream != 0) {
                        byteArrayOutputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (handler == null) {
                    }
                } catch (MalformedURLException e34) {
                    e4 = e34;
                    e4.printStackTrace();
                    if (outputStream != 0) {
                        try {
                            outputStream.close();
                        } catch (IOException e35) {
                            e35.printStackTrace();
                            if (handler == null) {
                                return;
                            }
                            Message messageObtainMessage222222 = handler.obtainMessage(0);
                            messageObtainMessage222222.arg1 = str;
                            messageObtainMessage222222.obj = sb.toString();
                            handler.sendMessage(messageObtainMessage222222);
                        }
                    }
                    if (byteArrayOutputStream != 0) {
                        byteArrayOutputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (handler == null) {
                    }
                } catch (ProtocolException e36) {
                    e3 = e36;
                    e3.printStackTrace();
                    if (outputStream != 0) {
                        try {
                            outputStream.close();
                        } catch (IOException e37) {
                            e37.printStackTrace();
                            if (handler == null) {
                                return;
                            }
                            Message messageObtainMessage2222222 = handler.obtainMessage(0);
                            messageObtainMessage2222222.arg1 = str;
                            messageObtainMessage2222222.obj = sb.toString();
                            handler.sendMessage(messageObtainMessage2222222);
                        }
                    }
                    if (byteArrayOutputStream != 0) {
                        byteArrayOutputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (handler == null) {
                    }
                } catch (IOException e38) {
                    e2 = e38;
                    e2.printStackTrace();
                    if (outputStream != 0) {
                        try {
                            outputStream.close();
                        } catch (IOException e39) {
                            e39.printStackTrace();
                            if (handler == null) {
                                return;
                            }
                            Message messageObtainMessage22222222 = handler.obtainMessage(0);
                            messageObtainMessage22222222.arg1 = str;
                            messageObtainMessage22222222.obj = sb.toString();
                            handler.sendMessage(messageObtainMessage22222222);
                        }
                    }
                    if (byteArrayOutputStream != 0) {
                        byteArrayOutputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (handler == null) {
                    }
                } catch (Exception e40) {
                    e = e40;
                    e.printStackTrace();
                    if (outputStream != 0) {
                        try {
                            outputStream.close();
                        } catch (IOException e41) {
                            e41.printStackTrace();
                            if (handler == null) {
                                return;
                            }
                            Message messageObtainMessage222222222 = handler.obtainMessage(0);
                            messageObtainMessage222222222.arg1 = str;
                            messageObtainMessage222222222.obj = sb.toString();
                            handler.sendMessage(messageObtainMessage222222222);
                        }
                    }
                    if (byteArrayOutputStream != 0) {
                        byteArrayOutputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (handler == null) {
                    }
                }
                Message messageObtainMessage2222222222 = handler.obtainMessage(0);
                messageObtainMessage2222222222.arg1 = str;
                messageObtainMessage2222222222.obj = sb.toString();
                handler.sendMessage(messageObtainMessage2222222222);
            }
            sb.append(new String(byteArrayOutputStream.toByteArray(), "utf-8"));
            byteArrayOutputStream.flush();
            r2 = byteArrayOutputStream;
        } else {
            inputStream = null;
        }
        outputStream.close();
        if (r2 != 0) {
            r2.close();
        }
        if (inputStream != null) {
            inputStream.close();
        }
        httpURLConnection.disconnect();
        if (handler == null) {
            return;
        }
        Message messageObtainMessage22222222222 = handler.obtainMessage(0);
        messageObtainMessage22222222222.arg1 = str;
        messageObtainMessage22222222222.obj = sb.toString();
        handler.sendMessage(messageObtainMessage22222222222);
    }

    public static void sendMessage(final String str, final Handler handler) {
        if (str == null || str.length() <= 0) {
            return;
        }
        new Thread(new Runnable() { // from class: com.baidu.idl.face.platform.network.NoMotionRequest.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                NoMotionRequest.httpUrlConnectionPost(str, handler);
            }
        }).start();
    }
}
