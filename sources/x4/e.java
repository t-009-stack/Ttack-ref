package x4;

import c8.a0;
import d9.x;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends j8.i implements r8.e {
    public int T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ h V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(boolean z3, h hVar, long j7, h8.c cVar) {
        super(2, cVar);
        this.U = z3;
        this.V = hVar;
        this.W = j7;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((e) m((h8.c) obj2, (x) obj)).o(a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new e(this.U, this.V, this.W, cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r11 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if (r11 == r0) goto L18;
     */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            r10 = this;
            i8.a r0 = i8.a.P
            int r1 = r10.T
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            za.b.H(r11)
            goto L4b
        L10:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L18:
            za.b.H(r11)
            goto L35
        L1c:
            za.b.H(r11)
            boolean r11 = r10.U
            x4.h r1 = r10.V
            if (r11 != 0) goto L3b
            q3.d r4 = r1.P
            r10.T = r3
            r5 = 0
            long r7 = r10.W
            r9 = r10
            java.lang.Object r11 = r4.a(r5, r7, r9)
            if (r11 != r0) goto L35
            goto L4a
        L35:
            u4.q r11 = (u4.q) r11
            r11.getClass()
            goto L50
        L3b:
            r6 = r10
            q3.d r1 = r1.P
            r6.T = r2
            long r2 = r6.W
            r4 = 0
            java.lang.Object r11 = r1.a(r2, r4, r6)
            if (r11 != r0) goto L4b
        L4a:
            return r0
        L4b:
            u4.q r11 = (u4.q) r11
            r11.getClass()
        L50:
            c8.a0 r10 = c8.a0.f1343a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: x4.e.o(java.lang.Object):java.lang.Object");
    }
}
