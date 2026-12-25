package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 extends s8.k implements r8.e {
    public final /* synthetic */ int Q;
    public final /* synthetic */ y2.r R;
    public final /* synthetic */ r8.e S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1(y2.r rVar, r8.e eVar, int i10, int i11) {
        super(2);
        this.Q = i11;
        this.R = rVar;
        this.S = eVar;
        this.T = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.Q;
        k2.r rVar = (k2.r) obj;
        ((Number) obj2).intValue();
        switch (i10) {
            case 0:
                x.b(this.R, this.S, rVar, k2.s.G(this.T | 1));
                return c8.a0.f1343a;
            default:
                f2.g.e(this.R, this.S, rVar, k2.s.G(this.T | 1));
                return c8.a0.f1343a;
        }
    }
}
