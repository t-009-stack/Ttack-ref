package g9;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.qc;
import com.oxprobabillity.hardtack.xk;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements f {
    public final h8.h P;
    public final int Q;
    public final f9.a R;
    public final /* synthetic */ int S;
    public final Object T;
    public final j8.i U;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(r8.f fVar, f fVar2, h8.h hVar, int i10, f9.a aVar) {
        this(hVar, i10, aVar);
        this.S = 1;
        this.S = 1;
        this.T = fVar2;
        this.U = (j8.i) fVar;
    }

    public final Object a(g gVar, h8.c cVar) {
        Object f10 = d9.z.f(new a1.e0(gVar, this, (h8.c) null, 21), cVar);
        if (f10 == i8.a.P) {
            return f10;
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(f9.q r6, h8.c r7) {
        /*
            r5 = this;
            int r0 = r5.S
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            h9.n r0 = new h9.n
            r0.<init>(r6)
            java.lang.Object r5 = r5.c(r0, r7)
            i8.a r6 = i8.a.P
            if (r5 != r6) goto L13
            goto L15
        L13:
            c8.a0 r5 = c8.a0.f1343a
        L15:
            return r5
        L16:
            boolean r0 = r7 instanceof g9.b
            if (r0 == 0) goto L29
            r0 = r7
            g9.b r0 = (g9.b) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L29
            int r1 = r1 - r2
            r0.V = r1
            goto L30
        L29:
            g9.b r0 = new g9.b
            j8.c r7 = (j8.c) r7
            r0.<init>(r5, r7)
        L30:
            java.lang.Object r7 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.V
            c8.a0 r3 = c8.a0.f1343a
            r4 = 1
            if (r2 == 0) goto L4b
            if (r2 != r4) goto L43
            f9.q r6 = r0.S
            za.b.H(r7)
            goto L61
        L43:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L4b:
            za.b.H(r7)
            r0.S = r6
            r0.V = r4
            java.lang.Object r5 = r5.T
            com.oxprobabillity.hardtack.qc r5 = (com.oxprobabillity.hardtack.qc) r5
            java.lang.Object r5 = r5.e(r6, r0)
            if (r5 != r1) goto L5d
            goto L5e
        L5d:
            r5 = r3
        L5e:
            if (r5 != r1) goto L61
            goto L6c
        L61:
            f9.p r6 = (f9.p) r6
            f9.c r5 = r6.S
            boolean r5 = r5.u()
            if (r5 == 0) goto L6d
            r1 = r3
        L6c:
            return r1
        L6d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: g9.c.b(f9.q, h8.c):java.lang.Object");
    }

    public Object c(g gVar, h8.c cVar) {
        Object f10 = d9.z.f(new h9.f(this, gVar, null), cVar);
        if (f10 == i8.a.P) {
            return f10;
        }
        return c8.a0.f1343a;
    }

    public final String d() {
        ArrayList arrayList = new ArrayList(4);
        h8.i iVar = h8.i.P;
        h8.h hVar = this.P;
        if (hVar != iVar) {
            arrayList.add("context=" + hVar);
        }
        int i10 = this.Q;
        if (i10 != -3) {
            arrayList.add("capacity=" + i10);
        }
        f9.a aVar = f9.a.P;
        f9.a aVar2 = this.R;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return e2.a.k(sb2, d8.o.n0(arrayList, ", ", null, null, null, 62), ']');
    }

    @Override // g9.f
    public Object e(g gVar, h8.c cVar) {
        h8.h i10;
        switch (this.S) {
            case BuildConfig.VERSION_CODE /* 1 */:
                if (this.Q == -3) {
                    h8.h h6 = cVar.h();
                    Boolean bool = Boolean.FALSE;
                    xk xkVar = new xk(24);
                    h8.h hVar = this.P;
                    if (!((Boolean) hVar.n(bool, xkVar)).booleanValue()) {
                        i10 = h6.G(hVar);
                    } else {
                        i10 = d9.z.i(h6, hVar, false);
                    }
                    if (s8.j.b(i10, h6)) {
                        Object c10 = c(gVar, cVar);
                        if (c10 == i8.a.P) {
                            return c10;
                        }
                    } else {
                        h8.d dVar = h8.d.P;
                        if (s8.j.b(i10.C(dVar), h6.C(dVar))) {
                            h8.h h10 = cVar.h();
                            if (!(gVar instanceof h9.n) && !(gVar instanceof h9.j)) {
                                gVar = new a1.d0(gVar, h10);
                            }
                            Object a10 = h9.c.a(i10, gVar, i9.b.m(i10), new h9.e(this, (h8.c) null, 0), cVar);
                            if (a10 == i8.a.P) {
                                return a10;
                            }
                        }
                    }
                    return c8.a0.f1343a;
                }
                Object a11 = a(gVar, cVar);
                if (a11 == i8.a.P) {
                    return a11;
                }
                return c8.a0.f1343a;
            default:
                return a(gVar, cVar);
        }
    }

    public final String toString() {
        switch (this.S) {
            case 0:
                return "block[" + ((qc) this.T) + "] -> " + d();
            default:
                return ((f) this.T) + " -> " + d();
        }
    }

    public c(h8.h hVar, int i10, f9.a aVar) {
        this.P = hVar;
        this.Q = i10;
        this.R = aVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(qc qcVar, h8.h hVar, int i10, f9.a aVar) {
        this(hVar, i10, aVar);
        this.S = 0;
        this.T = qcVar;
        this.U = qcVar;
    }
}
