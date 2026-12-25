package b1;

import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o1 implements u2 {
    public final z1 P;
    public final k2.j1 Q;
    public final k2.j1 R;
    public final k2.j1 S;
    public final k2.j1 T;
    public final k2.f1 U;
    public boolean V;
    public final k2.j1 W;
    public s X;
    public final k2.h1 Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public final y0 f650a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ s1 f651b0;

    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.Map, java.lang.Object] */
    public o1(s1 s1Var, Object obj, s sVar, z1 z1Var) {
        this.f651b0 = s1Var;
        this.P = z1Var;
        k2.j1 x10 = k2.s.x(obj);
        this.Q = x10;
        Object obj2 = null;
        k2.j1 x11 = k2.s.x(e.o(0.0f, 0.0f, null, 7));
        this.R = x11;
        this.S = k2.s.x(new h1((b0) x11.getValue(), z1Var, obj, x10.getValue(), sVar));
        this.T = k2.s.x(Boolean.TRUE);
        this.U = new k2.f1(-1.0f);
        this.W = k2.s.x(obj);
        this.X = sVar;
        this.Y = new k2.h1(a().e());
        Float f10 = (Float) k2.f627a.get(z1Var);
        if (f10 != null) {
            float floatValue = f10.floatValue();
            s sVar2 = (s) z1Var.f716a.g(obj);
            int b10 = sVar2.b();
            for (int i10 = 0; i10 < b10; i10++) {
                sVar2.e(floatValue, i10);
            }
            obj2 = this.P.f717b.g(sVar2);
        }
        this.f650a0 = e.o(0.0f, 0.0f, obj2, 3);
    }

    public final h1 a() {
        return (h1) this.S.getValue();
    }

    public final void c() {
        if (this.U.h() == -1.0f) {
            this.Z = true;
            boolean b10 = s8.j.b(a().f611c, a().f612d);
            k2.j1 j1Var = this.W;
            if (b10) {
                j1Var.setValue(a().f611c);
            } else {
                j1Var.setValue(a().d(0L));
                this.X = a().h(0L);
            }
        }
    }

    public final void d(Object obj, boolean z3) {
        b0 b0Var;
        m z0Var;
        s1 s1Var = this.f651b0;
        k2.j1 j1Var = s1Var.f671h;
        k2.j1 j1Var2 = this.Q;
        boolean b10 = s8.j.b(null, j1Var2.getValue());
        k2.h1 h1Var = this.Y;
        k2.j1 j1Var3 = this.S;
        if (b10) {
            j1Var3.setValue(new h1(this.f650a0, this.P, obj, obj, this.X.c()));
            this.V = true;
            h1Var.i(a().e());
            return;
        }
        k2.j1 j1Var4 = this.R;
        if (z3 && !this.Z) {
            if (((b0) j1Var4.getValue()) instanceof y0) {
                b0Var = (b0) j1Var4.getValue();
            } else {
                b0Var = this.f650a0;
            }
        } else {
            b0Var = (b0) j1Var4.getValue();
        }
        long j7 = 0;
        if (s1Var.e() <= 0) {
            z0Var = b0Var;
        } else {
            z0Var = new z0(b0Var, s1Var.e());
        }
        j1Var3.setValue(new h1(z0Var, this.P, obj, j1Var2.getValue(), this.X));
        h1Var.i(a().e());
        this.V = false;
        j1Var.setValue(Boolean.TRUE);
        if (s1Var.g()) {
            w2.p pVar = s1Var.f672i;
            int size = pVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                o1 o1Var = (o1) pVar.get(i10);
                j7 = Math.max(j7, o1Var.Y.h());
                o1Var.c();
            }
            j1Var.setValue(Boolean.FALSE);
        }
    }

    public final void f(Object obj, Object obj2, b0 b0Var) {
        this.Q.setValue(obj2);
        this.R.setValue(b0Var);
        if (s8.j.b(a().f612d, obj) && s8.j.b(a().f611c, obj2)) {
            return;
        }
        d(obj, false);
    }

    public final void g(Object obj, b0 b0Var) {
        Object value;
        if (!this.V || !s8.j.b(obj, null)) {
            k2.j1 j1Var = this.Q;
            boolean b10 = s8.j.b(j1Var.getValue(), obj);
            k2.f1 f1Var = this.U;
            if (b10 && f1Var.h() == -1.0f) {
                return;
            }
            j1Var.setValue(obj);
            this.R.setValue(b0Var);
            float h6 = f1Var.h();
            k2.j1 j1Var2 = this.W;
            if (h6 == -3.0f) {
                value = obj;
            } else {
                value = j1Var2.getValue();
            }
            k2.j1 j1Var3 = this.T;
            boolean z3 = true;
            d(value, !((Boolean) j1Var3.getValue()).booleanValue());
            if (f1Var.h() != -3.0f) {
                z3 = false;
            }
            j1Var3.setValue(Boolean.valueOf(z3));
            if (f1Var.h() >= 0.0f) {
                long e = a().e();
                j1Var2.setValue(a().d(f1Var.h() * ((float) e)));
            } else if (f1Var.h() == -3.0f) {
                j1Var2.setValue(obj);
            }
            this.V = false;
            f1Var.i(-1.0f);
        }
    }

    @Override // k2.u2
    public final Object getValue() {
        return this.W.getValue();
    }

    public final String toString() {
        return "current value: " + this.W.getValue() + ", target: " + this.Q.getValue() + ", spec: " + ((b0) this.R.getValue());
    }
}
