package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.hisign.live.vl.sdk.THIDFaceInspector;
import com.hisign.live.vl.sdk.THIDFaceLiveResult;
import com.hisign.live.vl.sdk.THIDFacePoint;
import com.hisign.live.vl.sdk.THIDFaceRect;
import com.hisign.live.vl.sdk.THIDLiveDetectLibrary;
import com.hisign.live.vl.sdk.THIDPoint;
import com.litepal_n.crud.LitePalSupport;
import com.sun.jna.Memory;
import defpackage.p75;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import sign.b;
import sign.e;
import sign.g;
import sign.hi;
import sign.ivl;
import sign.j;
import sign.snake;

/* JADX INFO: loaded from: classes5.dex */
public class ix4 implements Handler.Callback {
    public static final String l = "ix4";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f22890c;
    public String j;
    public String k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b45 f22888a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f22889b = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;
    public int h = 0;
    public int i = 0;

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final snake f22891a = new snake();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f22892b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f22893c = false;
        public final ArrayList<o55> d = new ArrayList<>(0);
        public THIDFaceRect e = new THIDFaceRect();
        public int f;
        public int g;
        public int h;
        public long i;
        public int[] j;
        public int k;
        public int l;
        public JSONObject m;
        public JSONObject n;

        public a() {
        }

        public final THIDPoint a(THIDFaceRect tHIDFaceRect) {
            return new THIDPoint((tHIDFaceRect.width * 0.5f) + tHIDFaceRect.x, (tHIDFaceRect.height * 0.5f) + tHIDFaceRect.y);
        }

        public final String b(String str, int i) {
            StringBuilder sb = new StringBuilder();
            int[] iArrG = g(str);
            if (iArrG == null) {
                return sb.toString();
            }
            Random random = new Random();
            for (int length = iArrG.length - 1; length >= 0; length--) {
                int iNextInt = random.nextInt(length + 1);
                int i2 = iArrG[iNextInt];
                iArrG[iNextInt] = iArrG[length];
                iArrG[length] = i2;
            }
            int[] iArr = new int[i];
            System.arraycopy(iArrG, 0, iArr, 0, i);
            for (int i3 = 0; i3 < i; i3++) {
                sb.append(iArr[i3]);
            }
            return sb.toString();
        }

        public final JSONObject c(THIDFacePoint tHIDFacePoint) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("left_eye_x", (int) tHIDFacePoint.left_eye.x);
                jSONObject.put("left_eye_y", (int) tHIDFacePoint.left_eye.y);
                jSONObject.put("right_eye_x", (int) tHIDFacePoint.right_eye.x);
                jSONObject.put("right_eye_y", (int) tHIDFacePoint.right_eye.y);
                jSONObject.put("nose_tip_x", (int) tHIDFacePoint.nose_tip.x);
                jSONObject.put("nose_tip_y", (int) tHIDFacePoint.nose_tip.y);
                jSONObject.put("mouth_left_x", (int) tHIDFacePoint.left_mouth.x);
                jSONObject.put("mouth_left_y", (int) tHIDFacePoint.left_mouth.y);
                jSONObject.put("mouth_right_x", (int) tHIDFacePoint.right_mouth.x);
                jSONObject.put("mouth_right_y", (int) tHIDFacePoint.right_mouth.y);
                jSONObject.put("mouth_top_x", (int) tHIDFacePoint.top_mouth.x);
                jSONObject.put("mouth_top_y", (int) tHIDFacePoint.top_mouth.y);
                jSONObject.put("mouth_bottom_x", (int) tHIDFacePoint.bottom_mouth.x);
                jSONObject.put("mouth_bottom_y", (int) tHIDFacePoint.bottom_mouth.y);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jSONObject;
        }

        public final ivl d(int i) {
            return i == 1 ? ivl.Still : i == 2 ? ivl.Nod : i == 3 ? ivl.Shake : i == 4 ? ivl.Blink : i == 5 ? ivl.OpenMouth : i == 6 ? ivl.LookUp : i == 7 ? ivl.LookDown : i == 8 ? ivl.LookLeft : i == 9 ? ivl.LookRight : i == 10 ? ivl.MoveNear : i == 11 ? ivl.MoveFar : i == 12 ? ivl.FaceGuide : ivl.Idle;
        }

        public final void e(byte[] bArr, int i, int i2) {
            THIDFaceLiveResult tHIDFaceLiveResult = new THIDFaceLiveResult();
            dp4 dp4Var = new dp4();
            THIDLiveDetectLibrary.INSTANCE.liveDetectSingle(bArr, i, i2, tHIDFaceLiveResult);
            dp4Var.f20234b = j(tHIDFaceLiveResult.faceInspector.faceType);
            THIDFaceInspector tHIDFaceInspector = tHIDFaceLiveResult.faceInspector;
            int i3 = tHIDFaceInspector.faceNum;
            THIDFaceRect tHIDFaceRect = tHIDFaceInspector.faceRect;
            dp4Var.f20235c = tHIDFaceRect.x;
            dp4Var.d = tHIDFaceRect.y;
            dp4Var.e = tHIDFaceRect.width;
            dp4Var.f = tHIDFaceRect.height;
            dp4Var.h = h(bArr, i, i2);
            int i4 = tHIDFaceLiveResult.liveStatus;
            if (i4 == 0) {
                Message messageObtainMessage = ix4.this.f22890c.obtainMessage();
                messageObtainMessage.obj = dp4Var;
                messageObtainMessage.what = 1;
                messageObtainMessage.arg1 = 0;
                ix4.this.f22890c.sendMessage(messageObtainMessage);
                return;
            }
            if (i4 == 1) {
                dp4Var.f20233a = tHIDFaceLiveResult.liveScore;
                Bitmap bitmapH = h(bArr, i, i2);
                this.m = i(tHIDFaceLiveResult.faceInspector.faceRect);
                this.n = c(tHIDFaceLiveResult.faceInspector.facePoint);
                dp4Var.g = f(bitmapH);
                Message messageObtainMessage2 = ix4.this.f22890c.obtainMessage();
                messageObtainMessage2.obj = dp4Var;
                messageObtainMessage2.what = 1;
                messageObtainMessage2.arg1 = 1;
                ix4.this.f22890c.sendMessage(messageObtainMessage2);
                return;
            }
            if (i4 == 2) {
                dp4Var.f20233a = tHIDFaceLiveResult.liveScore;
                Bitmap bitmapH2 = h(bArr, i, i2);
                this.m = i(tHIDFaceLiveResult.faceInspector.faceRect);
                this.n = c(tHIDFaceLiveResult.faceInspector.facePoint);
                dp4Var.g = f(bitmapH2);
                Message messageObtainMessage3 = ix4.this.f22890c.obtainMessage();
                messageObtainMessage3.obj = dp4Var;
                messageObtainMessage3.what = 1;
                messageObtainMessage3.arg1 = 2;
                ix4.this.f22890c.sendMessage(messageObtainMessage3);
            }
        }

        public final byte[] f(Bitmap bitmap) {
            byte[] bArrB;
            byte[] bArr;
            byte[] bArrDigest;
            boolean z;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sdkVer", "Android-4.1.3");
                jSONObject.put("faceRect", this.m);
                jSONObject.put("facePoint", this.n);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            try {
                String str = "IVL-" + jSONObject.getString("sdkVer") + ";";
                jSONObject.put("time", ut4.a());
                String string = jSONObject.toString();
                Memory memory = new Memory(64L);
                THIDLiveDetectLibrary tHIDLiveDetectLibrary = THIDLiveDetectLibrary.INSTANCE;
                byte[] bArrDecode = Base64.decode(memory.getByteArray(0L, tHIDLiveDetectLibrary.dequeueKeyType(memory, 1)), 2);
                Memory memory2 = new Memory(64L);
                byte[] bArrDecode2 = Base64.decode(memory2.getByteArray(0L, tHIDLiveDetectLibrary.dequeueKeyType(memory2, 2)), 2);
                byte[] bytes = string.getBytes(StandardCharsets.UTF_8);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode2, LitePalSupport.AES);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                cipher.init(1, secretKeySpec, new IvParameterSpec(bArrDecode));
                byte[] bArrDoFinal = cipher.doFinal(bytes);
                byte[] bArr2 = new byte[bArrDoFinal.length + 32];
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.update(ut4.a().getBytes(StandardCharsets.UTF_8));
                    bArrDigest = messageDigest.digest();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    bArrDigest = new byte[32];
                }
                System.arraycopy(bArrDigest, 0, bArr2, 0, 32);
                System.arraycopy(bArrDoFinal, 0, bArr2, 32, bArrDoFinal.length);
                String str2 = str + Base64.encodeToString(bArr2, 2);
                bArrB = ut4.b(bitmap, str2);
                byte[] bytes2 = str2.getBytes(StandardCharsets.UTF_8);
                int i = 0;
                while (true) {
                    if (i >= bArrB.length - bytes2.length) {
                        i = -1;
                        break;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 >= bytes2.length) {
                            z = true;
                            break;
                        }
                        if (bArrB[i + i2] != bytes2[i2]) {
                            z = false;
                            break;
                        }
                        i2++;
                    }
                    if (z) {
                        break;
                    }
                    i++;
                }
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                messageDigest2.update(bArrB, 0, i);
                messageDigest2.update(bArrB, bytes2.length + i, (bArrB.length - i) - bytes2.length);
                messageDigest2.update(string.getBytes(StandardCharsets.UTF_8));
                System.arraycopy(messageDigest2.digest(), 0, bArr2, 0, 32);
                System.arraycopy((str + Base64.encodeToString(bArr2, 2)).getBytes(StandardCharsets.UTF_8), 0, bArrB, i, bytes2.length);
            } catch (Exception e3) {
                e3.printStackTrace();
                bArrB = null;
            }
            String str3 = ix4.this.k;
            if (str3 == null || str3.length() <= 0) {
                return bArrB;
            }
            ix4 ix4Var = ix4.this;
            String str4 = ix4Var.k;
            String str5 = ix4Var.j;
            try {
                byte[] bArr3 = new byte[bArrB.length + 3 + 3];
                System.arraycopy("IVS".getBytes(StandardCharsets.UTF_8), 0, bArr3, 0, 3);
                System.arraycopy(bArrB, 0, bArr3, 3, bArrB.length);
                System.arraycopy(new StringBuilder("IVS").reverse().toString().getBytes(StandardCharsets.UTF_8), 0, bArr3, bArrB.length + 3, 3);
                try {
                    byte[] bArrDigest2 = MessageDigest.getInstance("SHA-256").digest((str5 + str4).getBytes(StandardCharsets.UTF_8));
                    bArr = new byte[16];
                    for (int i3 = 0; i3 < 16; i3++) {
                        bArr[i3] = bArrDigest2[i3 * 2];
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                    bArr = null;
                }
                byte[] bArrC = ut4.c(bArr3, bArr, str5.getBytes(StandardCharsets.UTF_8));
                byte[] bArr4 = new byte[bArrC.length + 20];
                byte[] bytes3 = new StringBuilder(str5).reverse().toString().getBytes(StandardCharsets.UTF_8);
                System.arraycopy("IVS".getBytes(StandardCharsets.UTF_8), 0, bArr4, 0, 3);
                System.arraycopy(new byte[]{2}, 0, bArr4, 3, 1);
                System.arraycopy(bytes3, 0, bArr4, 4, 16);
                System.arraycopy(bArrC, 0, bArr4, 20, bArrC.length);
                return bArr4;
            } catch (Exception e5) {
                e5.printStackTrace();
                return null;
            }
        }

        public final int[] g(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            str.getClass();
            str.replace(" ", "");
            int length = str.length();
            int[] iArr = new int[length];
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                iArr[i] = Integer.parseInt(str.substring(i, i2));
                i = i2;
            }
            return iArr;
        }

        public final Bitmap h(byte[] bArr, int i, int i2) {
            if (i <= 0 || i2 <= 0) {
                return null;
            }
            byte[] bArr2 = new byte[bArr.length * 4];
            for (int i3 = 0; i3 < bArr.length / 3; i3++) {
                int i4 = i3 * 4;
                int i5 = i3 * 3;
                bArr2[i4] = bArr[i5];
                bArr2[i4 + 1] = bArr[i5 + 1];
                bArr2[i4 + 2] = bArr[i5 + 2];
                bArr2[i4 + 3] = -1;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr2));
            return bitmapCreateBitmap;
        }

        public final JSONObject i(THIDFaceRect tHIDFaceRect) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", (int) tHIDFaceRect.x);
                jSONObject.put("y", (int) tHIDFaceRect.y);
                jSONObject.put(MediaFormat.KEY_WIDTH, (int) tHIDFaceRect.width);
                jSONObject.put(MediaFormat.KEY_HEIGHT, (int) tHIDFaceRect.height);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jSONObject;
        }

        public final b j(int i) {
            b bVar = b.HS_FACE_TYPE_NULL;
            switch (i) {
                case 1:
                    return b.HS_FACE_TYPE_VALID;
                case 2:
                    return b.HS_FACE_TYPE_MULTI;
                case 3:
                    return b.HS_FACE_TYPE_CLOSE;
                case 4:
                    return b.HS_FACE_TYPE_FAR;
                case 5:
                    return b.HS_FACE_TYPE_OUTSIDE;
                case 6:
                    return b.HS_FACE_TYPE_YAW;
                case 7:
                    return b.HS_FACE_TYPE_PITCH;
                case 8:
                    return b.HS_FACE_TYPE_ROLL;
                case 9:
                    return b.HS_FACE_TYPE_BLUR;
                case 10:
                    return b.HS_FACE_TYPE_LIGHT;
                case 11:
                    return b.HS_FACE_TYPE_MASK;
                case 12:
                    return b.HS_FACE_TYPE_OCCLUSION;
                case 13:
                    return b.HS_FACE_TYPE_GLASSES;
                case 14:
                    return b.HS_FACE_TYPE_MOVING;
                case 15:
                    return b.HS_FACE_TYPE_MOUTH_OPEN;
                case 16:
                    return b.HS_FACE_TYPE_EYES_CLOSE;
                default:
                    return bVar;
            }
        }

        public final int k(int i) {
            for (o55 o55Var : this.d) {
                if (i == o55Var.f24736a.ordinal()) {
                    return o55Var.f24737b;
                }
            }
            return 8000;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void l(byte[] bArr, int i, int i2) {
            int i3;
            THIDFaceLiveResult tHIDFaceLiveResult = new THIDFaceLiveResult();
            dp4 dp4Var = new dp4();
            int i4 = (this.f <= 0 || !ix4.this.g) ? 0 : 1;
            THIDLiveDetectLibrary tHIDLiveDetectLibrary = THIDLiveDetectLibrary.INSTANCE;
            tHIDLiveDetectLibrary.liveDetectFrame(bArr, i, i2, this.g, i4, tHIDFaceLiveResult);
            dp4Var.f20234b = j(tHIDFaceLiveResult.faceInspector.faceType);
            THIDFaceInspector tHIDFaceInspector = tHIDFaceLiveResult.faceInspector;
            int i5 = tHIDFaceInspector.faceNum;
            THIDFaceRect tHIDFaceRect = tHIDFaceInspector.faceRect;
            dp4Var.f20235c = tHIDFaceRect.x;
            dp4Var.d = tHIDFaceRect.y;
            dp4Var.e = tHIDFaceRect.width;
            dp4Var.f = tHIDFaceRect.height;
            dp4Var.h = h(bArr, i, i2);
            int i6 = tHIDFaceLiveResult.liveStatus;
            if (i6 == 0) {
                Message messageObtainMessage = ix4.this.f22890c.obtainMessage();
                messageObtainMessage.obj = dp4Var;
                messageObtainMessage.what = 1;
                if (this.f != -1) {
                    THIDFaceRect tHIDFaceRect2 = tHIDFaceLiveResult.faceInspector.faceRect;
                    THIDPoint tHIDPointA = a(tHIDFaceRect2);
                    THIDPoint tHIDPointA2 = a(this.e);
                    float f = tHIDPointA2.x - tHIDPointA.x;
                    float f2 = tHIDPointA2.y - tHIDPointA.y;
                    double dSqrt = Math.sqrt((f2 * f2) + (f * f));
                    this.e = tHIDFaceRect2;
                    if (!(tHIDPointA2.x == 0.0f && tHIDPointA2.y == 0.0f) && dSqrt > ((double) tHIDFaceRect2.width) * 0.5d) {
                        messageObtainMessage.arg1 = 3;
                    } else {
                        messageObtainMessage.arg1 = 0;
                    }
                    ix4.this.f22890c.sendMessage(messageObtainMessage);
                }
            } else if (i6 == 1) {
                Bitmap bitmapH = h(tHIDFaceLiveResult.data.getByteArray(0L, tHIDFaceLiveResult.width * tHIDFaceLiveResult.height * 3), tHIDFaceLiveResult.width, tHIDFaceLiveResult.height);
                this.m = i(tHIDFaceLiveResult.faceInspector.faceRect);
                this.n = c(tHIDFaceLiveResult.faceInspector.facePoint);
                dp4Var.f20233a = tHIDFaceLiveResult.liveScore;
                dp4Var.g = f(bitmapH);
                Message messageObtainMessage2 = ix4.this.f22890c.obtainMessage();
                messageObtainMessage2.obj = dp4Var;
                messageObtainMessage2.what = 1;
                messageObtainMessage2.arg1 = 1;
                ix4.this.f22890c.sendMessage(messageObtainMessage2);
            } else if (i6 == 2) {
                Bitmap bitmapH2 = h(tHIDFaceLiveResult.data.getByteArray(0L, tHIDFaceLiveResult.width * tHIDFaceLiveResult.height * 3), tHIDFaceLiveResult.width, tHIDFaceLiveResult.height);
                this.m = i(tHIDFaceLiveResult.faceInspector.faceRect);
                this.n = c(tHIDFaceLiveResult.faceInspector.facePoint);
                dp4Var.f20233a = tHIDFaceLiveResult.liveScore;
                dp4Var.g = f(bitmapH2);
                Message messageObtainMessage3 = ix4.this.f22890c.obtainMessage();
                messageObtainMessage3.obj = dp4Var;
                messageObtainMessage3.what = 1;
                messageObtainMessage3.arg1 = 2;
                ix4.this.f22890c.sendMessage(messageObtainMessage3);
            } else if (i6 == 3) {
                Message messageObtainMessage4 = ix4.this.f22890c.obtainMessage();
                messageObtainMessage4.obj = dp4Var;
                messageObtainMessage4.what = 1;
                messageObtainMessage4.arg1 = 3;
                ix4.this.f22890c.sendMessage(messageObtainMessage4);
            } else if (i6 == 5) {
                Message messageObtainMessage5 = ix4.this.f22890c.obtainMessage();
                messageObtainMessage5.obj = dp4Var;
                messageObtainMessage5.what = 1;
                messageObtainMessage5.arg1 = 4;
                ix4.this.f22890c.sendMessage(messageObtainMessage5);
            }
            int i7 = tHIDFaceLiveResult.liveStatus;
            b bVar = dp4Var.f20234b;
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i8 = this.g;
            if (i8 == 1 && ix4.this.f) {
                if (this.l == 0) {
                    int i9 = this.k + 1;
                    this.k = i9;
                    int[] iArr = this.j;
                    if (i9 < iArr.length) {
                        int i10 = iArr[i9];
                        this.l = i10;
                        tHIDLiveDetectLibrary.setFlashColor(i10);
                        Message messageObtainMessage6 = ix4.this.f22890c.obtainMessage();
                        messageObtainMessage6.what = 4;
                        int i11 = this.l;
                        messageObtainMessage6.obj = i11 == 1 ? e.LightWhite : i11 == 2 ? e.LightRed : i11 == 3 ? e.LightGreen : i11 == 4 ? e.LightBlue : i11 == 5 ? e.LightPurple : e.LightNone;
                        ix4.this.f22890c.sendMessage(messageObtainMessage6);
                        return;
                    }
                    return;
                }
                if (jCurrentTimeMillis - this.i > k(i8)) {
                    Message messageObtainMessage7 = ix4.this.f22890c.obtainMessage();
                    messageObtainMessage7.what = 3;
                    messageObtainMessage7.obj = d(this.g);
                    messageObtainMessage7.arg1 = 3;
                    ix4.this.f22890c.sendMessage(messageObtainMessage7);
                    return;
                }
                if (i7 == 6) {
                    int i12 = this.k;
                    int[] iArr2 = this.j;
                    if (i12 < iArr2.length - 1) {
                        this.l = 0;
                    }
                    if (i12 == iArr2.length - 1) {
                        Message messageObtainMessage8 = ix4.this.f22890c.obtainMessage();
                        messageObtainMessage8.what = 3;
                        messageObtainMessage8.obj = d(this.g);
                        messageObtainMessage8.arg1 = 1;
                        ix4.this.f22890c.sendMessage(messageObtainMessage8);
                        if (this.f < this.d.size() - 1) {
                            this.g = 0;
                            this.h = this.d.get(this.f + 1).f24736a.ordinal();
                            this.i = System.currentTimeMillis();
                        }
                        if (this.f == this.d.size() - 1) {
                            this.g = 13;
                            this.h = 13;
                            this.i = System.currentTimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i8 == 12) {
                if (i7 != 6) {
                    ix4 ix4Var = ix4.this;
                    int i13 = ix4Var.i;
                    if (i13 <= 0 || jCurrentTimeMillis - this.i <= i13) {
                        return;
                    }
                    Message messageObtainMessage9 = ix4Var.f22890c.obtainMessage();
                    messageObtainMessage9.what = 3;
                    messageObtainMessage9.obj = d(this.g);
                    messageObtainMessage9.arg1 = 3;
                    ix4.this.f22890c.sendMessage(messageObtainMessage9);
                    return;
                }
                int i14 = this.f + 1;
                this.f = i14;
                if (i14 < this.d.size()) {
                    this.g = this.d.get(this.f).f24736a.ordinal();
                    this.i = System.currentTimeMillis();
                    Message messageObtainMessage10 = ix4.this.f22890c.obtainMessage();
                    messageObtainMessage10.what = 2;
                    messageObtainMessage10.obj = d(this.g);
                    messageObtainMessage10.arg1 = 0;
                    ix4.this.f22890c.sendMessage(messageObtainMessage10);
                    return;
                }
                return;
            }
            if (i8 == 0) {
                if (bVar == b.HS_FACE_TYPE_VALID) {
                    long j = jCurrentTimeMillis - this.i;
                    int i15 = this.h;
                    Iterator<o55> it = this.d.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = 1000;
                            break;
                        }
                        o55 next = it.next();
                        if (i15 == next.f24736a.ordinal()) {
                            i3 = next.f24738c;
                            break;
                        }
                    }
                    if (j > i3) {
                        int i16 = this.f + 1;
                        this.f = i16;
                        if (i16 < this.d.size()) {
                            this.g = this.d.get(this.f).f24736a.ordinal();
                            this.i = System.currentTimeMillis();
                            Message messageObtainMessage11 = ix4.this.f22890c.obtainMessage();
                            messageObtainMessage11.what = 2;
                            messageObtainMessage11.obj = d(this.g);
                            messageObtainMessage11.arg1 = 0;
                            ix4.this.f22890c.sendMessage(messageObtainMessage11);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (jCurrentTimeMillis - this.i > k(i8)) {
                Message messageObtainMessage12 = ix4.this.f22890c.obtainMessage();
                messageObtainMessage12.what = 3;
                messageObtainMessage12.obj = d(this.g);
                messageObtainMessage12.arg1 = 3;
                ix4.this.f22890c.sendMessage(messageObtainMessage12);
                return;
            }
            if (i7 != 6) {
                if (i7 == 4) {
                    Message messageObtainMessage13 = ix4.this.f22890c.obtainMessage();
                    messageObtainMessage13.what = 3;
                    messageObtainMessage13.obj = d(this.g);
                    messageObtainMessage13.arg1 = 2;
                    ix4.this.f22890c.sendMessage(messageObtainMessage13);
                    return;
                }
                return;
            }
            Message messageObtainMessage14 = ix4.this.f22890c.obtainMessage();
            messageObtainMessage14.what = 3;
            messageObtainMessage14.obj = d(this.g);
            messageObtainMessage14.arg1 = 1;
            ix4.this.f22890c.sendMessage(messageObtainMessage14);
            if (this.f < this.d.size() - 1) {
                this.g = 0;
                this.h = this.d.get(this.f + 1).f24736a.ordinal();
                this.i = System.currentTimeMillis();
            }
            if (this.f == this.d.size() - 1) {
                this.g = 13;
                this.h = 13;
                this.i = System.currentTimeMillis();
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (ix4.this.d) {
                if (this.f22893c && this.f22892b) {
                    snake snakeVar = this.f22891a;
                    int i = snakeVar.f26235c;
                    int i2 = snakeVar.d;
                    int i3 = i * i2 * 3;
                    byte[] bArr = new byte[i3];
                    if (snakeVar.f26234b == 0) {
                        byte[] bArr2 = snakeVar.f26233a;
                        int i4 = snakeVar.e;
                        boolean z = snakeVar.f;
                        if (i4 == 180) {
                            THIDLiveDetectLibrary tHIDLiveDetectLibrary = THIDLiveDetectLibrary.INSTANCE;
                            tHIDLiveDetectLibrary.yuv420spFlip(bArr2, i, i2);
                            tHIDLiveDetectLibrary.yuv420sp2rgb(bArr2, bArr, i, i2);
                        } else if (i4 == 90 || i4 == 270) {
                            THIDLiveDetectLibrary tHIDLiveDetectLibrary2 = THIDLiveDetectLibrary.INSTANCE;
                            tHIDLiveDetectLibrary2.yuv420spRotate(bArr2, i, i2, i4, z ? 1 : 0);
                            tHIDLiveDetectLibrary2.yuv420sp2rgb(bArr2, bArr, i2, i);
                        } else {
                            THIDLiveDetectLibrary.INSTANCE.yuv420sp2rgb(bArr2, bArr, i, i2);
                        }
                    } else {
                        System.arraycopy(snakeVar.f26233a, 0, bArr, 0, i3);
                    }
                    snake snakeVar2 = this.f22891a;
                    int i5 = snakeVar2.e;
                    if (i5 == 90 || i5 == 270) {
                        ix4 ix4Var = ix4.this;
                        if (ix4Var.e || ix4Var.f) {
                            l(bArr, snakeVar2.d, snakeVar2.f26235c);
                        } else {
                            e(bArr, snakeVar2.d, snakeVar2.f26235c);
                        }
                    } else {
                        ix4 ix4Var2 = ix4.this;
                        if (ix4Var2.e || ix4Var2.f) {
                            l(bArr, snakeVar2.f26235c, snakeVar2.d);
                        } else {
                            e(bArr, snakeVar2.f26235c, snakeVar2.d);
                        }
                    }
                    this.f22892b = false;
                }
            }
        }
    }

    public ix4(Context context, String str, String str2) throws g {
        this.j = null;
        this.k = null;
        String str3 = l;
        Log.i(str3, "SDKInfo = android-D20250225-V4.1.3");
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String strA = com.icinfo.fastjson.parser.deserializer.a.a(sb, File.separator, "HSFaceData");
        try {
            b(context, "HSFaceData", strA);
            if (!i25.a()) {
                throw new g("the device is unsafe");
            }
            if (str2 != null && !c(str2)) {
                throw new g(1);
            }
            String string = PreferenceManager.getDefaultSharedPreferences(context).getString("HSFaceLiveLogPath", null);
            THIDLiveDetectLibrary tHIDLiveDetectLibrary = THIDLiveDetectLibrary.INSTANCE;
            tHIDLiveDetectLibrary.setLiveConfig(THIDLiveDetectLibrary.THID_CFG_DEBUG_LOG_PATH, string);
            tHIDLiveDetectLibrary.setLiveConfig(THIDLiveDetectLibrary.THID_CFG_RELEASE_DATE, "20250225");
            tHIDLiveDetectLibrary.setLiveConfig(THIDLiveDetectLibrary.THID_CFG_TARGET_PLATFORM, "android");
            int iLiveInit = tHIDLiveDetectLibrary.liveInit(strA, str, "HISPLIVE");
            Log.i(str3, "liveInit = " + iLiveInit);
            if (iLiveInit != 0) {
                throw new g(iLiveInit);
            }
            if (!"HISPLIVE".equals(str2)) {
                this.k = str2;
            }
            this.j = d();
            this.f22890c = new Handler(Looper.getMainLooper(), this);
            a();
        } catch (Exception unused) {
            throw new g("copy models failed, please check storage cache");
        }
    }

    public final void a() {
        this.d = true;
        a aVar = new a();
        this.f22889b = aVar;
        aVar.f22893c = false;
        aVar.start();
    }

    public final void b(Context context, String str, String str2) throws g, IOException {
        String[] list = context.getAssets().list(str);
        if (list == null || list.length <= 0) {
            throw new g("can not find assets file");
        }
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        for (String str3 : list) {
            StringBuilder sbA = ko4.a(str2);
            String str4 = File.separator;
            File file2 = new File(com.icinfo.fastjson.parser.deserializer.a.a(sbA, str4, str3));
            if (!file2.exists()) {
                InputStream inputStreamOpen = context.getAssets().open(str + str4 + str3);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStreamOpen.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i);
                    }
                }
                fileOutputStream.flush();
                inputStreamOpen.close();
                fileOutputStream.close();
            }
        }
    }

    public final boolean c(String str) {
        for (int i = 0; i < str.length(); i++) {
            if ((str.charAt(i) & (-128)) != 0) {
                return false;
            }
        }
        return true;
    }

    public final String d() {
        byte[] bArr = new byte[16];
        THIDLiveDetectLibrary.INSTANCE.getRandomKey(bArr, 16);
        return new String(bArr, 0, 16);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        m65 m65Var;
        m65 m65Var2;
        m65 m65Var3;
        qt4 qt4Var;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                ivl ivlVar = (ivl) message.obj;
                b45 b45Var = this.f22888a;
                if (b45Var == null || (m65Var3 = ((p75.b) b45Var).f25150a) == null) {
                    return false;
                }
                m65Var3.beginAction(ivlVar);
                return false;
            }
            if (i == 3) {
                ivl ivlVar2 = (ivl) message.obj;
                int i2 = message.arg1;
                hi hiVar = i2 == 1 ? hi.ActionPass : i2 == 2 ? hi.ActionMutex : i2 == 3 ? hi.ActionTimeout : hi.ActionWait;
                b45 b45Var2 = this.f22888a;
                if (b45Var2 == null || (m65Var2 = ((p75.b) b45Var2).f25150a) == null) {
                    return false;
                }
                m65Var2.endAction(ivlVar2, hiVar);
                return false;
            }
            if (i != 4) {
                return false;
            }
            e eVar = (e) message.obj;
            b45 b45Var3 = this.f22888a;
            if (b45Var3 == null || (m65Var = ((p75.b) b45Var3).f25150a) == null) {
                return false;
            }
            m65Var.readyLight(eVar);
            return false;
        }
        dp4 dp4Var = (dp4) message.obj;
        int i3 = message.arg1;
        j jVar = i3 == 1 ? j.Live : i3 == 2 ? j.NotLive : i3 == 3 ? j.FaceBad : i3 == 4 ? j.FlashBad : j.Wait;
        b45 b45Var4 = this.f22888a;
        if (b45Var4 == null) {
            return false;
        }
        p75.b bVar = (p75.b) b45Var4;
        m65 m65Var4 = bVar.f25150a;
        if (m65Var4 != null) {
            m65Var4.update(dp4Var, jVar);
        }
        p75 p75Var = p75.this;
        l1.a aVar = p75Var.f25148c;
        if (!p75Var.d) {
            return false;
        }
        if (dp4Var.f20234b == b.HS_FACE_TYPE_VALID) {
            p75Var.g++;
        }
        if (p75Var.g != 3 || (qt4Var = p75Var.e) == null || qt4Var.l) {
            return false;
        }
        ExecutorService executorService = p75Var.f;
        try {
            m55 m55Var = qt4Var.f25706b;
            m55Var.f24100a.start();
            m55Var.f.set(true);
            executorService.execute(m55Var);
            if (qt4Var.m) {
                m55 m55Var2 = qt4Var.f25707c;
                m55Var2.f24100a.start();
                m55Var2.f.set(true);
                executorService.execute(m55Var2);
                jx4 jx4Var = qt4Var.d;
                jx4Var.f23188a.startRecording();
                jx4Var.d.set(true);
                executorService.execute(jx4Var);
            }
            qt4Var.l = true;
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
