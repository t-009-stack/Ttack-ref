package d2;

import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final y0.y f2714a;

    /* renamed from: b, reason: collision with root package name */
    public final List f2715b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2716c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2717d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final x f2718f;

    public n(y0.y yVar, List list, int i10, int i11, boolean z3, x xVar) {
        this.f2714a = yVar;
        this.f2715b = list;
        this.f2716c = i10;
        this.f2717d = i11;
        this.e = z3;
        this.f2718f = xVar;
        if (!(list.size() > 1)) {
            i1.b.c("MultiSelectionLayout requires an infoList size greater than 1, was " + list.size() + '.');
        }
    }

    public static void n(y0.a0 a0Var, x xVar, u uVar, int i10, int i11) {
        x xVar2;
        boolean z3 = false;
        if (xVar.f2795c) {
            w a10 = uVar.a(i11);
            w a11 = uVar.a(i10);
            if (i11 > i10) {
                z3 = true;
            }
            xVar2 = new x(a10, a11, z3);
        } else {
            w a12 = uVar.a(i10);
            w a13 = uVar.a(i11);
            if (i10 > i11) {
                z3 = true;
            }
            xVar2 = new x(a12, a13, z3);
        }
        if (i10 > i11) {
            i1.b.c("minOffset should be less than or equal to maxOffset: " + xVar2);
        }
        long j7 = uVar.f2748a;
        int c10 = a0Var.c(j7);
        Object[] objArr = a0Var.f9547c;
        Object obj = objArr[c10];
        a0Var.f9546b[c10] = j7;
        objArr[c10] = xVar2;
    }

    @Override // d2.t0
    public final boolean a() {
        return this.e;
    }

    @Override // d2.t0
    public final u b() {
        if (this.e) {
            return f();
        }
        return j();
    }

    @Override // d2.t0
    public final x c() {
        return this.f2718f;
    }

    @Override // d2.t0
    public final u d() {
        if (k() == i.P) {
            return j();
        }
        return f();
    }

    @Override // d2.t0
    public final boolean e(t0 t0Var) {
        if (this.f2718f != null && t0Var != null && (t0Var instanceof n)) {
            n nVar = (n) t0Var;
            List list = nVar.f2715b;
            if (this.e == nVar.e && this.f2716c == nVar.f2716c && this.f2717d == nVar.f2717d) {
                List list2 = this.f2715b;
                if (list2.size() == list.size()) {
                    int size = list2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        u uVar = (u) list2.get(i10);
                        u uVar2 = (u) list.get(i10);
                        if (uVar.f2748a != uVar2.f2748a || uVar.f2750c != uVar2.f2750c || uVar.f2751d != uVar2.f2751d) {
                            return true;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // d2.t0
    public final u f() {
        return (u) this.f2715b.get(p(this.f2716c, true));
    }

    @Override // d2.t0
    public final int g() {
        return this.f2716c;
    }

    @Override // d2.t0
    public final y0.a0 h(x xVar) {
        w wVar;
        u j7;
        w wVar2 = xVar.f2793a;
        boolean z3 = xVar.f2795c;
        long j9 = wVar2.f2790c;
        int i10 = wVar2.f2789b;
        w wVar3 = xVar.f2794b;
        long j10 = wVar3.f2790c;
        int i11 = wVar3.f2789b;
        if (j9 == j10) {
            if ((!z3 || i10 < i11) && (z3 || i10 > i11)) {
                i1.b.c("unexpectedly miss-crossed selection: " + xVar);
            }
            long j11 = wVar2.f2790c;
            y0.a0 a0Var = y0.o.f9595a;
            y0.a0 a0Var2 = new y0.a0();
            a0Var2.h(j11, xVar);
            return a0Var2;
        }
        y0.a0 a0Var3 = y0.o.f9595a;
        y0.a0 a0Var4 = new y0.a0();
        if (z3) {
            wVar = wVar3;
        } else {
            wVar = wVar2;
        }
        n(a0Var4, xVar, d(), wVar.f2789b, d().f2752f.f4761a.f4750a.Q.length());
        l(new b1.k0(this, a0Var4, xVar));
        if (!z3) {
            wVar2 = wVar3;
        }
        if (k() == i.P) {
            j7 = f();
        } else {
            j7 = j();
        }
        n(a0Var4, xVar, j7, 0, wVar2.f2789b);
        return a0Var4;
    }

    @Override // d2.t0
    public final int i() {
        return this.f2717d;
    }

    @Override // d2.t0
    public final u j() {
        return (u) this.f2715b.get(p(this.f2717d, false));
    }

    @Override // d2.t0
    public final i k() {
        int i10 = this.f2716c;
        int i11 = this.f2717d;
        if (i10 < i11) {
            return i.Q;
        }
        if (i10 > i11) {
            return i.P;
        }
        return ((u) this.f2715b.get(i10 / 2)).b();
    }

    @Override // d2.t0
    public final void l(r8.c cVar) {
        u j7;
        int o10 = o(d().f2748a);
        if (k() == i.P) {
            j7 = f();
        } else {
            j7 = j();
        }
        int o11 = o(j7.f2748a);
        int i10 = o10 + 1;
        if (i10 < o11) {
            while (i10 < o11) {
                cVar.g(this.f2715b.get(i10));
                i10++;
            }
        }
    }

    @Override // d2.t0
    public final int m() {
        return this.f2715b.size();
    }

    public final int o(long j7) {
        try {
            return this.f2714a.c(j7);
        } catch (NoSuchElementException e) {
            throw new IllegalStateException("Invalid selectableId: " + j7, e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int p(int i10, boolean z3) {
        int ordinal = k().ordinal();
        int i11 = z3;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    throw new RuntimeException();
                }
                i11 = 1;
            }
            return (i10 - (i11 ^ 1)) / 2;
        }
        if (z3 != 0) {
            i11 = 0;
            return (i10 - (i11 ^ 1)) / 2;
        }
        i11 = 1;
        return (i10 - (i11 ^ 1)) / 2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb2.append(this.e);
        sb2.append(", startPosition=");
        boolean z3 = true;
        float f10 = 2;
        sb2.append((this.f2716c + 1) / f10);
        sb2.append(", endPosition=");
        sb2.append((this.f2717d + 1) / f10);
        sb2.append(", crossed=");
        sb2.append(k());
        sb2.append(", infos=");
        StringBuilder sb3 = new StringBuilder("[\n\t");
        List list = this.f2715b;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            u uVar = (u) list.get(i10);
            if (z3) {
                z3 = false;
            } else {
                sb3.append(",\n\t");
            }
            StringBuilder sb4 = new StringBuilder();
            i10++;
            sb4.append(i10);
            sb4.append(" -> ");
            sb4.append(uVar);
            sb3.append(sb4.toString());
        }
        sb3.append("\n]");
        String sb5 = sb3.toString();
        s8.j.e("toString(...)", sb5);
        sb2.append(sb5);
        sb2.append(')');
        return sb2.toString();
    }
}
