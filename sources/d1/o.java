package d1;

import com.oxprobabillity.hardtack.zl;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends y2.q implements x3.n, x3.g1, x3.v1 {

    /* renamed from: d0, reason: collision with root package name */
    public long f2558d0;

    /* renamed from: e0, reason: collision with root package name */
    public f3.p f2559e0;

    /* renamed from: f0, reason: collision with root package name */
    public float f2560f0;

    /* renamed from: g0, reason: collision with root package name */
    public f3.o0 f2561g0;

    /* renamed from: h0, reason: collision with root package name */
    public long f2562h0;

    /* renamed from: i0, reason: collision with root package name */
    public u4.m f2563i0;

    /* renamed from: j0, reason: collision with root package name */
    public f3.y f2564j0;

    /* renamed from: k0, reason: collision with root package name */
    public f3.o0 f2565k0;

    /* renamed from: l0, reason: collision with root package name */
    public f3.y f2566l0;

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
        f4.x.h(a0Var, this.f2561g0);
    }

    @Override // x3.g1
    public final void K() {
        this.f2562h0 = 9205357640488583168L;
        this.f2563i0 = null;
        this.f2564j0 = null;
        this.f2565k0 = null;
        x3.l.k(this);
    }

    @Override // x3.v1
    public final boolean e() {
        return false;
    }

    @Override // x3.n
    public final void t(x3.h0 h0Var) {
        f3.y yVar;
        f3.p pVar;
        float f10;
        f3.i iVar;
        x3.h0 h0Var2;
        h3.b bVar = h0Var.P;
        if (this.f2561g0 == f3.y.f3602b) {
            if (!f3.s.c(this.f2558d0, f3.s.f3586g)) {
                h3.e.k(h0Var, this.f2558d0, 0L, 0.0f, 126);
            }
            f3.p pVar2 = this.f2559e0;
            if (pVar2 != null) {
                h3.e.i0(h0Var, pVar2, 0L, 0L, this.f2560f0, null, 118);
            }
        } else {
            if (e3.e.a(bVar.c(), this.f2562h0) && h0Var.getLayoutDirection() == this.f2563i0 && s8.j.b(this.f2565k0, this.f2561g0)) {
                yVar = this.f2564j0;
                s8.j.c(yVar);
            } else {
                x3.l.r(this, new zl(5, this, h0Var));
                yVar = this.f2566l0;
                this.f2566l0 = null;
            }
            this.f2564j0 = yVar;
            this.f2562h0 = bVar.c();
            this.f2563i0 = h0Var.getLayoutDirection();
            this.f2565k0 = this.f2561g0;
            s8.j.c(yVar);
            if (!f3.s.c(this.f2558d0, f3.s.f3586g)) {
                f3.y.l(h0Var, yVar, this.f2558d0);
            }
            f3.p pVar3 = this.f2559e0;
            if (pVar3 != null) {
                float f11 = this.f2560f0;
                boolean z3 = yVar instanceof f3.f0;
                h3.h hVar = h3.h.f4495a;
                if (z3) {
                    e3.c cVar = ((f3.f0) yVar).f3527c;
                    float f12 = cVar.f3042a;
                    float f13 = cVar.f3043b;
                    h0Var.A0(pVar3, (4294967295L & Float.floatToRawIntBits(f13)) | (Float.floatToRawIntBits(f12) << 32), f3.y.t(cVar), f11, hVar);
                } else {
                    if (yVar instanceof f3.g0) {
                        f3.g0 g0Var = (f3.g0) yVar;
                        pVar = pVar3;
                        iVar = g0Var.f3534d;
                        if (iVar != null) {
                            h0Var2 = h0Var;
                            f10 = f11;
                        } else {
                            e3.d dVar = g0Var.f3533c;
                            float intBitsToFloat = Float.intBitsToFloat((int) (dVar.f3052h >> 32));
                            float f14 = dVar.f3046a;
                            float f15 = dVar.f3047b;
                            long floatToRawIntBits = (Float.floatToRawIntBits(f15) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32);
                            float b10 = dVar.b();
                            float a10 = dVar.a();
                            h0Var.e(pVar, floatToRawIntBits, (Float.floatToRawIntBits(b10) << 32) | (Float.floatToRawIntBits(a10) & 4294967295L), (4294967295L & Float.floatToRawIntBits(intBitsToFloat)) | (Float.floatToRawIntBits(intBitsToFloat) << 32), f11, hVar);
                        }
                    } else if (yVar instanceof f3.e0) {
                        f3.i iVar2 = ((f3.e0) yVar).f3525c;
                        pVar = pVar3;
                        f10 = f11;
                        iVar = iVar2;
                        h0Var2 = h0Var;
                    } else {
                        throw new RuntimeException();
                    }
                    h0Var2.U(iVar, pVar, f10, hVar, 3);
                }
            }
        }
        h0Var.a();
    }
}
