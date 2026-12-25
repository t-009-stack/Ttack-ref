package y7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public final a3 f10100a;

    /* renamed from: b, reason: collision with root package name */
    public final i f10101b;

    public m1(a3 a3Var, i iVar) {
        s8.j.f("source", a3Var);
        this.f10100a = a3Var;
        this.f10101b = iVar;
    }

    public static final ArrayList a(m1 m1Var, byte[] bArr, u0 u0Var, v0 v0Var) {
        x8.d T = f2.e.T(u0Var.f10214c, u0Var.f10215d);
        ArrayList arrayList = new ArrayList(d8.p.T(T, 10));
        Iterator it = T.iterator();
        while (true) {
            x8.c cVar = (x8.c) it;
            if (cVar.R) {
                int nextInt = cVar.nextInt();
                int i10 = (int) (v0Var.f10229a[nextInt] - u0Var.f10212a);
                byte[] Z = d8.l.Z(bArr, i10, v0Var.f10230b[nextInt] + i10);
                if (!d(Z, 82, 73, 70, 70) && !d(Z, 255, 216) && !d(Z, 137, 80)) {
                    throw new a("picture", 1);
                }
                arrayList.add(new h(v0Var.e[nextInt], v0Var.f10231c[nextInt], v0Var.f10232d[nextInt], Z, d8.v.P, null));
            } else {
                return arrayList;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(y7.m1 r10, byte[] r11, y7.u0 r12, y7.v0 r13, d2.h r14, j8.c r15) {
        /*
            boolean r0 = r15 instanceof y7.i1
            if (r0 == 0) goto L13
            r0 = r15
            y7.i1 r0 = (y7.i1) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            y7.i1 r0 = new y7.i1
            r0.<init>(r10, r15)
        L18:
            java.lang.Object r10 = r0.T
            i8.a r15 = i8.a.P
            int r1 = r0.V
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            y7.h[] r11 = r0.S
            za.b.H(r10)
            goto L52
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            za.b.H(r10)
            int r10 = r12.f10215d
            int r1 = r12.f10214c
            int r10 = r10 - r1
            y7.h[] r6 = new y7.h[r10]
            b2.a r3 = new b2.a
            r9 = 8
            r8 = r11
            r4 = r12
            r5 = r13
            r7 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r0.S = r6
            r0.V = r2
            java.lang.Object r10 = y7.j.g(r10, r3, r0)
            if (r10 != r15) goto L51
            return r15
        L51:
            r11 = r6
        L52:
            java.util.ArrayList r10 = d8.l.f0(r11)
            y7.h1 r11 = new y7.h1
            r12 = 0
            r11.<init>(r12)
            java.util.List r10 = d8.o.A0(r10, r11)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.m1.b(y7.m1, byte[], y7.u0, y7.v0, d2.h, j8.c):java.lang.Object");
    }

    public static final boolean d(byte[] bArr, int... iArr) {
        int nextInt;
        if (bArr.length > iArr.length) {
            Iterable h02 = d8.l.h0(iArr);
            if (!(h02 instanceof Collection) || !((Collection) h02).isEmpty()) {
                Iterator it = h02.iterator();
                do {
                    x8.c cVar = (x8.c) it;
                    if (cVar.R) {
                        nextInt = cVar.nextInt();
                    } else {
                        return true;
                    }
                } while (bArr[nextInt] == ((byte) iArr[nextInt]));
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(y7.g r12, y7.o1 r13, com.oxprobabillity.hardtack.z r14, j8.c r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof y7.g1
            if (r0 == 0) goto L13
            r0 = r15
            y7.g1 r0 = (y7.g1) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            y7.g1 r0 = new y7.g1
            r0.<init>(r11, r15)
        L18:
            java.lang.Object r15 = r0.S
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            za.b.H(r15)     // Catch: y7.d -> L27
            goto L4f
        L27:
            r0 = move-exception
            r12 = r0
            r5 = r11
            goto L5c
        L2b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L33:
            za.b.H(r15)
            k9.e r15 = d9.j0.f2961a     // Catch: y7.d -> L58
            k9.d r15 = k9.d.R     // Catch: y7.d -> L58
            b1.f r4 = new b1.f     // Catch: y7.d -> L55
            r9 = 0
            r10 = 19
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10)     // Catch: y7.d -> L52
            r0.U = r3     // Catch: y7.d -> L52
            java.lang.Object r11 = d9.z.z(r15, r4, r0)     // Catch: y7.d -> L52
            if (r11 != r1) goto L4f
            return r1
        L4f:
            c8.a0 r11 = c8.a0.f1343a
            return r11
        L52:
            r0 = move-exception
        L53:
            r12 = r0
            goto L5c
        L55:
            r0 = move-exception
            r5 = r11
            goto L53
        L58:
            r0 = move-exception
            r5 = r11
            r11 = r0
            r12 = r11
        L5c:
            y7.a3 r11 = r5.f10100a
            r11.d()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.m1.c(y7.g, y7.o1, com.oxprobabillity.hardtack.z, j8.c):java.lang.Object");
    }
}
