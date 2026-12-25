package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.UUID;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class li implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final li f1907a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.li, q9.z, java.lang.Object] */
    static {
        ?? obj = new Object();
        f1907a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Pin", obj, 6);
        s0Var.l("id", true);
        s0Var.l("name", false);
        s0Var.l("symbol", false);
        s0Var.l("point", false);
        s0Var.l("note", true);
        s0Var.l("date", true);
        descriptor = s0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0023, code lost:
    
        if (s8.j.b(r5, r1) == false) goto L7;
     */
    @Override // m9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(s9.o r6, java.lang.Object r7) {
        /*
            r5 = this;
            com.oxprobabillity.hardtack.ni r7 = (com.oxprobabillity.hardtack.ni) r7
            java.lang.String r5 = "value"
            s8.j.f(r5, r7)
            java.util.UUID r5 = r7.f1955a
            o9.e r0 = com.oxprobabillity.hardtack.li.descriptor
            s9.o r6 = r6.a(r0)
            boolean r1 = r6.x(r0)
            if (r1 == 0) goto L16
            goto L25
        L16:
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r2 = "randomUUID(...)"
            s8.j.e(r2, r1)
            boolean r1 = s8.j.b(r5, r1)
            if (r1 != 0) goto L2b
        L25:
            com.oxprobabillity.hardtack.bp r1 = com.oxprobabillity.hardtack.bp.f1501a
            r2 = 0
            r6.r(r0, r2, r1, r5)
        L2b:
            java.lang.String r5 = r7.f1956b
            long r1 = r7.f1959f
            java.lang.String r3 = r7.e
            r4 = 1
            r6.v(r0, r4, r5)
            r5 = 2
            java.lang.String r4 = r7.f1957c
            r6.v(r0, r5, r4)
            y7.s r5 = y7.s.f10166a
            y7.u r7 = r7.f1958d
            r4 = 3
            r6.r(r0, r4, r5, r7)
            boolean r5 = r6.x(r0)
            if (r5 == 0) goto L4a
            goto L52
        L4a:
            java.lang.String r5 = ""
            boolean r5 = s8.j.b(r3, r5)
            if (r5 != 0) goto L56
        L52:
            r5 = 4
            r6.v(r0, r5, r3)
        L56:
            boolean r5 = r6.x(r0)
            if (r5 == 0) goto L5d
            goto L65
        L5d:
            long r3 = java.lang.System.currentTimeMillis()
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L69
        L65:
            r5 = 5
            r6.o(r0, r5, r1)
        L69:
            r6.w(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.li.a(s9.o, java.lang.Object):void");
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{bp.f1501a, c1Var, c1Var, y7.s.f10166a, c1Var, q9.l0.f7754a};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        int i10 = 0;
        UUID uuid = null;
        String str = null;
        String str2 = null;
        y7.u uVar = null;
        String str3 = null;
        long j7 = 0;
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
                    uVar = (y7.u) n9.l(eVar, 3, y7.s.f10166a, uVar);
                    i10 |= 8;
                    break;
                case Logger.INFO /* 4 */:
                    str3 = n9.w(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    j7 = n9.d(eVar, 5);
                    i10 |= 32;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new ni(i10, uuid, str, str2, uVar, str3, j7);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
