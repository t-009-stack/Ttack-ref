package m4;

import a8.u0;
import java.util.List;
import k2.j1;
import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements u2 {
    public final List P;
    public final h0 Q;
    public final u0 R;
    public final r8.c S;
    public final b T;
    public final j1 U;
    public boolean V = true;

    public g(List list, Object obj, h0 h0Var, u0 u0Var, r8.c cVar, b bVar) {
        this.P = list;
        this.Q = h0Var;
        this.R = u0Var;
        this.S = cVar;
        this.T = bVar;
        this.U = k2.s.x(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c7, code lost:
    
        if (d9.z.B(r2) == r3) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061 A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:12:0x0037, B:16:0x0061, B:18:0x006d, B:25:0x0090, B:30:0x00b8, B:36:0x004f, B:39:0x0058), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0090 A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:12:0x0037, B:16:0x0061, B:18:0x006d, B:25:0x0090, B:30:0x00b8, B:36:0x004f, B:39:0x0058), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8 A[Catch: all -> 0x003c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:12:0x0037, B:16:0x0061, B:18:0x006d, B:25:0x0090, B:30:0x00b8, B:36:0x004f, B:39:0x0058), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006b -> B:14:0x00cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00c7 -> B:13:0x00ca). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(j8.c r18) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.g.a(j8.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(m4.n r7, j8.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof m4.f
            if (r0 == 0) goto L13
            r0 = r8
            m4.f r0 = (m4.f) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            m4.f r0 = new m4.f
            r0.<init>(r6, r8)
        L18:
            h8.h r8 = r0.Q
            java.lang.Object r1 = r0.T
            i8.a r2 = i8.a.P
            int r3 = r0.V
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L38
            if (r3 != r4) goto L30
            m4.n r7 = r0.S
            za.b.H(r1)     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L2e
            return r1
        L2c:
            r6 = move-exception
            goto L4f
        L2e:
            r6 = move-exception
            goto L73
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            za.b.H(r1)
            h9.e r1 = new h9.e     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L2e
            r3 = 3
            r1.<init>(r6, r7, r5, r3)     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L2e
            r0.S = r7     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L2e
            r0.V = r4     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L2e
            r3 = 15000(0x3a98, double:7.411E-320)
            java.lang.Object r6 = d9.z.A(r3, r1, r0)     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L2e
            if (r6 != r2) goto L4e
            return r2
        L4e:
            return r6
        L4f:
            s8.j.c(r8)
            d9.u r0 = d9.u.P
            h8.f r0 = r8.C(r0)
            d9.v r0 = (d9.v) r0
            if (r0 == 0) goto L7c
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to load font "
            r2.<init>(r3)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r1.<init>(r7, r6)
            r0.j(r8, r1)
            goto L7c
        L73:
            s8.j.c(r8)
            boolean r7 = d9.z.q(r8)
            if (r7 == 0) goto L7d
        L7c:
            return r5
        L7d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.g.c(m4.n, j8.c):java.lang.Object");
    }

    @Override // k2.u2
    public final Object getValue() {
        return this.U.getValue();
    }
}
