package j1;

import android.graphics.Path;
import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f2 {

    /* renamed from: w, reason: collision with root package name */
    public static final WeakHashMap f4969w = new WeakHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final b f4970a;

    /* renamed from: b, reason: collision with root package name */
    public final b f4971b;

    /* renamed from: c, reason: collision with root package name */
    public final b f4972c;

    /* renamed from: d, reason: collision with root package name */
    public final b f4973d;
    public final b e;

    /* renamed from: f, reason: collision with root package name */
    public final b f4974f;

    /* renamed from: g, reason: collision with root package name */
    public final b f4975g;

    /* renamed from: h, reason: collision with root package name */
    public final b f4976h;

    /* renamed from: i, reason: collision with root package name */
    public final b f4977i;

    /* renamed from: j, reason: collision with root package name */
    public final d2 f4978j;

    /* renamed from: k, reason: collision with root package name */
    public final k2.j1 f4979k;

    /* renamed from: l, reason: collision with root package name */
    public final y1 f4980l;

    /* renamed from: m, reason: collision with root package name */
    public final d2 f4981m;

    /* renamed from: n, reason: collision with root package name */
    public final d2 f4982n;

    /* renamed from: o, reason: collision with root package name */
    public final d2 f4983o;

    /* renamed from: p, reason: collision with root package name */
    public final d2 f4984p;

    /* renamed from: q, reason: collision with root package name */
    public final d2 f4985q;

    /* renamed from: r, reason: collision with root package name */
    public final d2 f4986r;

    /* renamed from: s, reason: collision with root package name */
    public final d2 f4987s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f4988t;

    /* renamed from: u, reason: collision with root package name */
    public int f4989u;

    /* renamed from: v, reason: collision with root package name */
    public final t0 f4990v;

    public f2(View view) {
        View view2;
        Object obj;
        Boolean bool;
        b c10 = u.c(4, "captionBar");
        this.f4970a = c10;
        b c11 = u.c(128, "displayCutout");
        this.f4971b = c11;
        b c12 = u.c(8, "ime");
        this.f4972c = c12;
        b c13 = u.c(32, "mandatorySystemGestures");
        this.f4973d = c13;
        b c14 = u.c(2, "navigationBars");
        this.e = c14;
        b c15 = u.c(1, "statusBars");
        this.f4974f = c15;
        b c16 = u.c(519, "systemBars");
        this.f4975g = c16;
        b c17 = u.c(16, "systemGestures");
        this.f4976h = c17;
        b c18 = u.c(64, "tappableElement");
        this.f4977i = c18;
        d2 d2Var = new d2(new w0(0, 0, 0, 0), "waterfall");
        this.f4978j = d2Var;
        this.f4979k = k2.s.x(null);
        this.f4980l = new y1(new y1(c16, c12), c11);
        new y1(new y1(new y1(c18, c13), c17), d2Var);
        this.f4981m = u.d(4, "captionBarIgnoringVisibility");
        this.f4982n = u.d(2, "navigationBarsIgnoringVisibility");
        this.f4983o = u.d(1, "statusBarsIgnoringVisibility");
        this.f4984p = u.d(519, "systemBarsIgnoringVisibility");
        this.f4985q = u.d(64, "tappableElementIgnoringVisibility");
        this.f4986r = new d2(new w0(0, 0, 0, 0), "imeAnimationTarget");
        this.f4987s = new d2(new w0(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        if (view2 != null) {
            obj = view2.getTag(2131296341);
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        this.f4988t = bool != null ? bool.booleanValue() : false;
        this.f4990v = new t0(this);
        WeakHashMap weakHashMap = l5.w.f6235a;
        l5.y0 a10 = l5.s.a(view);
        if (a10 != null) {
            l5.u0 u0Var = a10.f6240a;
            c10.f(u0Var.q(4));
            c11.f(u0Var.q(128));
            c12.f(u0Var.q(8));
            c13.f(u0Var.q(32));
            c14.f(u0Var.q(2));
            c15.f(u0Var.q(1));
            c16.f(u0Var.q(519));
            c17.f(u0Var.q(16));
            c18.f(u0Var.q(64));
        }
    }

    public static void b(f2 f2Var, l5.y0 y0Var) {
        e5.b bVar;
        Path path;
        boolean z3 = false;
        f2Var.f4970a.g(y0Var, 0);
        f2Var.f4972c.g(y0Var, 0);
        f2Var.f4971b.g(y0Var, 0);
        f2Var.e.g(y0Var, 0);
        f2Var.f4974f.g(y0Var, 0);
        f2Var.f4975g.g(y0Var, 0);
        f2Var.f4976h.g(y0Var, 0);
        f2Var.f4977i.g(y0Var, 0);
        f2Var.f4973d.g(y0Var, 0);
        f2Var.f4981m.f(d.H(y0Var.f6240a.h(4)));
        f2Var.f4982n.f(d.H(y0Var.f6240a.h(2)));
        f2Var.f4983o.f(d.H(y0Var.f6240a.h(1)));
        f2Var.f4984p.f(d.H(y0Var.f6240a.h(519)));
        f2Var.f4985q.f(d.H(y0Var.f6240a.h(64)));
        l5.d f10 = y0Var.f6240a.f();
        d2 d2Var = f2Var.f4978j;
        if (f10 != null) {
            bVar = f10.a();
        } else {
            bVar = e5.b.e;
        }
        d2Var.f(d.H(bVar));
        f3.i iVar = null;
        if (f10 != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                path = b5.c.a(f10.f6191a);
            } else {
                path = null;
            }
            if (path != null) {
                iVar = new f3.i(path);
            }
        }
        f2Var.f4979k.setValue(iVar);
        synchronized (w2.l.f9156c) {
            y0.i0 i0Var = w2.l.f9162j.f9128h;
            if (i0Var != null) {
                if (i0Var.h()) {
                    z3 = true;
                }
            }
        }
        if (z3) {
            w2.l.a();
        }
    }

    public final void a(View view) {
        if (this.f4989u == 0) {
            WeakHashMap weakHashMap = l5.w.f6235a;
            t0 t0Var = this.f4990v;
            l5.r.f(view, t0Var);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(t0Var);
            l5.w.c(view, t0Var);
        }
        this.f4989u++;
    }
}
