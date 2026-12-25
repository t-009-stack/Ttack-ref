package r7;

import a7.p;
import s.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final r0 f8008a = new r0(6);

    public static c a(f fVar) {
        p pVar;
        p pVar2;
        int[] iArr;
        int i10;
        p pVar3;
        p pVar4;
        p pVar5;
        p pVar6;
        p pVar7;
        p pVar8;
        if (fVar == null) {
            return null;
        }
        boolean z3 = fVar.S;
        c cVar = (c) fVar.Q;
        a[] aVarArr = (a[]) fVar.R;
        a J = fVar.J();
        int i11 = -1;
        int i12 = 0;
        if (J == null) {
            iArr = null;
        } else {
            int i13 = J.f7990f;
            if (z3) {
                pVar = cVar.f7993b;
            } else {
                pVar = cVar.f7995d;
            }
            if (z3) {
                pVar2 = cVar.f7994c;
            } else {
                pVar2 = cVar.e;
            }
            int z10 = fVar.z((int) pVar2.f157b);
            int i14 = -1;
            int i15 = 1;
            int i16 = 0;
            for (int z11 = fVar.z((int) pVar.f157b); z11 < z10; z11++) {
                a aVar = aVarArr[z11];
                if (aVar != null) {
                    aVar.b();
                    int i17 = aVar.f7990f;
                    int i18 = i17 - i14;
                    if (i18 == 0) {
                        i16++;
                    } else if (i18 == 1) {
                        i15 = Math.max(i15, i16);
                        i14 = aVar.f7990f;
                        i16 = 1;
                    } else if (i17 >= i13) {
                        aVarArr[z11] = null;
                    } else {
                        i16 = 1;
                        i14 = i17;
                    }
                }
            }
            iArr = new int[i13];
            for (a aVar2 : aVarArr) {
                if (aVar2 != null && (i10 = aVar2.f7990f) < i13) {
                    iArr[i10] = iArr[i10] + 1;
                }
            }
        }
        if (iArr == null) {
            return null;
        }
        for (int i19 : iArr) {
            i11 = Math.max(i11, i19);
        }
        int i20 = 0;
        for (int i21 : iArr) {
            i20 += i11 - i21;
            if (i21 > 0) {
                break;
            }
        }
        for (int i22 = 0; i20 > 0 && aVarArr[i22] == null; i22++) {
            i20--;
        }
        int i23 = 0;
        for (int length = iArr.length - 1; length >= 0; length--) {
            int i24 = iArr[length];
            i23 += i11 - i24;
            if (i24 > 0) {
                break;
            }
        }
        for (int length2 = aVarArr.length - 1; i23 > 0 && aVarArr[length2] == null; length2--) {
            i23--;
        }
        p pVar9 = cVar.f7993b;
        p pVar10 = cVar.f7994c;
        p pVar11 = cVar.f7995d;
        p pVar12 = cVar.e;
        if (i20 > 0) {
            if (z3) {
                pVar8 = pVar9;
            } else {
                pVar8 = pVar11;
            }
            int i25 = ((int) pVar8.f157b) - i20;
            if (i25 >= 0) {
                i12 = i25;
            }
            p pVar13 = new p(pVar8.f156a, i12);
            if (z3) {
                pVar4 = pVar11;
                pVar3 = pVar13;
            } else {
                pVar3 = pVar9;
                pVar4 = pVar13;
            }
        } else {
            pVar3 = pVar9;
            pVar4 = pVar11;
        }
        if (i23 > 0) {
            if (z3) {
                pVar7 = pVar10;
            } else {
                pVar7 = pVar12;
            }
            int i26 = ((int) pVar7.f157b) + i23;
            int i27 = cVar.f7992a.Q;
            if (i26 >= i27) {
                i26 = i27 - 1;
            }
            p pVar14 = new p(pVar7.f156a, i26);
            if (z3) {
                pVar5 = pVar14;
            } else {
                pVar5 = pVar10;
                pVar6 = pVar14;
                return new c(cVar.f7992a, pVar3, pVar5, pVar4, pVar6);
            }
        } else {
            pVar5 = pVar10;
        }
        pVar6 = pVar12;
        return new c(cVar.f7992a, pVar3, pVar5, pVar4, pVar6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x04b9, code lost:
    
        if (r11 == 924) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x04bf, code lost:
    
        if (r5 >= r23[0]) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x04c3, code lost:
    
        if (r23[r5] >= 900) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x04c5, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x04c7, code lost:
    
        if (r7 >= 6) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x04c9, code lost:
    
        ((java.lang.StringBuilder) r4.R).append((char) (((byte) (r14 >> ((5 - r7) * 8))) & 255));
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x04de, code lost:
    
        r8 = r19;
        r17 = 0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:62:0x02f4. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:63:0x02f7. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:99:0x0376. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0461  */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.lang.Object, q7.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static e7.d b(int r22, int[] r23, int[] r24) {
        /*
            Method dump skipped, instructions count: 1486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r7.h.b(int, int[], int[]):e7.d");
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060 A[EDGE_INSN: B:32:0x0060->B:33:0x0060 BREAK  A[LOOP:2: B:20:0x0045->B:28:0x0045], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static r7.a c(e7.b r19, int r20, int r21, boolean r22, int r23, int r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r7.h.c(e7.b, int, int, boolean, int, int, int, int):r7.a");
    }

    public static f d(e7.b bVar, c cVar, p pVar, boolean z3, int i10, int i11) {
        int i12;
        int i13;
        boolean z10 = z3;
        f fVar = new f(cVar, z3);
        int i14 = 0;
        while (i14 < 2) {
            if (i14 == 0) {
                i12 = 1;
            } else {
                i12 = -1;
            }
            int i15 = i12;
            int i16 = (int) pVar.f156a;
            int i17 = (int) pVar.f157b;
            while (i17 <= cVar.f7999i && i17 >= cVar.f7998h) {
                a c10 = c(bVar, 0, bVar.P, z10, i16, i17, i10, i11);
                if (c10 != null) {
                    ((a[]) fVar.R)[fVar.z(i17)] = c10;
                    if (z3) {
                        i13 = c10.f7987b;
                    } else {
                        i13 = c10.f7988c;
                    }
                    i16 = i13;
                }
                i17 += i15;
                z10 = z3;
            }
            i14++;
            z10 = z3;
        }
        return fVar;
    }
}
