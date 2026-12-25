package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import f0.g1;
import f2.c;
import java.nio.ByteBuffer;
import java.util.Locale;
import z.m0;
import z.t0;
import z.v0;
import z.x0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class ImageProcessingUtil {

    /* renamed from: a, reason: collision with root package name */
    public static int f421a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static void a(x0 x0Var) {
        if (!e(x0Var)) {
            c.u("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return;
        }
        int b10 = x0Var.b();
        int a10 = x0Var.a();
        int p5 = x0Var.f()[0].p();
        int p8 = x0Var.f()[1].p();
        int p10 = x0Var.f()[2].p();
        int q8 = x0Var.f()[0].q();
        int q10 = x0Var.f()[1].q();
        if (nativeShiftPixel(x0Var.f()[0].t(), p5, x0Var.f()[1].t(), p8, x0Var.f()[2].t(), p10, q8, q10, b10, a10, q8, q10, q10) != 0) {
            c.u("ImageProcessingUtil", "One pixel shift for YUV failure");
        }
    }

    public static m0 b(x0 x0Var, g1 g1Var, ByteBuffer byteBuffer, int i10, boolean z3) {
        int i11;
        int i12;
        int i13;
        if (!e(x0Var)) {
            c.u("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (!d(i10)) {
            c.u("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        Surface surface = g1Var.getSurface();
        int b10 = x0Var.b();
        int a10 = x0Var.a();
        int p5 = x0Var.f()[0].p();
        int p8 = x0Var.f()[1].p();
        int p10 = x0Var.f()[2].p();
        int q8 = x0Var.f()[0].q();
        int q10 = x0Var.f()[1].q();
        if (z3) {
            i11 = q8;
        } else {
            i11 = 0;
        }
        if (z3) {
            i12 = q10;
        } else {
            i12 = 0;
        }
        if (z3) {
            i13 = q10;
        } else {
            i13 = 0;
        }
        if (nativeConvertAndroid420ToABGR(x0Var.f()[0].t(), p5, x0Var.f()[1].t(), p8, x0Var.f()[2].t(), p10, q8, q10, surface, byteBuffer, b10, a10, i11, i12, i13, i10) != 0) {
            c.u("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            c.q("ImageProcessingUtil", "Image processing performance profiling, duration: [" + (System.currentTimeMillis() - currentTimeMillis) + "], image count: " + f421a);
            f421a = f421a + 1;
        }
        x0 g5 = g1Var.g();
        if (g5 == null) {
            c.u("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        m0 m0Var = new m0(g5);
        m0Var.c(new t0(g5, x0Var, 0));
        return m0Var;
    }

    public static void c(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i10, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean d(int i10) {
        if (i10 != 0 && i10 != 90 && i10 != 180 && i10 != 270) {
            return false;
        }
        return true;
    }

    public static boolean e(x0 x0Var) {
        if (x0Var.getFormat() == 35 && x0Var.f().length == 3) {
            return true;
        }
        return false;
    }

    public static m0 f(x0 x0Var, g1 g1Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        if (!e(x0Var)) {
            c.u("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!d(i10)) {
            c.u("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i10 > 0) {
            int b10 = x0Var.b();
            int a10 = x0Var.a();
            int p5 = x0Var.f()[0].p();
            int p8 = x0Var.f()[1].p();
            int p10 = x0Var.f()[2].p();
            int q8 = x0Var.f()[1].q();
            Image dequeueInputImage = imageWriter.dequeueInputImage();
            if (dequeueInputImage != null && nativeRotateYUV(x0Var.f()[0].t(), p5, x0Var.f()[1].t(), p8, x0Var.f()[2].t(), p10, q8, dequeueInputImage.getPlanes()[0].getBuffer(), dequeueInputImage.getPlanes()[0].getRowStride(), dequeueInputImage.getPlanes()[0].getPixelStride(), dequeueInputImage.getPlanes()[1].getBuffer(), dequeueInputImage.getPlanes()[1].getRowStride(), dequeueInputImage.getPlanes()[1].getPixelStride(), dequeueInputImage.getPlanes()[2].getBuffer(), dequeueInputImage.getPlanes()[2].getRowStride(), dequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, b10, a10, i10) == 0) {
                imageWriter.queueInputImage(dequeueInputImage);
                x0 g5 = g1Var.g();
                if (g5 == null) {
                    c.u("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
                    return null;
                }
                m0 m0Var = new m0(g5);
                m0Var.c(new t0(g5, x0Var, 1));
                return m0Var;
            }
        }
        c.u("ImageProcessingUtil", "rotate YUV failure");
        return null;
    }

    public static m0 g(x0 x0Var, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, ByteBuffer byteBuffer5, int i10) {
        int a10;
        int b10;
        if (!e(x0Var)) {
            c.u("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!d(i10)) {
            c.u("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i10 == 0 && x0Var.f().length == 3 && x0Var.f()[1].q() == 2 && nativeGetYUVImageVUOff(x0Var.f()[2].t(), x0Var.f()[1].t()) == -1) {
            return null;
        }
        int i11 = i10 % 180;
        if (i11 == 0) {
            a10 = x0Var.b();
        } else {
            a10 = x0Var.a();
        }
        int i12 = a10;
        if (i11 == 0) {
            b10 = x0Var.a();
        } else {
            b10 = x0Var.b();
        }
        int i13 = b10;
        ByteBuffer nativeNewDirectByteBuffer = nativeNewDirectByteBuffer(byteBuffer5, 1, byteBuffer5.capacity());
        if (nativeRotateYUV(x0Var.f()[0].t(), x0Var.f()[0].p(), x0Var.f()[1].t(), x0Var.f()[1].p(), x0Var.f()[2].t(), x0Var.f()[2].p(), x0Var.f()[2].q(), byteBuffer4, i12, 1, nativeNewDirectByteBuffer, i12, 2, byteBuffer5, i12, 2, byteBuffer, byteBuffer2, byteBuffer3, x0Var.b(), x0Var.a(), i10) != 0) {
            c.u("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        return new m0(new v0(x0Var, byteBuffer4, nativeNewDirectByteBuffer, byteBuffer5, i12, i13));
    }

    public static void h(byte[] bArr, Surface surface) {
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            c.u("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        }
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Surface surface, ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, boolean z3);

    public static native int nativeGetYUVImageVUOff(ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    public static native ByteBuffer nativeNewDirectByteBuffer(ByteBuffer byteBuffer, int i10, int i11);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, ByteBuffer byteBuffer4, int i14, int i15, ByteBuffer byteBuffer5, int i16, int i17, ByteBuffer byteBuffer6, int i18, int i19, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
