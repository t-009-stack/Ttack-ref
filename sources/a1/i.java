package a1;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends s8.k implements r8.e {
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i10, Object obj) {
        super(2);
        this.Q = i10;
        this.R = obj;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        switch (this.Q) {
            case 0:
                s0 s0Var = (s0) obj;
                s0 s0Var2 = (s0) obj2;
                s0 s0Var3 = s0.R;
                if (s0Var == s0Var3 && s0Var2 == s0Var3 && !((f1) this.R).f43a.e) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar.T(intValue & 1, z10)) {
                    List list = (List) this.R;
                    int size = list.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        r8.e eVar = (r8.e) list.get(i10);
                        int hashCode = Long.hashCode(rVar.T);
                        x3.h.O.getClass();
                        x3.f fVar = x3.g.f9318c;
                        rVar.f0();
                        if (rVar.S) {
                            rVar.l(fVar);
                        } else {
                            rVar.p0();
                        }
                        k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
                        eVar.e(rVar, 0);
                        rVar.q(true);
                    }
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                y2.r rVar2 = (y2.r) obj;
                y2.r rVar3 = (y2.p) obj2;
                k2.r rVar4 = (k2.r) this.R;
                if (rVar3 instanceof y2.m) {
                    r8.f fVar2 = ((y2.m) rVar3).f9662a;
                    s8.w.b(3, fVar2);
                    rVar3 = y2.a.b(rVar4, (y2.r) fVar2.c(y2.o.f9663a, rVar4, 0));
                }
                return rVar2.e(rVar3);
            case Logger.DEBUG /* 3 */:
                k2.r rVar5 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar5.T(intValue2 & 1, z11)) {
                    ((y3.a) this.R).a(0, rVar5);
                } else {
                    rVar5.W();
                }
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                ((Number) obj2).intValue();
                ((y3.d1) this.R).a(k2.s.G(1), (k2.r) obj);
                return c8.a0.f1343a;
            case 5:
                k2.r rVar6 = (k2.r) obj;
                int intValue3 = ((Number) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (rVar6.T(intValue3 & 1, z12)) {
                    Object Q = rVar6.Q();
                    if (Q == k2.m.f5607a) {
                        Q = y4.c.R;
                        rVar6.m0(Q);
                    }
                    f2.g.e(f4.p.b(y2.o.f9663a, false, (r8.c) Q), (r8.e) ((k2.z0) this.R).getValue(), rVar6, 0);
                } else {
                    rVar6.W();
                }
                return c8.a0.f1343a;
            case 6:
                ((Number) obj2).intValue();
                ((y4.s) this.R).a(k2.s.G(1), (k2.r) obj);
                return c8.a0.f1343a;
            default:
                ((Number) obj2).intValue();
                ((y4.w) this.R).a(k2.s.G(1), (k2.r) obj);
                return c8.a0.f1343a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(y3.a aVar, int i10, int i11) {
        super(2);
        this.Q = i11;
        this.R = aVar;
    }
}
