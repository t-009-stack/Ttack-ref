package i2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements q0 {

    /* renamed from: a, reason: collision with root package name */
    public final y2.h f4560a;

    /* renamed from: b, reason: collision with root package name */
    public final y2.h f4561b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4562c;

    public b(y2.h hVar, y2.h hVar2, int i10) {
        this.f4560a = hVar;
        this.f4561b = hVar2;
        this.f4562c = i10;
    }

    @Override // i2.q0
    public final int a(u4.k kVar, long j7, int i10, u4.m mVar) {
        int a10 = this.f4561b.a(0, kVar.d(), mVar);
        int i11 = -this.f4560a.a(0, i10, mVar);
        u4.m mVar2 = u4.m.P;
        int i12 = this.f4562c;
        if (mVar != mVar2) {
            i12 = -i12;
        }
        return kVar.f8674a + a10 + i11 + i12;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (!this.f4560a.equals(bVar.f4560a) || !this.f4561b.equals(bVar.f4561b) || this.f4562c != bVar.f4562c) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4562c) + a1.a.b(this.f4561b.f9656a, Float.hashCode(this.f4560a.f9656a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Horizontal(menuAlignment=");
        sb2.append(this.f4560a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f4561b);
        sb2.append(", offset=");
        return a1.a.o(sb2, this.f4562c, ')');
    }
}
