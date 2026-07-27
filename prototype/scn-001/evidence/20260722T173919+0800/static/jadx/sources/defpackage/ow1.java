package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import androidx.annotation.Nullable;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.imagepipeline.request.ImageRequest;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class ow1 implements b13<yx<vx>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f25057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f25058b;

    class a extends hp3<yx<vx>> {
        final /* synthetic */ f13 f;
        final /* synthetic */ String g;
        final /* synthetic */ ImageRequest h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(w20 w20Var, f13 f13Var, String str, String str2, f13 f13Var2, String str3, ImageRequest imageRequest) {
            super(w20Var, f13Var, str, str2);
            this.f = f13Var2;
            this.g = str3;
            this.h = imageRequest;
        }

        @Override // defpackage.hp3, defpackage.ip3
        protected void e(Exception exc) {
            super.e(exc);
            this.f.h(this.g, "VideoThumbnailProducer", false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.ip3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(yx<vx> yxVar) {
            yx.w(yxVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.hp3
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map<String, String> i(yx<vx> yxVar) {
            return ImmutableMap.of("createdThumbnail", String.valueOf(yxVar != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.ip3
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public yx<vx> c() throws Exception {
            Bitmap bitmapCreateVideoThumbnail;
            String strE = ow1.this.e(this.h);
            if (strE == null || (bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(strE, ow1.d(this.h))) == null) {
                return null;
            }
            return yx.H(new zx(bitmapCreateVideoThumbnail, ml3.a(), mk1.d, 0));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.hp3, defpackage.ip3
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void f(yx<vx> yxVar) {
            super.f(yxVar);
            this.f.h(this.g, "VideoThumbnailProducer", yxVar != null);
        }
    }

    class b extends dl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ hp3 f25059a;

        b(hp3 hp3Var) {
            this.f25059a = hp3Var;
        }

        @Override // defpackage.d13
        public void b() {
            this.f25059a.a();
        }
    }

    public ow1(Executor executor, ContentResolver contentResolver) {
        this.f25057a = executor;
        this.f25058b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(ImageRequest imageRequest) {
        return (imageRequest.h() > 96 || imageRequest.g() > 96) ? 1 : 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public String e(ImageRequest imageRequest) {
        Uri uri;
        String str;
        String[] strArr;
        Uri uriO = imageRequest.o();
        if (r44.i(uriO)) {
            return imageRequest.n().getPath();
        }
        if (r44.h(uriO)) {
            if ("com.android.providers.media.documents".equals(uriO.getAuthority())) {
                String documentId = DocumentsContract.getDocumentId(uriO);
                str = "_id=?";
                uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                strArr = new String[]{documentId.split(Constants.COLON_SEPARATOR)[1]};
            } else {
                uri = uriO;
                str = null;
                strArr = null;
            }
            Cursor cursorQuery = this.f25058b.query(uri, new String[]{"_data"}, str, strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        return cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    cursorQuery.close();
                }
            }
            if (cursorQuery != null) {
            }
        }
        return null;
    }

    @Override // defpackage.b13
    public void a(w20<yx<vx>> w20Var, c13 c13Var) {
        f13 f13VarE = c13Var.e();
        String id = c13Var.getId();
        a aVar = new a(w20Var, f13VarE, "VideoThumbnailProducer", id, f13VarE, id, c13Var.c());
        c13Var.g(new b(aVar));
        this.f25057a.execute(aVar);
    }
}
