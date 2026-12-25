package n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f6745a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6746b;

    /* renamed from: c, reason: collision with root package name */
    public final s f6747c;

    public i(int i10, int i11, s sVar) {
        this.f6745a = i10;
        this.f6746b = i11;
        this.f6747c = sVar;
        if (i10 < 0) {
            i1.b.a("startIndex should be >= 0");
        }
        if (i11 > 0) {
            return;
        }
        i1.b.a("size should be > 0");
    }
}
