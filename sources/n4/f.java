package n4;

import b8.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements g {

    /* renamed from: a, reason: collision with root package name */
    public final int f6843a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6844b;

    public f(int i10, int i11) {
        boolean z3;
        this.f6843a = i10;
        this.f6844b = i11;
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
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 < this.f6843a) {
                int i13 = i12 + 1;
                int i14 = h0Var.f913b;
                if (i14 > i13) {
                    char f10 = h0Var.f((i14 - i13) - 1);
                    char f11 = h0Var.f(h0Var.f913b - i13);
                    if (Character.isHighSurrogate(f10) && Character.isLowSurrogate(f11)) {
                        i12 += 2;
                    } else {
                        i12 = i13;
                    }
                    i11++;
                } else {
                    i12 = i14;
                    break;
                }
            } else {
                break;
            }
        }
        int i15 = 0;
        while (true) {
            if (i10 >= this.f6844b) {
                break;
            }
            int i16 = i15 + 1;
            int i17 = h0Var.f914c;
            b8.b bVar = (b8.b) h0Var.f916f;
            if (i17 + i16 < bVar.b()) {
                char f12 = h0Var.f((h0Var.f914c + i16) - 1);
                char f13 = h0Var.f(h0Var.f914c + i16);
                if (Character.isHighSurrogate(f12) && Character.isLowSurrogate(f13)) {
                    i15 += 2;
                } else {
                    i15 = i16;
                }
                i10++;
            } else {
                i15 = bVar.b() - h0Var.f914c;
                break;
            }
        }
        int i18 = h0Var.f914c;
        h0Var.a(i18, i15 + i18);
        int i19 = h0Var.f913b;
        h0Var.a(i19 - i12, i19);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f6843a == fVar.f6843a && this.f6844b == fVar.f6844b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f6843a * 31) + this.f6844b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb2.append(this.f6843a);
        sb2.append(", lengthAfterCursor=");
        return a1.a.o(sb2, this.f6844b, ')');
    }
}
