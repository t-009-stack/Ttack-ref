package b8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final long f918a;

    /* renamed from: b, reason: collision with root package name */
    public final int f919b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f920c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f921d;
    public final d1 e;

    public j(long j7, int i10, byte[] bArr, byte[] bArr2, d1 d1Var) {
        this.f918a = j7;
        this.f919b = i10;
        this.f920c = bArr;
        this.f921d = bArr2;
        this.e = d1Var;
    }

    public final String a() {
        byte[] bArr = this.f921d;
        if (bArr.length == 0) {
            bArr = this.f920c;
        }
        return d1.g(bArr, 0, bArr.length);
    }
}
