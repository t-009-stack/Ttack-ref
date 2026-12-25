package g1;

import c8.a0;
import f1.v1;
import java.util.concurrent.CancellationException;
import k2.j1;
import s8.r;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ r R;
    public final /* synthetic */ v1 S;
    public final /* synthetic */ r8.c T;

    public /* synthetic */ g(float f10, r rVar, v1 v1Var, r8.c cVar, int i10) {
        this.P = i10;
        this.Q = f10;
        this.R = rVar;
        this.S = v1Var;
        this.T = cVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        float f10;
        switch (this.P) {
            case 0:
                b1.l lVar = (b1.l) obj;
                j1 j1Var = lVar.e;
                float abs = Math.abs(((Number) j1Var.getValue()).floatValue());
                float f11 = this.Q;
                float abs2 = Math.abs(f11);
                r rVar = this.R;
                v1 v1Var = this.S;
                r8.c cVar = this.T;
                if (abs >= abs2) {
                    float d10 = j.d(((Number) j1Var.getValue()).floatValue(), f11);
                    j.c(lVar, v1Var, cVar, d10 - rVar.P);
                    lVar.a();
                    rVar.P = d10;
                } else {
                    j.c(lVar, v1Var, cVar, ((Number) j1Var.getValue()).floatValue() - rVar.P);
                    rVar.P = ((Number) j1Var.getValue()).floatValue();
                }
                return a0.f1343a;
            default:
                v1 v1Var2 = this.S;
                b1.l lVar2 = (b1.l) obj;
                float d11 = j.d(((Number) lVar2.e.getValue()).floatValue(), this.Q);
                r rVar2 = this.R;
                float f12 = d11 - rVar2.P;
                try {
                    f10 = v1Var2.a(f12);
                } catch (CancellationException unused) {
                    lVar2.a();
                    f10 = 0.0f;
                }
                this.T.g(Float.valueOf(f10));
                if (Math.abs(f12 - f10) > 0.5f || d11 != ((Number) lVar2.e.getValue()).floatValue()) {
                    lVar2.a();
                }
                rVar2.P += f10;
                return a0.f1343a;
        }
    }
}
