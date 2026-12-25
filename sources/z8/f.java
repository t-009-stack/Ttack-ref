package z8;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements h {

    /* renamed from: a, reason: collision with root package name */
    public final h f10705a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10706b;

    /* renamed from: c, reason: collision with root package name */
    public final r8.c f10707c;

    public f(h hVar, boolean z3, r8.c cVar) {
        this.f10705a = hVar;
        this.f10706b = z3;
        this.f10707c = cVar;
    }

    @Override // z8.h
    public final Iterator iterator() {
        return new e(this);
    }
}
