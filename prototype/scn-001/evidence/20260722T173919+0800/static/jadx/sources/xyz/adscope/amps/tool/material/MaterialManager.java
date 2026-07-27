package xyz.adscope.amps.tool.material;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import xyz.adscope.amps.AMPSSDK;
import xyz.adscope.amps.manager.AMPSSDKManager;
import xyz.adscope.amps.model.config.response.LogStrategyModel;
import xyz.adscope.amps.model.config.response.MaterialManagerModel;
import xyz.adscope.amps.model.config.response.SimilarStrategyModel;
import xyz.adscope.amps.model.material.AMPSUploadMaterial;
import xyz.adscope.amps.tool.hook.AMPSHookActivity;
import xyz.adscope.amps.tool.material.inner.OnBitmapCapturedListener;
import xyz.adscope.amps.tool.thread.AMPSThreadPool;
import xyz.adscope.amps.tool.util.AMPSFileUtils;
import xyz.adscope.amps.tool.util.AMPSStringUtil;
import xyz.adscope.amps.tool.util.AMPSViewToBitmapUtil;
import xyz.adscope.common.v2.conn.IBaseEncryptRequest;
import xyz.adscope.common.v2.conn.IBaseHttpResponse;
import xyz.adscope.common.v2.conn.IBaseHttpResponseCallback;
import xyz.adscope.common.v2.conn.IHttpRequestError;
import xyz.adscope.common.v2.encrypt.ILinkedEncrypt;
import xyz.adscope.common.v2.encrypt.LinkedEncryptManager;
import xyz.adscope.common.v2.encrypt.impl.Base64Util;
import xyz.adscope.common.v2.tool.io.FileVerify;
import xyz.adscope.common.v2.tool.json.JsonUtil;

/* JADX INFO: loaded from: classes6.dex */
public class MaterialManager {
    private View currentView;
    private AMPSUploadMaterial mAMPSUploadMaterial;
    private Context viewContext;

    private class ImageFileFilter implements FileFilter {
        private final String[] validExtensions;

        private ImageFileFilter() {
            this.validExtensions = new String[]{".jpg", ".jpeg", ".png", ".webp", ".gif", ".bmp"};
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            if (file != null && file.isFile()) {
                String lowerCase = file.getName().toLowerCase();
                for (String str : this.validExtensions) {
                    if (lowerCase.endsWith(str)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public MaterialManager(Context context, View view, AMPSUploadMaterial aMPSUploadMaterial) {
        this.viewContext = context;
        this.currentView = view;
        this.mAMPSUploadMaterial = aMPSUploadMaterial;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadImgFile(String str, File file, String str2, AMPSUploadMaterial aMPSUploadMaterial) {
        aMPSUploadMaterial.setEventId(AMPSStringUtil.createRequestId());
        aMPSUploadMaterial.setEventTime(String.valueOf(System.currentTimeMillis()));
        aMPSUploadMaterial.setMaterialMD5(str2);
        if (file != null && file.exists()) {
            aMPSUploadMaterial.setMaterialData(Base64Util.encodeToString(AMPSFileUtils.fileToByteArray(file)));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(aMPSUploadMaterial);
        uploadService(str, arrayList);
    }

    private void uploadService(String str, List<AMPSUploadMaterial> list) {
        JSONArray jSONArrayEmptyJSONArray = JsonUtil.emptyJSONArray();
        Iterator<AMPSUploadMaterial> it = list.iterator();
        while (it.hasNext()) {
            jSONArrayEmptyJSONArray.put(JsonUtil.entry2JsonObject(it.next(), true));
        }
        String string = jSONArrayEmptyJSONArray.toString();
        Context context = AMPSSDK.getContext();
        IBaseEncryptRequest iBaseEncryptRequest = new IBaseEncryptRequest(context, true);
        LogStrategyModel logStrategy = AMPSSDKManager.getInstance().getIAMPSInitInterface().getGlobalModel().getConfigureResponseModel().getLogStrategy();
        if (logStrategy != null) {
            String acceptEncrypt = logStrategy.getAcceptEncrypt();
            iBaseEncryptRequest.setEncryptPatten(acceptEncrypt);
            iBaseEncryptRequest.requestWithStreamMethod(str, LinkedEncryptManager.getInstance().getOrCreateImplement(context).encrypt(string.getBytes(), acceptEncrypt, ILinkedEncrypt.B64Model.NOT_APPEND, false), new IBaseHttpResponseCallback() { // from class: xyz.adscope.amps.tool.material.MaterialManager.2
                @Override // xyz.adscope.common.v2.conn.IBaseHttpResponseCallback
                public void failCallback(IHttpRequestError iHttpRequestError) {
                }

                @Override // xyz.adscope.common.v2.conn.IBaseHttpResponseCallback
                public void successCallback(IBaseHttpResponse iBaseHttpResponse) {
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        if (r8 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        r2 = r9.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        r8.recycle();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [xyz.adscope.amps.tool.material.MaterialManager$1] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String findLikeImg(java.lang.String r14, android.graphics.Bitmap r15, float r16, long r17) throws java.lang.Throwable {
        /*
            r13 = this;
            java.io.File r0 = new java.io.File
            r1 = r14
            r0.<init>(r14)
            boolean r1 = r0.exists()
            java.lang.String r2 = ""
            if (r1 == 0) goto L92
            boolean r1 = r0.isDirectory()
            if (r1 != 0) goto L16
            goto L92
        L16:
            xyz.adscope.amps.tool.material.MaterialManager$ImageFileFilter r1 = new xyz.adscope.amps.tool.material.MaterialManager$ImageFileFilter
            r3 = 0
            r4 = r13
            r1.<init>()
            java.io.File[] r0 = r0.listFiles(r1)
            if (r0 == 0) goto L91
            int r1 = r0.length
            if (r1 != 0) goto L28
            goto L91
        L28:
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            int r1 = r0.length     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r7 = 0
            r8 = r3
        L2f:
            if (r7 >= r1) goto L7a
            r9 = r0[r7]     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L77
            long r10 = r9.lastModified()     // Catch: java.lang.Throwable -> L6b
            long r10 = r5 - r10
            int r12 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r12 <= 0) goto L43
            r9.delete()     // Catch: java.lang.Throwable -> L6b
            if (r8 == 0) goto L51
            goto L4b
        L43:
            android.graphics.Bitmap r8 = xyz.adscope.amps.tool.util.APMSImageUtils.decodeSampledBitmap(r9)     // Catch: java.lang.Throwable -> L6b
            if (r8 != 0) goto L53
            if (r8 == 0) goto L51
        L4b:
            r8.recycle()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L77
            r10 = r15
        L4f:
            r8 = r3
            goto L68
        L51:
            r10 = r15
            goto L68
        L53:
            r10 = r15
            float r11 = xyz.adscope.amps.tool.util.APMSImageUtils.calculateSimilarityFast(r15, r8)     // Catch: java.lang.Throwable -> L6b
            int r11 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r11 < 0) goto L64
            java.lang.String r2 = r9.getName()     // Catch: java.lang.Throwable -> L6b
            r8.recycle()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L77
            goto L7b
        L64:
            r8.recycle()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L77
            goto L4f
        L68:
            int r7 = r7 + 1
            goto L2f
        L6b:
            r0 = move-exception
            if (r8 == 0) goto L72
            r8.recycle()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L77
            goto L73
        L72:
            r3 = r8
        L73:
            throw r0     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
        L74:
            r0 = move-exception
            r3 = r8
            goto L8b
        L77:
            r0 = move-exception
            r3 = r8
            goto L84
        L7a:
            r3 = r8
        L7b:
            if (r3 == 0) goto L8a
        L7d:
            r3.recycle()
            goto L8a
        L81:
            r0 = move-exception
            goto L8b
        L83:
            r0 = move-exception
        L84:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L81
            if (r3 == 0) goto L8a
            goto L7d
        L8a:
            return r2
        L8b:
            if (r3 == 0) goto L90
            r3.recycle()
        L90:
            throw r0
        L91:
            return r2
        L92:
            r4 = r13
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xyz.adscope.amps.tool.material.MaterialManager.findLikeImg(java.lang.String, android.graphics.Bitmap, float, long):java.lang.String");
    }

    public void saveMaterial() {
        Activity topActivity;
        final MaterialManagerModel materialManager = AMPSSDKManager.getInstance().getIAMPSInitInterface().getGlobalModel().getConfigureResponseModel().getMaterialManager();
        if (this.currentView == null && (topActivity = AMPSHookActivity.getTopActivity()) != null) {
            this.currentView = topActivity.getWindow().getDecorView().findViewById(R.id.content);
            this.viewContext = topActivity;
        }
        if (this.currentView == null) {
            return;
        }
        AMPSThreadPool.getInitRequestPool().execute(new Runnable() { // from class: xyz.adscope.amps.tool.material.MaterialManager.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(300L);
                    AMPSViewToBitmapUtil.getBitmapFromView(MaterialManager.this.viewContext, MaterialManager.this.currentView, new OnBitmapCapturedListener() { // from class: xyz.adscope.amps.tool.material.MaterialManager.1.1
                        @Override // xyz.adscope.amps.tool.material.inner.OnBitmapCapturedListener
                        public void onBitmapCaptured(Bitmap bitmap) {
                            String[] strArrSplit;
                            File file = new File(MaterialManager.this.viewContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "adHub/" + MaterialManager.this.mAMPSUploadMaterial.getSeatSpaceId());
                            SimilarStrategyModel similarStrategy = materialManager.getSimilarStrategy();
                            int isOpen = similarStrategy.getIsOpen();
                            long jLongValue = Long.valueOf(similarStrategy.getCacheTime()).longValue();
                            int similarity = similarStrategy.getSimilarity();
                            String strFindLikeImg = "";
                            synchronized (MaterialManager.class) {
                                if (isOpen == 1) {
                                    strFindLikeImg = MaterialManager.this.findLikeImg(file.getPath(), bitmap, similarity / 100.0f, jLongValue);
                                } else {
                                    AMPSFileUtils.deleteDirectory(file);
                                }
                            }
                            String url = materialManager.getUrl();
                            if (!TextUtils.isEmpty(strFindLikeImg)) {
                                if (similarStrategy.getIsReport() != 1 || (strArrSplit = strFindLikeImg.split(HXBridgeUtil.UNDERLINE_STR)) == null || strArrSplit.length <= 0) {
                                    return;
                                }
                                String str = strArrSplit[0];
                                MaterialManager materialManager2 = MaterialManager.this;
                                materialManager2.uploadImgFile(url, null, str, materialManager2.mAMPSUploadMaterial);
                                return;
                            }
                            int iIntValue = Integer.valueOf(materialManager.getMaxSize()).intValue();
                            String str2 = System.currentTimeMillis() + ".jpeg";
                            synchronized (MaterialManager.class) {
                                File fileSaveBitmapToFile = AMPSViewToBitmapUtil.saveBitmapToFile(bitmap, Bitmap.CompressFormat.JPEG, iIntValue, str2, file);
                                if (fileSaveBitmapToFile != null && fileSaveBitmapToFile.exists()) {
                                    String fileMD5 = FileVerify.getFileMD5(fileSaveBitmapToFile);
                                    File fileRenameFile = AMPSFileUtils.renameFile(fileSaveBitmapToFile, fileMD5 + HXBridgeUtil.UNDERLINE_STR + str2);
                                    MaterialManager materialManager3 = MaterialManager.this;
                                    materialManager3.uploadImgFile(url, fileRenameFile, fileMD5, materialManager3.mAMPSUploadMaterial);
                                }
                            }
                        }
                    });
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }
}
