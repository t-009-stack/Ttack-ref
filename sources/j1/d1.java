package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d1 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final e2 f4953a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4954b;

    public d1(e2 e2Var, int i10) {
        this.f4953a = e2Var;
        this.f4954b = i10;
    }

    @Override // j1.e2
    public final int a(u4.c cVar) {
        if ((this.f4954b & 16) != 0) {
            return this.f4953a.a(cVar);
        }
        return 0;
    }

    @Override // j1.e2
    public final int b(u4.c cVar) {
        if ((this.f4954b & 32) != 0) {
            return this.f4953a.b(cVar);
        }
        return 0;
    }

    @Override // j1.e2
    public final int c(u4.c cVar, u4.m mVar) {
        int i10;
        if (mVar == u4.m.P) {
            i10 = 4;
        } else {
            i10 = 1;
        }
        if ((i10 & this.f4954b) != 0) {
            return this.f4953a.c(cVar, mVar);
        }
        return 0;
    }

    @Override // j1.e2
    public final int d(u4.c cVar, u4.m mVar) {
        int i10;
        if (mVar == u4.m.P) {
            i10 = 8;
        } else {
            i10 = 2;
        }
        if ((i10 & this.f4954b) != 0) {
            return this.f4953a.d(cVar, mVar);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        if (s8.j.b(this.f4953a, d1Var.f4953a) && this.f4954b == d1Var.f4954b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4954b) + (this.f4953a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f4953a);
        sb2.append(" only ");
        StringBuilder sb3 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb4 = new StringBuilder();
        int i10 = d.f4947d;
        int i11 = this.f4954b;
        if ((i11 & i10) == i10) {
            d.I(sb4, "Start");
        }
        int i12 = d.f4948f;
        if ((i11 & i12) == i12) {
            d.I(sb4, "Left");
        }
        if ((i11 & 16) == 16) {
            d.I(sb4, "Top");
        }
        int i13 = d.e;
        if ((i11 & i13) == i13) {
            d.I(sb4, "End");
        }
        int i14 = d.f4949g;
        if ((i11 & i14) == i14) {
            d.I(sb4, "Right");
        }
        if ((i11 & 32) == 32) {
            d.I(sb4, "Bottom");
        }
        String sb5 = sb4.toString();
        s8.j.e("toString(...)", sb5);
        sb3.append(sb5);
        sb3.append(')');
        sb2.append((Object) sb3.toString());
        sb2.append(')');
        return sb2.toString();
    }
}
