package com.oxprobabillity.hardtack;

import android.view.InputDevice;
import android.view.KeyEvent;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y2 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ y2(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        boolean z3;
        long j7;
        switch (this.P) {
            case 0:
                int intValue = ((Number) obj).intValue();
                return ((b8.b0) this.Q).e(Integer.valueOf(intValue), ((a9.h) this.R).get(intValue));
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((b9.f) this.Q).g(((ArrayList) this.R).get(((Number) obj).intValue()));
            case Logger.VERBOSE /* 2 */:
                return ((s4) this.Q).g(((List) this.R).get(((Number) obj).intValue()));
            case Logger.DEBUG /* 3 */:
                return ((s4) this.Q).g(((List) this.R).get(((Number) obj).intValue()));
            case Logger.INFO /* 4 */:
                return ((vc) this.Q).g(((List) this.R).get(((Number) obj).intValue()));
            case 5:
                return ((vc) this.Q).g(((List) this.R).get(((Number) obj).intValue()));
            case 6:
                return ((vc) this.Q).g(((List) this.R).get(((Number) obj).intValue()));
            case 7:
                return ((vc) this.Q).g(((List) this.R).get(((Number) obj).intValue()));
            case 8:
                return ((cm) this.Q).g(((List) this.R).get(((Number) obj).intValue()));
            case j1.d.f4947d /* 9 */:
                KeyEvent keyEvent = ((p3.b) obj).f7569a;
                k2.z0 z0Var = (k2.z0) this.R;
                if (!((h2.j8) this.Q).b()) {
                    z0Var.setValue(Boolean.FALSE);
                }
                return Boolean.FALSE;
            case j1.d.f4948f /* 10 */:
                k2.t0 t0Var = (k2.t0) this.Q;
                Object obj2 = t0Var.f5673b;
                d9.k kVar = (d9.k) this.R;
                synchronized (obj2) {
                    ((ArrayList) t0Var.f5674c).remove(kVar);
                }
                return c8.a0.f1343a;
            case 11:
                KeyEvent keyEvent2 = ((p3.b) obj).f7569a;
                if (((s1.q0) this.Q).a() == s1.f0.Q && keyEvent2.getKeyCode() == 4) {
                    z3 = true;
                    if (p3.c.c(keyEvent2) == 1) {
                        ((d2.v1) this.R).g(null);
                        return Boolean.valueOf(z3);
                    }
                }
                z3 = false;
                return Boolean.valueOf(z3);
            case 12:
                KeyEvent keyEvent3 = ((p3.b) obj).f7569a;
                d3.l lVar = (d3.l) this.Q;
                InputDevice device = keyEvent3.getDevice();
                boolean z10 = false;
                if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEvent3.getSource() == 33554433) && p3.c.c(keyEvent3) == 2 && keyEvent3.getSource() != 257)) {
                    if (s1.m0.m(19, keyEvent3)) {
                        z10 = ((d3.p) lVar).h(5, true);
                    } else if (s1.m0.m(20, keyEvent3)) {
                        z10 = ((d3.p) lVar).h(6, true);
                    } else if (s1.m0.m(21, keyEvent3)) {
                        z10 = ((d3.p) lVar).h(3, true);
                    } else if (s1.m0.m(22, keyEvent3)) {
                        z10 = ((d3.p) lVar).h(4, true);
                    } else if (s1.m0.m(23, keyEvent3)) {
                        y3.e2 e2Var = ((s1.q0) this.R).f8396c;
                        if (e2Var != null) {
                            ((y3.f1) e2Var).b();
                        }
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            default:
                w2.j jVar = (w2.j) obj;
                synchronized (w2.l.f9156c) {
                    j7 = w2.l.e;
                    w2.l.e = 1 + j7;
                }
                return new w2.b(j7, jVar, (r8.c) this.Q, (r8.c) this.R);
        }
    }
}
