package s;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ b0 Q;
    public final /* synthetic */ ArrayList R;

    public /* synthetic */ q(b0 b0Var, ArrayList arrayList, int i10) {
        this.P = i10;
        this.Q = b0Var;
        this.R = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a8.u0 u0Var;
        switch (this.P) {
            case 0:
                b0 b0Var = this.Q;
                ArrayList arrayList = this.R;
                l lVar = b0Var.V;
                try {
                    b0Var.J(arrayList);
                    return;
                } finally {
                    lVar.i();
                }
            default:
                b0 b0Var2 = this.Q;
                ArrayList arrayList2 = this.R;
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                boolean z3 = false;
                boolean z10 = false;
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    b bVar = (b) obj;
                    if (b0Var2.P.n(bVar.f8051a)) {
                        ((LinkedHashMap) b0Var2.P.R).remove(bVar.f8051a);
                        arrayList3.add(bVar.f8051a);
                        if (bVar.f8052b == z.e1.class) {
                            z10 = true;
                        }
                    }
                }
                if (!arrayList3.isEmpty()) {
                    b0Var2.w("Use cases [" + TextUtils.join(", ", arrayList3) + "] now DETACHED for camera", null);
                    if (z10) {
                        b0Var2.V.f8184h.getClass();
                    }
                    b0Var2.s();
                    if (b0Var2.P.k().isEmpty()) {
                        l lVar2 = b0Var2.V;
                        p1 p1Var = lVar2.f8189m;
                        boolean z11 = p1Var.f8228d;
                        p1Var.f8228d = false;
                        lVar2.n(false);
                    } else {
                        b0Var2.O();
                        b0Var2.N();
                    }
                    if (b0Var2.P.j().isEmpty()) {
                        b0Var2.V.i();
                        b0Var2.F();
                        b0Var2.V.m(false);
                        b0Var2.f8057a0 = b0Var2.C();
                        b0Var2.w("Closing camera.", null);
                        switch (y.h(b0Var2.A0)) {
                            case Logger.DEBUG /* 3 */:
                            case Logger.INFO /* 4 */:
                                if (b0Var2.Y == null) {
                                    z3 = true;
                                }
                                f2.c.m(null, z3);
                                b0Var2.G(3);
                                return;
                            case 5:
                            default:
                                b0Var2.w("close() ignored due to being in state: ".concat(y.i(b0Var2.A0)), null);
                                return;
                            case 6:
                            case 7:
                            case 8:
                                if (b0Var2.W.a() || ((u0Var = (a8.u0) b0Var2.f8081z0.Q) != null && !((AtomicBoolean) u0Var.Q).get())) {
                                    z3 = true;
                                }
                                b0Var2.f8081z0.r();
                                b0Var2.G(6);
                                if (z3) {
                                    f2.c.m(null, b0Var2.f8061e0.isEmpty());
                                    b0Var2.u();
                                    return;
                                }
                                return;
                            case j1.d.f4947d /* 9 */:
                            case j1.d.f4948f /* 10 */:
                                b0Var2.G(6);
                                b0Var2.t();
                                return;
                        }
                    }
                    b0Var2.M();
                    b0Var2.F();
                    if (b0Var2.A0 == 10) {
                        b0Var2.E();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
