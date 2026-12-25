package s1;

import f1.k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e1 implements k2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2 f8299a;

    /* renamed from: b, reason: collision with root package name */
    public final k2.f0 f8300b;

    /* renamed from: c, reason: collision with root package name */
    public final k2.f0 f8301c;

    public e1(k2 k2Var, final f1 f1Var) {
        this.f8299a = k2Var;
        final int i10 = 0;
        this.f8300b = k2.s.q(new r8.a() { // from class: s1.d1
            @Override // r8.a
            public final Object a() {
                boolean z3;
                boolean z10;
                switch (i10) {
                    case 0:
                        f1 f1Var2 = f1Var;
                        if (f1Var2.f8305a.h() < f1Var2.f8306b.h()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        if (f1Var.f8305a.h() > 0.0f) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        return Boolean.valueOf(z10);
                }
            }
        });
        final int i11 = 1;
        this.f8301c = k2.s.q(new r8.a() { // from class: s1.d1
            @Override // r8.a
            public final Object a() {
                boolean z3;
                boolean z10;
                switch (i11) {
                    case 0:
                        f1 f1Var2 = f1Var;
                        if (f1Var2.f8305a.h() < f1Var2.f8306b.h()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        if (f1Var.f8305a.h() > 0.0f) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        return Boolean.valueOf(z10);
                }
            }
        });
    }

    @Override // f1.k2
    public final boolean a() {
        return ((Boolean) this.f8301c.getValue()).booleanValue();
    }

    @Override // f1.k2
    public final boolean b() {
        return this.f8299a.b();
    }

    @Override // f1.k2
    public final boolean c() {
        return ((Boolean) this.f8300b.getValue()).booleanValue();
    }

    @Override // f1.k2
    public final Object d(d1.g1 g1Var, r8.e eVar, j8.c cVar) {
        return this.f8299a.d(g1Var, eVar, cVar);
    }

    @Override // f1.k2
    public final float e(float f10) {
        return this.f8299a.e(f10);
    }
}
