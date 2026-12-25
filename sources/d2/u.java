package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final long f2748a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2749b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2750c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2751d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final i4.l0 f2752f;

    public u(long j7, int i10, int i11, int i12, int i13, i4.l0 l0Var) {
        this.f2748a = j7;
        this.f2749b = i10;
        this.f2750c = i11;
        this.f2751d = i12;
        this.e = i13;
        this.f2752f = l0Var;
    }

    public final w a(int i10) {
        return new w(f1.u(this.f2752f, i10), i10, this.f2748a);
    }

    public final i b() {
        int i10 = this.f2750c;
        int i11 = this.f2751d;
        if (i10 < i11) {
            return i.Q;
        }
        if (i10 > i11) {
            return i.P;
        }
        return i.R;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionInfo(id=");
        sb2.append(this.f2748a);
        sb2.append(", range=(");
        int i10 = this.f2750c;
        sb2.append(i10);
        sb2.append('-');
        i4.l0 l0Var = this.f2752f;
        sb2.append(f1.u(l0Var, i10));
        sb2.append(',');
        int i11 = this.f2751d;
        sb2.append(i11);
        sb2.append('-');
        sb2.append(f1.u(l0Var, i11));
        sb2.append("), prevOffset=");
        return a1.a.o(sb2, this.e, ')');
    }
}
