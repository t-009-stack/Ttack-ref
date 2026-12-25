package y3;

import android.view.View;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w2 extends s8.k implements r8.e {
    public final /* synthetic */ int Q;
    public final /* synthetic */ x2 R;
    public final /* synthetic */ r8.e S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w2(x2 x2Var, r8.e eVar, int i10) {
        super(2);
        this.Q = i10;
        this.R = x2Var;
        this.S = eVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        Set set;
        View view;
        Object obj3;
        switch (this.Q) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    k0.a(this.R.P, this.S, rVar, 0);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    x2 x2Var = this.R;
                    t tVar = x2Var.P;
                    Object tag = tVar.getTag(2131296383);
                    h8.c cVar = null;
                    if ((tag instanceof Set) && (!(tag instanceof t8.a) || (tag instanceof t8.e))) {
                        set = (Set) tag;
                    } else {
                        set = null;
                    }
                    if (set == null) {
                        Object parent = tVar.getParent();
                        if (parent instanceof View) {
                            view = (View) parent;
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            obj3 = view.getTag(2131296383);
                        } else {
                            obj3 = null;
                        }
                        if ((obj3 instanceof Set) && (!(obj3 instanceof t8.a) || (obj3 instanceof t8.e))) {
                            set = (Set) obj3;
                        } else {
                            set = null;
                        }
                    }
                    if (set != null) {
                        set.add(rVar2.z());
                        rVar2.f5647q = true;
                        rVar2.C = true;
                        rVar2.f5634c.b();
                        rVar2.H.b();
                        k2.j2 j2Var = rVar2.I;
                        k2.g2 g2Var = j2Var.f5568a;
                        j2Var.e = g2Var.Y;
                        j2Var.f5572f = g2Var.Z;
                    }
                    boolean i10 = rVar2.i(x2Var);
                    Object Q = rVar2.Q();
                    k2.f fVar = k2.m.f5607a;
                    if (i10 || Q == fVar) {
                        Q = new v2(x2Var, cVar, 0);
                        rVar2.m0(Q);
                    }
                    k2.s.h(tVar, rVar2, (r8.e) Q);
                    boolean i11 = rVar2.i(x2Var);
                    Object Q2 = rVar2.Q();
                    if (i11 || Q2 == fVar) {
                        Q2 = new v2(x2Var, cVar, 1);
                        rVar2.m0(Q2);
                    }
                    k2.s.h(tVar, rVar2, (r8.e) Q2);
                    k2.s.a(x2.g.f9256a.a(set), s2.i.c(-280240369, new w2(x2Var, this.S, 0), rVar2), rVar2, 56);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
        }
    }
}
