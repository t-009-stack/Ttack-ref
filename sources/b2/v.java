package b2;

import android.graphics.PointF;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.HandwritingGesture;
import d2.v1;
import i4.f0;
import i4.j0;
import i4.l0;
import i4.o0;
import s1.h1;
import s1.q0;
import y3.l2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class v {
    public static final int a(q0 q0Var, long j7, l2 l2Var) {
        long C;
        int h6;
        h1 d10 = q0Var.d();
        if (d10 != null) {
            i4.p pVar = d10.f8323a.f4762b;
            v3.u c10 = q0Var.c();
            if (c10 != null && (h6 = h(pVar, (C = c10.C(j7)), l2Var)) != -1) {
                return pVar.g(e3.b.a((pVar.b(h6) + pVar.f(h6)) / 2.0f, 1, C));
            }
        }
        return -1;
    }

    public static final long b(q0 q0Var, e3.c cVar, e3.c cVar2, int i10) {
        long i11 = i(q0Var, cVar, i10);
        if (o0.c(i11)) {
            return o0.f4776b;
        }
        long i12 = i(q0Var, cVar2, i10);
        if (o0.c(i12)) {
            return o0.f4776b;
        }
        int i13 = (int) (i11 >> 32);
        int i14 = (int) (i12 & 4294967295L);
        return f0.b(Math.min(i13, i13), Math.max(i14, i14));
    }

    public static final boolean c(l0 l0Var, int i10) {
        i4.p pVar = l0Var.f4762b;
        int d10 = pVar.d(i10);
        if (i10 == l0Var.h(d10) || i10 == pVar.c(d10, false) ? l0Var.i(i10) != l0Var.a(i10) : l0Var.a(i10) != l0Var.a(i10 - 1)) {
            return true;
        }
        return false;
    }

    public static final ExtractedText d(n4.v vVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = vVar.f6871a.Q;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j7 = vVar.f6872b;
        extractedText.selectionStart = o0.f(j7);
        extractedText.selectionEnd = o0.e(j7);
        extractedText.flags = !a9.n.W(vVar.f6871a.Q, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final long e(PointF pointF) {
        float f10 = pointF.x;
        float f11 = pointF.y;
        return (Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L);
    }

    public static final boolean f(e3.c cVar, float f10, float f11) {
        float f12 = cVar.f3042a;
        if (f10 <= cVar.f3044c && f12 <= f10) {
            float f13 = cVar.f3043b;
            if (f11 <= cVar.f3045d && f13 <= f11) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int g(HandwritingGesture handwritingGesture, a8.m mVar) {
        String fallbackText;
        fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        mVar.g(new n4.a(fallbackText, 1));
        return 5;
    }

    public static final int h(i4.p pVar, long j7, l2 l2Var) {
        float f10;
        if (l2Var != null) {
            f10 = l2Var.f();
        } else {
            f10 = 0.0f;
        }
        int i10 = (int) (4294967295L & j7);
        int e = pVar.e(Float.intBitsToFloat(i10));
        if (Float.intBitsToFloat(i10) >= pVar.f(e) - f10 && Float.intBitsToFloat(i10) <= pVar.b(e) + f10) {
            int i11 = (int) (j7 >> 32);
            if (Float.intBitsToFloat(i11) >= (-f10) && Float.intBitsToFloat(i11) <= pVar.f4782d + f10) {
                return e;
            }
            return -1;
        }
        return -1;
    }

    public static final long i(q0 q0Var, e3.c cVar, int i10) {
        i4.p pVar;
        h1 d10 = q0Var.d();
        if (d10 != null) {
            pVar = d10.f8323a.f4762b;
        } else {
            pVar = null;
        }
        v3.u c10 = q0Var.c();
        if (pVar != null && c10 != null) {
            return pVar.h(cVar.j(c10.C(0L)), i10, j0.f4748b);
        }
        return o0.f4776b;
    }

    public static final boolean j(int i10) {
        int type = Character.getType(i10);
        if (type != 23 && type != 20 && type != 22 && type != 30 && type != 29 && type != 24 && type != 21) {
            return false;
        }
        return true;
    }

    public static final boolean k(int i10) {
        if (!Character.isWhitespace(i10) && i10 != 160) {
            return false;
        }
        return true;
    }

    public static final boolean l(int i10) {
        int type;
        if (k(i10) && (type = Character.getType(i10)) != 14 && type != 13 && i10 != 10) {
            return true;
        }
        return false;
    }

    public static final y2.r m(y2.r rVar, f fVar, q0 q0Var, v1 v1Var) {
        return rVar.e(new t(fVar, q0Var, v1Var));
    }

    public static void n(long j7, i4.g gVar, boolean z3, a8.m mVar) {
        int i10;
        if (z3) {
            int i11 = o0.f4777c;
            int i12 = (int) (j7 >> 32);
            int i13 = (int) (j7 & 4294967295L);
            int i14 = 10;
            if (i12 > 0) {
                i10 = Character.codePointBefore(gVar, i12);
            } else {
                i10 = 10;
            }
            if (i13 < gVar.Q.length()) {
                i14 = Character.codePointAt(gVar, i13);
            }
            if (l(i10) && (k(i14) || j(i14))) {
                do {
                    i12 -= Character.charCount(i10);
                    if (i12 == 0) {
                        break;
                    } else {
                        i10 = Character.codePointBefore(gVar, i12);
                    }
                } while (l(i10));
                j7 = f0.b(i12, i13);
            } else if (l(i14) && (k(i10) || j(i10))) {
                do {
                    i13 += Character.charCount(i14);
                    if (i13 == gVar.Q.length()) {
                        break;
                    } else {
                        i14 = Character.codePointAt(gVar, i13);
                    }
                } while (l(i14));
                j7 = f0.b(i12, i13);
            }
        }
        int i15 = (int) (4294967295L & j7);
        mVar.g(new r(new n4.g[]{new n4.u(i15, i15), new n4.e(o0.d(j7), 0)}));
    }
}
