package n4;

import b8.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t implements g {

    /* renamed from: a, reason: collision with root package name */
    public final i4.g f6866a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6867b;

    public t(String str, int i10) {
        this.f6866a = new i4.g(str);
        this.f6867b = i10;
    }

    @Override // n4.g
    public final void a(h0 h0Var) {
        int length;
        int i10 = h0Var.f915d;
        i4.g gVar = this.f6866a;
        int i11 = -1;
        if (i10 != -1) {
            int i12 = h0Var.e;
            String str = gVar.Q;
            String str2 = gVar.Q;
            h0Var.m(i10, i12, str);
            if (str2.length() > 0) {
                h0Var.n(i10, str2.length() + i10);
            }
        } else {
            int i13 = h0Var.f913b;
            int i14 = h0Var.f914c;
            String str3 = gVar.Q;
            String str4 = gVar.Q;
            h0Var.m(i13, i14, str3);
            if (str4.length() > 0) {
                h0Var.n(i13, str4.length() + i13);
            }
        }
        int i15 = h0Var.f913b;
        int i16 = h0Var.f914c;
        if (i15 == i16) {
            i11 = i16;
        }
        int i17 = this.f6867b;
        if (i17 > 0) {
            length = (i11 + i17) - 1;
        } else {
            length = (i11 + i17) - gVar.Q.length();
        }
        int l10 = f2.e.l(length, 0, ((b8.b) h0Var.f916f).b());
        h0Var.o(l10, l10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (s8.j.b(this.f6866a.Q, tVar.f6866a.Q) && this.f6867b == tVar.f6867b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f6866a.Q.hashCode() * 31) + this.f6867b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingTextCommand(text='");
        sb2.append(this.f6866a.Q);
        sb2.append("', newCursorPosition=");
        return a1.a.o(sb2, this.f6867b, ')');
    }
}
