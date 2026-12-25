package d1;

import com.oxprobabillity.hardtack.cm;
import com.oxprobabillity.hardtack.e5;
import com.oxprobabillity.hardtack.xk;
import f1.k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t1 implements k2 {

    /* renamed from: j, reason: collision with root package name */
    public static final l0.a f2592j = new l0.a(25, new xk(22), new cm(20));

    /* renamed from: a, reason: collision with root package name */
    public final k2.g1 f2593a;

    /* renamed from: f, reason: collision with root package name */
    public float f2597f;

    /* renamed from: b, reason: collision with root package name */
    public final k2.g1 f2594b = new k2.g1(0);

    /* renamed from: c, reason: collision with root package name */
    public final k2.g1 f2595c = new k2.g1(0);

    /* renamed from: d, reason: collision with root package name */
    public final h1.k f2596d = new h1.k();
    public final k2.g1 e = new k2.g1(Integer.MAX_VALUE);

    /* renamed from: g, reason: collision with root package name */
    public final f1.m f2598g = new f1.m(new a8.m(22, this));

    /* renamed from: h, reason: collision with root package name */
    public final k2.f0 f2599h = k2.s.q(new e5(this, 1));

    /* renamed from: i, reason: collision with root package name */
    public final k2.f0 f2600i = k2.s.q(new e5(this, 2));

    public t1(int i10) {
        this.f2593a = new k2.g1(i10);
    }

    @Override // f1.k2
    public final boolean a() {
        return ((Boolean) this.f2600i.getValue()).booleanValue();
    }

    @Override // f1.k2
    public final boolean b() {
        return this.f2598g.b();
    }

    @Override // f1.k2
    public final boolean c() {
        return ((Boolean) this.f2599h.getValue()).booleanValue();
    }

    @Override // f1.k2
    public final Object d(g1 g1Var, r8.e eVar, j8.c cVar) {
        Object d10 = this.f2598g.d(g1Var, eVar, cVar);
        if (d10 == i8.a.P) {
            return d10;
        }
        return c8.a0.f1343a;
    }

    @Override // f1.k2
    public final float e(float f10) {
        return this.f2598g.e(f10);
    }
}
