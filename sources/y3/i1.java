package y3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i1 extends s8.k implements r8.a {
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ b2.s R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(boolean z3, b2.s sVar, String str) {
        super(0);
        this.Q = z3;
        this.R = sVar;
        this.S = str;
    }

    @Override // r8.a
    public final Object a() {
        if (this.Q) {
            b2.s sVar = this.R;
            String str = this.S;
            g6.a aVar = (g6.a) sVar.Q;
            synchronized (aVar.f3908c) {
            }
        }
        return c8.a0.f1343a;
    }
}
