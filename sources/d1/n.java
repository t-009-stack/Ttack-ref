package d1;

import android.graphics.Bitmap;
import android.os.Build;
import android.view.KeyEvent;
import android.widget.EdgeEffect;
import com.oxprobabillity.hardtack.cn;
import f1.k2;
import h2.i5;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class n {
    public static final void a(y2.r rVar, r8.c cVar, k2.r rVar2, int i10) {
        int i11;
        int i12;
        boolean z3;
        int i13;
        rVar2.d0(-932836462);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        if (rVar2.i(cVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i11 | i12;
        if ((i14 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i14 & 1, z3)) {
            j1.d.g(rVar2, c3.h.c(rVar, cVar));
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b1.j1(rVar, cVar, i10, 6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final j3.b r17, final java.lang.String r18, final y2.r r19, y2.e r20, v3.t0 r21, float r22, k2.r r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.n.b(j3.b, java.lang.String, y2.r, y2.e, v3.t0, float, k2.r, int, int):void");
    }

    public static final void c(f3.f fVar, String str, y2.r rVar, v3.t0 t0Var, k2.r rVar2, int i10, int i11) {
        int i12;
        y2.j jVar = y2.c.T;
        if ((i11 & 16) != 0) {
            t0Var = v3.h.f9028b;
        }
        v3.t0 t0Var2 = t0Var;
        if ((i11 & 128) != 0) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        boolean g5 = rVar2.g(fVar);
        Object Q = rVar2.Q();
        if (g5 || Q == k2.m.f5607a) {
            Bitmap bitmap = fVar.f3526a;
            j3.a aVar = new j3.a(fVar, (bitmap.getWidth() << 32) | (bitmap.getHeight() & 4294967295L));
            aVar.f5446g = i12;
            rVar2.m0(aVar);
            Q = aVar;
        }
        b((j3.a) Q, str, rVar, jVar, t0Var2, 1.0f, rVar2, (i10 & 896) | 8 | (57344 & i10), 0);
    }

    public static float d(EdgeEffect edgeEffect, float f10, float f11, u4.c cVar) {
        float f12;
        float f13 = j0.f2522a;
        double b10 = cVar.b() * 386.0878f * 160.0f * 0.84f;
        double d10 = j0.f2522a * b10;
        float exp = (float) (Math.exp((j0.f2523b / j0.f2524c) * Math.log((Math.abs(f10) * 0.35f) / d10)) * d10);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            f12 = l.b(edgeEffect);
        } else {
            f12 = 0.0f;
        }
        if (exp > f12 * f11) {
            return 0.0f;
        }
        int I = u8.b.I(f10);
        if (i10 >= 31) {
            edgeEffect.onAbsorb(I);
            return f10;
        }
        if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(I);
        }
        return f10;
    }

    public static y2.r e(y2.r rVar, f3.c0 c0Var) {
        return rVar.e(new m(0L, c0Var, f3.y.f3602b, 1));
    }

    public static final y2.r f(y2.r rVar, long j7, f3.o0 o0Var) {
        return rVar.e(new m(j7, null, o0Var, 2));
    }

    public static final y2.r h(y2.r rVar, float f10, long j7, f3.o0 o0Var) {
        return rVar.e(new t(f10, new f3.q0(j7), o0Var));
    }

    public static final void i(long j7, f1.n1 n1Var) {
        if (n1Var == f1.n1.P) {
            if (u4.a.g(j7) == Integer.MAX_VALUE) {
                i1.b.c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
            }
        } else {
            if (u4.a.h(j7) != Integer.MAX_VALUE) {
                return;
            }
            i1.b.c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static final y2.r j(y2.r rVar, h1.k kVar, b1 b1Var, boolean z3, String str, f4.j jVar, r8.a aVar) {
        y2.r a10;
        if (b1Var != null) {
            a10 = new v(kVar, b1Var, false, z3, str, jVar, aVar);
        } else if (b1Var == null) {
            a10 = new v(kVar, null, false, z3, str, jVar, aVar);
        } else {
            y2.o oVar = y2.o.f9663a;
            if (kVar != null) {
                a10 = y0.a(oVar, kVar, b1Var).e(new v(kVar, null, false, z3, str, jVar, aVar));
            } else {
                a10 = y2.a.a(oVar, new x(b1Var, z3, str, jVar, aVar));
            }
        }
        return rVar.e(a10);
    }

    public static /* synthetic */ y2.r k(y2.r rVar, h1.k kVar, i5 i5Var, boolean z3, f4.j jVar, r8.a aVar, int i10) {
        if ((i10 & 4) != 0) {
            z3 = true;
        }
        boolean z10 = z3;
        if ((i10 & 16) != 0) {
            jVar = null;
        }
        return j(rVar, kVar, i5Var, z10, null, jVar, aVar);
    }

    public static y2.r l(y2.r rVar, boolean z3, String str, f4.j jVar, r8.a aVar, int i10) {
        String str2;
        f4.j jVar2;
        if ((i10 & 1) != 0) {
            z3 = true;
        }
        boolean z10 = z3;
        if ((i10 & 2) != 0) {
            str2 = null;
        } else {
            str2 = str;
        }
        if ((i10 & 4) != 0) {
            jVar2 = null;
        } else {
            jVar2 = jVar;
        }
        return rVar.e(new v(null, null, true, z10, str2, jVar2, aVar));
    }

    public static y2.r m(y2.r rVar, h1.k kVar, boolean z3, String str, f4.j jVar, r8.a aVar, r8.a aVar2, int i10) {
        String str2;
        f4.j jVar2;
        r8.a aVar3;
        if ((i10 & 4) != 0) {
            z3 = true;
        }
        boolean z10 = z3;
        if ((i10 & 8) != 0) {
            str2 = null;
        } else {
            str2 = str;
        }
        if ((i10 & 16) != 0) {
            jVar2 = null;
        } else {
            jVar2 = jVar;
        }
        if ((i10 & 64) != 0) {
            aVar3 = null;
        } else {
            aVar3 = aVar;
        }
        return rVar.e(new b0(jVar2, kVar, str2, aVar2, aVar3, z10));
    }

    public static final y2.r n(y2.r rVar, boolean z3, h1.k kVar) {
        y2.r rVar2;
        if (z3) {
            rVar2 = new l0(kVar);
        } else {
            rVar2 = y2.o.f9663a;
        }
        return rVar.e(rVar2);
    }

    public static y2.r o(y2.r rVar, h1.k kVar) {
        return rVar.e(new r0(kVar));
    }

    public static final boolean p(KeyEvent keyEvent) {
        long b10 = p3.c.b(keyEvent);
        int i10 = p3.a.F;
        if (!p3.a.a(b10, p3.a.f7550h) && !p3.a.a(b10, p3.a.f7560r) && !p3.a.a(b10, p3.a.E) && !p3.a.a(b10, p3.a.f7559q)) {
            return false;
        }
        return true;
    }

    public static final t1 q(k2.r rVar) {
        Object[] objArr = new Object[0];
        boolean e = rVar.e(0);
        Object Q = rVar.Q();
        if (e || Q == k2.m.f5607a) {
            Q = new cn(25);
            rVar.m0(Q);
        }
        return (t1) v2.m.e(objArr, t1.f2592j, (r8.a) Q, rVar, 0);
    }

    public static y2.r r(y2.r rVar, t1 t1Var, boolean z3) {
        f1.n1 n1Var;
        y2.r a10;
        if (z3) {
            n1Var = f1.n1.P;
        } else {
            n1Var = f1.n1.Q;
        }
        f1.n1 n1Var2 = n1Var;
        h1.k kVar = t1Var.f2596d;
        float f10 = a0.f2461a;
        f1.n1 n1Var3 = f1.n1.P;
        y2.o oVar = y2.o.f9663a;
        if (n1Var2 == n1Var3) {
            a10 = c3.h.a(oVar, q0.f2579c);
        } else {
            a10 = c3.h.a(oVar, q0.f2578b);
        }
        return rVar.e(a10).e(new u1(null, null, null, n1Var2, t1Var, kVar, true, false, true)).e(new w1(t1Var, z3));
    }

    public static final y2.r s(y2.r rVar, k2 k2Var, f1.n1 n1Var, i iVar, boolean z3, boolean z10, f1.t0 t0Var, h1.k kVar, o1.i iVar2) {
        y2.r a10;
        float f10 = a0.f2461a;
        f1.n1 n1Var2 = f1.n1.P;
        y2.o oVar = y2.o.f9663a;
        if (n1Var == n1Var2) {
            a10 = c3.h.a(oVar, q0.f2579c);
        } else {
            a10 = c3.h.a(oVar, q0.f2578b);
        }
        return rVar.e(a10).e(new u1(iVar, iVar2, t0Var, n1Var, k2Var, kVar, z3, z10, false));
    }

    public static final long t(float f10, long j7) {
        float max = Math.max(0.0f, Float.intBitsToFloat((int) (j7 >> 32)) - f10);
        float max2 = Math.max(0.0f, Float.intBitsToFloat((int) (j7 & 4294967295L)) - f10);
        return (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
    }
}
