package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a8 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public final /* synthetic */ long U;
    public /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(long j7, h8.c cVar) {
        super(2, cVar);
        this.T = 2;
        this.U = j7;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                a8 a8Var = (a8) m((h8.c) obj2, (d9.x) obj);
                c8.a0 a0Var = c8.a0.f1343a;
                a8Var.o(a0Var);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                a8 a8Var2 = (a8) m((h8.c) obj2, (d9.x) obj);
                c8.a0 a0Var2 = c8.a0.f1343a;
                a8Var2.o(a0Var2);
                return a0Var2;
            default:
                a8 a8Var3 = (a8) m((h8.c) obj2, (f1.o2) obj);
                c8.a0 a0Var3 = c8.a0.f1343a;
                a8Var3.o(a0Var3);
                return a0Var3;
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new a8((o7) this.V, this.U, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new a8((String) this.V, this.U, cVar, 1);
            default:
                a8 a8Var = new a8(this.U, cVar);
                a8Var.V = obj;
                return a8Var;
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        long j7 = this.U;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                b8 b8Var = b8.f1465a;
                String str = ((o7) this.V).f1979a.f1994a;
                List<o7> k10 = b8.k();
                ArrayList arrayList = new ArrayList(d8.p.T(k10, 10));
                for (o7 o7Var : k10) {
                    if (s8.j.b(o7Var.f1979a.f1994a, str)) {
                        o7Var = o7.a(o7Var, null, this.U, null, null, null, 0, 1019);
                    }
                    arrayList.add(o7Var);
                }
                b8.w(arrayList);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                k2.j1 j1Var = uf.f2235a;
                qf d10 = uf.d();
                if (d10 != null) {
                    if (s8.j.b(d10.f2063a, (String) this.V) && d10.f2066d == null) {
                        uf.h(qf.a(d10, j7, null, 13));
                    }
                }
                return a0Var;
            default:
                i8.a aVar3 = i8.a.P;
                za.b.H(obj);
                f1.q2 q2Var = ((f1.o2) this.V).f3426a;
                q2Var.c(q2Var.f3443k, j7, 1);
                return a0Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a8(Object obj, long j7, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = obj;
        this.U = j7;
    }
}
