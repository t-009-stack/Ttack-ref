package n4;

import b8.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements g {

    /* renamed from: a, reason: collision with root package name */
    public final i4.g f6818a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6819b;

    public a(i4.g gVar, int i10) {
        this.f6818a = gVar;
        this.f6819b = i10;
    }

    @Override // n4.g
    public final void a(h0 h0Var) {
        int length;
        int i10 = h0Var.f915d;
        i4.g gVar = this.f6818a;
        int i11 = -1;
        if (i10 != -1) {
            h0Var.m(i10, h0Var.e, gVar.Q);
        } else {
            h0Var.m(h0Var.f913b, h0Var.f914c, gVar.Q);
        }
        int i12 = h0Var.f913b;
        int i13 = h0Var.f914c;
        if (i12 == i13) {
            i11 = i13;
        }
        int i14 = this.f6819b;
        if (i14 > 0) {
            length = (i11 + i14) - 1;
        } else {
            length = (i11 + i14) - gVar.Q.length();
        }
        int l10 = f2.e.l(length, 0, ((b8.b) h0Var.f916f).b());
        h0Var.o(l10, l10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (s8.j.b(this.f6818a.Q, aVar.f6818a.Q) && this.f6819b == aVar.f6819b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f6818a.Q.hashCode() * 31) + this.f6819b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CommitTextCommand(text='");
        sb2.append(this.f6818a.Q);
        sb2.append("', newCursorPosition=");
        return a1.a.o(sb2, this.f6819b, ')');
    }

    public a(String str, int i10) {
        this(new i4.g(str), i10);
    }
}
