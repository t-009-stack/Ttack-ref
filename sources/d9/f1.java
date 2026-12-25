package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f1 extends k {
    public final i1 X;

    public f1(h8.c cVar, i1 i1Var) {
        super(1, cVar);
        this.X = i1Var;
    }

    @Override // d9.k
    public final String A() {
        return "AwaitContinuation";
    }

    @Override // d9.k
    public final Throwable p(i1 i1Var) {
        Throwable b10;
        i1 i1Var2 = this.X;
        i1Var2.getClass();
        Object obj = i1.P.get(i1Var2);
        if ((obj instanceof h1) && (b10 = ((h1) obj).b()) != null) {
            return b10;
        }
        if (obj instanceof r) {
            return ((r) obj).f2968a;
        }
        return i1Var.v();
    }
}
