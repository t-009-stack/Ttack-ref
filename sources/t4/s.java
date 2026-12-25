package t4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: c, reason: collision with root package name */
    public static final s f8592c = new s(2, false);

    /* renamed from: d, reason: collision with root package name */
    public static final s f8593d = new s(1, true);

    /* renamed from: a, reason: collision with root package name */
    public final int f8594a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8595b;

    public s(int i10, boolean z3) {
        this.f8594a = i10;
        this.f8595b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f8594a == sVar.f8594a && this.f8595b == sVar.f8595b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8595b) + (Integer.hashCode(this.f8594a) * 31);
    }

    public final String toString() {
        if (equals(f8592c)) {
            return "TextMotion.Static";
        }
        if (equals(f8593d)) {
            return "TextMotion.Animated";
        }
        return "Invalid";
    }
}
