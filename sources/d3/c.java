package d3;

import x3.w0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f2812a;

    public c(r8.c cVar) {
        this.f2812a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        if (this.f2812a == ((c) obj).f2812a) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d3.e, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f2818d0 = this.f2812a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((e) qVar).f2818d0 = this.f2812a;
    }

    public final int hashCode() {
        return this.f2812a.hashCode();
    }
}
