package y3;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t2 implements androidx.lifecycle.r {
    public final /* synthetic */ i9.d P;
    public final /* synthetic */ k2.e Q;
    public final /* synthetic */ k2.x1 R;
    public final /* synthetic */ a9.l S;
    public final /* synthetic */ View T;

    public t2(i9.d dVar, k2.e eVar, k2.x1 x1Var, a9.l lVar, View view) {
        this.P = dVar;
        this.Q = eVar;
        this.R = x1Var;
        this.S = lVar;
        this.T = view;
    }

    @Override // androidx.lifecycle.r
    public final void g(androidx.lifecycle.t tVar, androidx.lifecycle.n nVar) {
        boolean z3;
        d9.j jVar = null;
        switch (s2.f9786a[nVar.ordinal()]) {
            case BuildConfig.VERSION_CODE /* 1 */:
                d9.z.r(this.P, null, d9.y.S, new b1.g(this.S, this.R, tVar, this, this.T, (h8.c) null, 5), 1);
                return;
            case Logger.VERBOSE /* 2 */:
                k2.e eVar = this.Q;
                if (eVar != null) {
                    k2.t0 t0Var = (k2.t0) eVar.R;
                    synchronized (t0Var.f5673b) {
                        try {
                            synchronized (t0Var.f5673b) {
                                z3 = t0Var.f5672a;
                            }
                            if (!z3) {
                                ArrayList arrayList = (ArrayList) t0Var.f5674c;
                                t0Var.f5674c = (ArrayList) t0Var.f5675d;
                                t0Var.f5675d = arrayList;
                                t0Var.f5672a = true;
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    ((h8.c) arrayList.get(i10)).q(c8.a0.f1343a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                k2.x1 x1Var = this.R;
                synchronized (x1Var.f5696c) {
                    if (x1Var.f5712t) {
                        x1Var.f5712t = false;
                        jVar = x1Var.y();
                    }
                }
                if (jVar != null) {
                    ((d9.k) jVar).q(c8.a0.f1343a);
                    return;
                }
                return;
            case Logger.DEBUG /* 3 */:
                k2.x1 x1Var2 = this.R;
                synchronized (x1Var2.f5696c) {
                    x1Var2.f5712t = true;
                }
                return;
            case Logger.INFO /* 4 */:
                this.R.x();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                throw new RuntimeException();
        }
    }
}
