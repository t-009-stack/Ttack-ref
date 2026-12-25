package i2;

import com.oxprobabillity.hardtack.jp;
import com.oxprobabillity.hardtack.n2;
import h2.t5;
import java.util.Collection;
import java.util.Iterator;
import k2.j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final n2 f4605a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.a f4606b;

    /* renamed from: c, reason: collision with root package name */
    public final jp f4607c;

    /* renamed from: d, reason: collision with root package name */
    public final r8.c f4608d;

    /* renamed from: g, reason: collision with root package name */
    public final j1 f4610g;

    /* renamed from: k, reason: collision with root package name */
    public final k2.f1 f4614k;

    /* renamed from: l, reason: collision with root package name */
    public final j1 f4615l;

    /* renamed from: m, reason: collision with root package name */
    public final j1 f4616m;

    /* renamed from: n, reason: collision with root package name */
    public final m f4617n;
    public final k0 e = new k0();

    /* renamed from: f, reason: collision with root package name */
    public final b2.s f4609f = new b2.s(this);

    /* renamed from: h, reason: collision with root package name */
    public final k2.f0 f4611h = k2.s.q(new i(this, 0));

    /* renamed from: i, reason: collision with root package name */
    public final k2.f0 f4612i = k2.s.q(new i(this, 1));

    /* renamed from: j, reason: collision with root package name */
    public final k2.f1 f4613j = new k2.f1(Float.NaN);

    public o(t5 t5Var, n2 n2Var, r8.a aVar, jp jpVar, r8.c cVar) {
        this.f4605a = n2Var;
        this.f4606b = aVar;
        this.f4607c = jpVar;
        this.f4608d = cVar;
        this.f4610g = k2.s.x(t5Var);
        k2.s.p(k2.f.V, new i(this, 2));
        this.f4614k = new k2.f1(0.0f);
        this.f4615l = k2.s.x(null);
        this.f4616m = k2.s.x(new p0(d8.w.P));
        this.f4617n = new m(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(d1.g1 r10, i2.n r11, j8.c r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof i2.j
            if (r0 == 0) goto L13
            r0 = r12
            i2.j r0 = (i2.j) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            i2.j r0 = new i2.j
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.S
            i8.a r1 = i8.a.P
            int r2 = r0.U
            k2.f1 r3 = r9.f4613j
            r8.c r4 = r9.f4608d
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = 1
            if (r2 == 0) goto L37
            if (r2 != r6) goto L2f
            za.b.H(r12)     // Catch: java.lang.Throwable -> L2d
            goto L54
        L2d:
            r10 = move-exception
            goto L89
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            za.b.H(r12)
            i2.k0 r12 = r9.e     // Catch: java.lang.Throwable -> L2d
            i2.k r2 = new i2.k     // Catch: java.lang.Throwable -> L2d
            r7 = 0
            r8 = 0
            r2.<init>(r9, r11, r8, r7)     // Catch: java.lang.Throwable -> L2d
            r0.U = r6     // Catch: java.lang.Throwable -> L2d
            r12.getClass()     // Catch: java.lang.Throwable -> L2d
            com.oxprobabillity.hardtack.p6 r11 = new com.oxprobabillity.hardtack.p6     // Catch: java.lang.Throwable -> L2d
            r11.<init>(r10, r12, r2, r8)     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r10 = d9.z.f(r11, r0)     // Catch: java.lang.Throwable -> L2d
            if (r10 != r1) goto L54
            return r1
        L54:
            i2.p0 r10 = r9.d()
            float r11 = r3.h()
            java.lang.Object r10 = r10.a(r11)
            if (r10 == 0) goto L86
            float r11 = r3.h()
            i2.p0 r12 = r9.d()
            float r12 = r12.d(r10)
            float r11 = r11 - r12
            float r11 = java.lang.Math.abs(r11)
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 > 0) goto L86
            java.lang.Object r11 = r4.g(r10)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L86
            r9.g(r10)
        L86:
            c8.a0 r9 = c8.a0.f1343a
            return r9
        L89:
            i2.p0 r11 = r9.d()
            float r12 = r3.h()
            java.lang.Object r11 = r11.a(r12)
            if (r11 == 0) goto Lbb
            float r12 = r3.h()
            i2.p0 r0 = r9.d()
            float r0 = r0.d(r11)
            float r12 = r12 - r0
            float r12 = java.lang.Math.abs(r12)
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 > 0) goto Lbb
            java.lang.Object r12 = r4.g(r11)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lbb
            r9.g(r11)
        Lbb:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.o.a(d1.g1, i2.n, j8.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r14, d1.g1 r15, r8.g r16, j8.c r17) {
        /*
            r13 = this;
            r0 = r17
            boolean r2 = r0 instanceof i2.l
            if (r2 == 0) goto L16
            r2 = r0
            i2.l r2 = (i2.l) r2
            int r3 = r2.U
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.U = r3
        L14:
            r6 = r2
            goto L1c
        L16:
            i2.l r2 = new i2.l
            r2.<init>(r13, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r6.S
            i8.a r7 = i8.a.P
            int r2 = r6.U
            k2.f1 r8 = r13.f4613j
            r8.c r9 = r13.f4608d
            r10 = 1056964608(0x3f000000, float:0.5)
            r11 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r11) goto L34
            za.b.H(r0)     // Catch: java.lang.Throwable -> L32
            goto L68
        L32:
            r0 = move-exception
            goto L9e
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3c:
            za.b.H(r0)
            i2.p0 r0 = r13.d()
            java.util.Map r0 = r0.f4619a
            boolean r0 = r0.containsKey(r14)
            if (r0 == 0) goto Ld4
            i2.k0 r12 = r13.e     // Catch: java.lang.Throwable -> L32
            h2.i8 r0 = new h2.i8     // Catch: java.lang.Throwable -> L32
            r5 = 1
            r1 = r13
            r2 = r14
            r3 = r16
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L32
            r6.U = r11     // Catch: java.lang.Throwable -> L32
            r12.getClass()     // Catch: java.lang.Throwable -> L32
            com.oxprobabillity.hardtack.p6 r2 = new com.oxprobabillity.hardtack.p6     // Catch: java.lang.Throwable -> L32
            r2.<init>(r15, r12, r0, r4)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r0 = d9.z.f(r2, r6)     // Catch: java.lang.Throwable -> L32
            if (r0 != r7) goto L68
            return r7
        L68:
            r13.h(r4)
            i2.p0 r0 = r13.d()
            float r2 = r8.h()
            java.lang.Object r0 = r0.a(r2)
            if (r0 == 0) goto Ld7
            float r2 = r8.h()
            i2.p0 r3 = r13.d()
            float r3 = r3.d(r0)
            float r2 = r2 - r3
            float r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 > 0) goto Ld7
            java.lang.Object r2 = r9.g(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto Ld7
            r13.g(r0)
            goto Ld7
        L9e:
            r13.h(r4)
            i2.p0 r2 = r13.d()
            float r3 = r8.h()
            java.lang.Object r2 = r2.a(r3)
            if (r2 == 0) goto Ld3
            float r3 = r8.h()
            i2.p0 r4 = r13.d()
            float r4 = r4.d(r2)
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 > 0) goto Ld3
            java.lang.Object r3 = r9.g(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Ld3
            r13.g(r2)
        Ld3:
            throw r0
        Ld4:
            r13.g(r14)
        Ld7:
            c8.a0 r0 = c8.a0.f1343a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.o.b(java.lang.Object, d1.g1, r8.g, j8.c):java.lang.Object");
    }

    public final Object c(float f10, float f11, Object obj) {
        p0 d10 = d();
        float d11 = d10.d(obj);
        float floatValue = ((Number) this.f4606b.a()).floatValue();
        if (d11 != f10 && !Float.isNaN(d11)) {
            n2 n2Var = this.f4605a;
            if (d11 < f10) {
                if (f11 >= floatValue) {
                    Object b10 = d10.b(f10, true);
                    s8.j.c(b10);
                    return b10;
                }
                Object b11 = d10.b(f10, true);
                s8.j.c(b11);
                if (f10 >= Math.abs(Math.abs(((Number) n2Var.g(Float.valueOf(Math.abs(d10.d(b11) - d11)))).floatValue()) + d11)) {
                    return b11;
                }
            } else {
                if (f11 <= (-floatValue)) {
                    Object b12 = d10.b(f10, false);
                    s8.j.c(b12);
                    return b12;
                }
                Object b13 = d10.b(f10, false);
                s8.j.c(b13);
                float abs = Math.abs(d11 - Math.abs(((Number) n2Var.g(Float.valueOf(Math.abs(d11 - d10.d(b13))))).floatValue()));
                if (f10 >= 0.0f ? f10 <= abs : Math.abs(f10) >= abs) {
                    return b13;
                }
            }
        }
        return obj;
    }

    public final p0 d() {
        return (p0) this.f4616m.getValue();
    }

    public final float e(float f10) {
        float h6;
        Float valueOf;
        float f11;
        k2.f1 f1Var = this.f4613j;
        if (Float.isNaN(f1Var.h())) {
            h6 = 0.0f;
        } else {
            h6 = f1Var.h();
        }
        float f12 = h6 + f10;
        float c10 = d().c();
        Collection values = d().f4619a.values();
        s8.j.f("<this>", values);
        Iterator it = values.iterator();
        if (!it.hasNext()) {
            valueOf = null;
        } else {
            float floatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                floatValue = Math.max(floatValue, ((Number) it.next()).floatValue());
            }
            valueOf = Float.valueOf(floatValue);
        }
        if (valueOf != null) {
            f11 = valueOf.floatValue();
        } else {
            f11 = Float.NaN;
        }
        return f2.e.k(f12, c10, f11);
    }

    public final float f() {
        k2.f1 f1Var = this.f4613j;
        if (!Float.isNaN(f1Var.h())) {
            return f1Var.h();
        }
        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
    }

    public final void g(Object obj) {
        this.f4610g.setValue(obj);
    }

    public final void h(Object obj) {
        this.f4615l.setValue(obj);
    }
}
