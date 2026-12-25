package d2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g0 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ d1 Q;
    public final /* synthetic */ s2.d R;

    public /* synthetic */ g0(d1 d1Var, s2.d dVar, int i10, int i11) {
        this.P = i11;
        this.Q = d1Var;
        this.R = dVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        b0 b0Var;
        t4.j jVar;
        w wVar;
        o c10;
        w wVar2;
        o c11;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                boolean z10 = true;
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    this.R.e(rVar, 0);
                    d1 d1Var = this.Q;
                    if (d1Var.g() && ((Boolean) d1Var.f2658i.getValue()).booleanValue()) {
                        x f10 = d1Var.f();
                        if (f10 != null) {
                            z10 = s8.j.b(f10.f2793a, f10.f2794b);
                        }
                        if (!z10) {
                            rVar.c0(-1736224054);
                            x f11 = d1Var.f();
                            if (f11 == null) {
                                rVar.c0(2011629175);
                            } else {
                                rVar.c0(2011629176);
                                rVar.c0(-1736222526);
                                List K = z.c.K(Boolean.TRUE, Boolean.FALSE);
                                int size = K.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    boolean booleanValue = ((Boolean) K.get(i10)).booleanValue();
                                    boolean h6 = rVar.h(booleanValue);
                                    Object Q = rVar.Q();
                                    k2.f fVar = k2.m.f5607a;
                                    if (h6 || Q == fVar) {
                                        Q = new b1(booleanValue, d1Var);
                                        rVar.m0(Q);
                                    }
                                    s1.w0 w0Var = (s1.w0) Q;
                                    boolean h10 = rVar.h(booleanValue);
                                    Object Q2 = rVar.Q();
                                    if (h10 || Q2 == fVar) {
                                        if (booleanValue) {
                                            b0Var = new b0(d1Var, 1);
                                        } else {
                                            b0Var = new b0(d1Var, 0);
                                        }
                                        Q2 = b0Var;
                                        rVar.m0(Q2);
                                    }
                                    r8.a aVar = (r8.a) Q2;
                                    if (booleanValue) {
                                        jVar = f11.f2793a.f2788a;
                                    } else {
                                        jVar = f11.f2794b.f2788a;
                                    }
                                    float f12 = 0.0f;
                                    if (booleanValue) {
                                        x f13 = d1Var.f();
                                        if (f13 != null && (c11 = d1Var.c((wVar2 = f13.f2793a))) != null) {
                                            int i11 = wVar2.f2789b;
                                            i4.l0 l0Var = (i4.l0) c11.f2721c.a();
                                            if (l0Var != null) {
                                                f12 = s1.m0.w(l0Var, i11);
                                            }
                                        }
                                    } else {
                                        x f14 = d1Var.f();
                                        if (f14 != null && (c10 = d1Var.c((wVar = f14.f2794b))) != null) {
                                            int i12 = wVar.f2789b;
                                            i4.l0 l0Var2 = (i4.l0) c10.f2721c.a();
                                            if (l0Var2 != null) {
                                                f12 = s1.m0.w(l0Var2, i12);
                                            }
                                        }
                                    }
                                    float f15 = f12;
                                    t4.j jVar2 = jVar;
                                    i0 i0Var = new i0(aVar);
                                    boolean z11 = f11.f2795c;
                                    boolean i13 = rVar.i(w0Var);
                                    Object Q3 = rVar.Q();
                                    if (i13 || Q3 == fVar) {
                                        Q3 = new h0(w0Var, 0);
                                        rVar.m0(Q3);
                                    }
                                    f1.d(i0Var, booleanValue, jVar2, z11, 0L, f15, r3.h0.b(y2.o.f9663a, w0Var, (PointerInputEventHandler) Q3), rVar, 0);
                                }
                                rVar.q(false);
                            }
                            rVar.q(false);
                            rVar.q(false);
                        }
                    }
                    rVar.c0(2005806539);
                    rVar.q(false);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                s1.m0.c(this.Q, this.R, (k2.r) obj, k2.s.G(49));
                return c8.a0.f1343a;
            default:
                ((Integer) obj2).getClass();
                s1.m0.e(this.Q, this.R, (k2.r) obj, k2.s.G(49));
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ g0(s2.d dVar, d1 d1Var) {
        this.P = 0;
        this.R = dVar;
        this.Q = d1Var;
    }
}
