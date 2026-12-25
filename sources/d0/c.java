package d0;

import s8.j;
import z.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final p1 f2458a;

    public c(p1 p1Var) {
        this.f2458a = p1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c) && j.b(this.f2458a, ((c) obj).f2458a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2458a.hashCode();
    }

    public final String toString() {
        return "UnsupportedUseCase(unsupportedUseCase=" + this.f2458a + ')';
    }
}
