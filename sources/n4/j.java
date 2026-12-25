package n4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: g, reason: collision with root package name */
    public static final j f6846g = new j(false, 0, true, 1, 1, p4.b.R);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6847a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6848b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6849c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6850d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final p4.b f6851f;

    public j(boolean z3, int i10, boolean z10, int i11, int i12, p4.b bVar) {
        this.f6847a = z3;
        this.f6848b = i10;
        this.f6849c = z10;
        this.f6850d = i11;
        this.e = i12;
        this.f6851f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof j) {
                j jVar = (j) obj;
                if (this.f6847a == jVar.f6847a && this.f6848b == jVar.f6848b && this.f6849c == jVar.f6849c && this.f6850d == jVar.f6850d && this.e == jVar.e && s8.j.b(this.f6851f, jVar.f6851f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f6851f.P.hashCode() + a1.a.c(this.e, a1.a.c(this.f6850d, a1.a.f(a1.a.c(this.f6848b, Boolean.hashCode(this.f6847a) * 31, 31), 31, this.f6849c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f6847a + ", capitalization=" + ((Object) k.a(this.f6848b)) + ", autoCorrect=" + this.f6849c + ", keyboardType=" + ((Object) l.a(this.f6850d)) + ", imeAction=" + ((Object) i.a(this.e)) + ", platformImeOptions=null, hintLocales=" + this.f6851f + ')';
    }
}
