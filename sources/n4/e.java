package n4;

import b8.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements g {

    /* renamed from: a, reason: collision with root package name */
    public final int f6841a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6842b;

    public e(int i10, int i11) {
        boolean z3;
        this.f6841a = i10;
        this.f6842b = i11;
        if (i10 >= 0 && i11 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            o4.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
        }
    }

    @Override // n4.g
    public final void a(h0 h0Var) {
        int i10 = h0Var.f914c;
        b8.b bVar = (b8.b) h0Var.f916f;
        int i11 = this.f6842b;
        int i12 = i10 + i11;
        if (((i10 ^ i12) & (i11 ^ i12)) < 0) {
            i12 = bVar.b();
        }
        h0Var.a(h0Var.f914c, Math.min(i12, bVar.b()));
        int i13 = h0Var.f913b;
        int i14 = this.f6841a;
        int i15 = i13 - i14;
        if (((i14 ^ i13) & (i13 ^ i15)) < 0) {
            i15 = 0;
        }
        h0Var.a(Math.max(0, i15), h0Var.f913b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f6841a == eVar.f6841a && this.f6842b == eVar.f6842b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f6841a * 31) + this.f6842b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb2.append(this.f6841a);
        sb2.append(", lengthAfterCursor=");
        return a1.a.o(sb2, this.f6842b, ')');
    }
}
