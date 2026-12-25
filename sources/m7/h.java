package m7;

import a7.l;
import a7.m;
import a7.n;
import a7.o;
import a7.p;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h implements l {
    public static float d(int[] iArr, int[] iArr2, float f10) {
        float f11;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f12 = i10;
        float f13 = f12 / i11;
        float f14 = f10 * f13;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < length; i13++) {
            float f16 = iArr2[i13] * f13;
            float f17 = iArr[i13];
            if (f17 > f16) {
                f11 = f17 - f16;
            } else {
                f11 = f16 - f17;
            }
            if (f11 > f14) {
                return Float.POSITIVE_INFINITY;
            }
            f15 += f11;
        }
        return f15 / f12;
    }

    public static void e(int i10, e7.a aVar, int[] iArr) {
        int length = iArr.length;
        int i11 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int i12 = aVar.Q;
        if (i10 < i12) {
            boolean z3 = !aVar.d(i10);
            while (i10 < i12) {
                if (aVar.d(i10) != z3) {
                    iArr[i11] = iArr[i11] + 1;
                } else {
                    i11++;
                    if (i11 == length) {
                        break;
                    }
                    iArr[i11] = 1;
                    z3 = !z3;
                }
                i10++;
            }
            if (i11 != length) {
                if (i11 != length - 1 || i10 != i12) {
                    throw a7.j.a();
                }
                return;
            }
            return;
        }
        throw a7.j.a();
    }

    public static void f(int i10, e7.a aVar, int[] iArr) {
        int length = iArr.length;
        boolean d10 = aVar.d(i10);
        while (i10 > 0 && length >= 0) {
            i10--;
            if (aVar.d(i10) != d10) {
                length--;
                d10 = !d10;
            }
        }
        if (length < 0) {
            e(i10 + 1, aVar, iArr);
            return;
        }
        throw a7.j.a();
    }

    @Override // a7.l
    public n a(a7.b bVar, Map map) {
        e7.f fVar = bVar.f138a;
        try {
            return c(bVar, map);
        } catch (a7.j e) {
            if (map != null && map.containsKey(a7.d.R) && fVar.f3088a.c()) {
                a7.h d10 = fVar.f3088a.d();
                n c10 = this.c(new a7.b(new e7.f(d10)), map);
                Map map2 = c10.e;
                o oVar = o.P;
                int i10 = 270;
                if (map2 != null && map2.containsKey(oVar)) {
                    i10 = (((Integer) map2.get(oVar)).intValue() + 270) % 360;
                }
                c10.b(oVar, Integer.valueOf(i10));
                p[] pVarArr = c10.f151c;
                if (pVarArr != null) {
                    int i11 = d10.f143b;
                    for (int i12 = 0; i12 < pVarArr.length; i12++) {
                        p pVar = pVarArr[i12];
                        pVarArr[i12] = new p((i11 - pVar.f157b) - 1.0f, pVar.f156a);
                    }
                }
                return c10;
            }
            throw e;
        }
    }

    public abstract n b(int i10, e7.a aVar, Map map);

    public final n c(a7.b bVar, Map map) {
        boolean z3;
        int i10;
        int i11;
        Map map2;
        int i12;
        a7.b bVar2 = bVar;
        Map map3 = map;
        a7.h hVar = bVar2.f138a.f3088a;
        int i13 = hVar.f142a;
        int i14 = hVar.f143b;
        e7.a aVar = new e7.a(i13);
        int i15 = 1;
        if (map3 != null && map3.containsKey(a7.d.R)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i10 = 8;
        } else {
            i10 = 5;
        }
        int max = Math.max(1, i14 >> i10);
        if (z3) {
            i11 = i14;
        } else {
            i11 = 15;
        }
        int i16 = i14 / 2;
        int i17 = 0;
        while (i17 < i11) {
            int i18 = i17 + 1;
            int i19 = i18 / 2;
            if ((i17 & 1) != 0) {
                i19 = -i19;
            }
            int i20 = (i19 * max) + i16;
            if (i20 < 0 || i20 >= i14) {
                break;
            }
            try {
                aVar = bVar2.b(aVar, i20);
                int i21 = 0;
                while (i21 < 2) {
                    if (i21 == i15) {
                        aVar.i();
                        if (map3 != null) {
                            a7.d dVar = a7.d.X;
                            if (map3.containsKey(dVar)) {
                                EnumMap enumMap = new EnumMap(a7.d.class);
                                enumMap.putAll(map3);
                                enumMap.remove(dVar);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        n b10 = b(i20, aVar, map3);
                        if (i21 == i15) {
                            try {
                                b10.b(o.P, 180);
                                p[] pVarArr = b10.f151c;
                                if (pVarArr != null) {
                                    i12 = i15;
                                    float f10 = i13;
                                    try {
                                        p pVar = pVarArr[0];
                                        map2 = map3;
                                        try {
                                            pVarArr[0] = new p((f10 - pVar.f156a) - 1.0f, pVar.f157b);
                                            p pVar2 = pVarArr[i12];
                                            pVarArr[i12] = new p((f10 - pVar2.f156a) - 1.0f, pVar2.f157b);
                                        } catch (m unused) {
                                            continue;
                                            i21++;
                                            map3 = map2;
                                            i15 = i12;
                                        }
                                    } catch (m unused2) {
                                        map2 = map3;
                                    }
                                }
                            } catch (m unused3) {
                                map2 = map3;
                                i12 = i15;
                            }
                        }
                        return b10;
                    } catch (m unused4) {
                        map2 = map3;
                        i12 = i15;
                    }
                }
            } catch (a7.j unused5) {
            }
            bVar2 = bVar;
            i17 = i18;
            i15 = i15;
        }
        throw a7.j.a();
    }

    @Override // a7.l
    public void reset() {
    }
}
