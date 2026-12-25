package s1;

import com.oxprobabillity.hardtack.ac;
import com.oxprobabillity.hardtack.g7;
import com.oxprobabillity.hardtack.un;
import j1.u1;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final float f8283a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f8284b;

    static {
        float f10 = 25;
        f8283a = f10;
        f8284b = (f10 * 2.0f) / 2.4142137f;
    }

    public static final void a(d2.p pVar, y2.r rVar, long j7, k2.r rVar2, int i10) {
        int i11;
        int i12;
        boolean z3;
        int i13;
        rVar2.d0(1776202187);
        if (rVar2.g(pVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10;
        if (rVar2.g(rVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12 | 128;
        boolean z10 = true;
        if ((i15 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i15 & 1, z3)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i13 = i15 & (-897);
            } else {
                i13 = i15 & (-897);
                j7 = 9205357640488583168L;
            }
            rVar2.r();
            int i16 = i13 & 14;
            if (i16 != 4) {
                z10 = false;
            }
            Object Q = rVar2.Q();
            if (z10 || Q == k2.m.f5607a) {
                Q = new h2.k1(20, pVar);
                rVar2.m0(Q);
            }
            d2.f1.a(pVar, y2.c.Q, s2.i.c(-1653527038, new ac(j7, f4.p.b(rVar, false, (r8.c) Q)), rVar2), rVar2, i16 | 432);
        } else {
            rVar2.W();
        }
        long j9 = j7;
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new un(pVar, rVar, j9, i10);
        }
    }

    public static final void b(y2.r rVar, k2.r rVar2, int i10, int i11) {
        int i12;
        int i13;
        boolean z3;
        rVar2.d0(694251107);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i13 = i10 | 6;
        } else {
            if (rVar2.g(rVar)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i13 = i12 | i10;
        }
        if ((i13 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            if (i14 != 0) {
                rVar = y2.o.f9663a;
            }
            j1.d.g(rVar2, y2.a.a(u1.n(rVar, f8284b, f8283a), new g7(5)));
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new j1.o(rVar, i10, i11);
        }
    }
}
