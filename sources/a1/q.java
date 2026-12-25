package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q extends s8.k implements r8.c {
    public final /* synthetic */ v3.c1[] Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(v3.c1[] c1VarArr, r rVar, int i10, int i11) {
        super(1);
        this.Q = c1VarArr;
        this.R = i10;
        this.S = i11;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        v3.b1 b1Var = (v3.b1) obj;
        for (v3.c1 c1Var : this.Q) {
            if (c1Var != null) {
                long j7 = (c1Var.P << 32) | (c1Var.Q & 4294967295L);
                long j9 = (this.R << 32) | (this.S & 4294967295L);
                u4.m mVar = u4.m.P;
                u4.m mVar2 = u4.m.P;
                float f10 = 1;
                float f11 = (f10 - 1.0f) * ((((int) (j9 >> 32)) - ((int) (j7 >> 32))) / 2.0f);
                float f12 = (f10 - 1.0f) * ((((int) (j9 & 4294967295L)) - ((int) (j7 & 4294967295L))) / 2.0f);
                long round = (Math.round(f12) & 4294967295L) | (Math.round(f11) << 32);
                b1Var.g(c1Var, (int) (round >> 32), (int) (round & 4294967295L), 0.0f);
            }
        }
        return c8.a0.f1343a;
    }
}
