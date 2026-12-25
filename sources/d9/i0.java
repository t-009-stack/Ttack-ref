package d9;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i0 extends k9.i {
    public int R;

    public i0(int i10) {
        super(0L, false);
        this.R = i10;
    }

    public abstract h8.c c();

    public Throwable e(Object obj) {
        r rVar;
        if (obj instanceof r) {
            rVar = (r) obj;
        } else {
            rVar = null;
        }
        if (rVar == null) {
            return null;
        }
        return rVar.f2968a;
    }

    public final void i(Throwable th) {
        z.n(c().h(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object j();

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        r4 = (d9.b1) r5.C(d9.u.Q);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            h8.c r0 = r11.c()     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"
            s8.j.d(r1, r0)     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            i9.g r0 = (i9.g) r0     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            j8.c r1 = r0.T     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            java.lang.Object r0 = r0.V     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            h8.h r2 = r1.h()     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            java.lang.Object r0 = i9.b.n(r2, r0)     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            i9.t r3 = i9.b.f4865d     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            r4 = 0
            if (r0 == r3) goto L27
            d9.y1 r3 = d9.z.y(r1, r2, r0)     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            goto L28
        L21:
            r0 = move-exception
            goto L8d
        L24:
            r0 = move-exception
            goto L91
        L27:
            r3 = r4
        L28:
            h8.h r5 = r1.h()     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r6 = r11.j()     // Catch: java.lang.Throwable -> L4b
            java.lang.Throwable r7 = r11.e(r6)     // Catch: java.lang.Throwable -> L4b
            if (r7 != 0) goto L4d
            int r8 = r11.R     // Catch: java.lang.Throwable -> L4b
            r9 = 1
            if (r8 == r9) goto L40
            r10 = 2
            if (r8 != r10) goto L3f
            goto L40
        L3f:
            r9 = 0
        L40:
            if (r9 == 0) goto L4d
            d9.u r4 = d9.u.Q     // Catch: java.lang.Throwable -> L4b
            h8.f r4 = r5.C(r4)     // Catch: java.lang.Throwable -> L4b
            d9.b1 r4 = (d9.b1) r4     // Catch: java.lang.Throwable -> L4b
            goto L4d
        L4b:
            r1 = move-exception
            goto L81
        L4d:
            if (r4 == 0) goto L64
            boolean r5 = r4.c()     // Catch: java.lang.Throwable -> L4b
            if (r5 != 0) goto L64
            java.util.concurrent.CancellationException r4 = r4.v()     // Catch: java.lang.Throwable -> L4b
            r11.b(r4)     // Catch: java.lang.Throwable -> L4b
            c8.l r4 = za.b.d(r4)     // Catch: java.lang.Throwable -> L4b
            r1.q(r4)     // Catch: java.lang.Throwable -> L4b
            goto L75
        L64:
            if (r7 == 0) goto L6e
            c8.l r4 = za.b.d(r7)     // Catch: java.lang.Throwable -> L4b
            r1.q(r4)     // Catch: java.lang.Throwable -> L4b
            goto L75
        L6e:
            java.lang.Object r4 = r11.g(r6)     // Catch: java.lang.Throwable -> L4b
            r1.q(r4)     // Catch: java.lang.Throwable -> L4b
        L75:
            if (r3 == 0) goto L7d
            boolean r1 = r3.n0()     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            if (r1 == 0) goto L9e
        L7d:
            i9.b.g(r2, r0)     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            return
        L81:
            if (r3 == 0) goto L89
            boolean r3 = r3.n0()     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
            if (r3 == 0) goto L8c
        L89:
            i9.b.g(r2, r0)     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
        L8c:
            throw r1     // Catch: java.lang.Throwable -> L21 d9.g0 -> L24
        L8d:
            r11.i(r0)
            goto L9e
        L91:
            h8.c r11 = r11.c()
            h8.h r11 = r11.h()
            java.lang.Throwable r0 = r0.P
            d9.z.n(r11, r0)
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.i0.run():void");
    }

    public void b(CancellationException cancellationException) {
    }

    public Object g(Object obj) {
        return obj;
    }
}
