package com.github.synthetic.sdk.demo;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/**
 * 夹具 B 种料（3.3.2 expected=风险）：三方 SDK 包名下的 DES/ECB 弱算法调用。
 *
 * ⚠️ dead_code_rule_required（2026-10-15 补）：本类必须被 MainActivity
 * new-instance 实例化且实调 encryptData——无引用时 R8 整类剥除（2026-09-20
 * 版入库 APK 即此形态，3.3.2 的 B1「风险」全靠 DESTROYED⊃DES 子串假阳性，
 * B3 词边界出清后 CI 红 3 周）；只实例化不实调则 R8 可能剥未用方法、带走
 * DES/ECB const-string。改动本类须重建 B1 并重验账本 15/15。
 *
 * ⚠️ 包名与 keep（2026-10-15 补）：归属判定（动作2）= 类包路径 ×
 * report_admission.THIRD_PARTY_PREFIXES（只读复用，DEC-032 同源纪律）——
 * 旧包名 com.thirdparty.* 不在清单内且 R8 会重命名（j/a 形态实证），命中
 * 归属只能是 unknown、E2E-03 归属标注断言落空。故迁到清单真实前缀
 * com.github. 下，并在 proguard-rules.pro keep 类名/包名（重命名即归属失明）。
 *
 * ⚠️ caliber 边界（设计稿 §3，detectors.py _is_crypto_caliber 实证）：
 * 本类只有「算法调用」形态，无 crypto marker 字段名（privatekey/secretkey/
 * aeskey/deskey/rsakey/pkcs）→ 触发 3.3.2 weak_algorithms，不触发 3.3.1。
 * "PKCS5Padding" 是 Cipher.getInstance 的参数字符串，非字段路径。
 */
public class DesCipherHelper {

    private static final String TRANSFORMATION = "DES/ECB/PKCS5Padding";

    public static byte[] encryptData(byte[] data, byte[] keyBytes) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "DES");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        return cipher.doFinal(data);
    }
}
