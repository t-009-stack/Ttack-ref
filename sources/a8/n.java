package a8;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.p8;
import java.util.List;
import n1.i1;
import x3.a2;
import x3.z1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class n implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ a9.l Q;

    public /* synthetic */ n(a9.l lVar, int i10) {
        this.P = i10;
        this.Q = lVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                int intValue = ((Integer) obj).intValue();
                long j7 = 0;
                for (int i10 = 0; i10 < 5; i10++) {
                    j7 = (j7 << 8) | (((byte[]) this.Q.Q)[(5 * intValue) + i10] & 255);
                }
                return a9.n.k0(5, String.valueOf(j7 % 100000));
            case BuildConfig.VERSION_CODE /* 1 */:
                p8 p8Var = (p8) obj;
                s8.j.f("it", p8Var);
                return p8.a(p8Var, (String) this.Q.Q, null, null, 27);
            default:
                a2 a2Var = (a2) obj;
                s8.j.d("null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", a2Var);
                n1.o0 o0Var = ((i1) a2Var).f6748d0;
                a9.l lVar = this.Q;
                List list = (List) lVar.Q;
                if (list != null) {
                    list.add(o0Var);
                } else {
                    list = z.c.L(o0Var);
                }
                lVar.Q = list;
                return z1.Q;
        }
    }
}
