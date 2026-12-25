package z8;

import java.util.Iterator;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements h, c {

    /* renamed from: a, reason: collision with root package name */
    public final h f10711a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10712b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10713c;

    public n(h hVar, int i10, int i11) {
        s8.j.f("sequence", hVar);
        this.f10711a = hVar;
        this.f10712b = i10;
        this.f10713c = i11;
        if (i10 >= 0) {
            if (i11 >= 0) {
                if (i11 >= i10) {
                    return;
                } else {
                    throw new IllegalArgumentException(e2.a.g(i11, i10, "endIndex should be not less than startIndex, but was ", " < ").toString());
                }
            }
            throw new IllegalArgumentException(y.c(i11, "endIndex should be non-negative, but is ").toString());
        }
        throw new IllegalArgumentException(y.c(i10, "startIndex should be non-negative, but is ").toString());
    }

    @Override // z8.c
    public final h a(int i10) {
        int i11 = this.f10713c;
        int i12 = this.f10712b;
        if (i10 >= i11 - i12) {
            return this;
        }
        return new n(this.f10711a, i12, i10 + i12);
    }

    @Override // z8.c
    public final h b(int i10) {
        int i11 = this.f10713c;
        int i12 = this.f10712b;
        if (i10 >= i11 - i12) {
            return d.f10704a;
        }
        return new n(this.f10711a, i12 + i10, i11);
    }

    @Override // z8.h
    public final Iterator iterator() {
        return new q2.c(this);
    }
}
