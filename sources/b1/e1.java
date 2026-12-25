package b1;

import com.oxprobabillity.hardtack.e9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class e1 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.e Q;

    public /* synthetic */ e1(int i10, r8.e eVar) {
        this.P = i10;
        this.Q = eVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                z1 z1Var = e.f585j;
                l lVar = (l) obj;
                this.Q.e(lVar.e.getValue(), z1Var.f717b.g(lVar.f632f));
                break;
            default:
                String str = (String) obj;
                s8.j.f("it", str);
                this.Q.e(e9.F1("Can't save this area", new Object[0], null, null, 28), str);
                break;
        }
        return c8.a0.f1343a;
    }
}
