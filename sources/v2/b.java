package v2;

import com.oxprobabillity.hardtack.jp;
import k2.a2;
import w2.n;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements a2 {
    public l P;
    public g Q;
    public String R;
    public Object S;
    public Object[] T;
    public f U;
    public final jp V = new jp(21, this);

    public b(l lVar, g gVar, String str, Object obj, Object[] objArr) {
        this.P = lVar;
        this.Q = gVar;
        this.R = str;
        this.S = obj;
        this.T = objArr;
    }

    @Override // k2.a2
    public final void a() {
        c();
    }

    @Override // k2.a2
    public final void b() {
        f fVar = this.U;
        if (fVar != null) {
            ((h) fVar).e();
        }
    }

    public final void c() {
        String a10;
        g gVar = this.Q;
        if (this.U == null) {
            if (gVar != null) {
                jp jpVar = this.V;
                Object a11 = jpVar.a();
                if (a11 != null && !gVar.c(a11)) {
                    if (a11 instanceof n) {
                        n nVar = (n) a11;
                        if (nVar.e() != k2.f.S && nVar.e() != k2.f.V && nVar.e() != k2.f.T) {
                            a10 = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                        } else {
                            a10 = "MutableState containing " + nVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                        }
                    } else {
                        a10 = m.a(a11);
                    }
                    throw new IllegalArgumentException(a10);
                }
                this.U = gVar.f(this.R, jpVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("entry(" + this.U + ") is not null").toString());
    }

    @Override // k2.a2
    public final void d() {
        f fVar = this.U;
        if (fVar != null) {
            ((h) fVar).e();
        }
    }
}
