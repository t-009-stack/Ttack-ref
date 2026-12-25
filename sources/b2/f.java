package b2;

import android.graphics.Rect;
import android.view.View;
import com.oxprobabillity.hardtack.q2;
import com.oxprobabillity.hardtack.z2;
import d9.p1;
import i4.l0;
import i4.o0;
import java.lang.ref.WeakReference;
import y3.e1;
import y3.e2;
import y3.f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements n4.q {

    /* renamed from: a, reason: collision with root package name */
    public u f728a;

    /* renamed from: b, reason: collision with root package name */
    public p1 f729b;

    /* renamed from: c, reason: collision with root package name */
    public z f730c;

    /* renamed from: d, reason: collision with root package name */
    public g9.t f731d;

    @Override // n4.q
    public final void a(n4.v vVar, n4.j jVar, q2 q2Var, s1.v vVar2) {
        j(new a(vVar, this, jVar, q2Var, vVar2, 0));
    }

    @Override // n4.q
    public final void b() {
        j(null);
    }

    @Override // n4.q
    public final void c(n4.v vVar, n4.p pVar, l0 l0Var, z2 z2Var, e3.c cVar, e3.c cVar2) {
        z zVar = this.f730c;
        if (zVar != null) {
            w wVar = zVar.f788m;
            synchronized (wVar.f762c) {
                try {
                    wVar.f768j = vVar;
                    wVar.f770l = pVar;
                    wVar.f769k = l0Var;
                    wVar.f771m = cVar;
                    wVar.f772n = cVar2;
                    if (!wVar.e) {
                        if (wVar.f763d) {
                        }
                    }
                    wVar.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // n4.q
    public final void d(e3.c cVar) {
        Rect rect;
        z zVar = this.f730c;
        if (zVar != null) {
            zVar.f787l = new Rect(u8.b.I(cVar.f3042a), u8.b.I(cVar.f3043b), u8.b.I(cVar.f3044c), u8.b.I(cVar.f3045d));
            if (zVar.f785j.isEmpty() && (rect = zVar.f787l) != null) {
                zVar.f777a.requestRectangleOnScreen(new Rect(rect));
            }
        }
    }

    @Override // n4.q
    public final void e() {
        e2 e2Var;
        u uVar = this.f728a;
        if (uVar != null && (e2Var = (e2) x3.l.h(uVar, e1.f9707p)) != null) {
            ((f1) e2Var).b();
        }
    }

    @Override // n4.q
    public final void f() {
        e2 e2Var;
        u uVar = this.f728a;
        if (uVar != null && (e2Var = (e2) x3.l.h(uVar, e1.f9707p)) != null) {
            ((f1) e2Var).a();
        }
    }

    @Override // n4.q
    public final void g(n4.v vVar, n4.v vVar2) {
        boolean z3;
        int i10;
        int i11;
        int i12;
        z zVar = this.f730c;
        if (zVar != null) {
            if (o0.b(zVar.f783h.f6872b, vVar2.f6872b) && s8.j.b(zVar.f783h.f6873c, vVar2.f6873c)) {
                z3 = false;
            } else {
                z3 = true;
            }
            zVar.f783h = vVar2;
            int size = zVar.f785j.size();
            for (int i13 = 0; i13 < size; i13++) {
                a0 a0Var = (a0) ((WeakReference) zVar.f785j.get(i13)).get();
                if (a0Var != null) {
                    a0Var.f723g = vVar2;
                }
            }
            w wVar = zVar.f788m;
            synchronized (wVar.f762c) {
                wVar.f768j = null;
                wVar.f770l = null;
                wVar.f769k = null;
                wVar.f771m = null;
                wVar.f772n = null;
            }
            int i14 = -1;
            if (s8.j.b(vVar, vVar2)) {
                if (z3) {
                    s sVar = zVar.f778b;
                    int f10 = o0.f(vVar2.f6872b);
                    int e = o0.e(vVar2.f6872b);
                    o0 o0Var = zVar.f783h.f6873c;
                    if (o0Var != null) {
                        i12 = o0.f(o0Var.f4778a);
                    } else {
                        i12 = -1;
                    }
                    o0 o0Var2 = zVar.f783h.f6873c;
                    if (o0Var2 != null) {
                        i14 = o0.e(o0Var2.f4778a);
                    }
                    sVar.l().updateSelection((View) sVar.Q, f10, e, i12, i14);
                    return;
                }
                return;
            }
            if (vVar != null && (!s8.j.b(vVar.f6871a.Q, vVar2.f6871a.Q) || (o0.b(vVar.f6872b, vVar2.f6872b) && !s8.j.b(vVar.f6873c, vVar2.f6873c)))) {
                s sVar2 = zVar.f778b;
                sVar2.l().restartInput((View) sVar2.Q);
                return;
            }
            int size2 = zVar.f785j.size();
            for (int i15 = 0; i15 < size2; i15++) {
                a0 a0Var2 = (a0) ((WeakReference) zVar.f785j.get(i15)).get();
                if (a0Var2 != null) {
                    n4.v vVar3 = zVar.f783h;
                    s sVar3 = zVar.f778b;
                    if (a0Var2.f727k) {
                        a0Var2.f723g = vVar3;
                        if (a0Var2.f725i) {
                            sVar3.l().updateExtractedText((View) sVar3.Q, a0Var2.f724h, v.d(vVar3));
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
                        sVar3.l().updateSelection((View) sVar3.Q, o0.f(j7), o0.e(j7), i10, i11);
                    }
                }
            }
        }
    }

    @Override // n4.q
    public final void h() {
        p1 p1Var = this.f729b;
        if (p1Var != null) {
            p1Var.e(null);
        }
        this.f729b = null;
        g9.o i10 = i();
        if (i10 != null) {
            g9.t tVar = (g9.t) i10;
            synchronized (tVar) {
                tVar.t(tVar.n() + tVar.Z, tVar.Y, tVar.n() + tVar.Z, tVar.n() + tVar.Z + tVar.f3931a0);
            }
        }
    }

    public final g9.o i() {
        g9.t tVar = this.f731d;
        if (tVar != null) {
            return tVar;
        }
        if (!a2.f.f113a) {
            return null;
        }
        g9.t a10 = g9.u.a(2, f9.a.R);
        this.f731d = a10;
        return a10;
    }

    public final void j(a aVar) {
        u uVar = this.f728a;
        if (uVar == null) {
            return;
        }
        p1 p1Var = null;
        b1.f fVar = new b1.f(aVar, this, uVar, p1Var, 2);
        if (uVar.f9666c0) {
            p1Var = d9.z.r(uVar.C0(), null, d9.y.S, new c(uVar, fVar, p1Var, 2), 1);
        }
        this.f729b = p1Var;
    }

    public final void k(u uVar) {
        if (this.f728a != uVar) {
            i1.b.c("Expected textInputModifierNode to be " + uVar + " but was " + this.f728a);
        }
        this.f728a = null;
    }
}
