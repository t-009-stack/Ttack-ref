package d2;

import com.oxprobabillity.hardtack.cm;
import com.oxprobabillity.hardtack.xk;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 {

    /* renamed from: l, reason: collision with root package name */
    public static final l0.a f2685l = new l0.a(25, new xk(23), new cm(23));

    /* renamed from: a, reason: collision with root package name */
    public boolean f2686a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f2687b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final y0.a0 f2688c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicLong f2689d;
    public f0 e;

    /* renamed from: f, reason: collision with root package name */
    public y0 f2690f;

    /* renamed from: g, reason: collision with root package name */
    public z0 f2691g;

    /* renamed from: h, reason: collision with root package name */
    public b0 f2692h;

    /* renamed from: i, reason: collision with root package name */
    public f0 f2693i;

    /* renamed from: j, reason: collision with root package name */
    public f0 f2694j;

    /* renamed from: k, reason: collision with root package name */
    public final k2.j1 f2695k;

    public h1(long j7) {
        y0.a0 a0Var = y0.o.f9595a;
        this.f2688c = new y0.a0();
        this.f2689d = new AtomicLong(j7);
        y0.a0 a0Var2 = y0.o.f9595a;
        s8.j.d("null cannot be cast to non-null type androidx.collection.LongObjectMap<V of androidx.collection.LongObjectMapKt.emptyLongObjectMap>", a0Var2);
        this.f2695k = k2.s.x(a0Var2);
    }

    public final y0.a0 a() {
        return (y0.a0) this.f2695k.getValue();
    }

    public final boolean b(v3.u uVar, long j7, long j9, y yVar, boolean z3) {
        z0 z0Var = this.f2691g;
        if (z0Var != null) {
            d1 d1Var = z0Var.P;
            long a10 = d1Var.a(uVar, j7);
            long a11 = d1Var.a(uVar, j9);
            d1Var.k(z3);
            return d1Var.n(a10, a11, false, yVar);
        }
        return true;
    }

    public final ArrayList c(v3.u uVar) {
        boolean z3 = this.f2686a;
        ArrayList arrayList = this.f2687b;
        if (!z3) {
            d8.s.V(arrayList, new b8.c0(2, new a9.v(20, uVar)));
            this.f2686a = true;
        }
        return arrayList;
    }

    public final void d(o oVar) {
        long j7 = oVar.f2719a;
        y0.a0 a0Var = this.f2688c;
        if (a0Var.b(j7)) {
            this.f2687b.remove(oVar);
            long j9 = oVar.f2719a;
            a0Var.g(j9);
            f0 f0Var = this.f2694j;
            if (f0Var != null) {
                f0Var.g(Long.valueOf(j9));
            }
        }
    }
}
