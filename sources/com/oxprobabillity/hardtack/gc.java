package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class gc implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ gc(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.a
    public final Object a() {
        Object valueOf;
        boolean z3;
        Object obj;
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj2 = this.Q;
        switch (i10) {
            case 0:
                p.k(((ab) obj2).a(), "application/octet-stream");
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                rd rdVar = rd.f2111a;
                rd.t((y7.f) obj2);
                return a0Var;
            default:
                ArrayList arrayList = ((k2.n1) obj2).f5610a;
                y0.h0 h0Var = new y0.h0(arrayList.size());
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    k2.s0 s0Var = (k2.s0) arrayList.get(i11);
                    Object obj3 = s0Var.f5664b;
                    int i12 = s0Var.f5663a;
                    if (obj3 != null) {
                        valueOf = new k2.r0(Integer.valueOf(i12), s0Var.f5664b);
                    } else {
                        valueOf = Integer.valueOf(i12);
                    }
                    int f10 = h0Var.f(valueOf);
                    if (f10 < 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        obj = null;
                    } else {
                        obj = h0Var.f9572c[f10];
                    }
                    if (obj != null) {
                        if (obj instanceof y0.d0) {
                            y0.d0 d0Var = (y0.d0) obj;
                            d0Var.a(s0Var);
                            s0Var = d0Var;
                        } else {
                            Object[] objArr = y0.m0.f9591a;
                            y0.d0 d0Var2 = new y0.d0(2);
                            d0Var2.a(obj);
                            d0Var2.a(s0Var);
                            s0Var = d0Var2;
                        }
                    }
                    if (z3) {
                        int i13 = ~f10;
                        h0Var.f9571b[i13] = valueOf;
                        h0Var.f9572c[i13] = s0Var;
                    } else {
                        h0Var.f9572c[f10] = s0Var;
                    }
                }
                return new m2.a(h0Var);
        }
    }

    public gc(y7.f fVar) {
        this.P = 1;
        rd rdVar = rd.f2111a;
        this.Q = fVar;
    }
}
