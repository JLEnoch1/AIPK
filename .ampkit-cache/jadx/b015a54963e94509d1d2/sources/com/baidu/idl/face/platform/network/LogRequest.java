package com.baidu.idl.face.platform.network;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import org.json.JSONObject;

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
    */
    public static void httpUrlConnectionPost(String str) throws Throwable {
        ?? byteArrayOutputStream;
        InputStream inputStream;
        ?? r9;
        ?? r92;
        ?? r93;
        ?? r94;
        ?? r95;
        StringBuffer stringBuffer = new StringBuffer();
        OutputStream outputStream = null;
        ?? r3 = 0;
        outputStream = null;
        outputStream = null;
        outputStream = null;
        outputStream = null;
        outputStream = null;
        outputStream = null;
        try {
            try {
                try {
                    JSONObject jSONObject = new JSONObject((String) str);
                    str = (HttpURLConnection) new URL(URL_GET_LOG).openConnection();
                    try {
                        System.setProperty("sun.net.client.defaultConnectTimeout", "8000");
                        System.setProperty("sun.net.client.defaultReadTimeout", "8000");
                        str.setDoOutput(true);
                        str.setDoInput(true);
                        str.setRequestMethod("GET");
                        str.setRequestProperty("Charset", "UTF-8");
                        str.setUseCaches(false);
                        str.setInstanceFollowRedirects(true);
                        str.setRequestProperty("contentType", "application/json");
                        str.connect();
                        OutputStream outputStream2 = str.getOutputStream();
                        try {
                            outputStream2.write(jSONObject.toString().getBytes("utf-8"));
                            outputStream2.flush();
                            outputStream2.close();
                            if (200 == str.getResponseCode()) {
                                inputStream = str.getInputStream();
                                try {
                                    byte[] bArr = new byte[1024];
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                    while (true) {
                                        try {
                                            int i = inputStream.read(bArr);
                                            if (i == -1) {
                                                break;
                                            } else {
                                                byteArrayOutputStream.write(bArr, 0, i);
                                            }
                                        } catch (UnsupportedEncodingException e) {
                                            e = e;
                                            outputStream = outputStream2;
                                            byteArrayOutputStream = byteArrayOutputStream;
                                            str = str;
                                            e.printStackTrace();
                                            if (outputStream != null) {
                                                outputStream.close();
                                            }
                                            if (byteArrayOutputStream != 0) {
                                                byteArrayOutputStream.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (str != 0) {
                                                str.disconnect();
                                            }
                                        } catch (MalformedURLException e2) {
                                            e = e2;
                                            outputStream = outputStream2;
                                            byteArrayOutputStream = byteArrayOutputStream;
                                            str = str;
                                            e.printStackTrace();
                                            if (outputStream != null) {
                                                outputStream.close();
                                            }
                                            if (byteArrayOutputStream != 0) {
                                                byteArrayOutputStream.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (str != 0) {
                                                str.disconnect();
                                            }
                                        } catch (ProtocolException e3) {
                                            e = e3;
                                            outputStream = outputStream2;
                                            byteArrayOutputStream = byteArrayOutputStream;
                                            str = str;
                                            e.printStackTrace();
                                            if (outputStream != null) {
                                                outputStream.close();
                                            }
                                            if (byteArrayOutputStream != 0) {
                                                byteArrayOutputStream.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (str != 0) {
                                                str.disconnect();
                                            }
                                        } catch (IOException e4) {
                                            e = e4;
                                            outputStream = outputStream2;
                                            byteArrayOutputStream = byteArrayOutputStream;
                                            str = str;
                                            e.printStackTrace();
                                            if (outputStream != null) {
                                                outputStream.close();
                                            }
                                            if (byteArrayOutputStream != 0) {
                                                byteArrayOutputStream.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (str != 0) {
                                                str.disconnect();
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            outputStream = outputStream2;
                                            byteArrayOutputStream = byteArrayOutputStream;
                                            str = str;
                                            e.printStackTrace();
                                            if (outputStream != null) {
                                                outputStream.close();
                                            }
                                            if (byteArrayOutputStream != 0) {
                                                byteArrayOutputStream.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (str != 0) {
                                                str.disconnect();
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            outputStream = outputStream2;
                                            if (outputStream != null) {
                                                try {
                                                    outputStream.close();
                                                } catch (IOException e6) {
                                                    e6.printStackTrace();
                                                    throw th;
                                                }
                                            }
                                            if (byteArrayOutputStream != 0) {
                                                byteArrayOutputStream.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (str != 0) {
                                                str.disconnect();
                                            }
                                            throw th;
                                        }
                                    }
                                    stringBuffer.append(new String(byteArrayOutputStream.toByteArray(), "utf-8"));
                                    byteArrayOutputStream.flush();
                                    r3 = byteArrayOutputStream;
                                } catch (UnsupportedEncodingException e7) {
                                    e = e7;
                                    byteArrayOutputStream = 0;
                                } catch (MalformedURLException e8) {
                                    e = e8;
                                    byteArrayOutputStream = 0;
                                } catch (ProtocolException e9) {
                                    e = e9;
                                    byteArrayOutputStream = 0;
                                } catch (IOException e10) {
                                    e = e10;
                                    byteArrayOutputStream = 0;
                                } catch (Exception e11) {
                                    e = e11;
                                    byteArrayOutputStream = 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    byteArrayOutputStream = 0;
                                }
                            } else {
                                inputStream = null;
                            }
                            outputStream2.close();
                            if (r3 != 0) {
                                r3.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            str.disconnect();
                        } catch (UnsupportedEncodingException e12) {
                            e = e12;
                            inputStream = null;
                            byteArrayOutputStream = 0;
                        } catch (MalformedURLException e13) {
                            e = e13;
                            inputStream = null;
                            byteArrayOutputStream = 0;
                        } catch (ProtocolException e14) {
                            e = e14;
                            inputStream = null;
                            byteArrayOutputStream = 0;
                        } catch (IOException e15) {
                            e = e15;
                            inputStream = null;
                            byteArrayOutputStream = 0;
                        } catch (Exception e16) {
                            e = e16;
                            inputStream = null;
                            byteArrayOutputStream = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = null;
                            byteArrayOutputStream = 0;
                        }
                    } catch (UnsupportedEncodingException e17) {
                        e = e17;
                        inputStream = null;
                        r95 = str;
                        byteArrayOutputStream = inputStream;
                        str = r95;
                        e.printStackTrace();
                        if (outputStream != null) {
                        }
                        if (byteArrayOutputStream != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (str != 0) {
                        }
                    } catch (MalformedURLException e18) {
                        e = e18;
                        inputStream = null;
                        r94 = str;
                        byteArrayOutputStream = inputStream;
                        str = r94;
                        e.printStackTrace();
                        if (outputStream != null) {
                        }
                        if (byteArrayOutputStream != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (str != 0) {
                        }
                    } catch (ProtocolException e19) {
                        e = e19;
                        inputStream = null;
                        r93 = str;
                        byteArrayOutputStream = inputStream;
                        str = r93;
                        e.printStackTrace();
                        if (outputStream != null) {
                        }
                        if (byteArrayOutputStream != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (str != 0) {
                        }
                    } catch (IOException e20) {
                        e = e20;
                        inputStream = null;
                        r92 = str;
                        byteArrayOutputStream = inputStream;
                        str = r92;
                        e.printStackTrace();
                        if (outputStream != null) {
                        }
                        if (byteArrayOutputStream != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (str != 0) {
                        }
                    } catch (Exception e21) {
                        e = e21;
                        inputStream = null;
                        r9 = str;
                        byteArrayOutputStream = inputStream;
                        str = r9;
                        e.printStackTrace();
                        if (outputStream != null) {
                        }
                        if (byteArrayOutputStream != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (str != 0) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream = null;
                        str = str;
                        byteArrayOutputStream = inputStream;
                        if (outputStream != null) {
                        }
                        if (byteArrayOutputStream != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (str != 0) {
                        }
                        throw th;
                    }
                } catch (IOException e22) {
                    e22.printStackTrace();
                }
            } catch (UnsupportedEncodingException e23) {
                e = e23;
                r95 = 0;
                inputStream = null;
            } catch (MalformedURLException e24) {
                e = e24;
                r94 = 0;
                inputStream = null;
            } catch (ProtocolException e25) {
                e = e25;
                r93 = 0;
                inputStream = null;
            } catch (IOException e26) {
                e = e26;
                r92 = 0;
                inputStream = null;
            } catch (Exception e27) {
                e = e27;
                r9 = 0;
                inputStream = null;
            } catch (Throwable th5) {
                th = th5;
                str = 0;
                inputStream = null;
            }
        } catch (Throwable th6) {
            th = th6;
        }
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
