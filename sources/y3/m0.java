package y3;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 implements d9.x {
    public final View P;
    public final n4.w Q;
    public final d9.x R;
    public final AtomicReference S = new AtomicReference(null);

    public m0(View view, n4.w wVar, d9.x xVar) {
        this.P = view;
        this.Q = wVar;
        this.R = xVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(b2.z r6, j8.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof y3.l0
            if (r0 == 0) goto L13
            r0 = r7
            y3.l0 r0 = (y3.l0) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            y3.l0 r0 = new y3.l0
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.S
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2b:
            za.b.H(r7)
            goto L4f
        L2f:
            za.b.H(r7)
            a1.f r7 = new a1.f
            r2 = 8
            r7.<init>(r2, r6, r5)
            h9.e r6 = new h9.e
            r4 = 0
            r6.<init>(r5, r4, r2)
            r0.U = r3
            b1.f r2 = new b1.f
            java.util.concurrent.atomic.AtomicReference r5 = r5.S
            r2.<init>(r7, r5, r6, r4)
            java.lang.Object r5 = d9.z.f(r2, r0)
            if (r5 != r1) goto L4f
            return
        L4f:
            c8.f r5 = new c8.f
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.m0.a(b2.z, j8.c):void");
    }

    @Override // d9.x
    public final h8.h i() {
        return this.R.i();
    }
}
