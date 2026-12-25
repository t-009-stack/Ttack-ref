package d2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final long f2719a;

    /* renamed from: b, reason: collision with root package name */
    public final c2.j f2720b;

    /* renamed from: c, reason: collision with root package name */
    public final c2.j f2721c;
    public i4.l0 e;

    /* renamed from: d, reason: collision with root package name */
    public final o f2722d = this;

    /* renamed from: f, reason: collision with root package name */
    public int f2723f = -1;

    public o(long j7, c2.j jVar, c2.j jVar2) {
        this.f2719a = j7;
        this.f2720b = jVar;
        this.f2721c = jVar2;
    }

    public final long a(x xVar, boolean z3) {
        i4.l0 l0Var;
        int i10;
        w wVar = xVar.f2794b;
        w wVar2 = xVar.f2793a;
        long j7 = this.f2719a;
        if (!z3 || wVar2.f2790c == j7) {
            if ((!z3 && wVar.f2790c != j7) || c() == null || (l0Var = (i4.l0) this.f2721c.a()) == null) {
                return 9205357640488583168L;
            }
            if (z3) {
                i10 = wVar2.f2789b;
            } else {
                i10 = wVar.f2789b;
            }
            return f1.t(l0Var, f2.e.l(i10, 0, b(l0Var)), z3, xVar.f2795c);
        }
        return 9205357640488583168L;
    }

    public final int b(i4.l0 l0Var) {
        int i10;
        int i11;
        synchronized (this.f2722d) {
            try {
                if (this.e != l0Var) {
                    if (l0Var.d()) {
                        i4.p pVar = l0Var.f4762b;
                        if (!pVar.f4781c) {
                            i11 = pVar.e((int) (l0Var.f4763c & 4294967295L));
                            int i12 = l0Var.f4762b.f4783f - 1;
                            if (i11 > i12) {
                                i11 = i12;
                            }
                            while (i11 >= 0 && l0Var.f4762b.f(i11) >= ((int) (l0Var.f4763c & 4294967295L))) {
                                i11--;
                            }
                            if (i11 < 0) {
                                i11 = 0;
                            }
                            this.f2723f = l0Var.f4762b.c(i11, true);
                            this.e = l0Var;
                        }
                    }
                    i11 = l0Var.f4762b.f4783f - 1;
                    this.f2723f = l0Var.f4762b.c(i11, true);
                    this.e = l0Var;
                }
                i10 = this.f2723f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i10;
    }

    public final v3.u c() {
        v3.u uVar = (v3.u) this.f2720b.a();
        if (uVar != null && uVar.F()) {
            return uVar;
        }
        return null;
    }

    public final i4.g d() {
        i4.l0 l0Var = (i4.l0) this.f2721c.a();
        if (l0Var == null) {
            return new i4.g(BuildConfig.FLAVOR);
        }
        return l0Var.f4761a.f4750a;
    }
}
