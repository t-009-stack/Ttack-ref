package h8;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements h, Serializable {
    public static final i P = new Object();

    @Override // h8.h
    public final f C(g gVar) {
        s8.j.f("key", gVar);
        return null;
    }

    @Override // h8.h
    public final h G(h hVar) {
        s8.j.f("context", hVar);
        return hVar;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // h8.h
    public final h l(g gVar) {
        s8.j.f("key", gVar);
        return this;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // h8.h
    public final Object n(Object obj, r8.e eVar) {
        return obj;
    }
}
