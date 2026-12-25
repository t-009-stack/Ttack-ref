package ha;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final p f4520a = new p(new byte[0], 0, 0, false);

    /* renamed from: b, reason: collision with root package name */
    public static final int f4521b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f4522c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f4521b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i10 = 0; i10 < highestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        f4522c = atomicReferenceArr;
    }

    public static final void a(p pVar) {
        int i10;
        s8.j.f("segment", pVar);
        if (pVar.f4518f == null && pVar.f4519g == null) {
            if (!pVar.f4517d) {
                AtomicReference atomicReference = f4522c[(int) (Thread.currentThread().getId() & (f4521b - 1))];
                p pVar2 = f4520a;
                p pVar3 = (p) atomicReference.getAndSet(pVar2);
                if (pVar3 == pVar2) {
                    return;
                }
                if (pVar3 != null) {
                    i10 = pVar3.f4516c;
                } else {
                    i10 = 0;
                }
                if (i10 >= 65536) {
                    atomicReference.set(pVar3);
                    return;
                }
                pVar.f4518f = pVar3;
                pVar.f4515b = 0;
                pVar.f4516c = i10 + 8192;
                atomicReference.set(pVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final p b() {
        AtomicReference atomicReference = f4522c[(int) (Thread.currentThread().getId() & (f4521b - 1))];
        p pVar = f4520a;
        p pVar2 = (p) atomicReference.getAndSet(pVar);
        if (pVar2 == pVar) {
            return new p();
        }
        if (pVar2 == null) {
            atomicReference.set(null);
            return new p();
        }
        atomicReference.set(pVar2.f4518f);
        pVar2.f4518f = null;
        pVar2.f4516c = 0;
        return pVar2;
    }
}
