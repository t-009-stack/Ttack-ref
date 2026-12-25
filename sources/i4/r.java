package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final a f4791a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4792b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4793c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4794d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final float f4795f;

    /* renamed from: g, reason: collision with root package name */
    public final float f4796g;

    public r(a aVar, int i10, int i11, int i12, int i13, float f10, float f11) {
        this.f4791a = aVar;
        this.f4792b = i10;
        this.f4793c = i11;
        this.f4794d = i12;
        this.e = i13;
        this.f4795f = f10;
        this.f4796g = f11;
    }

    public final e3.c a(e3.c cVar) {
        return cVar.j((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(this.f4795f) & 4294967295L));
    }

    public final long b(long j7, boolean z3) {
        if (z3) {
            long j9 = o0.f4776b;
            if (o0.b(j7, j9)) {
                return j9;
            }
        }
        int i10 = o0.f4777c;
        int i11 = this.f4792b;
        return f0.b(((int) (j7 >> 32)) + i11, ((int) (j7 & 4294967295L)) + i11);
    }

    public final e3.c c(e3.c cVar) {
        float f10 = -this.f4795f;
        return cVar.j((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L));
    }

    public final int d(int i10) {
        int i11 = this.f4793c;
        int i12 = this.f4792b;
        return f2.e.l(i10, i12, i11) - i12;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof r) {
                r rVar = (r) obj;
                if (!this.f4791a.equals(rVar.f4791a) || this.f4792b != rVar.f4792b || this.f4793c != rVar.f4793c || this.f4794d != rVar.f4794d || this.e != rVar.e || Float.compare(this.f4795f, rVar.f4795f) != 0 || Float.compare(this.f4796g, rVar.f4796g) != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4796g) + a1.a.b(this.f4795f, a1.a.c(this.e, a1.a.c(this.f4794d, a1.a.c(this.f4793c, a1.a.c(this.f4792b, this.f4791a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphInfo(paragraph=");
        sb2.append(this.f4791a);
        sb2.append(", startIndex=");
        sb2.append(this.f4792b);
        sb2.append(", endIndex=");
        sb2.append(this.f4793c);
        sb2.append(", startLineIndex=");
        sb2.append(this.f4794d);
        sb2.append(", endLineIndex=");
        sb2.append(this.e);
        sb2.append(", top=");
        sb2.append(this.f4795f);
        sb2.append(", bottom=");
        return a1.a.n(sb2, this.f4796g, ')');
    }
}
