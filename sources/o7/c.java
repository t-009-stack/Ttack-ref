package o7;

import a7.j;
import a7.n;
import a7.o;
import a7.p;
import a8.u0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m7.h;
import p7.f;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends n7.a {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f7082k = {7, 5, 4, 3, 1};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f7083l = {4, 20, 52, 104, 204};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f7084m = {0, 348, 1388, 2948, 3988};

    /* renamed from: n, reason: collision with root package name */
    public static final int[][] f7085n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: o, reason: collision with root package name */
    public static final int[][] f7086o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};

    /* renamed from: p, reason: collision with root package name */
    public static final int[][] f7087p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f7088g = new ArrayList(11);

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f7089h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final int[] f7090i = new int[2];

    /* renamed from: j, reason: collision with root package name */
    public boolean f7091j;

    public static n m(List list) {
        f aVar;
        int size = list.size() * 2;
        int i10 = size - 1;
        if (((a) list.get(list.size() - 1)).f7078b == null) {
            i10 = size - 2;
        }
        e7.a aVar2 = new e7.a(i10 * 12);
        int i11 = ((a) list.get(0)).f7078b.f6898a;
        int i12 = 0;
        for (int i13 = 11; i13 >= 0; i13--) {
            if (((1 << i13) & i11) != 0) {
                aVar2.j(i12);
            }
            i12++;
        }
        for (int i14 = 1; i14 < list.size(); i14++) {
            a aVar3 = (a) list.get(i14);
            int i15 = aVar3.f7077a.f6898a;
            for (int i16 = 11; i16 >= 0; i16--) {
                if (((1 << i16) & i15) != 0) {
                    aVar2.j(i12);
                }
                i12++;
            }
            n7.b bVar = aVar3.f7078b;
            if (bVar != null) {
                int i17 = bVar.f6898a;
                for (int i18 = 11; i18 >= 0; i18--) {
                    if (((1 << i18) & i17) != 0) {
                        aVar2.j(i12);
                    }
                    i12++;
                }
            }
        }
        if (aVar2.d(1)) {
            aVar = new p7.b(aVar2, 2);
        } else if (!aVar2.d(2)) {
            aVar = new f(aVar2);
        } else {
            int l10 = u0.l(1, 4, aVar2);
            if (l10 != 4) {
                if (l10 != 5) {
                    int l11 = u0.l(1, 5, aVar2);
                    if (l11 != 12) {
                        if (l11 != 13) {
                            switch (u0.l(1, 7, aVar2)) {
                                case 56:
                                    aVar = new p7.c(aVar2, "310", "11");
                                    break;
                                case 57:
                                    aVar = new p7.c(aVar2, "320", "11");
                                    break;
                                case 58:
                                    aVar = new p7.c(aVar2, "310", "13");
                                    break;
                                case 59:
                                    aVar = new p7.c(aVar2, "320", "13");
                                    break;
                                case 60:
                                    aVar = new p7.c(aVar2, "310", "15");
                                    break;
                                case 61:
                                    aVar = new p7.c(aVar2, "320", "15");
                                    break;
                                case 62:
                                    aVar = new p7.c(aVar2, "310", "17");
                                    break;
                                case 63:
                                    aVar = new p7.c(aVar2, "320", "17");
                                    break;
                                default:
                                    throw new IllegalStateException("unknown decoder: " + aVar2);
                            }
                        } else {
                            aVar = new p7.b(aVar2, 1);
                        }
                    } else {
                        aVar = new p7.b(aVar2, 0);
                    }
                } else {
                    aVar = new p7.a(aVar2, 1);
                }
            } else {
                aVar = new p7.a(aVar2, 0);
            }
        }
        String e = aVar.e();
        p[] pVarArr = ((a) list.get(0)).f7079c.f6902c;
        p[] pVarArr2 = ((a) list.get(list.size() - 1)).f7079c.f6902c;
        n nVar = new n(e, null, new p[]{pVarArr[0], pVarArr[1], pVarArr2[0], pVarArr2[1]}, a7.a.f133c0);
        nVar.b(o.f154b0, "]e0");
        return nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean p(java.util.ArrayList r6, boolean r7) {
        /*
            r0 = 0
            r1 = r0
        L2:
            r2 = 10
            if (r1 >= r2) goto L34
            int[][] r2 = o7.c.f7087p
            r2 = r2[r1]
            int r3 = r6.size()
            int r4 = r2.length
            if (r7 == 0) goto L14
            if (r3 != r4) goto L31
            goto L16
        L14:
            if (r3 > r4) goto L31
        L16:
            r3 = r0
        L17:
            int r4 = r6.size()
            if (r3 >= r4) goto L2f
            java.lang.Object r4 = r6.get(r3)
            o7.a r4 = (o7.a) r4
            n7.c r4 = r4.f7079c
            int r4 = r4.f6900a
            r5 = r2[r3]
            if (r4 == r5) goto L2c
            goto L31
        L2c:
            int r3 = r3 + 1
            goto L17
        L2f:
            r6 = 1
            return r6
        L31:
            int r1 = r1 + 1
            goto L2
        L34:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o7.c.p(java.util.ArrayList, boolean):boolean");
    }

    @Override // m7.h
    public final n b(int i10, e7.a aVar, Map map) {
        this.f7091j = false;
        try {
            return m(o(aVar, i10));
        } catch (j unused) {
            this.f7091j = true;
            return m(this.o(aVar, i10));
        }
    }

    public final boolean j() {
        ArrayList arrayList = this.f7088g;
        a aVar = (a) arrayList.get(0);
        n7.b bVar = aVar.f7077a;
        n7.b bVar2 = aVar.f7078b;
        if (bVar2 != null) {
            int i10 = bVar2.f6899b;
            int i11 = 2;
            for (int i12 = 1; i12 < arrayList.size(); i12++) {
                a aVar2 = (a) arrayList.get(i12);
                i10 += aVar2.f7077a.f6899b;
                int i13 = i11 + 1;
                n7.b bVar3 = aVar2.f7078b;
                if (bVar3 != null) {
                    i10 += bVar3.f6899b;
                    i11 += 2;
                } else {
                    i11 = i13;
                }
            }
            if (((i11 - 4) * 211) + (i10 % 211) == bVar.f6898a) {
                return true;
            }
        }
        return false;
    }

    public final List k(int i10, ArrayList arrayList) {
        while (true) {
            ArrayList arrayList2 = this.f7089h;
            if (i10 < arrayList2.size()) {
                b bVar = (b) arrayList2.get(i10);
                ArrayList arrayList3 = this.f7088g;
                arrayList3.clear();
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    arrayList3.addAll(((b) obj).f7080a);
                }
                arrayList3.addAll(bVar.f7080a);
                if (p(arrayList3, false)) {
                    if (this.j()) {
                        return arrayList3;
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList);
                    arrayList4.add(bVar);
                    try {
                        return this.k(i10 + 1, arrayList4);
                    } catch (j unused) {
                        continue;
                    }
                }
                i10++;
            } else {
                throw j.a();
            }
        }
    }

    public final List l(boolean z3) {
        ArrayList arrayList = this.f7089h;
        List list = null;
        if (arrayList.size() > 25) {
            arrayList.clear();
            return null;
        }
        this.f7088g.clear();
        if (z3) {
            Collections.reverse(arrayList);
        }
        try {
            list = k(0, new ArrayList());
        } catch (j unused) {
        }
        if (z3) {
            Collections.reverse(arrayList);
        }
        return list;
    }

    public final n7.b n(e7.a aVar, n7.c cVar, boolean z3, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        int i10;
        int[][] iArr;
        int[] iArr2 = this.f6894b;
        Arrays.fill(iArr2, 0);
        if (z10) {
            h.f(cVar.f6901b[0], aVar, iArr2);
        } else {
            h.e(cVar.f6901b[1], aVar, iArr2);
            int i11 = 0;
            for (int length = iArr2.length - 1; i11 < length; length--) {
                int i12 = iArr2[i11];
                iArr2[i11] = iArr2[length];
                iArr2[length] = i12;
                i11++;
            }
        }
        float Q = f2.c.Q(iArr2) / 17;
        int[] iArr3 = cVar.f6901b;
        int i13 = cVar.f6900a;
        float f10 = (iArr3[1] - iArr3[0]) / 15.0f;
        if (Math.abs(Q - f10) / f10 <= 0.3f) {
            int i14 = 0;
            while (true) {
                int length2 = iArr2.length;
                float[] fArr = this.f6896d;
                float[] fArr2 = this.f6895c;
                int[] iArr4 = this.f6897f;
                int[] iArr5 = this.e;
                if (i14 < length2) {
                    float f11 = (iArr2[i14] * 1.0f) / Q;
                    int i15 = (int) (0.5f + f11);
                    if (i15 < 1) {
                        if (f11 >= 0.3f) {
                            i15 = 1;
                        } else {
                            throw j.a();
                        }
                    } else if (i15 > 8) {
                        if (f11 <= 8.7f) {
                            i15 = 8;
                        } else {
                            throw j.a();
                        }
                    }
                    int i16 = i14 / 2;
                    if ((i14 & 1) == 0) {
                        iArr5[i16] = i15;
                        fArr2[i16] = f11 - i15;
                    } else {
                        iArr4[i16] = i15;
                        fArr[i16] = f11 - i15;
                    }
                    i14++;
                } else {
                    int Q2 = f2.c.Q(iArr5);
                    int Q3 = f2.c.Q(iArr4);
                    if (Q2 > 13) {
                        z11 = false;
                        z12 = true;
                    } else if (Q2 < 4) {
                        z12 = false;
                        z11 = true;
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    if (Q3 > 13) {
                        z13 = false;
                        z14 = true;
                    } else if (Q3 < 4) {
                        z14 = false;
                        z13 = true;
                    } else {
                        z13 = false;
                        z14 = false;
                    }
                    int i17 = (Q2 + Q3) - 17;
                    if ((Q2 & 1) == 1) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if ((Q3 & 1) == 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean z17 = z11;
                    boolean z18 = z12;
                    boolean z19 = z13;
                    boolean z20 = z14;
                    if (i17 != -1) {
                        if (i17 != 0) {
                            if (i17 == 1) {
                                if (z15) {
                                    if (!z16) {
                                        z18 = true;
                                        z17 = z11;
                                        z19 = z13;
                                        z20 = z14;
                                    } else {
                                        throw j.a();
                                    }
                                } else if (z16) {
                                    z20 = true;
                                    z17 = z11;
                                    z18 = z12;
                                    z19 = z13;
                                } else {
                                    throw j.a();
                                }
                            } else {
                                throw j.a();
                            }
                        } else if (z15) {
                            if (z16) {
                                if (Q2 < Q3) {
                                    z17 = true;
                                    z20 = true;
                                    z18 = z12;
                                    z19 = z13;
                                } else {
                                    z18 = true;
                                    z19 = true;
                                    z17 = z11;
                                    z20 = z14;
                                }
                            } else {
                                throw j.a();
                            }
                        } else if (z16) {
                            throw j.a();
                        }
                    } else if (z15) {
                        if (!z16) {
                            z17 = true;
                            z18 = z12;
                            z19 = z13;
                            z20 = z14;
                        } else {
                            throw j.a();
                        }
                    } else if (z16) {
                        z19 = true;
                        z17 = z11;
                        z18 = z12;
                        z20 = z14;
                    } else {
                        throw j.a();
                    }
                    if (z17) {
                        if (!z18) {
                            n7.a.h(iArr5, fArr2);
                        } else {
                            throw j.a();
                        }
                    }
                    if (z18) {
                        n7.a.g(iArr5, fArr2);
                    }
                    if (z19) {
                        if (!z20) {
                            n7.a.h(iArr4, fArr2);
                        } else {
                            throw j.a();
                        }
                    }
                    if (z20) {
                        n7.a.g(iArr4, fArr);
                    }
                    int i18 = i13 * 4;
                    if (z3) {
                        i10 = 0;
                    } else {
                        i10 = 2;
                    }
                    int i19 = ((i18 + i10) + (!z10 ? 1 : 0)) - 1;
                    int length3 = iArr5.length - 1;
                    int i20 = 0;
                    int i21 = 0;
                    while (true) {
                        iArr = f7086o;
                        if (length3 < 0) {
                            break;
                        }
                        if (i13 != 0 || !z3 || !z10) {
                            i20 += iArr5[length3] * iArr[i19][length3 * 2];
                        }
                        i21 += iArr5[length3];
                        length3--;
                    }
                    int i22 = 0;
                    for (int length4 = iArr4.length - 1; length4 >= 0; length4--) {
                        if (i13 != 0 || !z3 || !z10) {
                            i22 += iArr4[length4] * iArr[i19][(length4 * 2) + 1];
                        }
                    }
                    int i23 = i20 + i22;
                    if ((i21 & 1) == 0 && i21 <= 13 && i21 >= 4) {
                        int i24 = (13 - i21) / 2;
                        int i25 = f7082k[i24];
                        int i26 = 9 - i25;
                        return new n7.b((f2.c.y(iArr5, i25, true) * f7083l[i24]) + f2.c.y(iArr4, i26, false) + f7084m[i24], i23);
                    }
                    throw j.a();
                }
            }
        } else {
            throw j.a();
        }
    }

    public final List o(e7.a aVar, int i10) {
        boolean z3;
        boolean z10;
        ArrayList arrayList = this.f7088g;
        arrayList.clear();
        boolean z11 = false;
        while (!z11) {
            try {
                arrayList.add(q(aVar, arrayList, i10));
            } catch (j e) {
                if (!arrayList.isEmpty()) {
                    z11 = true;
                } else {
                    throw e;
                }
            }
        }
        if (j() && p(arrayList, true)) {
            return arrayList;
        }
        ArrayList arrayList2 = this.f7089h;
        boolean isEmpty = arrayList2.isEmpty();
        int i11 = 0;
        boolean z12 = false;
        while (true) {
            if (i11 < arrayList2.size()) {
                b bVar = (b) arrayList2.get(i11);
                int i12 = bVar.f7081b;
                ArrayList arrayList3 = bVar.f7080a;
                if (i12 > i10) {
                    z3 = arrayList3.equals(arrayList);
                    break;
                }
                z12 = arrayList3.equals(arrayList);
                i11++;
            } else {
                z3 = false;
                break;
            }
        }
        if (!z3 && !z12) {
            int size = arrayList2.size();
            int i13 = 0;
            loop2: while (true) {
                if (i13 < size) {
                    Object obj = arrayList2.get(i13);
                    i13++;
                    b bVar2 = (b) obj;
                    int size2 = arrayList.size();
                    int i14 = 0;
                    while (i14 < size2) {
                        Object obj2 = arrayList.get(i14);
                        i14++;
                        a aVar2 = (a) obj2;
                        ArrayList arrayList4 = bVar2.f7080a;
                        int size3 = arrayList4.size();
                        int i15 = 0;
                        while (i15 < size3) {
                            Object obj3 = arrayList4.get(i15);
                            i15++;
                            if (aVar2.equals((a) obj3)) {
                                break;
                            }
                        }
                    }
                    z10 = true;
                    break loop2;
                }
                z10 = false;
                break;
            }
            if (!z10) {
                arrayList2.add(i11, new b(i10, arrayList));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    b bVar3 = (b) it.next();
                    if (bVar3.f7080a.size() != arrayList.size()) {
                        ArrayList arrayList5 = bVar3.f7080a;
                        int size4 = arrayList5.size();
                        int i16 = 0;
                        while (true) {
                            if (i16 < size4) {
                                Object obj4 = arrayList5.get(i16);
                                i16++;
                                if (!arrayList.contains((a) obj4)) {
                                    break;
                                }
                            } else {
                                it.remove();
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (!isEmpty) {
            List l10 = l(false);
            if (l10 != null) {
                return l10;
            }
            List l11 = l(true);
            if (l11 != null) {
                return l11;
            }
        }
        throw j.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0251, code lost:
    
        return new o7.a(r10, r8, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x024b, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f8, code lost:
    
        r5 = r28.f(r28.e(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0203, code lost:
    
        r10 = n(r28, r4, r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0207, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0209, code lost:
    
        r5 = r19[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0211, code lost:
    
        if (r28.d(r5) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0213, code lost:
    
        r5 = r28.e(r28.f(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x021c, code lost:
    
        r5 = r28.f(r28.e(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x01dc, code lost:
    
        r19 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01e2, code lost:
    
        throw a7.j.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0192, code lost:
    
        if (r4 <= r5) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01e5, code lost:
    
        r5 = r19[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ed, code lost:
    
        if (r28.d(r5) != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ef, code lost:
    
        r5 = r28.e(r28.f(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x022b, code lost:
    
        if (r29.isEmpty() != false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0245, code lost:
    
        throw a7.j.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0246, code lost:
    
        r8 = n(r28, r4, r3, false);
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0252 A[LOOP:0: B:8:0x001c->B:87:0x0252, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0227 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final o7.a q(e7.a r28, java.util.ArrayList r29, int r30) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o7.c.q(e7.a, java.util.ArrayList, int):o7.a");
    }

    @Override // m7.h, a7.l
    public final void reset() {
        this.f7088g.clear();
        this.f7089h.clear();
    }
}
