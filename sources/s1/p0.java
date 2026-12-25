package s1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f8386a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f8387b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8388c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8389d;

    public p0(int i10, Boolean bool, int i11, int i12, int i13) {
        i10 = (i13 & 1) != 0 ? -1 : i10;
        bool = (i13 & 2) != 0 ? null : bool;
        i11 = (i13 & 4) != 0 ? 0 : i11;
        i12 = (i13 & 8) != 0 ? -1 : i12;
        this.f8386a = i10;
        this.f8387b = bool;
        this.f8388c = i11;
        this.f8389d = i12;
    }

    public final n4.j a(boolean z3) {
        int i10;
        boolean z10;
        int i11;
        int i12 = this.f8386a;
        n4.k kVar = new n4.k(i12);
        n4.i iVar = null;
        if (i12 == -1) {
            kVar = null;
        }
        if (kVar != null) {
            i10 = kVar.f6852a;
        } else {
            i10 = 0;
        }
        int i13 = i10;
        int i14 = 1;
        Boolean bool = this.f8387b;
        if (bool != null) {
            z10 = bool.booleanValue();
        } else {
            z10 = true;
        }
        int i15 = this.f8388c;
        n4.l lVar = new n4.l(i15);
        if (i15 == 0) {
            lVar = null;
        }
        if (lVar != null) {
            i11 = lVar.f6853a;
        } else {
            i11 = 1;
        }
        int i16 = this.f8389d;
        n4.i iVar2 = new n4.i(i16);
        if (i16 != -1) {
            iVar = iVar2;
        }
        if (iVar != null) {
            i14 = iVar.f6845a;
        }
        return new n4.j(z3, i13, z10, i11, i14, p4.b.R);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p0) {
                p0 p0Var = (p0) obj;
                if (this.f8386a == p0Var.f8386a && s8.j.b(this.f8387b, p0Var.f8387b) && this.f8388c == p0Var.f8388c && this.f8389d == p0Var.f8389d) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10;
        int hashCode = Integer.hashCode(this.f8386a) * 31;
        Boolean bool = this.f8387b;
        if (bool != null) {
            i10 = bool.hashCode();
        } else {
            i10 = 0;
        }
        return a1.a.c(this.f8389d, a1.a.c(this.f8388c, (hashCode + i10) * 31, 31), 29791);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) n4.k.a(this.f8386a)) + ", autoCorrectEnabled=" + this.f8387b + ", keyboardType=" + ((Object) n4.l.a(this.f8388c)) + ", imeAction=" + ((Object) n4.i.a(this.f8389d)) + ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)";
    }
}
