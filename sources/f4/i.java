package f4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f3617d = new i(0.0f, 0, new x8.a(0.0f, 0.0f));

    /* renamed from: a, reason: collision with root package name */
    public final float f3618a;

    /* renamed from: b, reason: collision with root package name */
    public final x8.a f3619b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3620c;

    public i(float f10, int i10, x8.a aVar) {
        this.f3618a = f10;
        this.f3619b = aVar;
        this.f3620c = i10;
        if (!Float.isNaN(f10)) {
        } else {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final x8.a a() {
        return this.f3619b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f3618a == iVar.f3618a && s8.j.b(this.f3619b, iVar.f3619b) && this.f3620c == iVar.f3620c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f3619b.hashCode() + (Float.hashCode(this.f3618a) * 31)) * 31) + this.f3620c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProgressBarRangeInfo(current=");
        sb2.append(this.f3618a);
        sb2.append(", range=");
        sb2.append(this.f3619b);
        sb2.append(", steps=");
        return a1.a.o(sb2, this.f3620c, ')');
    }
}
