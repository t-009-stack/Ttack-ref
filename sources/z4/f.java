package z4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends f2.h {
    @Override // f2.h
    public final boolean G(h hVar, d dVar, d dVar2) {
        synchronized (hVar) {
            try {
                if (hVar.Q == dVar) {
                    hVar.Q = dVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f2.h
    public final boolean H(h hVar, Object obj, Object obj2) {
        synchronized (hVar) {
            try {
                if (hVar.P == obj) {
                    hVar.P = obj2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f2.h
    public final boolean I(h hVar, g gVar, g gVar2) {
        synchronized (hVar) {
            try {
                if (hVar.R == gVar) {
                    hVar.R = gVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f2.h
    public final void i0(g gVar, g gVar2) {
        gVar.f10609b = gVar2;
    }

    @Override // f2.h
    public final void j0(g gVar, Thread thread) {
        gVar.f10608a = thread;
    }
}
