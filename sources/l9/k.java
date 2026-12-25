package l9;

import i9.r;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends r {
    public final /* synthetic */ AtomicReferenceArray e;

    public k(long j7, k kVar, int i10) {
        super(j7, kVar, i10);
        this.e = new AtomicReferenceArray(j.f6264f);
    }

    @Override // i9.r
    public final int g() {
        return j.f6264f;
    }

    @Override // i9.r
    public final void h(int i10, h8.h hVar) {
        this.e.set(i10, j.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f4882c + ", hashCode=" + hashCode() + ']';
    }
}
