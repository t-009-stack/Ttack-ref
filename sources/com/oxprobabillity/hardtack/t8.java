package com.oxprobabillity.hardtack;

import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class t8 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final t8 f2214a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.t8] */
    static {
        ?? obj = new Object();
        f2214a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.FamilyPlan.Person", obj, 3);
        s0Var.l("id", true);
        s0Var.l("name", true);
        s0Var.l("phone", true);
        descriptor = s0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0027, code lost:
    
        if (s8.j.b(r6, r2) == false) goto L7;
     */
    @Override // m9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(s9.o r5, java.lang.Object r6) {
        /*
            r4 = this;
            com.oxprobabillity.hardtack.v8 r6 = (com.oxprobabillity.hardtack.v8) r6
            java.lang.String r4 = "value"
            s8.j.f(r4, r6)
            java.lang.String r4 = r6.f2301c
            java.lang.String r0 = r6.f2300b
            java.util.UUID r6 = r6.f2299a
            o9.e r1 = com.oxprobabillity.hardtack.t8.descriptor
            s9.o r5 = r5.a(r1)
            boolean r2 = r5.x(r1)
            if (r2 == 0) goto L1a
            goto L29
        L1a:
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r3 = "randomUUID(...)"
            s8.j.e(r3, r2)
            boolean r2 = s8.j.b(r6, r2)
            if (r2 != 0) goto L2f
        L29:
            com.oxprobabillity.hardtack.bp r2 = com.oxprobabillity.hardtack.bp.f1501a
            r3 = 0
            r5.r(r1, r3, r2, r6)
        L2f:
            boolean r6 = r5.x(r1)
            java.lang.String r2 = ""
            if (r6 == 0) goto L38
            goto L3e
        L38:
            boolean r6 = s8.j.b(r0, r2)
            if (r6 != 0) goto L42
        L3e:
            r6 = 1
            r5.v(r1, r6, r0)
        L42:
            boolean r6 = r5.x(r1)
            if (r6 == 0) goto L49
            goto L4f
        L49:
            boolean r6 = s8.j.b(r4, r2)
            if (r6 != 0) goto L53
        L4f:
            r6 = 2
            r5.v(r1, r6, r4)
        L53:
            r5.w(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.t8.a(s9.o, java.lang.Object):void");
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{bp.f1501a, c1Var, c1Var};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        UUID uuid = null;
        boolean z3 = true;
        int i10 = 0;
        String str = null;
        String str2 = null;
        while (z3) {
            int x10 = n9.x(eVar);
            if (x10 != -1) {
                if (x10 != 0) {
                    if (x10 != 1) {
                        if (x10 == 2) {
                            str2 = n9.w(eVar, 2);
                            i10 |= 4;
                        } else {
                            throw new m9.c(x10);
                        }
                    } else {
                        str = n9.w(eVar, 1);
                        i10 |= 2;
                    }
                } else {
                    uuid = (UUID) n9.l(eVar, 0, bp.f1501a, uuid);
                    i10 |= 1;
                }
            } else {
                z3 = false;
            }
        }
        n9.y(eVar);
        return new v8(i10, uuid, str, str2);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
