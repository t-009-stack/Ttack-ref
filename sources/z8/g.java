package z8;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements h {

    /* renamed from: a, reason: collision with root package name */
    public final h f10708a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.c f10709b;

    /* renamed from: c, reason: collision with root package name */
    public final v2.d f10710c;

    public g(h hVar, r8.c cVar, v2.d dVar) {
        s8.j.f("sequence", hVar);
        this.f10708a = hVar;
        this.f10709b = cVar;
        this.f10710c = dVar;
    }

    @Override // z8.h
    public final Iterator iterator() {
        return new e(this);
    }
}
