package n4;

import b8.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s implements g {

    /* renamed from: a, reason: collision with root package name */
    public final int f6864a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6865b;

    public s(int i10, int i11) {
        this.f6864a = i10;
        this.f6865b = i11;
    }

    @Override // n4.g
    public final void a(h0 h0Var) {
        boolean z3;
        if (h0Var.f915d != -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        b8.b bVar = (b8.b) h0Var.f916f;
        if (z3) {
            h0Var.f915d = -1;
            h0Var.e = -1;
        }
        int l10 = f2.e.l(this.f6864a, 0, bVar.b());
        int l11 = f2.e.l(this.f6865b, 0, bVar.b());
        if (l10 != l11) {
            if (l10 < l11) {
                h0Var.n(l10, l11);
            } else {
                h0Var.n(l11, l10);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f6864a == sVar.f6864a && this.f6865b == sVar.f6865b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f6864a * 31) + this.f6865b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingRegionCommand(start=");
        sb2.append(this.f6864a);
        sb2.append(", end=");
        return a1.a.o(sb2, this.f6865b, ')');
    }
}
