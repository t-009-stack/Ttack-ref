package y3;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 extends s8.k implements r8.e {
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ r8.e S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(Object obj, Object obj2, r8.e eVar, int i10, int i11) {
        super(2);
        this.Q = i11;
        this.T = obj;
        this.R = obj2;
        this.S = eVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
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
                    e1.a((t) this.T, (r0) this.R, this.S, rVar, 0);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Number) obj2).intValue();
                e1.a((x3.m1) this.T, (r0) this.R, this.S, (k2.r) obj, k2.s.G(1));
                return c8.a0.f1343a;
            default:
                ((Number) obj2).intValue();
                f2.g.a((r8.a) this.T, (y4.t) this.R, (s2.d) this.S, (k2.r) obj, k2.s.G(385));
                return c8.a0.f1343a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(t tVar, r0 r0Var, r8.e eVar) {
        super(2);
        this.Q = 0;
        this.T = tVar;
        this.R = r0Var;
        this.S = eVar;
    }
}
