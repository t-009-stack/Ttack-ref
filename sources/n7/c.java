package n7;

import a7.p;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f6900a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f6901b;

    /* renamed from: c, reason: collision with root package name */
    public final p[] f6902c;

    public c(int i10, int i11, int i12, int i13, int[] iArr) {
        this.f6900a = i10;
        this.f6901b = iArr;
        float f10 = i13;
        this.f6902c = new p[]{new p(i11, f10), new p(i12, f10)};
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c) || this.f6900a != ((c) obj).f6900a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f6900a;
    }
}
