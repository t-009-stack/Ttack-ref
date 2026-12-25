package h2;

import com.oxprobabillity.hardtack.jp;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s5 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4357a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.c f4358b;

    /* renamed from: c, reason: collision with root package name */
    public b1.m f4359c;

    /* renamed from: d, reason: collision with root package name */
    public final i2.o f4360d;
    public b1.b0 e;

    /* renamed from: f, reason: collision with root package name */
    public b1.b0 f4361f;

    /* JADX WARN: Type inference failed for: r7v4, types: [b1.b0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [b1.b0, java.lang.Object] */
    public s5(boolean z3, r8.a aVar, r8.a aVar2, t5 t5Var, r8.c cVar) {
        this.f4357a = z3;
        this.f4358b = cVar;
        if (z3 && t5Var == t5.R) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        this.f4359c = p5.f4321b;
        this.f4360d = new i2.o(t5Var, new com.oxprobabillity.hardtack.n2(7, aVar), aVar2, new jp(10, this), cVar);
        this.e = new Object();
        this.f4361f = new Object();
    }

    public static Object a(s5 s5Var, t5 t5Var, b1.b0 b0Var, j8.i iVar) {
        float h6 = s5Var.f4360d.f4614k.h();
        Object b10 = s5Var.f4360d.b(t5Var, d1.g1.P, new r5(s5Var, h6, b0Var, null), iVar);
        if (b10 == i8.a.P) {
            return b10;
        }
        return c8.a0.f1343a;
    }

    public final Object b(j8.i iVar) {
        Object a10;
        t5 t5Var = t5.Q;
        if (((Boolean) this.f4358b.g(t5Var)).booleanValue() && (a10 = a(this, t5Var, this.e, iVar)) == i8.a.P) {
            return a10;
        }
        return c8.a0.f1343a;
    }

    public final Object c(j8.i iVar) {
        Object a10;
        t5 t5Var = t5.P;
        if (((Boolean) this.f4358b.g(t5Var)).booleanValue() && (a10 = a(this, t5Var, this.f4361f, iVar)) == i8.a.P) {
            return a10;
        }
        return c8.a0.f1343a;
    }

    public final boolean d() {
        if (this.f4360d.f4610g.getValue() != t5.P) {
            return true;
        }
        return false;
    }

    public final Object e(j8.i iVar) {
        Object a10;
        if (!this.f4357a) {
            t5 t5Var = t5.R;
            if (((Boolean) this.f4358b.g(t5Var)).booleanValue() && (a10 = a(this, t5Var, this.f4361f, iVar)) == i8.a.P) {
                return a10;
            }
            return c8.a0.f1343a;
        }
        throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
    }

    public final Object f(j8.i iVar) {
        Object a10;
        i2.p0 d10 = this.f4360d.d();
        t5 t5Var = t5.R;
        if (!d10.f4619a.containsKey(t5Var)) {
            t5Var = t5.Q;
        }
        if (((Boolean) this.f4358b.g(t5Var)).booleanValue() && (a10 = a(this, t5Var, this.e, iVar)) == i8.a.P) {
            return a10;
        }
        return c8.a0.f1343a;
    }
}
