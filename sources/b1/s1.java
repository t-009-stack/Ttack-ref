package b1;

import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f665a;

    /* renamed from: b, reason: collision with root package name */
    public final s1 f666b;

    /* renamed from: c, reason: collision with root package name */
    public final String f667c;

    /* renamed from: d, reason: collision with root package name */
    public final k2.j1 f668d = k2.s.x(c());
    public final k2.j1 e = k2.s.x(new n1(c(), c()));

    /* renamed from: f, reason: collision with root package name */
    public final k2.h1 f669f = new k2.h1(0);

    /* renamed from: g, reason: collision with root package name */
    public final k2.h1 f670g = new k2.h1(Long.MIN_VALUE);

    /* renamed from: h, reason: collision with root package name */
    public final k2.j1 f671h;

    /* renamed from: i, reason: collision with root package name */
    public final w2.p f672i;

    /* renamed from: j, reason: collision with root package name */
    public final w2.p f673j;

    /* renamed from: k, reason: collision with root package name */
    public final k2.j1 f674k;

    public s1(p0 p0Var, s1 s1Var, String str) {
        this.f665a = p0Var;
        this.f666b = s1Var;
        this.f667c = str;
        Boolean bool = Boolean.FALSE;
        this.f671h = k2.s.x(bool);
        this.f672i = new w2.p();
        this.f673j = new w2.p();
        this.f674k = k2.s.x(bool);
        k2.s.q(new i1(this, 1));
        p0Var.getClass();
    }

    public final void a(Object obj, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        int i12;
        boolean i13;
        int i14;
        rVar.d0(-1493585151);
        if ((i10 & 6) == 0) {
            if ((i10 & 8) == 0) {
                i13 = rVar.g(obj);
            } else {
                i13 = rVar.i(obj);
            }
            if (i13) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.g(this)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i11 |= i12;
        }
        boolean z11 = true;
        if ((i11 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            if (!g()) {
                rVar.c0(466062241);
                k(obj);
                int i15 = i11 & 112;
                if (i15 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Object Q = rVar.Q();
                k2.f fVar = k2.m.f5607a;
                if (z10 || Q == fVar) {
                    Q = k2.s.q(new i1(this, 0));
                    rVar.m0(Q);
                }
                if (((Boolean) ((u2) Q).getValue()).booleanValue()) {
                    rVar.c0(466470356);
                    Object Q2 = rVar.Q();
                    if (Q2 == fVar) {
                        Q2 = k2.s.n(rVar);
                        rVar.m0(Q2);
                    }
                    d9.x xVar = (d9.x) Q2;
                    boolean i16 = rVar.i(xVar);
                    if (i15 != 32) {
                        z11 = false;
                    }
                    boolean z12 = i16 | z11;
                    Object Q3 = rVar.Q();
                    if (z12 || Q3 == fVar) {
                        Q3 = new k0(1, xVar, this);
                        rVar.m0(Q3);
                    }
                    k2.s.c(xVar, this, (r8.c) Q3, rVar);
                } else {
                    rVar.c0(416369985);
                }
                rVar.q(false);
            } else {
                rVar.c0(416369985);
            }
            rVar.q(false);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j1(this, obj, i10, 0);
        }
    }

    public final long b() {
        w2.p pVar = this.f672i;
        int size = pVar.size();
        long j7 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            j7 = Math.max(j7, ((o1) pVar.get(i10)).Y.h());
        }
        w2.p pVar2 = this.f673j;
        int size2 = pVar2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            j7 = Math.max(j7, ((s1) pVar2.get(i11)).b());
        }
        return j7;
    }

    public final Object c() {
        return this.f665a.f655b.getValue();
    }

    public final boolean d() {
        w2.p pVar = this.f672i;
        int size = pVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((o1) pVar.get(i10)).getClass();
        }
        w2.p pVar2 = this.f673j;
        int size2 = pVar2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (((s1) pVar2.get(i11)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        s1 s1Var = this.f666b;
        if (s1Var != null) {
            return s1Var.e();
        }
        return this.f669f.h();
    }

    public final m1 f() {
        return (m1) this.e.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.f674k.getValue()).booleanValue();
    }

    public final void h(long j7, boolean z3) {
        long j9;
        k2.h1 h1Var = this.f670g;
        long h6 = h1Var.h();
        p0 p0Var = this.f665a;
        if (h6 == Long.MIN_VALUE) {
            h1Var.i(j7);
            p0Var.f654a.setValue(Boolean.TRUE);
        } else if (!((Boolean) p0Var.f654a.getValue()).booleanValue()) {
            p0Var.f654a.setValue(Boolean.TRUE);
        }
        this.f671h.setValue(Boolean.FALSE);
        w2.p pVar = this.f672i;
        int size = pVar.size();
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            o1 o1Var = (o1) pVar.get(i10);
            k2.j1 j1Var = o1Var.T;
            k2.j1 j1Var2 = o1Var.T;
            if (!((Boolean) j1Var.getValue()).booleanValue()) {
                if (z3) {
                    j9 = o1Var.a().e();
                } else {
                    j9 = j7;
                }
                o1Var.W.setValue(o1Var.a().d(j9));
                o1Var.X = o1Var.a().h(j9);
                if (o1Var.a().i(j9)) {
                    j1Var2.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) j1Var2.getValue()).booleanValue()) {
                z10 = false;
            }
        }
        w2.p pVar2 = this.f673j;
        int size2 = pVar2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            s1 s1Var = (s1) pVar2.get(i11);
            if (!s8.j.b(s1Var.f668d.getValue(), s1Var.c())) {
                s1Var.h(j7, z3);
            }
            if (!s8.j.b(s1Var.f668d.getValue(), s1Var.c())) {
                z10 = false;
            }
        }
        if (z10) {
            i();
        }
    }

    public final void i() {
        this.f670g.i(Long.MIN_VALUE);
        p0 p0Var = this.f665a;
        if (p0Var instanceof p0) {
            p0Var.f655b.setValue(this.f668d.getValue());
        }
        if (this.f666b == null) {
            this.f669f.i(0L);
        }
        p0Var.f654a.setValue(Boolean.FALSE);
        w2.p pVar = this.f673j;
        int size = pVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((s1) pVar.get(i10)).i();
        }
    }

    public final void j(Object obj, Object obj2) {
        this.f670g.i(Long.MIN_VALUE);
        p0 p0Var = this.f665a;
        p0Var.f654a.setValue(Boolean.FALSE);
        boolean g5 = g();
        k2.j1 j1Var = this.f668d;
        if (!g5 || !s8.j.b(c(), obj) || !s8.j.b(j1Var.getValue(), obj2)) {
            if (!s8.j.b(c(), obj) && (p0Var instanceof p0)) {
                p0Var.f655b.setValue(obj);
            }
            j1Var.setValue(obj2);
            this.f674k.setValue(Boolean.TRUE);
            this.e.setValue(new n1(obj, obj2));
        }
        w2.p pVar = this.f673j;
        int size = pVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            s1 s1Var = (s1) pVar.get(i10);
            s8.j.d("null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>", s1Var);
            if (s1Var.g()) {
                s1Var.j(s1Var.c(), s1Var.f668d.getValue());
            }
        }
        w2.p pVar2 = this.f672i;
        int size2 = pVar2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((o1) pVar2.get(i11)).c();
        }
    }

    public final void k(Object obj) {
        k2.j1 j1Var = this.f668d;
        if (!s8.j.b(j1Var.getValue(), obj)) {
            this.e.setValue(new n1(j1Var.getValue(), obj));
            if (!s8.j.b(c(), j1Var.getValue())) {
                this.f665a.f655b.setValue(j1Var.getValue());
            }
            j1Var.setValue(obj);
            if (this.f670g.h() == Long.MIN_VALUE) {
                this.f671h.setValue(Boolean.TRUE);
            }
            w2.p pVar = this.f672i;
            int size = pVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((o1) pVar.get(i10)).U.i(-2.0f);
            }
        }
    }

    public final String toString() {
        w2.p pVar = this.f672i;
        int size = pVar.size();
        String str = "Transition animation values: ";
        for (int i10 = 0; i10 < size; i10++) {
            str = str + ((o1) pVar.get(i10)) + ", ";
        }
        return str;
    }
}
