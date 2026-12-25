package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g3 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.z0 Q;
    public final /* synthetic */ k2.z0 R;

    public /* synthetic */ g3(k2.z0 z0Var, k2.z0 z0Var2, int i10) {
        this.P = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
            default:
                h2 h2Var = h2.f1698a;
                this.Q = z0Var;
                this.R = z0Var2;
                return;
        }
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        k2.z0 z0Var = this.R;
        k2.z0 z0Var2 = this.Q;
        switch (i10) {
            case 0:
                h2 h2Var = h2.f1698a;
                z0Var2.setValue(h2.f());
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                h2 h2Var2 = h2.f1698a;
                String str = (String) z0Var2.getValue();
                s8.j.f("n", str);
                String c10 = a8.e.c(str);
                if (c10.length() != 0 && !c10.equals(h2.f())) {
                    uk.f2252a.getClass();
                    uk.n(c10);
                    a8.j0 j0Var = h2.f1709m;
                    if (j0Var != null) {
                        j0Var.f217f.b(new a8.u(3, j0Var, c10));
                    }
                    a8.j0 j0Var2 = h2.f1709m;
                    if (j0Var2 != null) {
                        h2.d(new a8.s(j0Var2, 7));
                    }
                }
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                z0Var.setValue((Double) z0Var2.getValue());
                return a0Var;
            case Logger.DEBUG /* 3 */:
                hf hfVar = new hf(null, 1023);
                z0Var2.setValue(d8.o.w0((List) z0Var2.getValue(), hfVar));
                z0Var.setValue(hfVar.f1728a);
                return a0Var;
            case Logger.INFO /* 4 */:
                z0Var2.setValue(null);
                List list = (List) z0Var.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!((hf) obj).c()) {
                        arrayList.add(obj);
                    }
                }
                e9.d0(z0Var, arrayList);
                return a0Var;
            default:
                z0Var2.setValue(null);
                List list2 = (List) z0Var.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!((hf) obj2).c()) {
                        arrayList2.add(obj2);
                    }
                }
                e9.d0(z0Var, arrayList2);
                return a0Var;
        }
    }

    public /* synthetic */ g3(k2.z0 z0Var, k2.z0 z0Var2, int i10, boolean z3) {
        this.P = i10;
        this.Q = z0Var;
        this.R = z0Var2;
    }
}
