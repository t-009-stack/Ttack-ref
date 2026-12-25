package z4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends f2.h {

    /* renamed from: h, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f10602h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f10603i;

    /* renamed from: j, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f10604j;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f10605k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f10606l;

    public e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(25);
        this.f10602h = atomicReferenceFieldUpdater;
        this.f10603i = atomicReferenceFieldUpdater2;
        this.f10604j = atomicReferenceFieldUpdater3;
        this.f10605k = atomicReferenceFieldUpdater4;
        this.f10606l = atomicReferenceFieldUpdater5;
    }

    @Override // f2.h
    public final boolean G(h hVar, d dVar, d dVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f10605k;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, dVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == dVar);
        return false;
    }

    @Override // f2.h
    public final boolean H(h hVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f10606l;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == obj);
        return false;
    }

    @Override // f2.h
    public final boolean I(h hVar, g gVar, g gVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f10604j;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, gVar, gVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == gVar);
        return false;
    }

    @Override // f2.h
    public final void i0(g gVar, g gVar2) {
        this.f10603i.lazySet(gVar, gVar2);
    }

    @Override // f2.h
    public final void j0(g gVar, Thread thread) {
        this.f10602h.lazySet(gVar, thread);
    }
}
