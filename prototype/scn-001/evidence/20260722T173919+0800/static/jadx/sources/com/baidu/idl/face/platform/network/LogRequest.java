package com.baidu.idl.face.platform.network;

/* JADX INFO: loaded from: classes.dex */
public class LogRequest extends BaseRequest {
    public static final String URL_GET_LOG = "http://face.baidu.com/openapi/v2/stat/sdkdata";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x012c A[Catch: IOException -> 0x0180, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0131 A[Catch: IOException -> 0x0180, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0136 A[Catch: IOException -> 0x0180, TRY_LEAVE, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0144 A[Catch: IOException -> 0x0180, TRY_ENTER, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0149 A[Catch: IOException -> 0x0180, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014e A[Catch: IOException -> 0x0180, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0153 A[Catch: IOException -> 0x0180, TRY_LEAVE, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0160 A[Catch: IOException -> 0x0180, TRY_ENTER, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0165 A[Catch: IOException -> 0x0180, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016a A[Catch: IOException -> 0x0180, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016f A[Catch: IOException -> 0x0180, TRY_LEAVE, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x017c A[Catch: IOException -> 0x0180, TRY_ENTER, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0184 A[Catch: IOException -> 0x0180, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0189 A[Catch: IOException -> 0x0180, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x018e A[Catch: IOException -> 0x0180, TRY_LEAVE, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01a1 A[Catch: IOException -> 0x019d, TryCatch #28 {IOException -> 0x019d, blocks: (B:151:0x0199, B:155:0x01a1, B:157:0x01a6, B:159:0x01ab), top: B:167:0x0199 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01a6 A[Catch: IOException -> 0x019d, TryCatch #28 {IOException -> 0x019d, blocks: (B:151:0x0199, B:155:0x01a1, B:157:0x01a6, B:159:0x01ab), top: B:167:0x0199 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ab A[Catch: IOException -> 0x019d, TRY_LEAVE, TryCatch #28 {IOException -> 0x019d, blocks: (B:151:0x0199, B:155:0x01a1, B:157:0x01a6, B:159:0x01ab), top: B:167:0x0199 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010a A[Catch: IOException -> 0x0180, TRY_ENTER, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010f A[Catch: IOException -> 0x0180, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0114 A[Catch: IOException -> 0x0180, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0119 A[Catch: IOException -> 0x0180, TRY_LEAVE, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0127 A[Catch: IOException -> 0x0180, TRY_ENTER, TryCatch #8 {IOException -> 0x0180, blocks: (B:40:0x00b2, B:42:0x00b7, B:44:0x00bc, B:45:0x00bf, B:85:0x010a, B:87:0x010f, B:89:0x0114, B:91:0x0119, B:98:0x0127, B:100:0x012c, B:102:0x0131, B:104:0x0136, B:111:0x0144, B:113:0x0149, B:115:0x014e, B:117:0x0153, B:124:0x0160, B:126:0x0165, B:128:0x016a, B:130:0x016f, B:137:0x017c, B:141:0x0184, B:143:0x0189, B:145:0x018e), top: B:163:0x000b }] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.io.ByteArrayOutputStream] */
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
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v20, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v25, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void httpUrlConnectionPost(java.lang.String r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.idl.face.platform.network.LogRequest.httpUrlConnectionPost(java.lang.String):void");
    }

    public static void sendLogMessage(final String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        new Thread(new Runnable() { // from class: com.baidu.idl.face.platform.network.LogRequest.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                LogRequest.httpUrlConnectionPost(str);
            }
        }).start();
    }
}
