package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b1 implements s1.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2643a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2644b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2645c;

    public b1(v1 v1Var, boolean z3) {
        this.f2645c = v1Var;
        this.f2644b = z3;
    }

    @Override // s1.w0
    public final void a() {
        switch (this.f2643a) {
            case 0:
                d1 d1Var = (d1) this.f2645c;
                d1Var.f2673x = true;
                d1Var.o();
                d1Var.f2667r.setValue(null);
                d1Var.f2668s.setValue(null);
                return;
            default:
                v1 v1Var = (v1) this.f2645c;
                v1Var.f2778q.setValue(null);
                v1Var.f2779r.setValue(null);
                v1Var.t(true);
                return;
        }
    }

    @Override // s1.w0
    public final void b() {
        switch (this.f2643a) {
            case 0:
                d1 d1Var = (d1) this.f2645c;
                d1Var.f2673x = true;
                d1Var.o();
                d1Var.f2667r.setValue(null);
                d1Var.f2668s.setValue(null);
                return;
            default:
                v1 v1Var = (v1) this.f2645c;
                v1Var.f2778q.setValue(null);
                v1Var.f2779r.setValue(null);
                v1Var.t(true);
                return;
        }
    }

    @Override // s1.w0
    public final void c() {
        e3.b bVar;
        x f10;
        w wVar;
        v3.u c10;
        s1.e0 e0Var;
        s1.e0 e0Var2;
        s1.h1 d10;
        switch (this.f2643a) {
            case 0:
                d1 d1Var = (d1) this.f2645c;
                boolean z3 = this.f2644b;
                if (z3) {
                    bVar = (e3.b) d1Var.f2665p.getValue();
                } else {
                    bVar = (e3.b) d1Var.f2666q.getValue();
                }
                if (bVar != null && (f10 = d1Var.f()) != null) {
                    if (z3) {
                        wVar = f10.f2793a;
                    } else {
                        wVar = f10.f2794b;
                    }
                    o c11 = d1Var.c(wVar);
                    if (c11 != null && (c10 = c11.c()) != null) {
                        long a10 = c11.a(f10, z3);
                        if ((9223372034707292159L & a10) != 9205357640488583168L) {
                            d1Var.f2668s.setValue(new e3.b(d1Var.j().t(c10, s0.a(a10))));
                            if (z3) {
                                e0Var = s1.e0.Q;
                            } else {
                                e0Var = s1.e0.R;
                            }
                            d1Var.f2667r.setValue(e0Var);
                            d1Var.f2673x = false;
                            d1Var.o();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                v1 v1Var = (v1) this.f2645c;
                boolean z10 = this.f2644b;
                if (z10) {
                    e0Var2 = s1.e0.Q;
                } else {
                    e0Var2 = s1.e0.R;
                }
                v1Var.f2778q.setValue(e0Var2);
                long a11 = s0.a(v1Var.l(z10));
                s1.q0 q0Var = v1Var.f2766d;
                if (q0Var != null && (d10 = q0Var.d()) != null) {
                    long e = d10.e(a11);
                    v1Var.f2775n = e;
                    v1Var.f2779r.setValue(new e3.b(e));
                    v1Var.f2777p = 0L;
                    v1Var.f2780s = -1;
                    s1.q0 q0Var2 = v1Var.f2766d;
                    if (q0Var2 != null) {
                        q0Var2.f8409q.setValue(Boolean.TRUE);
                    }
                    v1Var.t(false);
                    return;
                }
                return;
        }
    }

    @Override // s1.w0
    public final void d(long j7, y yVar) {
        w wVar;
        switch (this.f2643a) {
            case 0:
                d1 d1Var = (d1) this.f2645c;
                if (d1Var.e() != null) {
                    x f10 = d1Var.f();
                    s8.j.c(f10);
                    boolean z3 = this.f2644b;
                    if (z3) {
                        wVar = f10.f2793a;
                    } else {
                        wVar = f10.f2794b;
                    }
                    Object e = d1Var.f2651a.f2688c.e(wVar.f2790c);
                    if (e != null) {
                        o oVar = (o) e;
                        v3.u c10 = oVar.c();
                        if (c10 != null) {
                            long a10 = oVar.a(f10, z3);
                            if ((9223372034707292159L & a10) != 9205357640488583168L) {
                                d1Var.f2663n.setValue(new e3.b(d1Var.j().t(c10, s0.a(a10))));
                                d1Var.f2664o.setValue(new e3.b(0L));
                                return;
                            }
                            return;
                        }
                        i1.b.d("Current selectable should have layout coordinates.");
                        throw new RuntimeException();
                    }
                    i1.b.d("SelectionRegistrar should contain the current selection's selectableIds");
                    throw new RuntimeException();
                }
                return;
            default:
                return;
        }
    }

    @Override // s1.w0
    public final void e(long j7) {
        switch (this.f2643a) {
            case 0:
                d1 d1Var = (d1) this.f2645c;
                k2.j1 j1Var = d1Var.f2663n;
                k2.j1 j1Var2 = d1Var.f2664o;
                if (d1Var.e() != null) {
                    j1Var2.setValue(new e3.b(e3.b.f(((e3.b) j1Var2.getValue()).f3041a, j7)));
                    long f10 = e3.b.f(((e3.b) j1Var.getValue()).f3041a, ((e3.b) j1Var2.getValue()).f3041a);
                    if (d1Var.n(f10, ((e3.b) j1Var.getValue()).f3041a, this.f2644b, z.f2806g)) {
                        j1Var.setValue(new e3.b(f10));
                        j1Var2.setValue(new e3.b(0L));
                        return;
                    }
                    return;
                }
                return;
            default:
                v1 v1Var = (v1) this.f2645c;
                long f11 = e3.b.f(v1Var.f2777p, j7);
                v1Var.f2777p = f11;
                v1Var.f2779r.setValue(new e3.b(e3.b.f(v1Var.f2775n, f11)));
                n4.v n9 = v1Var.n();
                e3.b i10 = v1Var.i();
                s8.j.c(i10);
                v1.c(v1Var, n9, i10.f3041a, false, this.f2644b, z.f2806g, true);
                v1Var.t(false);
                return;
        }
    }

    @Override // s1.w0
    public final void onCancel() {
        switch (this.f2643a) {
            case 0:
                d1 d1Var = (d1) this.f2645c;
                d1Var.f2673x = true;
                d1Var.o();
                d1Var.f2667r.setValue(null);
                d1Var.f2668s.setValue(null);
                return;
            default:
                return;
        }
    }

    public b1(boolean z3, d1 d1Var) {
        this.f2644b = z3;
        this.f2645c = d1Var;
    }

    private final void f() {
    }

    private final void g(long j7, y yVar) {
    }
}
