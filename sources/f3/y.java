package f3;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static l0 f3601a;

    /* renamed from: b, reason: collision with root package name */
    public static final k0 f3602b = new Object();

    public static final e3.c A(RectF rectF) {
        return new e3.c(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static String B(int i10) {
        if (i10 == 0) {
            return "Clear";
        }
        if (i10 == 1) {
            return "Src";
        }
        if (i10 == 2) {
            return "Dst";
        }
        if (i10 == 3) {
            return "SrcOver";
        }
        if (i10 == 4) {
            return "DstOver";
        }
        if (i10 == 5) {
            return "SrcIn";
        }
        if (i10 == 6) {
            return "DstIn";
        }
        if (i10 == 7) {
            return "SrcOut";
        }
        if (i10 == 8) {
            return "DstOut";
        }
        if (i10 == 9) {
            return "SrcAtop";
        }
        if (i10 == 10) {
            return "DstAtop";
        }
        if (i10 == 11) {
            return "Xor";
        }
        if (i10 == 12) {
            return "Plus";
        }
        if (i10 == 13) {
            return "Modulate";
        }
        if (i10 == 14) {
            return "Screen";
        }
        if (i10 == 15) {
            return "Overlay";
        }
        if (i10 == 16) {
            return "Darken";
        }
        if (i10 == 17) {
            return "Lighten";
        }
        if (i10 == 18) {
            return "ColorDodge";
        }
        if (i10 == 19) {
            return "ColorBurn";
        }
        if (i10 == 20) {
            return "HardLight";
        }
        if (i10 == 21) {
            return "Softlight";
        }
        if (i10 == 22) {
            return "Difference";
        }
        if (i10 == 23) {
            return "Exclusion";
        }
        if (i10 == 24) {
            return "Multiply";
        }
        if (i10 == 25) {
            return "Hue";
        }
        if (i10 == 26) {
            return "Saturation";
        }
        if (i10 == 27) {
            return "Color";
        }
        if (i10 == 28) {
            return "Luminosity";
        }
        return "Unknown";
    }

    public static final void C(List list, List list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() == list2.size()) {
        } else {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }

    public static final int D(float f10, float[] fArr, int i10) {
        float f11 = 0.0f;
        if (f10 >= 0.0f) {
            f11 = f10;
        }
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        if (Math.abs(f11 - f10) > 1.05E-6f) {
            f11 = Float.NaN;
        }
        fArr[i10] = f11;
        return !Float.isNaN(f11) ? 1 : 0;
    }

    public static final a a(f fVar) {
        Canvas canvas = b.f3516a;
        a aVar = new a();
        aVar.f3512a = new Canvas(j(fVar));
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long b(float r21, float r22, float r23, float r24, g3.c r25) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f3.y.b(float, float, float, float, g3.c):long");
    }

    public static final long c(int i10) {
        long j7 = i10 << 32;
        int i11 = s.f3587h;
        return j7;
    }

    public static final long d(long j7) {
        long j9 = j7 << 32;
        int i10 = s.f3587h;
        return j9;
    }

    public static long e(int i10, int i11, int i12) {
        return c(((i10 & 255) << 16) | (-16777216) | ((i11 & 255) << 8) | (i12 & 255));
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x012a, code lost:
    
        if (r1 != null) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static f3.f f(int r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f3.y.f(int, int, int):f3.f");
    }

    public static final g g() {
        return new g(new Paint(7));
    }

    public static final long h(float f10, float f11) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i10 = r0.f3580c;
        return floatToRawIntBits;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long i(float r17, float r18, float r19, float r20, g3.c r21) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f3.y.i(float, float, float, float, g3.c):long");
    }

    public static final Bitmap j(f fVar) {
        if (fVar instanceof f) {
            return fVar.f3526a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final long k(long j7, long j9) {
        float f10;
        float f11;
        long a10 = s.a(j7, s.f(j9));
        float d10 = s.d(j9);
        float d11 = s.d(a10);
        float f12 = 1.0f - d11;
        float f13 = (d10 * f12) + d11;
        float h6 = s.h(a10);
        float h10 = s.h(j9);
        float f14 = 0.0f;
        if (f13 == 0.0f) {
            f10 = 0.0f;
        } else {
            f10 = (((h10 * d10) * f12) + (h6 * d11)) / f13;
        }
        float g5 = s.g(a10);
        float g10 = s.g(j9);
        if (f13 == 0.0f) {
            f11 = 0.0f;
        } else {
            f11 = (((g10 * d10) * f12) + (g5 * d11)) / f13;
        }
        float e = s.e(a10);
        float e10 = s.e(j9);
        if (f13 != 0.0f) {
            f14 = (((e10 * d10) * f12) + (e * d11)) / f13;
        }
        return i(f10, f11, f14, f13, s.f(j9));
    }

    public static void l(h3.e eVar, y yVar, long j7) {
        if (yVar instanceof f0) {
            e3.c cVar = ((f0) yVar).f3527c;
            float f10 = cVar.f3042a;
            float f11 = cVar.f3043b;
            eVar.f0(j7, (Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L), t(cVar), 1.0f, 3);
            return;
        }
        boolean z3 = yVar instanceof g0;
        h3.h hVar = h3.h.f4495a;
        if (z3) {
            g0 g0Var = (g0) yVar;
            i iVar = g0Var.f3534d;
            if (iVar != null) {
                eVar.m0(iVar, j7, hVar);
                return;
            }
            e3.d dVar = g0Var.f3533c;
            float intBitsToFloat = Float.intBitsToFloat((int) (dVar.f3052h >> 32));
            float f12 = dVar.f3046a;
            float f13 = dVar.f3047b;
            long floatToRawIntBits = (Float.floatToRawIntBits(f12) << 32) | (Float.floatToRawIntBits(f13) & 4294967295L);
            float b10 = dVar.b();
            float a10 = dVar.a();
            eVar.I(j7, floatToRawIntBits, (Float.floatToRawIntBits(b10) << 32) | (Float.floatToRawIntBits(a10) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat)), hVar);
            return;
        }
        if (yVar instanceof e0) {
            eVar.m0(((e0) yVar).f3525c, j7, hVar);
            return;
        }
        throw new RuntimeException();
    }

    public static final y2.r n(y2.r rVar, r8.c cVar) {
        return rVar.e(new n(cVar));
    }

    public static y2.r o(y2.r rVar, float f10, float f11, float f12, float f13, o0 o0Var, int i10) {
        float f14;
        float f15;
        float f16;
        float f17;
        o0 o0Var2;
        if ((i10 & 1) != 0) {
            f14 = 1.0f;
        } else {
            f14 = f10;
        }
        if ((i10 & 2) != 0) {
            f15 = 1.0f;
        } else {
            f15 = f11;
        }
        if ((i10 & 4) != 0) {
            f16 = 1.0f;
        } else {
            f16 = f12;
        }
        if ((i10 & 32) != 0) {
            f17 = 0.0f;
        } else {
            f17 = f13;
        }
        long j7 = r0.f3579b;
        if ((i10 & 2048) != 0) {
            o0Var2 = f3602b;
        } else {
            o0Var2 = o0Var;
        }
        long j9 = z.f3603a;
        return rVar.e(new x(f14, f15, f16, f17, 0.0f, j7, o0Var2, false, j9, j9));
    }

    public static y2.r p(y2.r rVar, float f10, float f11, float f12, float f13, o0 o0Var, int i10) {
        float f14;
        float f15;
        float f16;
        float f17;
        o0 o0Var2;
        boolean z3;
        if ((i10 & 1) != 0) {
            f14 = 1.0f;
        } else {
            f14 = f10;
        }
        if ((i10 & 2) != 0) {
            f15 = 1.0f;
        } else {
            f15 = f11;
        }
        if ((i10 & 4) != 0) {
            f16 = 1.0f;
        } else {
            f16 = f12;
        }
        if ((i10 & 256) != 0) {
            f17 = 0.0f;
        } else {
            f17 = f13;
        }
        long j7 = r0.f3579b;
        if ((i10 & 2048) != 0) {
            o0Var2 = f3602b;
        } else {
            o0Var2 = o0Var;
        }
        if ((i10 & 4096) != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        boolean z10 = z3;
        long j9 = z.f3603a;
        return rVar.e(new x(f14, f15, f16, 0.0f, f17, j7, o0Var2, z10, j9, j9));
    }

    public static final boolean q(float[] fArr) {
        if (fArr.length < 16 || fArr[0] != 1.0f || fArr[1] != 0.0f || fArr[2] != 0.0f || fArr[3] != 0.0f || fArr[4] != 0.0f || fArr[5] != 1.0f || fArr[6] != 0.0f || fArr[7] != 0.0f || fArr[8] != 0.0f || fArr[9] != 0.0f || fArr[10] != 1.0f || fArr[11] != 0.0f || fArr[12] != 0.0f || fArr[13] != 0.0f || fArr[14] != 0.0f || fArr[15] != 1.0f) {
            return false;
        }
        return true;
    }

    public static final long r(long j7, long j9, float f10) {
        g3.l lVar = g3.d.f3836x;
        long a10 = s.a(j7, lVar);
        long a11 = s.a(j9, lVar);
        float d10 = s.d(a10);
        float h6 = s.h(a10);
        float g5 = s.g(a10);
        float e = s.e(a10);
        float d11 = s.d(a11);
        float h10 = s.h(a11);
        float g10 = s.g(a11);
        float e10 = s.e(a11);
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        return s.a(i(f2.e.I(h6, h10, f10), f2.e.I(g5, g10, f10), f2.e.I(e, e10, f10), f2.e.I(d10, d11, f10), lVar), s.f(j9));
    }

    public static final void s(Matrix matrix, float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        float f18 = fArr[8];
        float f19 = fArr[12];
        float f20 = fArr[13];
        float f21 = fArr[15];
        fArr[0] = f10;
        fArr[1] = f14;
        fArr[2] = f19;
        fArr[3] = f11;
        fArr[4] = f15;
        fArr[5] = f20;
        fArr[6] = f13;
        fArr[7] = f17;
        fArr[8] = f21;
        matrix.setValues(fArr);
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        fArr[3] = f13;
        fArr[4] = f14;
        fArr[5] = f15;
        fArr[6] = f16;
        fArr[7] = f17;
        fArr[8] = f18;
    }

    public static final long t(e3.c cVar) {
        float f10 = cVar.f3044c - cVar.f3042a;
        float f11 = cVar.f3045d - cVar.f3043b;
        return (Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public static final BlendMode u(int i10) {
        if (i10 == 0) {
            return BlendMode.CLEAR;
        }
        if (i10 == 1) {
            return BlendMode.SRC;
        }
        if (i10 == 2) {
            return BlendMode.DST;
        }
        if (i10 == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i10 == 4) {
            return BlendMode.DST_OVER;
        }
        if (i10 == 5) {
            return BlendMode.SRC_IN;
        }
        if (i10 == 6) {
            return BlendMode.DST_IN;
        }
        if (i10 == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i10 == 8) {
            return BlendMode.DST_OUT;
        }
        if (i10 == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i10 == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i10 == 11) {
            return BlendMode.XOR;
        }
        if (i10 == 12) {
            return BlendMode.PLUS;
        }
        if (i10 == 13) {
            return BlendMode.MODULATE;
        }
        if (i10 == 14) {
            return BlendMode.SCREEN;
        }
        if (i10 == 15) {
            return BlendMode.OVERLAY;
        }
        if (i10 == 16) {
            return BlendMode.DARKEN;
        }
        if (i10 == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i10 == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i10 == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i10 == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i10 == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i10 == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i10 == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i10 == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i10 == 25) {
            return BlendMode.HUE;
        }
        if (i10 == 26) {
            return BlendMode.SATURATION;
        }
        if (i10 == 27) {
            return BlendMode.COLOR;
        }
        if (i10 == 28) {
            return BlendMode.LUMINOSITY;
        }
        return BlendMode.SRC_OVER;
    }

    public static final Rect v(u4.k kVar) {
        return new Rect(kVar.f8674a, kVar.f8675b, kVar.f8676c, kVar.f8677d);
    }

    public static final RectF w(e3.c cVar) {
        return new RectF(cVar.f3042a, cVar.f3043b, cVar.f3044c, cVar.f3045d);
    }

    public static final int x(long j7) {
        float[] fArr = g3.d.f3814a;
        return (int) (s.a(j7, g3.d.e) >>> 32);
    }

    public static final Bitmap.Config y(int i10) {
        if (i10 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i10 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i10 == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (i10 == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        if (i10 == 4) {
            return Bitmap.Config.HARDWARE;
        }
        return Bitmap.Config.ARGB_8888;
    }

    public static final e3.c z(Rect rect) {
        return new e3.c(rect.left, rect.top, rect.right, rect.bottom);
    }

    public abstract e3.c m();
}
