package s1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 {

    /* renamed from: g, reason: collision with root package name */
    public static final o0 f8379g = new o0(null, null, null, null, null, null);

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f8380a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.c f8381b;

    /* renamed from: c, reason: collision with root package name */
    public final r8.c f8382c;

    /* renamed from: d, reason: collision with root package name */
    public final r8.c f8383d;
    public final r8.c e;

    /* renamed from: f, reason: collision with root package name */
    public final r8.c f8384f;

    public o0(r8.c cVar, r8.c cVar2, r8.c cVar3, r8.c cVar4, r8.c cVar5, r8.c cVar6) {
        this.f8380a = cVar;
        this.f8381b = cVar2;
        this.f8382c = cVar3;
        this.f8383d = cVar4;
        this.e = cVar5;
        this.f8384f = cVar6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        if (this.f8380a == o0Var.f8380a && this.f8381b == o0Var.f8381b && this.f8382c == o0Var.f8382c && this.f8383d == o0Var.f8383d && this.e == o0Var.e && this.f8384f == o0Var.f8384f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = 0;
        r8.c cVar = this.f8380a;
        if (cVar != null) {
            i10 = cVar.hashCode();
        } else {
            i10 = 0;
        }
        int i16 = i10 * 31;
        r8.c cVar2 = this.f8381b;
        if (cVar2 != null) {
            i11 = cVar2.hashCode();
        } else {
            i11 = 0;
        }
        int i17 = (i16 + i11) * 31;
        r8.c cVar3 = this.f8382c;
        if (cVar3 != null) {
            i12 = cVar3.hashCode();
        } else {
            i12 = 0;
        }
        int i18 = (i17 + i12) * 31;
        r8.c cVar4 = this.f8383d;
        if (cVar4 != null) {
            i13 = cVar4.hashCode();
        } else {
            i13 = 0;
        }
        int i19 = (i18 + i13) * 31;
        r8.c cVar5 = this.e;
        if (cVar5 != null) {
            i14 = cVar5.hashCode();
        } else {
            i14 = 0;
        }
        int i20 = (i19 + i14) * 31;
        r8.c cVar6 = this.f8384f;
        if (cVar6 != null) {
            i15 = cVar6.hashCode();
        }
        return i20 + i15;
    }
}
