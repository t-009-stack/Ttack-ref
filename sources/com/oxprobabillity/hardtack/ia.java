package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ia extends j8.i implements r8.e {
    public final /* synthetic */ boolean T;
    public final /* synthetic */ ArrayList U;
    public final /* synthetic */ int V;
    public final /* synthetic */ k2.z0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia(boolean z3, ArrayList arrayList, int i10, k2.z0 z0Var, h8.c cVar) {
        super(2, cVar);
        this.T = z3;
        this.U = arrayList;
        this.V = i10;
        this.W = z0Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        ia iaVar = (ia) m((h8.c) obj2, (d9.x) obj);
        c8.a0 a0Var = c8.a0.f1343a;
        iaVar.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new ia(this.T, this.U, this.V, this.W, cVar);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        k2.z0 z0Var = this.W;
        if (((Boolean) z0Var.getValue()).booleanValue()) {
            z0Var.setValue(Boolean.FALSE);
        } else {
            ka.a(2);
        }
        nm nmVar = nm.f1961a;
        nm.f();
        if (this.T) {
            n9 n9Var = (n9) this.U.get(this.V);
            String str = n9Var.f1946a;
            String str2 = n9Var.f1947b;
            if (str2 == null) {
                str2 = BuildConfig.FLAVOR;
            }
            nm.e(e2.a.j(str, " ", str2), nm.b());
        }
        return c8.a0.f1343a;
    }
}
