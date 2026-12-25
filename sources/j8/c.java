package j8;

import d9.k;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c extends a {
    public final h8.h Q;
    public transient h8.c R;

    public c(h8.c cVar, h8.h hVar) {
        super(cVar);
        this.Q = hVar;
    }

    @Override // h8.c
    public h8.h h() {
        h8.h hVar = this.Q;
        j.c(hVar);
        return hVar;
    }

    @Override // j8.a
    public void p() {
        k kVar;
        h8.c cVar = this.R;
        if (cVar != null && cVar != this) {
            h8.f C = h().C(h8.d.P);
            j.c(C);
            i9.g gVar = (i9.g) cVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i9.g.W;
            do {
            } while (atomicReferenceFieldUpdater.get(gVar) == i9.b.f4864c);
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            if (obj instanceof k) {
                kVar = (k) obj;
            } else {
                kVar = null;
            }
            if (kVar != null) {
                kVar.n();
            }
        }
        this.R = b.P;
    }

    public c(h8.c cVar) {
        this(cVar, cVar != null ? cVar.h() : null);
    }
}
