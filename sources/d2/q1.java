package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q1 implements s1.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f2724a;

    public q1(v1 v1Var) {
        this.f2724a = v1Var;
    }

    @Override // s1.w0
    public final void a() {
        v1 v1Var = this.f2724a;
        v1Var.f2778q.setValue(null);
        v1Var.f2779r.setValue(null);
    }

    @Override // s1.w0
    public final void b() {
        v1 v1Var = this.f2724a;
        v1Var.f2778q.setValue(null);
        v1Var.f2779r.setValue(null);
    }

    @Override // s1.w0
    public final void d(long j7, y yVar) {
        s1.h1 d10;
        v1 v1Var = this.f2724a;
        long a10 = s0.a(v1Var.l(true));
        s1.q0 q0Var = v1Var.f2766d;
        if (q0Var != null && (d10 = q0Var.d()) != null) {
            long e = d10.e(a10);
            v1Var.f2775n = e;
            v1Var.f2779r.setValue(new e3.b(e));
            v1Var.f2777p = 0L;
            v1Var.f2778q.setValue(s1.e0.P);
            v1Var.t(false);
        }
    }

    @Override // s1.w0
    public final void e(long j7) {
        s1.h1 d10;
        m3.a aVar;
        v1 v1Var = this.f2724a;
        v1Var.f2777p = e3.b.f(v1Var.f2777p, j7);
        s1.q0 q0Var = v1Var.f2766d;
        if (q0Var != null && (d10 = q0Var.d()) != null) {
            v1Var.f2779r.setValue(new e3.b(e3.b.f(v1Var.f2775n, v1Var.f2777p)));
            n4.p pVar = v1Var.f2764b;
            e3.b i10 = v1Var.i();
            s8.j.c(i10);
            int v10 = pVar.v(d10.b(i10.f3041a, true));
            long b10 = i4.f0.b(v10, v10);
            if (!i4.o0.b(b10, v1Var.n().f6872b)) {
                s1.q0 q0Var2 = v1Var.f2766d;
                if ((q0Var2 == null || ((Boolean) q0Var2.f8409q.getValue()).booleanValue()) && (aVar = v1Var.f2771j) != null) {
                    aVar.a(9);
                }
                v1Var.f2765c.g(v1.e(v1Var.n().f6871a, b10));
                v1Var.f2783v = new i4.o0(b10);
            }
        }
    }

    @Override // s1.w0
    public final void c() {
    }

    @Override // s1.w0
    public final void onCancel() {
    }
}
