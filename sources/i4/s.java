package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final q4.c f4798a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4799b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4800c;

    public s(q4.c cVar, int i10, int i11) {
        this.f4798a = cVar;
        this.f4799b = i10;
        this.f4800c = i11;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof s) {
                s sVar = (s) obj;
                if (!this.f4798a.equals(sVar.f4798a) || this.f4799b != sVar.f4799b || this.f4800c != sVar.f4800c) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4800c) + a1.a.c(this.f4799b, this.f4798a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb2.append(this.f4798a);
        sb2.append(", startIndex=");
        sb2.append(this.f4799b);
        sb2.append(", endIndex=");
        return a1.a.o(sb2, this.f4800c, ')');
    }
}
