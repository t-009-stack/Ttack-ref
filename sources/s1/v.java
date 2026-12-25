package s1;

import com.github.luben.zstd.BuildConfig;
import k2.t1;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class v implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ q0 Q;

    public /* synthetic */ v(q0 q0Var, int i10) {
        this.P = i10;
        this.Q = q0Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        String str;
        switch (this.P) {
            case 0:
                v3.u uVar = (v3.u) obj;
                h1 d10 = this.Q.d();
                if (d10 != null) {
                    d10.f8325c = uVar;
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.Q.f8409q.setValue(bool);
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                q0 q0Var = this.Q;
                k2.j1 j1Var = q0Var.f8412t;
                n4.v vVar = (n4.v) obj;
                String str2 = vVar.f6871a.Q;
                i4.g gVar = q0Var.f8402j;
                if (gVar != null) {
                    str = gVar.Q;
                } else {
                    str = null;
                }
                if (!s8.j.b(str2, str)) {
                    q0Var.f8403k.setValue(f0.P);
                    if (((Boolean) j1Var.getValue()).booleanValue()) {
                        j1Var.setValue(Boolean.FALSE);
                    } else {
                        q0Var.f8411s.setValue(Boolean.FALSE);
                    }
                }
                long j7 = i4.o0.f4776b;
                q0Var.f(j7);
                q0Var.e(j7);
                q0Var.f8413u.g(vVar);
                t1 t1Var = q0Var.f8395b;
                k2.z zVar = t1Var.f5676a;
                if (zVar != null) {
                    zVar.s(t1Var, null);
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                this.Q.f8410r.c(((n4.i) obj).f6845a);
                return c8.a0.f1343a;
            default:
                return Boolean.valueOf(this.Q.f8410r.c(((n4.i) obj).f6845a));
        }
    }
}
