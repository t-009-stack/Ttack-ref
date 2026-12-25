package x3;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 extends s8.k implements r8.a {
    public final /* synthetic */ int Q;
    public final /* synthetic */ v0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u0(v0 v0Var, int i10) {
        super(0);
        this.Q = i10;
        this.R = v0Var;
    }

    @Override // r8.a
    public final Object a() {
        v3.b1 placementScope;
        switch (this.Q) {
            case 0:
                v0 v0Var = this.R;
                j0 j0Var = v0Var.U;
                j0Var.f9340i = 0;
                m2.e y5 = j0Var.f9333a.y();
                Object[] objArr = y5.P;
                int i10 = y5.R;
                for (int i11 = 0; i11 < i10; i11++) {
                    v0 v0Var2 = ((f0) objArr[i11]).f9312w0.f9347p;
                    v0Var2.W = v0Var2.X;
                    v0Var2.X = Integer.MAX_VALUE;
                    v0Var2.f9421i0 = false;
                    if (v0Var2.f9413a0 == d0.Q) {
                        v0Var2.f9413a0 = d0.R;
                    }
                }
                f0 f0Var = j0Var.f9333a;
                f0 f0Var2 = j0Var.f9333a;
                m2.e y10 = f0Var.y();
                Object[] objArr2 = y10.P;
                int i12 = y10.R;
                for (int i13 = 0; i13 < i12; i13++) {
                    ((f0) objArr2[i13]).f9312w0.f9347p.f9425m0.f9326d = false;
                }
                if (v0Var.q().Z) {
                    m2.b bVar = (m2.b) f0Var2.n();
                    int i14 = ((m2.e) bVar.Q).R;
                    for (int i15 = 0; i15 < i14; i15++) {
                        ((f0) bVar.get(i15)).v0.f9445d.Z = true;
                    }
                }
                v0Var.q().F0().e();
                if (v0Var.q().Z) {
                    m2.b bVar2 = (m2.b) f0Var2.n();
                    int i16 = ((m2.e) bVar2.Q).R;
                    for (int i17 = 0; i17 < i16; i17++) {
                        ((f0) bVar2.get(i17)).v0.f9445d.Z = false;
                    }
                }
                m2.e y11 = f0Var2.y();
                Object[] objArr3 = y11.P;
                int i18 = y11.R;
                for (int i19 = 0; i19 < i18; i19++) {
                    f0 f0Var3 = (f0) objArr3[i19];
                    j0 j0Var2 = f0Var3.f9312w0;
                    if (j0Var2.f9347p.W != f0Var3.v()) {
                        f0Var2.O();
                        f0Var2.C();
                        if (f0Var3.v() == Integer.MAX_VALUE) {
                            if (j0Var2.f9335c || l.q(f0Var3)) {
                                r0 r0Var = j0Var2.f9348q;
                                s8.j.c(r0Var);
                                r0Var.u0(false);
                            }
                            j0Var2.f9347p.v0();
                        }
                    }
                }
                m2.e y12 = f0Var2.y();
                Object[] objArr4 = y12.P;
                int i20 = y12.R;
                for (int i21 = 0; i21 < i20; i21++) {
                    g0 g0Var = ((f0) objArr4[i21]).f9312w0.f9347p.f9425m0;
                    g0Var.e = g0Var.f9326d;
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                v0 v0Var3 = this.R;
                v0Var3.U.a().e(v0Var3.f9429q0);
                return c8.a0.f1343a;
            default:
                v0 v0Var4 = this.R;
                j0 j0Var3 = v0Var4.U;
                c1 c1Var = j0Var3.a().f9266f0;
                if (c1Var == null || (placementScope = c1Var.f9363a0) == null) {
                    placementScope = ((y3.t) i0.a(j0Var3.f9333a)).getPlacementScope();
                }
                r8.c cVar = v0Var4.v0;
                if (cVar == null) {
                    c1 a10 = j0Var3.a();
                    long j7 = v0Var4.f9434w0;
                    float f10 = v0Var4.f9435x0;
                    placementScope.getClass();
                    v3.b1.a(placementScope, a10);
                    a10.o0(u4.j.c(j7, a10.T), f10, null);
                } else {
                    c1 a11 = j0Var3.a();
                    long j9 = v0Var4.f9434w0;
                    float f11 = v0Var4.f9435x0;
                    placementScope.getClass();
                    v3.b1.a(placementScope, a11);
                    a11.o0(u4.j.c(j9, a11.T), f11, cVar);
                }
                return c8.a0.f1343a;
        }
    }
}
