package f9;

import c8.a0;
import s8.u;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends c {
    public final a Z;

    public n(int i10, a aVar) {
        super(i10);
        this.Z = aVar;
        if (aVar != a.P) {
            if (i10 >= 1) {
            } else {
                throw new IllegalArgumentException(e2.a.h(i10, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + u.a(c.class).b() + " instead").toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b6, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(java.lang.Object r16, boolean r17) {
        /*
            r15 = this;
            f9.a r1 = r15.Z
            f9.a r2 = f9.a.R
            c8.a0 r8 = c8.a0.f1343a
            if (r1 != r2) goto L17
            java.lang.Object r0 = super.r(r16)
            boolean r1 = r0 instanceof f9.i
            if (r1 == 0) goto L16
            boolean r1 = r0 instanceof f9.h
            if (r1 == 0) goto L15
            goto L16
        L15:
            return r8
        L16:
            return r0
        L17:
            i9.t r6 = f9.e.f3719d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f9.c.U
            java.lang.Object r1 = r1.get(r15)
            f9.k r1 = (f9.k) r1
        L21:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = f9.c.Q
            long r2 = r2.getAndIncrement(r15)
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r4 = r4 & r2
            r7 = 0
            boolean r7 = r15.t(r2, r7)
            int r9 = f9.e.f3717b
            long r10 = (long) r9
            long r2 = r4 / r10
            long r12 = r4 % r10
            int r12 = (int) r12
            long r13 = r1.f4882c
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L53
            f9.k r2 = f9.c.c(r15, r2, r1)
            if (r2 != 0) goto L52
            if (r7 == 0) goto L21
            java.lang.Throwable r0 = r15.p()
            f9.h r1 = new f9.h
            r1.<init>(r0)
            return r1
        L52:
            r1 = r2
        L53:
            r0 = r15
            r3 = r16
            r2 = r12
            int r12 = f9.c.f(r0, r1, r2, r3, r4, r6, r7)
            if (r12 == 0) goto Lb7
            r3 = 1
            if (r12 == r3) goto Lb6
            r3 = 2
            if (r12 == r3) goto L90
            r2 = 3
            if (r12 == r2) goto L88
            r2 = 4
            if (r12 == r2) goto L71
            r2 = 5
            if (r12 == r2) goto L6d
            goto L21
        L6d:
            r1.b()
            goto L21
        L71:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = f9.c.R
            long r2 = r2.get(r15)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L7e
            r1.b()
        L7e:
            java.lang.Throwable r0 = r15.p()
            f9.h r1 = new f9.h
            r1.<init>(r0)
            return r1
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unexpected"
            r0.<init>(r1)
            throw r0
        L90:
            if (r7 == 0) goto L9f
            r1.i()
            java.lang.Throwable r0 = r15.p()
            f9.h r1 = new f9.h
            r1.<init>(r0)
            return r1
        L9f:
            boolean r3 = r6 instanceof d9.a2
            if (r3 == 0) goto La6
            d9.a2 r6 = (d9.a2) r6
            goto La7
        La6:
            r6 = 0
        La7:
            if (r6 == 0) goto Lae
            int r12 = r2 + r9
            r6.a(r1, r12)
        Lae:
            long r3 = r1.f4882c
            long r3 = r3 * r10
            long r1 = (long) r2
            long r3 = r3 + r1
            r15.j(r3)
        Lb6:
            return r8
        Lb7:
            r1.b()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.n.F(java.lang.Object, boolean):java.lang.Object");
    }

    @Override // f9.c, f9.s
    public final Object a(h8.c cVar, Object obj) {
        if (!(F(obj, true) instanceof h)) {
            return a0.f1343a;
        }
        throw p();
    }

    @Override // f9.c, f9.s
    public final Object r(Object obj) {
        return F(obj, false);
    }

    @Override // f9.c
    public final boolean v() {
        if (this.Z == a.Q) {
            return true;
        }
        return false;
    }
}
