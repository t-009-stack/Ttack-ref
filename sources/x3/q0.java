package x3;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q0 extends s8.k implements r8.a {
    public final /* synthetic */ int Q;
    public final /* synthetic */ r0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(r0 r0Var, int i10) {
        super(0);
        this.Q = i10;
        this.R = r0Var;
    }

    @Override // r8.a
    public final Object a() {
        o0 V0;
        switch (this.Q) {
            case 0:
                r0 r0Var = this.R;
                j0 j0Var = r0Var.U;
                j0Var.f9339h = 0;
                m2.e y5 = j0Var.f9333a.y();
                Object[] objArr = y5.P;
                int i10 = y5.R;
                for (int i11 = 0; i11 < i10; i11++) {
                    r0 r0Var2 = ((f0) objArr[i11]).f9312w0.f9348q;
                    s8.j.c(r0Var2);
                    r0Var2.W = r0Var2.X;
                    r0Var2.X = Integer.MAX_VALUE;
                    if (r0Var2.Y == d0.Q) {
                        r0Var2.Y = d0.R;
                    }
                }
                f0 f0Var = j0Var.f9333a;
                f0 f0Var2 = j0Var.f9333a;
                m2.e y10 = f0Var.y();
                Object[] objArr2 = y10.P;
                int i12 = y10.R;
                for (int i13 = 0; i13 < i12; i13++) {
                    r0 r0Var3 = ((f0) objArr2[i13]).f9312w0.f9348q;
                    s8.j.c(r0Var3);
                    r0Var3.f9385g0.f9326d = false;
                }
                r rVar = r0Var.q().H0;
                if (rVar != null) {
                    boolean z3 = rVar.Z;
                    m2.b bVar = (m2.b) f0Var2.n();
                    int i14 = ((m2.e) bVar.Q).R;
                    for (int i15 = 0; i15 < i14; i15++) {
                        o0 V02 = ((f0) bVar.get(i15)).v0.f9445d.V0();
                        if (V02 != null) {
                            V02.Z = z3;
                        }
                    }
                }
                r rVar2 = r0Var.q().H0;
                s8.j.c(rVar2);
                rVar2.F0().e();
                if (r0Var.q().H0 != null) {
                    m2.b bVar2 = (m2.b) f0Var2.n();
                    int i16 = ((m2.e) bVar2.Q).R;
                    for (int i17 = 0; i17 < i16; i17++) {
                        o0 V03 = ((f0) bVar2.get(i17)).v0.f9445d.V0();
                        if (V03 != null) {
                            V03.Z = false;
                        }
                    }
                }
                m2.e y11 = f0Var2.y();
                Object[] objArr3 = y11.P;
                int i18 = y11.R;
                for (int i19 = 0; i19 < i18; i19++) {
                    r0 r0Var4 = ((f0) objArr3[i19]).f9312w0.f9348q;
                    s8.j.c(r0Var4);
                    int i20 = r0Var4.W;
                    int i21 = r0Var4.X;
                    if (i20 != i21 && i21 == Integer.MAX_VALUE) {
                        r0Var4.u0(true);
                    }
                }
                m2.e y12 = f0Var2.y();
                Object[] objArr4 = y12.P;
                int i22 = y12.R;
                for (int i23 = 0; i23 < i22; i23++) {
                    r0 r0Var5 = ((f0) objArr4[i23]).f9312w0.f9348q;
                    s8.j.c(r0Var5);
                    g0 g0Var = r0Var5.f9385g0;
                    g0Var.e = g0Var.f9326d;
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                r0 r0Var6 = this.R;
                j0 j0Var2 = r0Var6.U;
                v3.b1 b1Var = null;
                if (!l.q(j0Var2.f9333a) && !j0Var2.f9335c) {
                    c1 c1Var = j0Var2.a().f9266f0;
                    if (c1Var != null && (V0 = c1Var.V0()) != null) {
                        b1Var = V0.f9363a0;
                    }
                } else {
                    c1 c1Var2 = j0Var2.a().f9266f0;
                    if (c1Var2 != null) {
                        b1Var = c1Var2.f9363a0;
                    }
                }
                if (b1Var == null) {
                    b1Var = ((y3.t) i0.a(j0Var2.f9333a)).getPlacementScope();
                }
                o0 V04 = j0Var2.a().V0();
                s8.j.c(V04);
                v3.b1.i(b1Var, V04, r0Var6.f9382d0);
                return c8.a0.f1343a;
            default:
                r0 r0Var7 = this.R;
                o0 V05 = r0Var7.U.a().V0();
                s8.j.c(V05);
                V05.e(r0Var7.f9392n0);
                return c8.a0.f1343a;
        }
    }
}
