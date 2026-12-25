package a8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class s implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ j0 Q;

    public /* synthetic */ s(j0 j0Var, int i10) {
        this.P = i10;
        this.Q = j0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if ((((java.lang.Number) r4.f216d.a()).longValue() - r4.f220i.f162c) > 21600000) goto L19;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // r8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a() {
        /*
            r4 = this;
            int r0 = r4.P
            a8.j0 r4 = r4.Q
            switch(r0) {
                case 0: goto Ld5;
                case 1: goto L98;
                case 2: goto L91;
                case 3: goto L8d;
                case 4: goto L53;
                case 5: goto L50;
                case 6: goto L40;
                default: goto L7;
            }
        L7:
            a8.n0 r0 = r4.f217f
            a8.s r1 = new a8.s
            r2 = 5
            r1.<init>(r4, r2)
            java.lang.Object r0 = r0.c(r1)
            a8.c r0 = (a8.c) r0
            if (r0 != 0) goto L19
            a8.c r0 = r4.f220i
        L19:
            r0.getClass()
            java.util.Base64$Encoder r1 = java.util.Base64.getUrlEncoder()
            java.util.Base64$Encoder r1 = r1.withoutPadding()
            byte[] r0 = r0.e
            java.lang.String r0 = r1.encodeToString(r0)
            java.lang.String r1 = "hardtack://card/"
            java.lang.String r0 = a1.a.m(r1, r0)
            b2.n r1 = new b2.n
            r2 = 1
            r3 = 0
            r1.<init>(r4, r0, r3, r2)
            i9.d r4 = com.oxprobabillity.hardtack.h7.f1718b
            r0 = 3
            d9.z.r(r4, r3, r3, r1, r0)
        L3d:
            c8.a0 r4 = c8.a0.f1343a
            return r4
        L40:
            if (r4 == 0) goto L4d
            a8.n0 r0 = r4.f217f
            a8.s r1 = new a8.s
            r2 = 3
            r1.<init>(r4, r2)
            r0.c(r1)
        L4d:
            c8.a0 r4 = c8.a0.f1343a
            return r4
        L50:
            a8.c r4 = r4.f220i
            return r4
        L53:
            a8.o r0 = r4.f219h
            r8.a r1 = r4.f216d
            java.lang.Object r1 = r1.a()
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            a8.o r0 = r0.c(r1)
            if (r0 == 0) goto L70
            r4.f219h = r0
            r4.m()
        L6c:
            r4.i()
            goto L89
        L70:
            r8.a r0 = r4.f216d
            java.lang.Object r0 = r0.a()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            a8.c r2 = r4.f220i
            long r2 = r2.f162c
            long r0 = r0 - r2
            r2 = 21600000(0x1499700, double:1.0671818E-316)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L89
            goto L6c
        L89:
            r4.n()
            goto L3d
        L8d:
            r4.r()
            goto L3d
        L91:
            r4.m()
            r4.i()
            goto L3d
        L98:
            java.util.LinkedHashSet r0 = r4.f228q
            java.util.List r0 = d8.o.H0(r0)
            java.util.Iterator r0 = r0.iterator()
        La2:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb4
            java.lang.Object r1 = r0.next()
            a8.h0 r1 = (a8.h0) r1
            a8.d1 r1 = r1.f204a
            r1.c()
            goto La2
        Lb4:
            java.util.HashMap r0 = r4.f223l
            r0.clear()
            r0 = 0
            r4.f224m = r0
            java.util.HashMap r0 = r4.f225n
            r0.clear()
            java.util.HashMap r0 = r4.f221j
            r0.clear()
            java.io.File r4 = r4.f214b
            if (r4 == 0) goto Ld3
            boolean r4 = r4.delete()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto Ld4
        Ld3:
            r4 = 0
        Ld4:
            return r4
        Ld5:
            r4.r()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.s.a():java.lang.Object");
    }
}
