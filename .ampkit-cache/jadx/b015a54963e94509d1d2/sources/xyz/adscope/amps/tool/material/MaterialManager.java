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
import xyz.adscope.amps.tool.util.APMSImageUtils;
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
    */
    public String findLikeImg(String str, Bitmap bitmap, float f, long j) throws Throwable {
        long jCurrentTimeMillis;
        int length;
        int i;
        Bitmap bitmapDecodeSampledBitmap;
        File file;
        File file2 = new File(str);
        String name = "";
        if (!file2.exists() || !file2.isDirectory()) {
            return "";
        }
        Bitmap bitmap2 = 0;
        bitmap = null;
        bitmap = null;
        Bitmap bitmap3 = null;
        File[] fileArrListFiles = file2.listFiles(new ImageFileFilter());
        if (fileArrListFiles != null) {
            try {
                if (fileArrListFiles.length != 0) {
                    try {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        length = fileArrListFiles.length;
                        i = 0;
                        bitmapDecodeSampledBitmap = null;
                    } catch (Exception e) {
                        e = e;
                    }
                    while (true) {
                        if (i >= length) {
                            bitmap3 = bitmapDecodeSampledBitmap;
                            break;
                        }
                        try {
                            file = fileArrListFiles[i];
                            try {
                            } finally {
                            }
                        } catch (Exception e2) {
                            e = e2;
                            bitmap3 = bitmapDecodeSampledBitmap;
                            e.printStackTrace();
                            if (bitmap3 != null) {
                            }
                            return name;
                        } catch (Throwable th) {
                            th = th;
                            bitmap2 = bitmapDecodeSampledBitmap;
                            if (bitmap2 != 0) {
                                bitmap2.recycle();
                            }
                            throw th;
                        }
                        if (jCurrentTimeMillis - file.lastModified() <= j) {
                            bitmapDecodeSampledBitmap = APMSImageUtils.decodeSampledBitmap(file);
                            if (bitmapDecodeSampledBitmap != null) {
                                if (APMSImageUtils.calculateSimilarityFast(bitmap, bitmapDecodeSampledBitmap) >= f) {
                                    break;
                                }
                                bitmapDecodeSampledBitmap.recycle();
                                bitmapDecodeSampledBitmap = null;
                            }
                            bitmap3.recycle();
                            return name;
                        }
                        file.delete();
                        if (bitmapDecodeSampledBitmap != null) {
                            bitmapDecodeSampledBitmap.recycle();
                            bitmapDecodeSampledBitmap = null;
                        }
                        i++;
                    }
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    return name;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return "";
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
