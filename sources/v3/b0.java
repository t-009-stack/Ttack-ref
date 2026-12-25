package v3;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 implements n1, p0 {
    public final /* synthetic */ e0 P;
    public final /* synthetic */ j0 Q;

    public b0(j0 j0Var) {
        this.Q = j0Var;
        this.P = j0Var.W;
    }

    @Override // v3.n1
    public final List E(Object obj, r8.e eVar) {
        c0 c0Var;
        j0 j0Var = this.Q;
        y0.h0 h0Var = j0Var.Y;
        y0.h0 h0Var2 = j0Var.f9033a0;
        x3.f0 f0Var = j0Var.P;
        y0.h0 h0Var3 = j0Var.V;
        x3.f0 f0Var2 = (x3.f0) h0Var3.g(obj);
        if (f0Var2 != null && ((m2.e) ((m2.b) f0Var.o()).Q).i(f0Var2) < j0Var.S) {
            return f0Var2.m();
        }
        m2.e eVar2 = j0Var.f9034b0;
        if (eVar2.R < j0Var.T) {
            u3.a.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        x3.f0 f0Var3 = (x3.f0) h0Var3.g(obj);
        int i10 = eVar2.R;
        int i11 = j0Var.T;
        if (i10 == i11) {
            eVar2.b(obj);
        } else {
            Object[] objArr = eVar2.P;
            Object obj2 = objArr[i11];
            objArr[i11] = obj;
        }
        j0Var.T++;
        boolean b10 = h0Var.b(obj);
        if (!b10 && f0Var3 == null) {
            if (f0Var.H()) {
                j0Var.e();
                if (!h0Var3.c(obj)) {
                    h0Var2.k(obj);
                    Object g5 = h0Var.g(obj);
                    if (g5 == null) {
                        g5 = j0Var.l(obj);
                        if (g5 != null) {
                            j0Var.i(((m2.e) ((m2.b) f0Var.o()).Q).i(g5), ((m2.e) ((m2.b) f0Var.o()).Q).R);
                            j0Var.f9036d0++;
                        } else {
                            int i12 = ((m2.e) ((m2.b) f0Var.o()).Q).R;
                            x3.f0 f0Var4 = new x3.f0(2);
                            f0Var.f9297g0 = true;
                            f0Var.B(i12, f0Var4);
                            f0Var.f9297g0 = false;
                            j0Var.f9036d0++;
                            g5 = f0Var4;
                        }
                        h0Var.m(obj, g5);
                    }
                    j0Var.k((x3.f0) g5, obj, false, eVar);
                }
            }
            h0Var2.m(obj, j0Var.c(obj));
        } else {
            if (!b10 && f0Var3 != null) {
                j0Var.i(((m2.e) ((m2.b) f0Var.o()).Q).i(f0Var3), ((m2.e) ((m2.b) f0Var.o()).Q).R);
                j0Var.f9036d0++;
                h0Var3.k(obj);
                h0Var.m(obj, f0Var3);
                h0Var2.m(obj, j0Var.c(obj));
                if (f0Var.H()) {
                    j0Var.e();
                }
            }
            x3.f0 f0Var5 = (x3.f0) h0Var.g(obj);
            k2.l1 l1Var = null;
            if (f0Var5 != null) {
                c0Var = (c0) j0Var.U.g(f0Var5);
            } else {
                c0Var = null;
            }
            if (c0Var != null && c0Var.f9004d) {
                j0Var.k(f0Var5, obj, false, eVar);
            }
            if (c0Var != null) {
                l1Var = c0Var.f9005f;
            }
            if (l1Var != null) {
                j0Var.a(c0Var, true);
            }
        }
        x3.f0 f0Var6 = (x3.f0) h0Var.g(obj);
        if (f0Var6 != null) {
            List s02 = f0Var6.f9312w0.f9347p.s0();
            m2.b bVar = (m2.b) s02;
            int i13 = ((m2.e) bVar.Q).R;
            for (int i14 = 0; i14 < i13; i14++) {
                ((x3.v0) bVar.get(i14)).U.f9334b = true;
            }
            return s02;
        }
        return d8.v.P;
    }

    @Override // u4.c
    public final float J(long j7) {
        return this.P.J(j7);
    }

    @Override // u4.c
    public final int P(float f10) {
        return this.P.P(f10);
    }

    @Override // v3.p0
    public final o0 Q(int i10, int i11, Map map, r8.c cVar, r8.c cVar2) {
        return this.P.Q(i10, i11, map, cVar, cVar2);
    }

    @Override // u4.c
    public final long Y(long j7) {
        return this.P.Y(j7);
    }

    @Override // u4.c
    public final float b() {
        return this.P.Q;
    }

    @Override // u4.c
    public final float b0(long j7) {
        return this.P.b0(j7);
    }

    @Override // v3.p
    public final u4.m getLayoutDirection() {
        return this.P.P;
    }

    @Override // u4.c
    public final float j() {
        return this.P.R;
    }

    @Override // u4.c
    public final long l0(float f10) {
        return this.P.l0(f10);
    }

    @Override // v3.p
    public final boolean o() {
        return this.P.o();
    }

    @Override // u4.c
    public final float t0(int i10) {
        return this.P.t0(i10);
    }

    @Override // u4.c
    public final long v(float f10) {
        return this.P.v(f10);
    }

    @Override // u4.c
    public final long x(long j7) {
        return this.P.x(j7);
    }

    @Override // v3.p0
    public final o0 x0(int i10, int i11, Map map, r8.c cVar) {
        return this.P.Q(i10, i11, map, null, cVar);
    }

    @Override // u4.c
    public final float z(float f10) {
        return this.P.b() * f10;
    }

    @Override // u4.c
    public final float z0(float f10) {
        return f10 / this.P.b();
    }
}
