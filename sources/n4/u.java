package n4;

import b8.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u implements g {

    /* renamed from: a, reason: collision with root package name */
    public final int f6868a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6869b;

    public u(int i10, int i11) {
        this.f6868a = i10;
        this.f6869b = i11;
    }

    @Override // n4.g
    public final void a(h0 h0Var) {
        int l10 = f2.e.l(this.f6868a, 0, ((b8.b) h0Var.f916f).b());
        int l11 = f2.e.l(this.f6869b, 0, ((b8.b) h0Var.f916f).b());
        if (l10 < l11) {
            h0Var.o(l10, l11);
        } else {
            h0Var.o(l11, l10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f6868a == uVar.f6868a && this.f6869b == uVar.f6869b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f6868a * 31) + this.f6869b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetSelectionCommand(start=");
        sb2.append(this.f6868a);
        sb2.append(", end=");
        return a1.a.o(sb2, this.f6869b, ')');
    }
}
