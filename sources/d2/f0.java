package d2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f0 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ d1 Q;

    public /* synthetic */ f0(d1 d1Var, int i10) {
        this.P = i10;
        this.Q = d1Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        w wVar;
        w wVar2;
        e3.b bVar;
        switch (this.P) {
            case 0:
                return new c.b(6, this.Q);
            case BuildConfig.VERSION_CODE /* 1 */:
                long longValue = ((Long) obj).longValue();
                d1 d1Var = this.Q;
                if (d1Var.f2651a.a().b(longValue)) {
                    d1Var.i();
                    d1Var.l(null);
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                long longValue2 = ((Long) obj).longValue();
                d1 d1Var2 = this.Q;
                x f10 = d1Var2.f();
                if (f10 != null && (wVar2 = f10.f2793a) != null && longValue2 == wVar2.f2790c) {
                    d1Var2.f2665p.setValue(null);
                }
                x f11 = d1Var2.f();
                if (f11 != null && (wVar = f11.f2794b) != null && longValue2 == wVar.f2790c) {
                    d1Var2.f2666q.setValue(null);
                }
                if (d1Var2.f2651a.a().b(longValue2)) {
                    d1Var2.o();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                v3.u uVar = (v3.u) obj;
                d1 d1Var3 = this.Q;
                e3.c cVar = (e3.c) d1Var3.f2659j.getValue();
                if (cVar == null) {
                    return null;
                }
                v3.u uVar2 = d1Var3.f2661l;
                if (uVar2 != null) {
                    return y1.h.e(cVar, uVar2, uVar);
                }
                i1.b.d("Required value was null.");
                throw new RuntimeException();
            case Logger.INFO /* 4 */:
                v3.u uVar3 = (v3.u) obj;
                d1 d1Var4 = this.Q;
                d1Var4.f2661l = uVar3;
                if (((Boolean) d1Var4.f2658i.getValue()).booleanValue() && d1Var4.f() != null) {
                    if (uVar3 != null) {
                        bVar = new e3.b(uVar3.h(0L));
                    } else {
                        bVar = null;
                    }
                    if (!s8.j.b(d1Var4.f2660k, bVar)) {
                        d1Var4.f2660k = bVar;
                        d1Var4.m();
                        d1Var4.o();
                    }
                }
                return c8.a0.f1343a;
            case 5:
                d1 d1Var5 = this.Q;
                k2.j1 j1Var = d1Var5.f2658i;
                d3.a0 a0Var = (d3.a0) ((d3.z) obj);
                if (!a0Var.a() && ((Boolean) j1Var.getValue()).booleanValue()) {
                    d1Var5.i();
                }
                j1Var.setValue(Boolean.valueOf(a0Var.a()));
                break;
            case 6:
                this.Q.k(((Boolean) obj).booleanValue());
                break;
            case 7:
                this.Q.l((x) obj);
                break;
            default:
                long longValue3 = ((Long) obj).longValue();
                d1 d1Var6 = this.Q;
                boolean b10 = d1Var6.f2651a.a().b(longValue3);
                c8.a0 a0Var2 = c8.a0.f1343a;
                if (b10) {
                    d1Var6.f2662m.setValue(a0Var2);
                    d1Var6.m();
                    d1Var6.o();
                }
                return a0Var2;
        }
        return c8.a0.f1343a;
    }
}
