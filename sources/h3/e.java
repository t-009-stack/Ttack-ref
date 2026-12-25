package h3;

import a8.u0;
import f3.j;
import f3.j0;
import f3.m;
import f3.p;
import x3.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface e extends u4.c {
    static long B0(long j7, long j9) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32)) - Float.intBitsToFloat((int) (j9 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) - Float.intBitsToFloat((int) (j9 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    static /* synthetic */ void S(e eVar, f3.i iVar, long j7, i iVar2, int i10) {
        f fVar = iVar2;
        if ((i10 & 8) != 0) {
            fVar = h.f4495a;
        }
        eVar.m0(iVar, j7, fVar);
    }

    static /* synthetic */ void X(e eVar, long j7, long j9, long j10, float f10, j jVar, int i10) {
        int i11;
        j jVar2;
        if ((i10 & 16) != 0) {
            i11 = 0;
        } else {
            i11 = 1;
        }
        int i12 = i11;
        if ((i10 & 32) != 0) {
            jVar2 = null;
        } else {
            jVar2 = jVar;
        }
        eVar.L(j7, j9, j10, f10, i12, jVar2, 3);
    }

    static /* synthetic */ void c0(e eVar, f3.i iVar, p pVar, float f10, i iVar2, int i10) {
        int i11;
        if ((i10 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        f fVar = iVar2;
        if ((i10 & 8) != 0) {
            fVar = h.f4495a;
        }
        f fVar2 = fVar;
        if ((i10 & 32) != 0) {
            i11 = 3;
        } else {
            i11 = 0;
        }
        eVar.U(iVar, pVar, f11, fVar2, i11);
    }

    static /* synthetic */ void g0(e eVar, long j7, float f10, long j9, i iVar, int i10, int i11) {
        f fVar;
        int i12;
        if ((i11 & 4) != 0) {
            j9 = eVar.V();
        }
        long j10 = j9;
        if ((i11 & 16) != 0) {
            fVar = h.f4495a;
        } else {
            fVar = iVar;
        }
        if ((i11 & 64) != 0) {
            i12 = 3;
        } else {
            i12 = i10;
        }
        eVar.k0(j7, f10, j10, fVar, i12);
    }

    static /* synthetic */ void i0(e eVar, p pVar, long j7, long j9, float f10, f fVar, int i10) {
        float f11;
        f fVar2;
        if ((i10 & 2) != 0) {
            j7 = 0;
        }
        long j10 = j7;
        if ((i10 & 4) != 0) {
            j9 = B0(eVar.c(), j10);
        }
        long j11 = j9;
        if ((i10 & 8) != 0) {
            f11 = 1.0f;
        } else {
            f11 = f10;
        }
        if ((i10 & 16) != 0) {
            fVar2 = h.f4495a;
        } else {
            fVar2 = fVar;
        }
        eVar.A0(pVar, j10, j11, f11, fVar2);
    }

    static /* synthetic */ void k(e eVar, long j7, long j9, float f10, int i10) {
        int i11;
        if ((i10 & 4) != 0) {
            j9 = B0(eVar.c(), 0L);
        }
        long j10 = j9;
        if ((i10 & 8) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 64) != 0) {
            i11 = 3;
        } else {
            i11 = 0;
        }
        eVar.f0(j7, 0L, j10, f11, i11);
    }

    static void p(h0 h0Var, p pVar, long j7, long j9, long j10, f fVar, int i10) {
        long j11;
        f fVar2;
        if ((i10 & 2) != 0) {
            j7 = 0;
        }
        long j12 = j7;
        if ((i10 & 4) != 0) {
            j11 = B0(h0Var.P.c(), j12);
        } else {
            j11 = j9;
        }
        if ((i10 & 32) != 0) {
            fVar2 = h.f4495a;
        } else {
            fVar2 = fVar;
        }
        h0Var.e(pVar, j12, j11, j10, 1.0f, fVar2);
    }

    static /* synthetic */ void p0(e eVar, long j7, long j9, long j10, long j11, i iVar, int i10) {
        f fVar;
        if ((i10 & 16) != 0) {
            fVar = h.f4495a;
        } else {
            fVar = iVar;
        }
        eVar.I(j7, j9, j10, j11, fVar);
    }

    static void s(e eVar, f3.f fVar, long j7, long j9, float f10, m mVar, int i10, int i11) {
        long j10;
        float f11;
        int i12;
        if ((i11 & 16) != 0) {
            j10 = j7;
        } else {
            j10 = j9;
        }
        if ((i11 & 32) != 0) {
            f11 = 1.0f;
        } else {
            f11 = f10;
        }
        if ((i11 & 512) != 0) {
            i12 = 1;
        } else {
            i12 = i10;
        }
        eVar.B(fVar, 0L, j7, j10, f11, mVar, i12);
    }

    void A0(p pVar, long j7, long j9, float f10, f fVar);

    void B(f3.f fVar, long j7, long j9, long j10, float f10, m mVar, int i10);

    u0 G();

    void I(long j7, long j9, long j10, long j11, f fVar);

    void L(long j7, long j9, long j10, float f10, int i10, j jVar, int i11);

    void U(f3.i iVar, p pVar, float f10, f fVar, int i10);

    default long V() {
        return u8.b.l(G().u());
    }

    default long c() {
        return G().u();
    }

    void f0(long j7, long j9, long j10, float f10, int i10);

    u4.m getLayoutDirection();

    void k0(long j7, float f10, long j9, f fVar, int i10);

    void m0(f3.i iVar, long j7, f fVar);

    void n0(long j7, float f10, float f11, long j9, long j10, f fVar);

    void r(j0 j0Var, float f10, long j7, f fVar);
}
