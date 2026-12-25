package b2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;
import s1.q0;
import y3.e2;
import y3.f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ l Q;

    public /* synthetic */ i(l lVar, int i10) {
        this.P = i10;
        this.Q = lVar;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                x3.l.s(this.Q);
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                this.Q.f744k0.h(true);
                return Boolean.TRUE;
            case Logger.VERBOSE /* 2 */:
                this.Q.f744k0.d(true);
                return Boolean.TRUE;
            case Logger.DEBUG /* 3 */:
                this.Q.f744k0.f();
                return Boolean.TRUE;
            case Logger.INFO /* 4 */:
                x3.l.s(this.Q);
                return c8.a0.f1343a;
            case 5:
                this.Q.f744k0.p();
                return Boolean.TRUE;
            case 6:
                l lVar = this.Q;
                s1.v vVar = lVar.f741h0.f8415w;
                vVar.Q.f8410r.c(lVar.f745l0.e);
                return Boolean.TRUE;
            default:
                l lVar2 = this.Q;
                q0 q0Var = lVar2.f741h0;
                d3.v vVar2 = lVar2.f746m0;
                if (!q0Var.b()) {
                    d3.v.a(vVar2);
                } else {
                    e2 e2Var = q0Var.f8396c;
                    if (e2Var != null) {
                        ((f1) e2Var).b();
                    }
                }
                return Boolean.TRUE;
        }
    }
}
