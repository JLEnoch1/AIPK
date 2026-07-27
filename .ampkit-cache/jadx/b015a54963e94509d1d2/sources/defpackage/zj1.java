package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.luck.picture.lib.c;
import com.luck.picture.lib.entity.LocalMedia;
import com.umeng.analytics.pro.f;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;
import kotlin.text.p;

/* JADX INFO: loaded from: classes3.dex */
public final class zj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28726a = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: zj1$a$a, reason: collision with other inner class name */
        public static final class C0738a implements xm2<LocalMedia> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f28727a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ fe3<String> f28728b;

            C0738a(Context context, fe3<String> fe3Var) {
                this.f28727a = context;
                this.f28728b = fe3Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // defpackage.xm2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void a(List<LocalMedia> list) {
                Bitmap bitmapF;
                if (list == null || !(!list.isEmpty())) {
                    return;
                }
                LocalMedia localMedia = list.get(0);
                String strC = localMedia.c();
                if (strC == null || !(!p.p(strC))) {
                    strC = null;
                }
                if (strC != null) {
                    bitmapF = BitmapFactory.decodeFile(strC);
                    if (bitmapF == null) {
                        strC = null;
                    }
                } else {
                    strC = null;
                    bitmapF = null;
                }
                a aVar = zj1.f28726a;
                Uri uriE = aVar.e(localMedia);
                if (bitmapF != null || uriE == null || (bitmapF = aVar.c(this.f28727a, uriE)) == null) {
                    uriE = null;
                }
                if (bitmapF == null) {
                    String strO = localMedia.o();
                    if (strO == null) {
                        strO = localMedia.q();
                        if (strO == null || !(true ^ p.p(strO))) {
                            strO = null;
                        }
                        if (strO != null && (bitmapF = BitmapFactory.decodeFile(strO)) != null) {
                            strC = strO;
                        }
                    } else {
                        if (!((p.p(strO) ^ true) && !p.z(strO, "content://", false, 2, null))) {
                            strO = null;
                        }
                        if (strO == null) {
                        }
                        if (strO != null) {
                            strC = strO;
                        }
                    }
                }
                if (bitmapF != null) {
                    int iD = aVar.d(this.f28727a, uriE, strC);
                    if (iD != 0) {
                        bitmapF = aVar.f(iD, bitmapF);
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapF.compress(Bitmap.CompressFormat.JPEG, 50, byteArrayOutputStream);
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                    fe3<String> fe3Var = this.f28728b;
                    if (fe3Var != null) {
                        fe3Var.a(strEncodeToString);
                        return;
                    }
                    return;
                }
                Log.e("ImageSelector", "decode failed: mediaId=" + localMedia.h() + " path=" + localMedia.o() + " compressPath=" + localMedia.c());
                fe3<String> fe3Var2 = this.f28728b;
                if (fe3Var2 != null) {
                    fe3Var2.a(null);
                }
            }

            @Override // defpackage.xm2
            public void onCancel() {
            }
        }

        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bitmap c(Context context, Uri uri) {
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    return null;
                }
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                    wx.a(inputStreamOpenInputStream, null);
                    return bitmapDecodeStream;
                } finally {
                }
            } catch (Exception e) {
                Log.w("ImageSelector", "decodeBitmapByUri failed: uri=" + uri, e);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Uri e(LocalMedia localMedia) {
            String strO = localMedia.o();
            if (strO != null && p.z(strO, "content://", false, 2, null)) {
                return Uri.parse(localMedia.o());
            }
            String strA = localMedia.a();
            if (strA != null && p.z(strA, "content://", false, 2, null)) {
                return Uri.parse(localMedia.a());
            }
            if (localMedia.h() > 0) {
                return MediaStore.Files.getContentUri("external").buildUpon().appendPath(String.valueOf(localMedia.h())).build();
            }
            return null;
        }

        public final int d(Context context, Uri uri, String str) {
            pn1.f(context, f.X);
            ExifInterface exifInterface = null;
            try {
                if (uri != null) {
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            ExifInterface exifInterface2 = new ExifInterface(inputStreamOpenInputStream);
                            wx.a(inputStreamOpenInputStream, null);
                            exifInterface = exifInterface2;
                        } finally {
                        }
                    }
                } else {
                    if (!(str == null || p.p(str))) {
                        exifInterface = new ExifInterface(str);
                    }
                }
                if (exifInterface == null) {
                    return 0;
                }
                int attributeInt = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt == 3) {
                    return 180;
                }
                if (attributeInt != 6) {
                    return attributeInt != 8 ? 0 : 270;
                }
                return 90;
            } catch (Exception e) {
                Log.w("ImageSelector", "readPictureDegree failed: uri=" + uri + " path=" + str, e);
                return 0;
            }
        }

        public final Bitmap f(int i, Bitmap bitmap) {
            pn1.f(bitmap, "bitmap");
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            pn1.e(bitmapCreateBitmap, "createBitmap(bitmap, 0, …map.height, matrix, true)");
            return bitmapCreateBitmap;
        }

        public final void g(Context context, fe3<String> fe3Var) {
            pn1.f(context, f.X);
            c.a((Activity) context).e(jv2.q()).d(oa1.f()).g(true).j(1).l(1).k(1).e(4).i(false).b(true).a(!md3.a()).o(-1).m(1024).f(true).c(new C0738a(context, fe3Var));
        }
    }
}
