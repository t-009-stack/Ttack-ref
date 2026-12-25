package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i1 extends s8.k implements r8.e {
    public final /* synthetic */ int Q;
    public final /* synthetic */ y2.r R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ c8.e U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(Object obj, y2.r rVar, c8.e eVar, int i10, int i11) {
        super(2);
        this.Q = i11;
        this.T = obj;
        this.R = rVar;
        this.U = eVar;
        this.S = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.Q;
        k2.r rVar = (k2.r) obj;
        ((Number) obj2).intValue();
        switch (i10) {
            case 0:
                x.a((m1) this.T, this.R, (r8.e) this.U, rVar, k2.s.G(this.S | 1));
                return c8.a0.f1343a;
            default:
                x4.j.a((r8.c) this.T, this.R, (r8.c) this.U, rVar, k2.s.G(this.S | 1));
                return c8.a0.f1343a;
        }
    }
}
