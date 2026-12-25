package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.UUID;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ff implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final ff f1645a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.ff] */
    static {
        ?? obj = new Object();
        f1645a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.MedicalCard", obj, 10);
        s0Var.l("id", true);
        s0Var.l("name", true);
        s0Var.l("born", true);
        s0Var.l("blood", true);
        s0Var.l("allergies", true);
        s0Var.l("conditions", true);
        s0Var.l("medicines", true);
        s0Var.l("contact", true);
        s0Var.l("contactPhone", true);
        s0Var.l("notes", true);
        descriptor = s0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0035, code lost:
    
        if (s8.j.b(r13, r9) == false) goto L7;
     */
    @Override // m9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(s9.o r12, java.lang.Object r13) {
        /*
            r11 = this;
            com.oxprobabillity.hardtack.hf r13 = (com.oxprobabillity.hardtack.hf) r13
            java.lang.String r11 = "value"
            s8.j.f(r11, r13)
            java.lang.String r11 = r13.f1736j
            java.lang.String r0 = r13.f1735i
            java.lang.String r1 = r13.f1734h
            java.lang.String r2 = r13.f1733g
            java.lang.String r3 = r13.f1732f
            java.lang.String r4 = r13.e
            java.lang.String r5 = r13.f1731d
            java.lang.String r6 = r13.f1730c
            java.lang.String r7 = r13.f1729b
            java.util.UUID r13 = r13.f1728a
            o9.e r8 = com.oxprobabillity.hardtack.ff.descriptor
            s9.o r12 = r12.a(r8)
            boolean r9 = r12.x(r8)
            if (r9 == 0) goto L28
            goto L37
        L28:
            java.util.UUID r9 = java.util.UUID.randomUUID()
            java.lang.String r10 = "randomUUID(...)"
            s8.j.e(r10, r9)
            boolean r9 = s8.j.b(r13, r9)
            if (r9 != 0) goto L3d
        L37:
            com.oxprobabillity.hardtack.bp r9 = com.oxprobabillity.hardtack.bp.f1501a
            r10 = 0
            r12.r(r8, r10, r9, r13)
        L3d:
            boolean r13 = r12.x(r8)
            java.lang.String r9 = ""
            if (r13 == 0) goto L46
            goto L4c
        L46:
            boolean r13 = s8.j.b(r7, r9)
            if (r13 != 0) goto L50
        L4c:
            r13 = 1
            r12.v(r8, r13, r7)
        L50:
            boolean r13 = r12.x(r8)
            if (r13 == 0) goto L57
            goto L5d
        L57:
            boolean r13 = s8.j.b(r6, r9)
            if (r13 != 0) goto L61
        L5d:
            r13 = 2
            r12.v(r8, r13, r6)
        L61:
            boolean r13 = r12.x(r8)
            if (r13 == 0) goto L68
            goto L6e
        L68:
            boolean r13 = s8.j.b(r5, r9)
            if (r13 != 0) goto L72
        L6e:
            r13 = 3
            r12.v(r8, r13, r5)
        L72:
            boolean r13 = r12.x(r8)
            if (r13 == 0) goto L79
            goto L7f
        L79:
            boolean r13 = s8.j.b(r4, r9)
            if (r13 != 0) goto L83
        L7f:
            r13 = 4
            r12.v(r8, r13, r4)
        L83:
            boolean r13 = r12.x(r8)
            if (r13 == 0) goto L8a
            goto L90
        L8a:
            boolean r13 = s8.j.b(r3, r9)
            if (r13 != 0) goto L94
        L90:
            r13 = 5
            r12.v(r8, r13, r3)
        L94:
            boolean r13 = r12.x(r8)
            if (r13 == 0) goto L9b
            goto La1
        L9b:
            boolean r13 = s8.j.b(r2, r9)
            if (r13 != 0) goto La5
        La1:
            r13 = 6
            r12.v(r8, r13, r2)
        La5:
            boolean r13 = r12.x(r8)
            if (r13 == 0) goto Lac
            goto Lb2
        Lac:
            boolean r13 = s8.j.b(r1, r9)
            if (r13 != 0) goto Lb6
        Lb2:
            r13 = 7
            r12.v(r8, r13, r1)
        Lb6:
            boolean r13 = r12.x(r8)
            if (r13 == 0) goto Lbd
            goto Lc3
        Lbd:
            boolean r13 = s8.j.b(r0, r9)
            if (r13 != 0) goto Lc8
        Lc3:
            r13 = 8
            r12.v(r8, r13, r0)
        Lc8:
            boolean r13 = r12.x(r8)
            if (r13 == 0) goto Lcf
            goto Ld5
        Lcf:
            boolean r13 = s8.j.b(r11, r9)
            if (r13 != 0) goto Lda
        Ld5:
            r13 = 9
            r12.v(r8, r13, r11)
        Lda:
            r12.w(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.ff.a(s9.o, java.lang.Object):void");
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{bp.f1501a, c1Var, c1Var, c1Var, c1Var, c1Var, c1Var, c1Var, c1Var, c1Var};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        int i10 = 0;
        UUID uuid = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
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
                    str2 = n9.w(eVar, 2);
                    i10 |= 4;
                    break;
                case Logger.DEBUG /* 3 */:
                    str3 = n9.w(eVar, 3);
                    i10 |= 8;
                    break;
                case Logger.INFO /* 4 */:
                    str4 = n9.w(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    str5 = n9.w(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    str6 = n9.w(eVar, 6);
                    i10 |= 64;
                    break;
                case 7:
                    str7 = n9.w(eVar, 7);
                    i10 |= 128;
                    break;
                case 8:
                    str8 = n9.w(eVar, 8);
                    i10 |= 256;
                    break;
                case j1.d.f4947d /* 9 */:
                    str9 = n9.w(eVar, 9);
                    i10 |= 512;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new hf(i10, uuid, str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
