package v3;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends l5.a0 implements Runnable, l5.g, View.OnAttachStateChangeListener {
    public boolean R;
    public int S;
    public l5.y0 T;
    public final y0.h0 U;
    public final k2.g1 V;
    public final y0.d0 W;
    public final w2.p X;

    public o() {
        super(1);
        y0.h0 h0Var = new y0.h0(9);
        t1.f9063a.getClass();
        h0Var.m(s1.f9055b, new w1("caption bar"));
        h0Var.m(s1.f9056c, new w1("display cutout"));
        h0Var.m(s1.f9057d, new w1("ime"));
        h0Var.m(s1.e, new w1("mandatory system gestures"));
        h0Var.m(s1.f9058f, new w1("navigation bars"));
        h0Var.m(s1.f9059g, new w1("status bars"));
        h0Var.m(s1.f9060h, new w1("system gestures"));
        h0Var.m(s1.f9061i, new w1("tappable element"));
        h0Var.m(s1.f9062j, new w1("waterfall"));
        this.U = h0Var;
        this.V = new k2.g1(0);
        this.W = new y0.d0(4);
        this.X = new w2.p();
    }

    @Override // l5.a0
    public final void b(l5.h0 h0Var) {
        boolean z3 = false;
        this.R = false;
        int d10 = h0Var.f6203a.d();
        this.S &= ~d10;
        this.T = null;
        t1 t1Var = (t1) v1.f9070a.b(d10);
        if (t1Var != null) {
            Object g5 = this.U.g(t1Var);
            s8.j.c(g5);
            w1 w1Var = (w1) g5;
            w1Var.f9076c.i(0.0f);
            w1Var.e.i(1.0f);
            w1Var.f9077d.i(0L);
            w1Var.f9076c.i(0.0f);
            w1Var.f9075b.setValue(Boolean.FALSE);
            w1Var.f9082j = -1L;
            w1Var.f9083k = -1L;
            k2.g1 g1Var = this.V;
            g1Var.i(g1Var.h() + 1);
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
    }

    @Override // l5.a0
    public final void c(l5.h0 h0Var) {
        this.R = true;
    }

    @Override // l5.a0
    public final l5.y0 d(l5.y0 y0Var, List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            l5.h0 h0Var = (l5.h0) list.get(i10);
            t1 t1Var = (t1) v1.f9070a.b(h0Var.f6203a.d());
            if (t1Var != null) {
                Object g5 = this.U.g(t1Var);
                s8.j.c(g5);
                w1 w1Var = (w1) g5;
                if (((Boolean) w1Var.f9075b.getValue()).booleanValue()) {
                    l5.g0 g0Var = h0Var.f6203a;
                    w1Var.f9076c.i(g0Var.c());
                    w1Var.e.i(g0Var.a());
                    w1Var.f9077d.i(g0Var.b());
                }
            }
        }
        g(y0Var);
        return y0Var;
    }

    @Override // l5.a0
    public final l0.a e(l5.h0 h0Var, l0.a aVar) {
        l5.y0 y0Var = this.T;
        boolean z3 = false;
        this.R = false;
        this.T = null;
        if (h0Var.f6203a.b() > 0 && y0Var != null) {
            int d10 = h0Var.f6203a.d();
            this.S |= d10;
            t1 t1Var = (t1) v1.f9070a.b(d10);
            if (t1Var != null) {
                Object g5 = this.U.g(t1Var);
                s8.j.c(g5);
                w1 w1Var = (w1) g5;
                e5.b g10 = y0Var.f6240a.g(d10);
                long j7 = (g10.f3067a << 48) | (g10.f3068b << 32) | (g10.f3069c << 16) | g10.f3070d;
                long j9 = w1Var.f9080h;
                if (!x.g(j7, j9)) {
                    w1Var.f9082j = j9;
                    w1Var.f9083k = j7;
                    w1Var.f9075b.setValue(Boolean.TRUE);
                    l5.g0 g0Var = h0Var.f6203a;
                    w1Var.f9076c.i(g0Var.c());
                    w1Var.e.i(g0Var.a());
                    w1Var.f9077d.i(g0Var.b());
                    k2.g1 g1Var = this.V;
                    g1Var.i(g1Var.h() + 1);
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
                        return aVar;
                    }
                }
            }
        }
        return aVar;
    }

    public final void g(l5.y0 y0Var) {
        char c10;
        char c11;
        boolean z3;
        char c12;
        boolean z10;
        boolean z11;
        long j7;
        boolean z12;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        long[] jArr2;
        int[] iArr2;
        Object[] objArr2;
        long j9;
        int i10;
        y0.w wVar = v1.f9070a;
        int[] iArr3 = wVar.f9585b;
        Object[] objArr3 = wVar.f9586c;
        long[] jArr3 = wVar.f9584a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i11 = 0;
            z10 = false;
            z11 = false;
            c10 = 16;
            c11 = ' ';
            while (true) {
                long j10 = jArr3[i11];
                z3 = true;
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8;
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    int i14 = 0;
                    c12 = '0';
                    while (i14 < i13) {
                        if ((j10 & 255) < 128) {
                            int i15 = (i11 << 3) + i14;
                            int i16 = iArr3[i15];
                            t1 t1Var = (t1) objArr3[i15];
                            e5.b g5 = y0Var.f6240a.g(i16);
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            long j11 = (g5.f3067a << 48) | (g5.f3068b << 32) | (g5.f3069c << 16) | g5.f3070d;
                            Object g10 = this.U.g(t1Var);
                            s8.j.c(g10);
                            w1 w1Var = (w1) g10;
                            j9 = j10;
                            if (!x.g(j11, w1Var.f9080h)) {
                                w1Var.f9080h = j11;
                                z10 = true;
                                if (!x.g(j11, 0L)) {
                                    z11 = true;
                                }
                            }
                            if (i16 != 8) {
                                e5.b h6 = y0Var.f6240a.h(i16);
                                objArr2 = objArr3;
                                long j12 = (h6.f3068b << 32) | (h6.f3067a << 48) | (h6.f3069c << 16) | h6.f3070d;
                                if (!x.g(w1Var.f9081i, j12)) {
                                    w1Var.f9081i = j12;
                                    z10 = true;
                                    if (!x.g(j12, 0L)) {
                                        z11 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            w1Var.f9074a.setValue(Boolean.valueOf(y0Var.f6240a.q(i16)));
                            i10 = 8;
                        } else {
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            j9 = j10;
                            i10 = i12;
                        }
                        j10 = j9 >> i10;
                        i14++;
                        i12 = i10;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        iArr3 = iArr2;
                    }
                    jArr = jArr3;
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i13 != i12) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    iArr = iArr3;
                    objArr = objArr3;
                    c12 = '0';
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                objArr3 = objArr;
                jArr3 = jArr;
                iArr3 = iArr;
            }
        } else {
            c10 = 16;
            c11 = ' ';
            z3 = true;
            c12 = '0';
            z10 = false;
            z11 = false;
        }
        l5.d f10 = y0Var.f6240a.f();
        if (f10 == null) {
            j7 = 0;
        } else {
            e5.b a10 = f10.a();
            j7 = (a10.f3067a << c12) | (a10.f3068b << c11) | (a10.f3069c << c10) | a10.f3070d;
        }
        y0.h0 h0Var = this.U;
        t1.f9063a.getClass();
        Object g11 = h0Var.g(s1.f9062j);
        s8.j.c(g11);
        w1 w1Var2 = (w1) g11;
        w1Var2.f9074a.setValue(Boolean.valueOf(!x.g(j7, 0L)));
        if (!x.g(w1Var2.f9080h, j7)) {
            w1Var2.f9080h = j7;
            w1Var2.f9081i = j7;
            z10 = z3;
            if (!x.g(j7, 0L)) {
                z11 = z10;
            }
        }
        if (f10 == null) {
            y0.d0 d0Var = this.W;
            if (d0Var.f9560b > 0) {
                d0Var.d();
                this.X.clear();
                z10 = z3;
            }
        } else {
            List<Rect> boundingRects = f10.f6191a.getBoundingRects();
            int size = boundingRects.size();
            y0.d0 d0Var2 = this.W;
            if (size < d0Var2.f9560b) {
                d0Var2.l(boundingRects.size(), this.W.f9560b);
                this.X.b(boundingRects.size(), this.X.size());
                z10 = z3;
            } else {
                int size2 = boundingRects.size() - this.W.f9560b;
                int i17 = 0;
                while (i17 < size2) {
                    y0.d0 d0Var3 = this.W;
                    d0Var3.a(k2.s.x(boundingRects.get(d0Var3.f9560b)));
                    this.X.add(new n("display cutout rect " + this.W.f9560b));
                    i17++;
                    z10 = z3;
                }
            }
            int size3 = boundingRects.size();
            for (int i18 = 0; i18 < size3; i18++) {
                Rect rect = boundingRects.get(i18);
                k2.z0 z0Var = (k2.z0) this.W.f(i18);
                if (!s8.j.b(z0Var.getValue(), rect)) {
                    z0Var.setValue(rect);
                    z10 = z3;
                }
            }
            if (!boundingRects.isEmpty()) {
                z11 = z3;
            }
        }
        if ((z11 || this.V.h() != 0) && z10) {
            k2.g1 g1Var = this.V;
            g1Var.i(g1Var.h() + 1);
            synchronized (w2.l.f9156c) {
                y0.i0 i0Var = w2.l.f9162j.f9128h;
                if (i0Var != null) {
                    boolean z13 = z3;
                    if (i0Var.h() == z13) {
                        z12 = z13;
                    }
                }
                z12 = false;
            }
            if (z12) {
                w2.l.a();
            }
        }
    }

    @Override // l5.g
    public final l5.y0 h(View view, l5.y0 y0Var) {
        if (this.R) {
            this.T = y0Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return y0Var;
            }
        } else if (this.S == 0) {
            g(y0Var);
        }
        return y0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        View view2;
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = l5.w.f6235a;
        l5.r.f(view, this);
        l5.w.c(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2;
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = l5.w.f6235a;
        l5.r.f(view, null);
        l5.w.c(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.R) {
            this.S = 0;
            this.R = false;
            l5.y0 y0Var = this.T;
            if (y0Var != null) {
                g(y0Var);
                this.T = null;
            }
        }
    }
}
