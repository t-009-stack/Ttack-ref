package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class z1 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ r2 Q;

    public /* synthetic */ z1(r2 r2Var, int i10) {
        this.P = i10;
        this.Q = r2Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                r2 r2Var = this.Q;
                i2.y yVar = r2Var.f4333c;
                int i10 = ((x2) obj).f4452a;
                Long b10 = r2Var.b();
                if (b10 != null) {
                    i2.z a10 = yVar.a(yVar.a(b10.longValue()).e);
                    if (r2Var.f4331a.a(a10.f4636a)) {
                        r2Var.e.setValue(a10);
                    }
                }
                r2Var.f4336g.setValue(new x2(i10));
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                Long l10 = (Long) obj;
                r2 r2Var2 = this.Q;
                k2.j1 j1Var = r2Var2.f4335f;
                i2.v vVar = null;
                if (l10 != null) {
                    i2.v d10 = r2Var2.f4333c.d(l10.longValue());
                    if (r2Var2.f4331a.a(d10.P)) {
                        vVar = d10;
                    }
                    j1Var.setValue(vVar);
                } else {
                    j1Var.setValue(null);
                }
                return c8.a0.f1343a;
            default:
                long longValue = ((Long) obj).longValue();
                r2 r2Var3 = this.Q;
                i2.z a11 = r2Var3.f4333c.a(longValue);
                if (r2Var3.f4331a.a(a11.f4636a)) {
                    r2Var3.e.setValue(a11);
                }
                return c8.a0.f1343a;
        }
    }
}
