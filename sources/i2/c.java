package i2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final y2.i f4565a;

    /* renamed from: b, reason: collision with root package name */
    public final y2.i f4566b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4567c;

    public c(y2.i iVar, y2.i iVar2, int i10) {
        this.f4565a = iVar;
        this.f4566b = iVar2;
        this.f4567c = i10;
    }

    @Override // i2.r0
    public final int a(u4.k kVar, long j7, int i10) {
        int a10 = this.f4566b.a(0, kVar.b());
        return kVar.f8675b + a10 + (-this.f4565a.a(0, i10)) + this.f4567c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (!this.f4565a.equals(cVar.f4565a) || !this.f4566b.equals(cVar.f4566b) || this.f4567c != cVar.f4567c) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4567c) + a1.a.b(this.f4566b.f9657a, Float.hashCode(this.f4565a.f9657a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(menuAlignment=");
        sb2.append(this.f4565a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f4566b);
        sb2.append(", offset=");
        return a1.a.o(sb2, this.f4567c, ')');
    }
}
