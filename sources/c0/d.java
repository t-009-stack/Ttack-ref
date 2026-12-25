package c0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends a0.b {

    /* renamed from: a, reason: collision with root package name */
    public final int f1181a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final b f1182b = b.S;

    @Override // a0.b
    public final b a() {
        return this.f1182b;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ImageFormatFeature(imageCaptureOutputFormat=");
        int i10 = this.f1181a;
        if (i10 != 0) {
            if (i10 != 1) {
                str = "UNDEFINED(" + i10 + ')';
            } else {
                str = "JPEG_R";
            }
        } else {
            str = "JPEG";
        }
        return e2.a.k(sb2, str, ')');
    }
}
