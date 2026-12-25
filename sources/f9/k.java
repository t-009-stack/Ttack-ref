package f9;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends i9.r {
    public final c e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f3738f;

    public k(long j7, k kVar, c cVar, int i10) {
        super(j7, kVar, i10);
        this.e = cVar;
        this.f3738f = new AtomicReferenceArray(e.f3717b * 2);
    }

    @Override // i9.r
    public final int g() {
        return e.f3717b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0059, code lost:
    
        n(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x005c, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x005e, code lost:
    
        s8.j.c(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    @Override // i9.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(int r5, h8.h r6) {
        /*
            r4 = this;
            int r6 = f9.e.f3717b
            if (r5 < r6) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r5 = r5 - r6
        La:
            int r6 = r5 * 2
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r4.f3738f
            r1.get(r6)
        L11:
            java.lang.Object r6 = r4.l(r5)
            boolean r1 = r6 instanceof d9.a2
            f9.c r2 = r4.e
            r3 = 0
            if (r1 != 0) goto L62
            boolean r1 = r6 instanceof f9.t
            if (r1 == 0) goto L21
            goto L62
        L21:
            i9.t r1 = f9.e.f3724j
            if (r6 == r1) goto L59
            i9.t r1 = f9.e.f3725k
            if (r6 != r1) goto L2a
            goto L59
        L2a:
            i9.t r1 = f9.e.f3721g
            if (r6 == r1) goto L11
            i9.t r1 = f9.e.f3720f
            if (r6 != r1) goto L33
            goto L11
        L33:
            i9.t r4 = f9.e.f3723i
            if (r6 == r4) goto L7c
            i9.t r4 = f9.e.f3719d
            if (r6 != r4) goto L3c
            goto L7c
        L3c:
            i9.t r4 = f9.e.f3726l
            if (r6 != r4) goto L41
            goto L7c
        L41:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r5.<init>(r0)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L59:
            r4.n(r5, r3)
            if (r0 == 0) goto L7c
            s8.j.c(r2)
            return
        L62:
            if (r0 == 0) goto L67
            i9.t r1 = f9.e.f3724j
            goto L69
        L67:
            i9.t r1 = f9.e.f3725k
        L69:
            boolean r6 = r4.k(r5, r6, r1)
            if (r6 == 0) goto L11
            r4.n(r5, r3)
            r6 = r0 ^ 1
            r4.m(r5, r6)
            if (r0 == 0) goto L7c
            s8.j.c(r2)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.k.h(int, h8.h):void");
    }

    public final boolean k(int i10, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i11 = (i10 * 2) + 1;
        do {
            atomicReferenceArray = this.f3738f;
            if (atomicReferenceArray.compareAndSet(i11, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i11) == obj);
        return false;
    }

    public final Object l(int i10) {
        return this.f3738f.get((i10 * 2) + 1);
    }

    public final void m(int i10, boolean z3) {
        if (z3) {
            c cVar = this.e;
            s8.j.c(cVar);
            cVar.E((this.f4882c * e.f3717b) + i10);
        }
        i();
    }

    public final void n(int i10, Object obj) {
        this.f3738f.set(i10 * 2, obj);
    }

    public final void o(int i10, Object obj) {
        this.f3738f.set((i10 * 2) + 1, obj);
    }
}
