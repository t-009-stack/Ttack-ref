package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j2 implements r8.e {
    public final /* synthetic */ r8.a P;
    public final /* synthetic */ y2.r Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ k3.e S;
    public final /* synthetic */ String T;

    public j2(r8.a aVar, y2.r rVar, boolean z3, k3.e eVar, String str) {
        this.P = aVar;
        this.Q = rVar;
        this.R = z3;
        this.S = eVar;
        this.T = str;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Number) obj2).intValue();
        if ((intValue & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            g5.d(1572864, null, null, rVar, this.P, s2.i.c(-1301085432, new b0(2, this.S, this.T), rVar), this.Q, this.R);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
