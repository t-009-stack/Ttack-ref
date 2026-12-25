package l9;

import d9.z;
import i9.t;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends h implements a {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6252h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public c() {
        super(1);
        this.owner$volatile = d.f6253a;
    }

    public final boolean c() {
        if (Math.max(h.f6257g.get(this), 0) != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        r5 = r0.Q;
        l9.c.f6252h.set(r5, null);
        r2 = r0.P;
        r2.C(r1, r2.R, new b2.k(13, new h2.k1(11, r5, r0)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(j8.c r6) {
        /*
            r5 = this;
            boolean r0 = r5.e()
            c8.a0 r1 = c8.a0.f1343a
            if (r0 == 0) goto L9
            goto L53
        L9:
            h8.c r6 = f2.f.B(r6)
            d9.k r6 = d9.z.m(r6)
            l9.b r0 = new l9.b     // Catch: java.lang.Throwable -> L54
            r0.<init>(r5, r6)     // Catch: java.lang.Throwable -> L54
        L16:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = l9.h.f6257g     // Catch: java.lang.Throwable -> L54
            int r2 = r2.getAndDecrement(r5)     // Catch: java.lang.Throwable -> L54
            int r3 = r5.f6258a     // Catch: java.lang.Throwable -> L54
            if (r2 > r3) goto L16
            if (r2 <= 0) goto L40
            l9.c r5 = r0.Q     // Catch: java.lang.Throwable -> L54
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = l9.c.f6252h     // Catch: java.lang.Throwable -> L54
            r3 = 0
            r2.set(r5, r3)     // Catch: java.lang.Throwable -> L54
            d9.k r2 = r0.P     // Catch: java.lang.Throwable -> L54
            h2.k1 r3 = new h2.k1     // Catch: java.lang.Throwable -> L54
            r4 = 11
            r3.<init>(r4, r5, r0)     // Catch: java.lang.Throwable -> L54
            int r5 = r2.R     // Catch: java.lang.Throwable -> L54
            b2.k r0 = new b2.k     // Catch: java.lang.Throwable -> L54
            r4 = 13
            r0.<init>(r4, r3)     // Catch: java.lang.Throwable -> L54
            r2.C(r1, r5, r0)     // Catch: java.lang.Throwable -> L54
            goto L46
        L40:
            boolean r2 = r5.a(r0)     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L16
        L46:
            java.lang.Object r5 = r6.r()
            i8.a r6 = i8.a.P
            if (r5 != r6) goto L4f
            goto L50
        L4f:
            r5 = r1
        L50:
            if (r5 != r6) goto L53
            return r5
        L53:
            return r1
        L54:
            r5 = move-exception
            r6.B()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.c.d(j8.c):java.lang.Object");
    }

    public final boolean e() {
        int i10;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.f6257g;
            int i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = this.f6258a;
            if (i11 > i12) {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 > i12) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i12));
            } else {
                if (i11 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i11, i11 - 1)) {
                    f6252h.set(this, null);
                    return true;
                }
            }
        }
    }

    public final void f(Object obj) {
        while (c()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6252h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            t tVar = d.f6253a;
            if (obj2 != tVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, tVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                b();
                return;
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + z.k(this) + "[isLocked=" + c() + ",owner=" + f6252h.get(this) + ']';
    }
}
