package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends s8.k implements r8.c {
    public final /* synthetic */ x Q;
    public final /* synthetic */ v3.c1 R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, v3.c1 c1Var, long j7) {
        super(1);
        this.Q = xVar;
        this.R = c1Var;
        this.S = j7;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        this.Q.f97f0.getClass();
        v3.c1 c1Var = this.R;
        long j7 = (c1Var.P << 32) | (c1Var.Q & 4294967295L);
        u4.m mVar = u4.m.P;
        long j9 = this.S;
        u4.m mVar2 = u4.m.P;
        v3.b1.i((v3.b1) obj, c1Var, (Math.round((r3 - 1.0f) * ((((int) (j9 & 4294967295L)) - ((int) (j7 & 4294967295L))) / 2.0f)) & 4294967295L) | (Math.round((1 - 1.0f) * ((((int) (j9 >> 32)) - ((int) (j7 >> 32))) / 2.0f)) << 32));
        return c8.a0.f1343a;
    }
}
