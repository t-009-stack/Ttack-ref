package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f10048a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10049b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10050c;

    public k(byte[] bArr, int i10, int i11) {
        s8.j.f("data", bArr);
        this.f10048a = bArr;
        this.f10049b = i10;
        this.f10050c = i11;
    }

    public final int a() {
        return this.f10050c - this.f10049b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(byte[] bArr) {
        this(bArr, 0, bArr.length);
        s8.j.f("data", bArr);
    }
}
