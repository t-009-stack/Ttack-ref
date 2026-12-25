package e1;

import c8.a0;
import com.github.luben.zstd.BuildConfig;
import d9.x;
import f3.o0;
import h1.k;
import h2.a3;
import h2.f8;
import h2.g5;
import h2.j8;
import h2.k6;
import h2.m6;
import i2.h;
import k2.s;
import k2.z0;
import org.maplibre.android.log.Logger;
import y2.r;
import y4.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f implements r8.e {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ c8.e R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ f(int i10, o0 o0Var, a3 a3Var, r8.a aVar, s2.d dVar, r rVar, boolean z3) {
        this.Q = rVar;
        this.R = aVar;
        this.S = z3;
        this.U = o0Var;
        this.V = a3Var;
        this.W = dVar;
        this.T = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                g.c((String) this.U, this.S, (c) this.V, (r) this.Q, (r8.f) this.W, (r8.a) this.R, (k2.r) obj, s.G(this.T | 1));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                r rVar = (r) this.Q;
                r8.a aVar = (r8.a) this.R;
                o0 o0Var = (o0) this.U;
                a3 a3Var = (a3) this.V;
                s2.d dVar = (s2.d) this.W;
                ((Integer) obj2).getClass();
                g5.e(s.G(this.T | 1), o0Var, a3Var, (k2.r) obj, aVar, dVar, rVar, this.S);
                break;
            case Logger.VERBOSE /* 2 */:
                ((Integer) obj2).getClass();
                k6.d((r) this.Q, (m6) this.U, this.S, (k) this.V, (s2.d) this.W, (s2.d) this.R, (k2.r) obj, s.G(this.T | 1));
                break;
            case Logger.DEBUG /* 3 */:
                ((Integer) obj2).getClass();
                f8.b((y) this.U, (s2.d) this.V, (j8) this.W, (r) this.Q, this.S, (s2.d) this.R, (k2.r) obj, s.G(this.T | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                h.d((y) this.U, (j8) this.V, (x) this.Q, this.S, (z0) this.W, (s2.d) this.R, (k2.r) obj, s.G(this.T | 1));
                break;
        }
        return a0.f1343a;
    }

    public /* synthetic */ f(String str, boolean z3, c cVar, r rVar, r8.f fVar, r8.a aVar, int i10) {
        this.U = str;
        this.S = z3;
        this.V = cVar;
        this.Q = rVar;
        this.W = fVar;
        this.R = aVar;
        this.T = i10;
    }

    public /* synthetic */ f(r rVar, m6 m6Var, boolean z3, k kVar, s2.d dVar, s2.d dVar2, int i10) {
        this.Q = rVar;
        this.U = m6Var;
        this.S = z3;
        this.V = kVar;
        this.W = dVar;
        this.R = dVar2;
        this.T = i10;
    }

    public /* synthetic */ f(y yVar, j8 j8Var, x xVar, boolean z3, z0 z0Var, s2.d dVar, int i10) {
        this.U = yVar;
        this.V = j8Var;
        this.Q = xVar;
        this.S = z3;
        this.W = z0Var;
        this.R = dVar;
        this.T = i10;
    }

    public /* synthetic */ f(y yVar, s2.d dVar, j8 j8Var, r rVar, boolean z3, s2.d dVar2, int i10) {
        this.U = yVar;
        this.V = dVar;
        this.W = j8Var;
        this.Q = rVar;
        this.S = z3;
        this.R = dVar2;
        this.T = i10;
    }
}
