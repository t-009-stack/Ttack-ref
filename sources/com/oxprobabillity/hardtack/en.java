package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.UUID;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class en implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final en f1600a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.en, java.lang.Object] */
    static {
        ?? obj = new Object();
        f1600a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Supply", obj, 6);
        s0Var.l("id", true);
        s0Var.l("name", true);
        s0Var.l("kind", true);
        s0Var.l("quantity", true);
        s0Var.l("each", true);
        s0Var.l("expires", true);
        descriptor = s0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x002f, code lost:
    
        if (s8.j.b(r12, r8) == false) goto L7;
     */
    @Override // m9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(s9.o r11, java.lang.Object r12) {
        /*
            r10 = this;
            com.oxprobabillity.hardtack.hn r12 = (com.oxprobabillity.hardtack.hn) r12
            java.lang.String r10 = "value"
            s8.j.f(r10, r12)
            java.lang.Long r10 = r12.f1769f
            double r0 = r12.e
            double r2 = r12.f1768d
            com.oxprobabillity.hardtack.gn r4 = r12.f1767c
            java.lang.String r5 = r12.f1766b
            java.util.UUID r12 = r12.f1765a
            o9.e r6 = com.oxprobabillity.hardtack.en.descriptor
            s9.o r11 = r11.a(r6)
            c8.g[] r7 = com.oxprobabillity.hardtack.hn.f1764g
            boolean r8 = r11.x(r6)
            if (r8 == 0) goto L22
            goto L31
        L22:
            java.util.UUID r8 = java.util.UUID.randomUUID()
            java.lang.String r9 = "randomUUID(...)"
            s8.j.e(r9, r8)
            boolean r8 = s8.j.b(r12, r8)
            if (r8 != 0) goto L37
        L31:
            com.oxprobabillity.hardtack.bp r8 = com.oxprobabillity.hardtack.bp.f1501a
            r9 = 0
            r11.r(r6, r9, r8, r12)
        L37:
            boolean r12 = r11.x(r6)
            if (r12 == 0) goto L3e
            goto L46
        L3e:
            java.lang.String r12 = ""
            boolean r12 = s8.j.b(r5, r12)
            if (r12 != 0) goto L4a
        L46:
            r12 = 1
            r11.v(r6, r12, r5)
        L4a:
            boolean r12 = r11.x(r6)
            if (r12 == 0) goto L51
            goto L55
        L51:
            com.oxprobabillity.hardtack.gn r12 = com.oxprobabillity.hardtack.gn.S
            if (r4 == r12) goto L61
        L55:
            r12 = 2
            r5 = r7[r12]
            java.lang.Object r5 = r5.getValue()
            m9.a r5 = (m9.a) r5
            r11.r(r6, r12, r5, r4)
        L61:
            boolean r12 = r11.x(r6)
            if (r12 == 0) goto L68
            goto L70
        L68:
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r12 = java.lang.Double.compare(r2, r4)
            if (r12 == 0) goto L74
        L70:
            r12 = 3
            r11.g(r6, r12, r2)
        L74:
            boolean r12 = r11.x(r6)
            if (r12 == 0) goto L7b
            goto L83
        L7b:
            r2 = 0
            int r12 = java.lang.Double.compare(r0, r2)
            if (r12 == 0) goto L87
        L83:
            r12 = 4
            r11.g(r6, r12, r0)
        L87:
            boolean r12 = r11.x(r6)
            if (r12 == 0) goto L8e
            goto L90
        L8e:
            if (r10 == 0) goto L96
        L90:
            q9.l0 r12 = q9.l0.f7754a
            r0 = 5
            r11.q(r6, r0, r12, r10)
        L96:
            r11.w(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.en.a(s9.o, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = hn.f1764g;
        q9.r rVar = q9.r.f7782a;
        return new m9.a[]{bp.f1501a, q9.c1.f7711a, gVarArr[2].getValue(), rVar, rVar, f2.d.q(q9.l0.f7754a)};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = hn.f1764g;
        Long l10 = null;
        int i10 = 0;
        UUID uuid = null;
        String str = null;
        gn gnVar = null;
        double d10 = 0.0d;
        double d11 = 0.0d;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            switch (x10) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    uuid = (UUID) n9.l(eVar, 0, bp.f1501a, uuid);
                    i10 |= 1;
                    break;
                case BuildConfig.VERSION_CODE /* 1 */:
                    str = n9.w(eVar, 1);
                    i10 |= 2;
                    break;
                case Logger.VERBOSE /* 2 */:
                    gnVar = (gn) n9.l(eVar, 2, (m9.a) gVarArr[2].getValue(), gnVar);
                    i10 |= 4;
                    break;
                case Logger.DEBUG /* 3 */:
                    d10 = n9.m(eVar, 3);
                    i10 |= 8;
                    break;
                case Logger.INFO /* 4 */:
                    d11 = n9.m(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    l10 = (Long) n9.a(eVar, 5, q9.l0.f7754a, l10);
                    i10 |= 32;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new hn(i10, uuid, str, gnVar, d10, d11, l10);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
