package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class zn implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.z0 Q;

    public /* synthetic */ zn(k2.z0 z0Var, int i10) {
        this.P = i10;
        this.Q = z0Var;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.setValue(Boolean.TRUE);
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                this.Q.setValue(Boolean.FALSE);
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                k2.z0 z0Var = this.Q;
                z0Var.setValue(Boolean.valueOf(!((Boolean) z0Var.getValue()).booleanValue()));
                if (((Boolean) z0Var.getValue()).booleanValue()) {
                    ka.a(0);
                } else {
                    ka.a(2);
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                this.Q.setValue(Boolean.valueOf(!((Boolean) r1.getValue()).booleanValue()));
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                return (v3.u) this.Q.getValue();
            case 5:
                return new l1.i((r8.c) this.Q.getValue());
            case 6:
                return new m1.g((r8.c) this.Q.getValue());
            case 7:
                return (n1.a0) ((r8.a) this.Q.getValue()).a();
            case 8:
                k2.z0 z0Var2 = this.Q;
                if (z0Var2 != null) {
                    return (List) z0Var2.getValue();
                }
                return null;
            case j1.d.f4947d /* 9 */:
                Boolean bool = (Boolean) this.Q.getValue();
                bool.booleanValue();
                return bool;
            case j1.d.f4948f /* 10 */:
                v3.u uVar = (v3.u) this.Q.getValue();
                if (uVar != null) {
                    return uVar;
                }
                i1.b.d("Required value was null.");
                throw new RuntimeException();
            case 11:
                v3.u uVar2 = (v3.u) this.Q.getValue();
                if (uVar2 != null) {
                    return uVar2;
                }
                i1.b.d("Required value was null.");
                throw new RuntimeException();
            default:
                v3.u uVar3 = (v3.u) this.Q.getValue();
                if (uVar3 != null) {
                    return uVar3;
                }
                i1.b.d("Required value was null.");
                throw new RuntimeException();
        }
    }
}
