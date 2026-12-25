package z;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import f0.b2;
import f0.c2;
import f0.e2;
import f0.t1;
import f0.u1;
import f0.u2;
import f0.x2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e1 extends p1 {

    /* renamed from: w, reason: collision with root package name */
    public static final c1 f10445w = new Object();

    /* renamed from: x, reason: collision with root package name */
    public static final h0.e f10446x = f2.g.N();

    /* renamed from: p, reason: collision with root package name */
    public d1 f10447p;

    /* renamed from: q, reason: collision with root package name */
    public Executor f10448q;

    /* renamed from: r, reason: collision with root package name */
    public b2 f10449r;

    /* renamed from: s, reason: collision with root package name */
    public f0.h1 f10450s;

    /* renamed from: t, reason: collision with root package name */
    public n0.k f10451t;

    /* renamed from: u, reason: collision with root package name */
    public n1 f10452u;

    /* renamed from: v, reason: collision with root package name */
    public c2 f10453v;

    public final void C() {
        c2 c2Var = this.f10453v;
        if (c2Var != null) {
            c2Var.b();
            this.f10453v = null;
        }
        f0.h1 h1Var = this.f10450s;
        if (h1Var != null) {
            h1Var.a();
            this.f10450s = null;
        }
        n0.k kVar = this.f10451t;
        if (kVar != null) {
            kVar.b();
            this.f10451t = null;
        }
        n1 n1Var = this.f10452u;
        if (n1Var != null) {
            synchronized (n1Var.f10501a) {
                n1Var.f10512m = null;
                n1Var.f10513n = null;
            }
        }
        this.f10452u = null;
    }

    public final void D(d1 d1Var) {
        f2.a.e();
        Size size = null;
        if (d1Var == null) {
            this.f10447p = null;
            this.f10522c = 2;
            p();
            return;
        }
        this.f10447p = d1Var;
        this.f10448q = f10446x;
        f0.l lVar = this.f10526h;
        if (lVar != null) {
            size = lVar.f3225a;
        }
        if (size != null) {
            E((u1) this.f10525g, lVar);
            o();
        }
        this.f10522c = 1;
        p();
    }

    public final void E(u1 u1Var, f0.l lVar) {
        boolean z3;
        boolean z10;
        f2.a.e();
        f0.c0 c10 = c();
        Objects.requireNonNull(c10);
        C();
        if (this.f10451t == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        Rect rect = null;
        f2.c.m(null, z3);
        Matrix matrix = this.f10529k;
        boolean l10 = c10.l();
        Size size = lVar.f3225a;
        Rect rect2 = this.f10528j;
        if (rect2 == null) {
            if (size != null) {
                rect = new Rect(0, 0, size.getWidth(), size.getHeight());
            }
            rect2 = rect;
        }
        Objects.requireNonNull(rect2);
        int h6 = h(c10, m(c10));
        f0.e1 e1Var = (f0.e1) this.f10525g;
        f0.g gVar = f0.e1.f3155l;
        int intValue = ((Integer) e1Var.i(gVar, -1)).intValue();
        if (c10.l() && m(c10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        n0.k kVar = new n0.k(1, 34, lVar, matrix, l10, rect2, h6, intValue, z10);
        this.f10451t = kVar;
        t0.c cVar = new t0.c(8, this);
        f2.a.e();
        kVar.a();
        kVar.f6704m.add(cVar);
        n1 c11 = this.f10451t.c(c10, true);
        this.f10452u = c11;
        this.f10450s = c11.f10510k;
        if (this.f10447p != null) {
            f0.c0 c12 = c();
            n0.k kVar2 = this.f10451t;
            if (c12 != null && kVar2 != null) {
                f2.a.I(new n0.i(kVar2, h(c12, m(c12)), ((Integer) ((f0.e1) this.f10525g).i(gVar, -1)).intValue()));
            }
            d1 d1Var = this.f10447p;
            d1Var.getClass();
            n1 n1Var = this.f10452u;
            n1Var.getClass();
            this.f10448q.execute(new u0.s(5, d1Var, n1Var));
        }
        b2 d10 = b2.d(u1Var, lVar.f3225a);
        f0.q0 q0Var = d10.f3126b;
        d10.f3131h = lVar.f3228d;
        a(d10, lVar);
        int w10 = u1Var.w();
        if (w10 != 0) {
            q0Var.getClass();
            if (w10 != 0) {
                ((f0.o1) q0Var.S).t(u2.E, Integer.valueOf(w10));
            }
        }
        f0.t0 t0Var = lVar.f3229f;
        if (t0Var != null) {
            q0Var.e(t0Var);
        }
        if (this.f10447p != null) {
            d10.b(this.f10450s, lVar.f3227c, ((Integer) ((f0.e1) this.f10525g).i(f0.e1.f3156m, -1)).intValue());
        }
        c2 c2Var = this.f10453v;
        if (c2Var != null) {
            c2Var.b();
        }
        c2 c2Var2 = new c2(new e2(3, this));
        this.f10453v = c2Var2;
        d10.f3129f = c2Var2;
        this.f10449r = d10;
        Object[] objArr = {d10.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        B(Collections.unmodifiableList(arrayList));
    }

    @Override // z.p1
    public final u2 f(boolean z3, x2 x2Var) {
        f10445w.getClass();
        u1 u1Var = c1.f10439a;
        f0.t0 a10 = x2Var.a(u1Var.n(), 1);
        if (z3) {
            a10 = f0.t0.s(a10, u1Var);
        }
        if (a10 == null) {
            return null;
        }
        return new u1(t1.g(l(a10).f7831b));
    }

    @Override // z.p1
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // z.p1
    public final r.a l(f0.t0 t0Var) {
        return new r.a(f0.o1.p(t0Var), 6);
    }

    @Override // z.p1
    public final u2 s(f0.a0 a0Var, r.a aVar) {
        ((f0.o1) aVar.a()).t(f0.d1.f3140g, 34);
        return aVar.d();
    }

    public final String toString() {
        return "Preview:".concat(g());
    }

    @Override // z.p1
    public final f0.l v(f0.t0 t0Var) {
        this.f10449r.a(t0Var);
        Object[] objArr = {this.f10449r.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        B(Collections.unmodifiableList(arrayList));
        f0.k b10 = this.f10526h.b();
        b10.f3217f = t0Var;
        return b10.a();
    }

    @Override // z.p1
    public final f0.l w(f0.l lVar, f0.l lVar2) {
        f2.c.q("Preview", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + lVar + ", secondaryStreamSpec " + lVar2);
        E((u1) this.f10525g, lVar);
        return lVar;
    }

    @Override // z.p1
    public final void x() {
        C();
    }

    @Override // z.p1
    public final void z(Rect rect) {
        this.f10528j = rect;
        f0.c0 c10 = c();
        n0.k kVar = this.f10451t;
        if (c10 != null && kVar != null) {
            f2.a.I(new n0.i(kVar, h(c10, m(c10)), ((Integer) ((f0.e1) this.f10525g).i(f0.e1.f3155l, -1)).intValue()));
        }
    }
}
