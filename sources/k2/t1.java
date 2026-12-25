package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t1 {

    /* renamed from: a, reason: collision with root package name */
    public z f5676a;

    /* renamed from: b, reason: collision with root package name */
    public int f5677b;

    /* renamed from: c, reason: collision with root package name */
    public a f5678c;

    /* renamed from: d, reason: collision with root package name */
    public r8.e f5679d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public y0.c0 f5680f;

    /* renamed from: g, reason: collision with root package name */
    public y0.h0 f5681g;

    public t1(z zVar) {
        this.f5676a = zVar;
    }

    public static boolean a(f0 f0Var, y0.h0 h0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>", f0Var);
        p2 p2Var = f0Var.R;
        if (p2Var == null) {
            p2Var = f.V;
        }
        return !p2Var.a(f0Var.i().f5552f, h0Var.g(f0Var));
    }

    public final boolean b() {
        boolean z3;
        if (this.f5676a != null) {
            a aVar = this.f5678c;
            if (aVar != null) {
                z3 = aVar.a();
            } else {
                z3 = false;
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }

    public final q0 c(Object obj) {
        q0 s10;
        z zVar = this.f5676a;
        if (zVar != null && (s10 = zVar.s(this, obj)) != null) {
            return s10;
        }
        return q0.P;
    }

    public final void d() {
        z zVar = this.f5676a;
        if (zVar != null) {
            zVar.f5721d0 = true;
            zVar.f5726i0.i();
        }
        this.f5676a = null;
        this.f5680f = null;
        this.f5681g = null;
        this.f5679d = null;
    }

    public final void e(boolean z3) {
        int i10;
        int i11 = this.f5677b;
        if (z3) {
            i10 = i11 | 32;
        } else {
            i10 = i11 & (-33);
        }
        this.f5677b = i10;
    }

    public final void f(r8.e eVar) {
        this.f5679d = eVar;
    }
}
