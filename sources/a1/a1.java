package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a1 extends s8.k implements r8.c {
    public final /* synthetic */ v3.c1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ k T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(v3.c1 c1Var, long j7, long j9, k kVar) {
        super(1);
        this.Q = c1Var;
        this.R = j7;
        this.S = j9;
        this.T = kVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        v3.b1 b1Var = (v3.b1) obj;
        long j7 = this.R;
        long j9 = this.S;
        b1Var.getClass();
        v3.c1 c1Var = this.Q;
        v3.b1.a(b1Var, c1Var);
        c1Var.o0(u4.j.c(((((int) (j7 >> 32)) + ((int) (j9 >> 32))) << 32) | ((((int) (j7 & 4294967295L)) + ((int) (j9 & 4294967295L))) & 4294967295L), c1Var.T), 0.0f, this.T);
        return c8.a0.f1343a;
    }
}
