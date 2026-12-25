package l1;

import b1.j1;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k implements n1.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final w f6006a;

    /* renamed from: b, reason: collision with root package name */
    public final i f6007b;

    /* renamed from: c, reason: collision with root package name */
    public final d f6008c;

    /* renamed from: d, reason: collision with root package name */
    public final d2.h f6009d;

    public k(w wVar, i iVar, d dVar, d2.h hVar) {
        this.f6006a = wVar;
        this.f6007b = iVar;
        this.f6008c = dVar;
        this.f6009d = hVar;
    }

    @Override // n1.a0
    public final int a() {
        return this.f6007b.k().f2680b;
    }

    @Override // n1.a0
    public final Object b(int i10) {
        Object d10 = this.f6009d.d(i10);
        if (d10 == null) {
            return this.f6007b.l(i10);
        }
        return d10;
    }

    @Override // n1.a0
    public final Object c(int i10) {
        return this.f6007b.j(i10);
    }

    @Override // n1.a0
    public final int d(Object obj) {
        return this.f6009d.c(obj);
    }

    @Override // n1.a0
    public final void e(int i10, Object obj, k2.r rVar, int i11) {
        int i12;
        int i13;
        int i14;
        boolean z3;
        rVar.d0(-462424778);
        if (rVar.e(i10)) {
            i12 = 4;
        } else {
            i12 = 2;
        }
        int i15 = i12 | i11;
        if (rVar.i(obj)) {
            i13 = 32;
        } else {
            i13 = 16;
        }
        int i16 = i15 | i13;
        if (rVar.g(this)) {
            i14 = 256;
        } else {
            i14 = 128;
        }
        int i17 = i16 | i14;
        if ((i17 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i17 & 1, z3)) {
            n1.m.b(obj, i10, this.f6006a.f6100r, s2.i.c(-824725566, new j(this, i10, 0), rVar), rVar, ((i17 >> 3) & 14) | 3072 | ((i17 << 3) & 112));
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j1(this, i10, obj, i11, 11);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        return s8.j.b(this.f6007b, ((k) obj).f6007b);
    }

    public final int hashCode() {
        return this.f6007b.hashCode();
    }
}
