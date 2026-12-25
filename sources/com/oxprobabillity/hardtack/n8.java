package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class n8 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final n8 f1945a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.n8, java.lang.Object] */
    static {
        ?? obj = new Object();
        f1945a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Exchange", obj, 5);
        s0Var.l("id", true);
        s0Var.l("question", false);
        s0Var.l("answer", true);
        s0Var.l("passages", true);
        s0Var.l("failed", true);
        descriptor = s0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0029, code lost:
    
        if (s8.j.b(r5, r2) == false) goto L7;
     */
    @Override // m9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(s9.o r6, java.lang.Object r7) {
        /*
            r5 = this;
            com.oxprobabillity.hardtack.p8 r7 = (com.oxprobabillity.hardtack.p8) r7
            java.lang.String r5 = "value"
            s8.j.f(r5, r7)
            java.lang.String r5 = r7.f2037a
            o9.e r0 = com.oxprobabillity.hardtack.n8.descriptor
            s9.o r6 = r6.a(r0)
            c8.g[] r1 = com.oxprobabillity.hardtack.p8.f2036f
            boolean r2 = r6.x(r0)
            if (r2 == 0) goto L18
            goto L2b
        L18:
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "toString(...)"
            s8.j.e(r3, r2)
            boolean r2 = s8.j.b(r5, r2)
            if (r2 != 0) goto L2f
        L2b:
            r2 = 0
            r6.v(r0, r2, r5)
        L2f:
            java.lang.String r5 = r7.f2038b
            java.lang.String r2 = r7.e
            java.util.List r3 = r7.f2040d
            java.lang.String r7 = r7.f2039c
            r4 = 1
            r6.v(r0, r4, r5)
            boolean r5 = r6.x(r0)
            if (r5 == 0) goto L42
            goto L4a
        L42:
            java.lang.String r5 = ""
            boolean r5 = s8.j.b(r7, r5)
            if (r5 != 0) goto L4e
        L4a:
            r5 = 2
            r6.v(r0, r5, r7)
        L4e:
            boolean r5 = r6.x(r0)
            if (r5 == 0) goto L55
            goto L5d
        L55:
            d8.v r5 = d8.v.P
            boolean r5 = s8.j.b(r3, r5)
            if (r5 != 0) goto L69
        L5d:
            r5 = 3
            r7 = r1[r5]
            java.lang.Object r7 = r7.getValue()
            m9.a r7 = (m9.a) r7
            r6.r(r0, r5, r7, r3)
        L69:
            boolean r5 = r6.x(r0)
            if (r5 == 0) goto L70
            goto L72
        L70:
            if (r2 == 0) goto L78
        L72:
            q9.c1 r5 = q9.c1.f7711a
            r7 = 4
            r6.q(r0, r7, r5, r2)
        L78:
            r6.w(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.n8.a(s9.o, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = p8.f2036f;
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, c1Var, c1Var, gVarArr[3].getValue(), f2.d.q(c1Var)};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = p8.f2036f;
        int i10 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        String str4 = null;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 != 2) {
                            if (x10 != 3) {
                                if (x10 == 4) {
                                    str4 = (String) n9.a(eVar, 4, q9.c1.f7711a, str4);
                                    i10 |= 16;
                                } else {
                                    throw new m9.c(x10);
                                }
                            } else {
                                list = (List) n9.l(eVar, 3, (m9.a) gVarArr[3].getValue(), list);
                                i10 |= 8;
                            }
                        } else {
                            str3 = n9.w(eVar, 2);
                            i10 |= 4;
                        }
                    } else {
                        str2 = n9.w(eVar, 1);
                        i10 |= 2;
                    }
                } else {
                    str = n9.w(eVar, 0);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new p8(i10, str, str2, str3, list, str4);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
