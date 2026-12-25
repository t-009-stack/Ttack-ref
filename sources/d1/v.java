package d1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final h1.k f2611a;

    /* renamed from: b, reason: collision with root package name */
    public final b1 f2612b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2613c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2614d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final f4.j f2615f;

    /* renamed from: g, reason: collision with root package name */
    public final r8.a f2616g;

    public v(h1.k kVar, b1 b1Var, boolean z3, boolean z10, String str, f4.j jVar, r8.a aVar) {
        this.f2611a = kVar;
        this.f2612b = b1Var;
        this.f2613c = z3;
        this.f2614d = z10;
        this.e = str;
        this.f2615f = jVar;
        this.f2616g = aVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && v.class == obj.getClass()) {
                v vVar = (v) obj;
                if (!s8.j.b(this.f2611a, vVar.f2611a) || !s8.j.b(this.f2612b, vVar.f2612b) || this.f2613c != vVar.f2613c || this.f2614d != vVar.f2614d || !s8.j.b(this.e, vVar.e) || !s8.j.b(this.f2615f, vVar.f2615f) || this.f2616g != vVar.f2616g) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new f(this.f2611a, this.f2612b, this.f2613c, this.f2614d, this.e, this.f2615f, this.f2616g);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((y) qVar).c1(this.f2611a, this.f2612b, this.f2613c, this.f2614d, this.e, this.f2615f, this.f2616g);
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        h1.k kVar = this.f2611a;
        if (kVar != null) {
            i10 = kVar.hashCode();
        } else {
            i10 = 0;
        }
        int i14 = i10 * 31;
        b1 b1Var = this.f2612b;
        if (b1Var != null) {
            i11 = b1Var.hashCode();
        } else {
            i11 = 0;
        }
        int f10 = a1.a.f(a1.a.f((i14 + i11) * 31, 31, this.f2613c), 31, this.f2614d);
        String str = this.e;
        if (str != null) {
            i12 = str.hashCode();
        } else {
            i12 = 0;
        }
        int i15 = (f10 + i12) * 31;
        f4.j jVar = this.f2615f;
        if (jVar != null) {
            i13 = Integer.hashCode(jVar.f3621a);
        }
        return this.f2616g.hashCode() + ((i15 + i13) * 31);
    }
}
