package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class m5 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ m5(int i10, Collection collection, int i11) {
        this.P = i11;
        this.Q = i10;
        this.R = collection;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        r8.c cVar;
        switch (this.P) {
            case 0:
                r8.a aVar = (r8.a) this.R;
                s1.n0 n0Var = (s1.n0) obj;
                s8.j.f("$this$KeyboardActions", n0Var);
                if (aVar != null) {
                    aVar.a();
                } else {
                    n0Var.a(this.Q);
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                q7 q7Var = (q7) this.R;
                o7 o7Var = (o7) obj;
                s8.j.f("old", o7Var);
                o7 a10 = o7.a(o7Var, null, 0L, null, null, null, 0, 767);
                Set set = a10.e;
                long j7 = a10.f1981c;
                boolean z3 = q7Var.f2057c;
                Long l10 = q7Var.f2056b;
                if (z3) {
                    o7 a11 = o7.a(a10, null, q7Var.f2055a, null, null, null, 0, 1019);
                    return o7.a(a11, null, 0L, d8.o.K0(f2.e.T(0, a11.b())), null, null, 0, 1007);
                }
                if (l10 != null && l10.longValue() > 0 && l10.longValue() != j7) {
                    if (l10.longValue() > j7) {
                        set = d8.h0.A(set, Integer.valueOf(a10.b() - 1));
                    }
                    o7 a12 = o7.a(a10, null, l10.longValue(), null, null, null, 0, 1019);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : set) {
                        if (((Number) obj2).intValue() < a12.b()) {
                            arrayList.add(obj2);
                        }
                    }
                    a10 = o7.a(a12, null, 0L, d8.o.K0(arrayList), null, null, 0, 1007);
                }
                o7 o7Var2 = a10;
                int b10 = o7Var2.b();
                int i10 = this.Q;
                if (i10 < b10) {
                    long j9 = q7Var.f2055a;
                    long j10 = o7Var2.f1982d;
                    if (j9 >= Math.min(j10, o7Var2.f1981c - (i10 * j10))) {
                        return o7.a(o7Var2, null, 0L, d8.h0.D(o7Var2.e, Integer.valueOf(i10)), null, null, 0, 1007);
                    }
                }
                return o7Var2;
            case Logger.VERBOSE /* 2 */:
                ArrayList arrayList2 = (ArrayList) this.R;
                f4.a0 a0Var = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var);
                f4.x.c(a0Var, e9.F1("Step {0} of {1}", new Object[]{Integer.valueOf(this.Q + 1), Integer.valueOf(arrayList2.size())}, null, null, 28));
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                n1.m0 m0Var = (n1.m0) obj;
                l1.a aVar2 = ((m1.v) this.R).f6542a;
                w2.f e = w2.q.e();
                if (e != null) {
                    cVar = e.e();
                } else {
                    cVar = null;
                }
                w2.q.k(e, w2.q.h(e), cVar);
                aVar2.getClass();
                int i11 = m0Var.f6762a;
                if (i11 == -1) {
                    i11 = 2;
                }
                for (int i12 = 0; i12 < i11; i12++) {
                    m0Var.a(this.Q + i12);
                }
                return c8.a0.f1343a;
            default:
                return Boolean.valueOf(((List) obj).addAll(this.Q, (Collection) this.R));
        }
    }

    public /* synthetic */ m5(Object obj, int i10, int i11) {
        this.P = i11;
        this.R = obj;
        this.Q = i10;
    }
}
