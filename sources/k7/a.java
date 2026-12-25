package k7;

import a7.f;
import a7.j;
import a7.l;
import a7.n;
import a7.o;
import a7.p;
import i7.b;
import java.text.DecimalFormat;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements l {

    /* renamed from: b, reason: collision with root package name */
    public static final p[] f5876b = new p[0];

    /* renamed from: a, reason: collision with root package name */
    public final b f5877a = new b(1);

    @Override // a7.l
    public final n a(a7.b bVar, Map map) {
        int[] iArr;
        byte[] bArr;
        int a10;
        byte[] bArr2;
        String sb2;
        e7.b a11 = bVar.a();
        int i10 = a11.P;
        int i11 = a11.Q;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < a11.Q; i14++) {
            int i15 = 0;
            while (true) {
                int i16 = a11.R;
                if (i15 < i16) {
                    int i17 = a11.S[(i16 * i14) + i15];
                    if (i17 != 0) {
                        if (i14 < i11) {
                            i11 = i14;
                        }
                        if (i14 > i13) {
                            i13 = i14;
                        }
                        int i18 = i15 * 32;
                        if (i18 < i10) {
                            int i19 = 0;
                            while ((i17 << (31 - i19)) == 0) {
                                i19++;
                            }
                            int i20 = i19 + i18;
                            if (i20 < i10) {
                                i10 = i20;
                            }
                        }
                        if (i18 + 31 > i12) {
                            int i21 = 31;
                            while ((i17 >>> i21) == 0) {
                                i21--;
                            }
                            int i22 = i18 + i21;
                            if (i22 > i12) {
                                i12 = i22;
                            }
                        }
                    }
                    i15++;
                }
            }
        }
        int i23 = 1;
        if (i12 >= i10 && i13 >= i11) {
            iArr = new int[]{i10, i11, (i12 - i10) + 1, (i13 - i11) + 1};
        } else {
            iArr = null;
        }
        if (iArr != null) {
            int i24 = iArr[0];
            int i25 = iArr[1];
            int i26 = iArr[2];
            int i27 = iArr[3];
            int[] iArr2 = new int[33];
            for (int i28 = 0; i28 < 33; i28++) {
                int min = Math.min(((i27 / 2) + (i28 * i27)) / 33, i27 - 1) + i25;
                int i29 = 0;
                while (i29 < 30) {
                    int i30 = i23;
                    if (a11.b(Math.min(((((i28 & 1) * i26) / 2) + ((i26 / 2) + (i29 * i26))) / 30, i26 - 1) + i24, min)) {
                        int i31 = (i29 / 32) + i28;
                        iArr2[i31] = iArr2[i31] | (i30 << (i29 & 31));
                    }
                    i29++;
                    i23 = i30;
                }
            }
            int i32 = i23;
            b bVar2 = this.f5877a;
            bVar2.getClass();
            byte[] bArr3 = new byte[144];
            for (int i33 = 0; i33 < 33; i33++) {
                int[] iArr3 = l7.a.f6244a[i33];
                for (int i34 = 0; i34 < 30; i34++) {
                    int i35 = iArr3[i34];
                    if (i35 >= 0 && ((iArr2[(i34 / 32) + i33] >>> (i34 & 31)) & 1) != 0) {
                        int i36 = i35 / 6;
                        bArr3[i36] = (byte) (((byte) (i32 << (5 - (i35 % 6)))) | bArr3[i36]);
                    }
                }
            }
            int a12 = bVar2.a(0, 10, 10, bArr3, 0);
            int i37 = bArr3[0] & 15;
            if (i37 != 2 && i37 != 3 && i37 != 4) {
                if (i37 == 5) {
                    a10 = a12 + bVar2.a(20, 68, 56, bArr3, 1) + bVar2.a(20, 68, 56, bArr3, 2);
                    bArr2 = new byte[78];
                    bArr = bArr3;
                } else {
                    throw f.a();
                }
            } else {
                bArr = bArr3;
                a10 = a12 + bVar2.a(20, 84, 40, bArr3, 1) + bVar2.a(20, 84, 40, bArr3, 2);
                bArr2 = new byte[94];
            }
            System.arraycopy(bArr, 0, bArr2, 0, 10);
            System.arraycopy(bArr, 20, bArr2, 10, bArr2.length - 10);
            StringBuilder sb3 = new StringBuilder(144);
            if (i37 != 2 && i37 != 3) {
                if (i37 != 4) {
                    if (i37 == 5) {
                        sb3.append(l7.a.b(bArr2, i32, 77));
                    }
                } else {
                    sb3.append(l7.a.b(bArr2, i32, 93));
                }
            } else {
                if (i37 == 2) {
                    int a13 = l7.a.a(bArr2, l7.a.e);
                    int a14 = l7.a.a(bArr2, l7.a.f6247d);
                    if (a14 <= 10) {
                        sb2 = new DecimalFormat("0000000000".substring(0, a14)).format(a13);
                    } else {
                        throw f.a();
                    }
                } else {
                    byte[][] bArr4 = l7.a.f6248f;
                    StringBuilder sb4 = new StringBuilder(6);
                    for (int i38 = 0; i38 < 6; i38++) {
                        sb4.append(l7.a.f6249g[0].charAt(l7.a.a(bArr2, bArr4[i38])));
                    }
                    sb2 = sb4.toString();
                }
                DecimalFormat decimalFormat = new DecimalFormat("000");
                String format = decimalFormat.format(l7.a.a(bArr2, l7.a.f6245b));
                String format2 = decimalFormat.format(l7.a.a(bArr2, l7.a.f6246c));
                sb3.append(l7.a.b(bArr2, 10, 84));
                if (sb3.toString().startsWith("[)>\u001e01\u001d")) {
                    sb3.insert(9, sb2 + (char) 29 + format + (char) 29 + format2 + (char) 29);
                } else {
                    sb3.insert(0, sb2 + (char) 29 + format + (char) 29 + format2 + (char) 29);
                }
            }
            String sb5 = sb3.toString();
            String valueOf = String.valueOf(i37);
            Integer valueOf2 = Integer.valueOf(a10);
            n nVar = new n(sb5, bArr2, f5876b, a7.a.Y);
            nVar.b(o.S, valueOf2);
            if (valueOf != null) {
                nVar.b(o.R, valueOf);
            }
            return nVar;
        }
        throw j.a();
    }

    @Override // a7.l
    public final void reset() {
    }
}
