package n4;

import a8.u0;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.q2;
import com.oxprobabillity.hardtack.z2;
import i4.l0;
import i4.o0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y implements q {

    /* renamed from: a, reason: collision with root package name */
    public final View f6876a;

    /* renamed from: b, reason: collision with root package name */
    public final u0 f6877b;

    /* renamed from: c, reason: collision with root package name */
    public final z f6878c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6879d;
    public r8.c e;

    /* renamed from: f, reason: collision with root package name */
    public r8.c f6880f;

    /* renamed from: g, reason: collision with root package name */
    public v f6881g;

    /* renamed from: h, reason: collision with root package name */
    public j f6882h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f6883i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f6884j;

    /* renamed from: k, reason: collision with root package name */
    public Rect f6885k;

    /* renamed from: l, reason: collision with root package name */
    public final c f6886l;

    /* renamed from: m, reason: collision with root package name */
    public final m2.e f6887m;

    /* renamed from: n, reason: collision with root package name */
    public a3.a f6888n;

    public y(View view, y3.t tVar) {
        u0 u0Var = new u0(view);
        z zVar = new z(Choreographer.getInstance());
        this.f6876a = view;
        this.f6877b = u0Var;
        this.f6878c = zVar;
        this.e = b.T;
        this.f6880f = b.U;
        this.f6881g = new v(o0.f4776b, 4, BuildConfig.FLAVOR);
        this.f6882h = j.f6846g;
        this.f6883i = new ArrayList();
        this.f6884j = z.c.H(c8.h.Q, new a1.c0(5, this));
        this.f6886l = new c(tVar, u0Var);
        this.f6887m = new m2.e(new x[16]);
    }

    @Override // n4.q
    public final void a(v vVar, j jVar, q2 q2Var, s1.v vVar2) {
        this.f6879d = true;
        this.f6881g = vVar;
        this.f6882h = jVar;
        this.e = q2Var;
        this.f6880f = vVar2;
        i(x.P);
    }

    @Override // n4.q
    public final void b() {
        i(x.P);
    }

    @Override // n4.q
    public final void c(v vVar, p pVar, l0 l0Var, z2 z2Var, e3.c cVar, e3.c cVar2) {
        c cVar3 = this.f6886l;
        synchronized (cVar3.f6826c) {
            try {
                cVar3.f6832j = vVar;
                cVar3.f6834l = pVar;
                cVar3.f6833k = l0Var;
                cVar3.f6835m = z2Var;
                cVar3.f6836n = cVar;
                cVar3.f6837o = cVar2;
                if (!cVar3.e) {
                    if (cVar3.f6827d) {
                    }
                }
                cVar3.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // n4.q
    public final void d(e3.c cVar) {
        Rect rect;
        this.f6885k = new Rect(u8.b.I(cVar.f3042a), u8.b.I(cVar.f3043b), u8.b.I(cVar.f3044c), u8.b.I(cVar.f3045d));
        if (this.f6883i.isEmpty() && (rect = this.f6885k) != null) {
            this.f6876a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    @Override // n4.q
    public final void e() {
        i(x.R);
    }

    @Override // n4.q
    public final void f() {
        i(x.S);
    }

    /* JADX WARN: Type inference failed for: r12v7, types: [c8.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v3, types: [c8.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v8, types: [c8.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [c8.g, java.lang.Object] */
    @Override // n4.q
    public final void g(v vVar, v vVar2) {
        boolean z3;
        int i10;
        int i11;
        int i12;
        if (o0.b(this.f6881g.f6872b, vVar2.f6872b) && s8.j.b(this.f6881g.f6873c, vVar2.f6873c)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.f6881g = vVar2;
        int size = this.f6883i.size();
        for (int i13 = 0; i13 < size; i13++) {
            r rVar = (r) ((WeakReference) this.f6883i.get(i13)).get();
            if (rVar != null) {
                rVar.f6860d = vVar2;
            }
        }
        c cVar = this.f6886l;
        synchronized (cVar.f6826c) {
            cVar.f6832j = null;
            cVar.f6834l = null;
            cVar.f6833k = null;
            cVar.f6835m = b.R;
            cVar.f6836n = null;
            cVar.f6837o = null;
        }
        int i14 = -1;
        if (s8.j.b(vVar, vVar2)) {
            if (z3) {
                u0 u0Var = this.f6877b;
                int f10 = o0.f(vVar2.f6872b);
                int e = o0.e(vVar2.f6872b);
                o0 o0Var = this.f6881g.f6873c;
                if (o0Var != null) {
                    i12 = o0.f(o0Var.f4778a);
                } else {
                    i12 = -1;
                }
                o0 o0Var2 = this.f6881g.f6873c;
                if (o0Var2 != null) {
                    i14 = o0.e(o0Var2.f4778a);
                }
                ((InputMethodManager) u0Var.Q.getValue()).updateSelection((View) u0Var.R, f10, e, i12, i14);
                return;
            }
            return;
        }
        if (vVar != null && (!s8.j.b(vVar.f6871a.Q, vVar2.f6871a.Q) || (o0.b(vVar.f6872b, vVar2.f6872b) && !s8.j.b(vVar.f6873c, vVar2.f6873c)))) {
            u0 u0Var2 = this.f6877b;
            ((InputMethodManager) u0Var2.Q.getValue()).restartInput((View) u0Var2.R);
            return;
        }
        int size2 = this.f6883i.size();
        for (int i15 = 0; i15 < size2; i15++) {
            r rVar2 = (r) ((WeakReference) this.f6883i.get(i15)).get();
            if (rVar2 != null) {
                v vVar3 = this.f6881g;
                u0 u0Var3 = this.f6877b;
                if (rVar2.f6863h) {
                    rVar2.f6860d = vVar3;
                    if (rVar2.f6861f) {
                        ((InputMethodManager) u0Var3.Q.getValue()).updateExtractedText((View) u0Var3.R, rVar2.e, f2.h.p0(vVar3));
                    }
                    o0 o0Var3 = vVar3.f6873c;
                    long j7 = vVar3.f6872b;
                    if (o0Var3 != null) {
                        i10 = o0.f(o0Var3.f4778a);
                    } else {
                        i10 = -1;
                    }
                    o0 o0Var4 = vVar3.f6873c;
                    if (o0Var4 != null) {
                        i11 = o0.e(o0Var4.f4778a);
                    } else {
                        i11 = -1;
                    }
                    ((InputMethodManager) u0Var3.Q.getValue()).updateSelection((View) u0Var3.R, o0.f(j7), o0.e(j7), i10, i11);
                }
            }
        }
    }

    @Override // n4.q
    public final void h() {
        this.f6879d = false;
        this.e = b.V;
        this.f6880f = b.W;
        this.f6885k = null;
        i(x.Q);
    }

    public final void i(x xVar) {
        this.f6887m.b(xVar);
        if (this.f6888n == null) {
            a3.a aVar = new a3.a(20, this);
            this.f6878c.execute(aVar);
            this.f6888n = aVar;
        }
    }
}
