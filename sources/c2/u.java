package c2;

import i4.p0;
import x3.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f1290a;

    /* renamed from: b, reason: collision with root package name */
    public final p0 f1291b;

    /* renamed from: c, reason: collision with root package name */
    public final m4.o f1292c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1293d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1294f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1295g;

    public u(String str, p0 p0Var, m4.o oVar, int i10, boolean z3, int i11, int i12) {
        this.f1290a = str;
        this.f1291b = p0Var;
        this.f1292c = oVar;
        this.f1293d = i10;
        this.e = z3;
        this.f1294f = i11;
        this.f1295g = i12;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof u) {
                u uVar = (u) obj;
                if (s8.j.b(this.f1290a, uVar.f1290a) && s8.j.b(this.f1291b, uVar.f1291b) && s8.j.b(this.f1292c, uVar.f1292c) && this.f1293d == uVar.f1293d && this.e == uVar.e && this.f1294f == uVar.f1294f && this.f1295g == uVar.f1295g) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [c2.x, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f1300d0 = this.f1290a;
        qVar.f1301e0 = this.f1291b;
        qVar.f1302f0 = this.f1292c;
        qVar.f1303g0 = this.f1293d;
        qVar.f1304h0 = this.e;
        qVar.f1305i0 = this.f1294f;
        qVar.f1306j0 = this.f1295g;
        return qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    @Override // x3.w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(y2.q r11) {
        /*
            r10 = this;
            c2.x r11 = (c2.x) r11
            r11.getClass()
            i4.p0 r0 = r11.f1301e0
            r1 = 0
            r2 = 1
            i4.p0 r3 = r10.f1291b
            if (r3 == r0) goto L1a
            i4.g0 r4 = r3.f4787a
            i4.g0 r0 = r0.f4787a
            boolean r0 = r4.b(r0)
            if (r0 == 0) goto L18
            goto L1d
        L18:
            r0 = r2
            goto L1e
        L1a:
            r3.getClass()
        L1d:
            r0 = r1
        L1e:
            java.lang.String r4 = r11.f1300d0
            java.lang.String r5 = r10.f1290a
            boolean r4 = s8.j.b(r4, r5)
            if (r4 == 0) goto L29
            goto L2f
        L29:
            r11.f1300d0 = r5
            r1 = 0
            r11.f1310n0 = r1
            r1 = r2
        L2f:
            i4.p0 r4 = r11.f1301e0
            boolean r4 = r4.c(r3)
            r4 = r4 ^ r2
            r11.f1301e0 = r3
            int r3 = r11.f1306j0
            int r5 = r10.f1295g
            if (r3 == r5) goto L41
            r11.f1306j0 = r5
            r4 = r2
        L41:
            int r3 = r11.f1305i0
            int r5 = r10.f1294f
            if (r3 == r5) goto L4a
            r11.f1305i0 = r5
            r4 = r2
        L4a:
            boolean r3 = r11.f1304h0
            boolean r5 = r10.e
            if (r3 == r5) goto L53
            r11.f1304h0 = r5
            r4 = r2
        L53:
            m4.o r3 = r11.f1302f0
            m4.o r5 = r10.f1292c
            boolean r3 = s8.j.b(r3, r5)
            if (r3 != 0) goto L60
            r11.f1302f0 = r5
            r4 = r2
        L60:
            int r3 = r11.f1303g0
            int r10 = r10.f1293d
            if (r3 != r10) goto L68
            r2 = r4
            goto L6a
        L68:
            r11.f1303g0 = r10
        L6a:
            if (r1 != 0) goto L6e
            if (r2 == 0) goto L9a
        L6e:
            c2.g r10 = r11.O0()
            java.lang.String r3 = r11.f1300d0
            i4.p0 r4 = r11.f1301e0
            m4.o r5 = r11.f1302f0
            int r6 = r11.f1303g0
            boolean r7 = r11.f1304h0
            int r8 = r11.f1305i0
            int r9 = r11.f1306j0
            r10.f1217a = r3
            r10.f1218b = r4
            r10.f1219c = r5
            r10.f1220d = r6
            r10.e = r7
            r10.f1221f = r8
            r10.f1222g = r9
            long r3 = r10.f1234s
            r5 = 2
            long r3 = r3 << r5
            r5 = 2
            long r3 = r3 | r5
            r10.f1234s = r3
            r10.c()
        L9a:
            boolean r10 = r11.f9666c0
            if (r10 != 0) goto L9f
            goto Lb9
        L9f:
            if (r1 != 0) goto La7
            if (r0 == 0) goto Laa
            c2.v r10 = r11.f1309m0
            if (r10 == 0) goto Laa
        La7:
            x3.l.m(r11)
        Laa:
            if (r1 != 0) goto Lae
            if (r2 == 0) goto Lb4
        Lae:
            x3.l.l(r11)
            x3.l.k(r11)
        Lb4:
            if (r0 == 0) goto Lb9
            x3.l.k(r11)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.u.h(y2.q):void");
    }

    public final int hashCode() {
        return (((a1.a.f(a1.a.c(this.f1293d, (this.f1292c.hashCode() + a1.a.d(this.f1290a.hashCode() * 31, 31, this.f1291b)) * 31, 31), 31, this.e) + this.f1294f) * 31) + this.f1295g) * 31;
    }
}
