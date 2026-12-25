package h3;

import a8.u0;
import android.graphics.Paint;
import android.graphics.Shader;
import f3.j0;
import f3.p;
import f3.r;
import f3.s;
import f3.y;
import s8.j;
import u4.m;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements e {
    public final a P;
    public final u0 Q;
    public f3.g R;
    public f3.g S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, h3.a] */
    public b() {
        m mVar = m.P;
        ?? obj = new Object();
        obj.f4489a = d.f4493a;
        obj.f4490b = mVar;
        obj.f4491c = g.f4494a;
        obj.f4492d = 0L;
        this.P = obj;
        this.Q = new u0(this);
    }

    public static f3.g a(b bVar, long j7, f fVar, float f10, int i10) {
        f3.g f11 = bVar.f(fVar);
        if (f10 != 1.0f) {
            j7 = s.b(s.d(j7) * f10, j7);
        }
        Paint paint = (Paint) f11.f3530c;
        if (!s.c(y.c(paint.getColor()), j7)) {
            f11.B(j7);
        }
        if (((Shader) f11.f3531d) != null) {
            f11.F(null);
        }
        if (!j.b((f3.m) f11.e, null)) {
            f11.C(null);
        }
        if (f11.f3529b != i10) {
            f11.A(i10);
        }
        if (paint.isFilterBitmap()) {
            return f11;
        }
        f11.D(1);
        return f11;
    }

    @Override // h3.e
    public final void A0(p pVar, long j7, long j9, float f10, f fVar) {
        int i10 = (int) (j7 >> 32);
        int i11 = (int) (j7 & 4294967295L);
        this.P.f4491c.p(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j9 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (4294967295L & j9)) + Float.intBitsToFloat(i11), d(pVar, fVar, f10, null, 3, 1));
    }

    @Override // h3.e
    public final void B(f3.f fVar, long j7, long j9, long j10, float f10, f3.m mVar, int i10) {
        this.P.f4491c.g(fVar, j7, j9, j10, d(null, h.f4495a, f10, mVar, 3, i10));
    }

    @Override // h3.e
    public final u0 G() {
        return this.Q;
    }

    @Override // h3.e
    public final void I(long j7, long j9, long j10, long j11, f fVar) {
        int i10 = (int) (j9 >> 32);
        int i11 = (int) (j9 & 4294967295L);
        this.P.f4491c.a(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j10 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j10 & 4294967295L)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), a(this, j7, fVar, 1.0f, 3));
    }

    @Override // h3.e
    public final void L(long j7, long j9, long j10, float f10, int i10, f3.j jVar, int i11) {
        r rVar = this.P.f4491c;
        f3.g gVar = this.S;
        if (gVar == null) {
            gVar = y.g();
            gVar.J(1);
            this.S = gVar;
        }
        Paint paint = (Paint) gVar.f3530c;
        if (!s.c(y.c(paint.getColor()), j7)) {
            gVar.B(j7);
        }
        if (((Shader) gVar.f3531d) != null) {
            gVar.F(null);
        }
        if (!j.b((f3.m) gVar.e, null)) {
            gVar.C(null);
        }
        if (gVar.f3529b != i11) {
            gVar.A(i11);
        }
        if (paint.getStrokeWidth() != f10) {
            gVar.I(f10);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (gVar.t() != i10) {
            gVar.G(i10);
        }
        if (gVar.u() != 0) {
            gVar.H(0);
        }
        if (!j.b((f3.j) gVar.f3532f, jVar)) {
            gVar.E(jVar);
        }
        if (!paint.isFilterBitmap()) {
            gVar.D(1);
        }
        rVar.b(j9, j10, gVar);
    }

    @Override // h3.e
    public final void U(f3.i iVar, p pVar, float f10, f fVar, int i10) {
        this.P.f4491c.k(iVar, d(pVar, fVar, f10, null, i10, 1));
    }

    @Override // u4.c
    public final float b() {
        return this.P.f4489a.b();
    }

    public final f3.g d(p pVar, f fVar, float f10, f3.m mVar, int i10, int i11) {
        f3.g f11 = f(fVar);
        if (pVar != null) {
            pVar.a(f10, c(), f11);
        } else {
            Paint paint = (Paint) f11.f3530c;
            if (((Shader) f11.f3531d) != null) {
                f11.F(null);
            }
            long c10 = y.c(paint.getColor());
            long j7 = s.f3582b;
            if (!s.c(c10, j7)) {
                f11.B(j7);
            }
            if (paint.getAlpha() / 255.0f != f10) {
                f11.z(f10);
            }
        }
        if (!j.b((f3.m) f11.e, mVar)) {
            f11.C(mVar);
        }
        if (f11.f3529b != i10) {
            f11.A(i10);
        }
        if (((Paint) f11.f3530c).isFilterBitmap() == i11) {
            return f11;
        }
        f11.D(i11);
        return f11;
    }

    public final void e(f3.f fVar, f3.m mVar) {
        this.P.f4491c.f(fVar, d(null, h.f4495a, 1.0f, mVar, 3, 1));
    }

    public final f3.g f(f fVar) {
        if (j.b(fVar, h.f4495a)) {
            f3.g gVar = this.R;
            if (gVar == null) {
                f3.g g5 = y.g();
                g5.J(0);
                this.R = g5;
                return g5;
            }
            return gVar;
        }
        if (fVar instanceof i) {
            f3.g gVar2 = this.S;
            if (gVar2 == null) {
                gVar2 = y.g();
                gVar2.J(1);
                this.S = gVar2;
            }
            Paint paint = (Paint) gVar2.f3530c;
            float strokeWidth = paint.getStrokeWidth();
            i iVar = (i) fVar;
            f3.j jVar = iVar.e;
            float f10 = iVar.f4496a;
            if (strokeWidth != f10) {
                gVar2.I(f10);
            }
            int t3 = gVar2.t();
            int i10 = iVar.f4498c;
            if (t3 != i10) {
                gVar2.G(i10);
            }
            float strokeMiter = paint.getStrokeMiter();
            float f11 = iVar.f4497b;
            if (strokeMiter != f11) {
                paint.setStrokeMiter(f11);
            }
            int u10 = gVar2.u();
            int i11 = iVar.f4499d;
            if (u10 != i11) {
                gVar2.H(i11);
            }
            if (!j.b((f3.j) gVar2.f3532f, jVar)) {
                gVar2.E(jVar);
            }
            return gVar2;
        }
        throw new RuntimeException();
    }

    @Override // h3.e
    public final void f0(long j7, long j9, long j10, float f10, int i10) {
        int i11 = (int) (j9 >> 32);
        int i12 = (int) (j9 & 4294967295L);
        this.P.f4491c.p(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j10 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (4294967295L & j10)) + Float.intBitsToFloat(i12), a(this, j7, h.f4495a, f10, i10));
    }

    @Override // h3.e
    public final m getLayoutDirection() {
        return this.P.f4490b;
    }

    @Override // u4.c
    public final float j() {
        return this.P.f4489a.j();
    }

    @Override // h3.e
    public final void k0(long j7, float f10, long j9, f fVar, int i10) {
        this.P.f4491c.n(f10, j9, a(this, j7, fVar, 1.0f, i10));
    }

    @Override // h3.e
    public final void m0(f3.i iVar, long j7, f fVar) {
        this.P.f4491c.k(iVar, a(this, j7, fVar, 1.0f, 3));
    }

    @Override // h3.e
    public final void n0(long j7, float f10, float f11, long j9, long j10, f fVar) {
        int i10 = (int) (j9 >> 32);
        int i11 = (int) (j9 & 4294967295L);
        this.P.f4491c.t(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j10 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j10 & 4294967295L)) + Float.intBitsToFloat(i11), f10, f11, a(this, j7, fVar, 1.0f, 3));
    }

    @Override // h3.e
    public final void r(j0 j0Var, float f10, long j7, f fVar) {
        this.P.f4491c.n(f10, j7, d(j0Var, fVar, 1.0f, null, 3, 1));
    }
}
