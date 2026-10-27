package com.thirdparty.sdk.demo;

/**
 * 夹具 B 种料（V1 凭据形态 → 报告章节②，不进 3.3.1 矩阵行）。
 *
 * ⚠️ caliber 隔离（设计稿 §3/§9-4）：字段名 appSecret 不含任何
 * CRYPTO_CALIBER_KEY_MARKERS 子串（privatekey/secretkey/aeskey/deskey/
 * rsakey/pkcs）→ _is_crypto_caliber=False → 走章节②应用凭据 feed，
 * 3.3.1 负面-安全（expected=安全）不被本字段翻转。合成值，非真实凭据。
 */
public class SdkConfig {

    public static final String appSecret = "fixture-b-synthetic-app-secret-not-real";

    public static final String appKey = "fixture-b-synthetic-app-key";
}
