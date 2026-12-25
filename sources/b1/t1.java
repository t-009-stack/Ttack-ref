package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class t1 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ s1 Q;

    public /* synthetic */ t1(s1 s1Var, int i10) {
        this.P = i10;
        this.Q = s1Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                return new w1(this.Q, 0);
            default:
                return new w1(this.Q, 1);
        }
    }
}
