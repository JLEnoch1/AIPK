package com.baidu.idl.face.platform.network;

import android.os.Handler;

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
        To view partially-correct add '--show-bad-code' argument
    */
    public static void httpUrlConnectionPost(java.lang.String r9, android.os.Handler r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.idl.face.platform.network.NoMotionRequest.httpUrlConnectionPost(java.lang.String, android.os.Handler):void");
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
