package a7;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final e7.f f138a;

    /* renamed from: b, reason: collision with root package name */
    public e7.b f139b;

    public b(e7.f fVar) {
        this.f138a = fVar;
    }

    public final e7.b a() {
        int min;
        int min2;
        if (this.f139b == null) {
            e7.f fVar = this.f138a;
            int[] iArr = fVar.f3090c;
            e7.b bVar = fVar.f3091d;
            if (bVar == null) {
                h hVar = fVar.f3088a;
                int i10 = hVar.f142a;
                int i11 = hVar.f143b;
                boolean z3 = true;
                int i12 = 0;
                if (i10 >= 40 && i11 >= 40) {
                    byte[] a10 = hVar.a();
                    int i13 = i10 >> 3;
                    if ((i10 & 7) != 0) {
                        i13++;
                    }
                    int i14 = i11 >> 3;
                    if ((i11 & 7) != 0) {
                        i14++;
                    }
                    int i15 = i11 - 8;
                    int i16 = i10 - 8;
                    int i17 = 2;
                    int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i14, i13);
                    int i18 = 0;
                    while (true) {
                        int i19 = 8;
                        if (i18 >= i14) {
                            break;
                        }
                        boolean z10 = z3;
                        int i20 = i18 << 3;
                        if (i20 > i15) {
                            i20 = i15;
                        }
                        int i21 = i12;
                        while (i12 < i13) {
                            int i22 = i17;
                            int i23 = i12 << 3;
                            if (i23 > i16) {
                                i23 = i16;
                            }
                            int i24 = (i20 * i10) + i23;
                            int i25 = i21;
                            int i26 = i25;
                            int i27 = i26;
                            int i28 = 255;
                            while (i25 < i19) {
                                byte[] bArr = a10;
                                int i29 = i20;
                                int i30 = i21;
                                int i31 = i27;
                                int i32 = i28;
                                while (i30 < i19) {
                                    int i33 = i30;
                                    int i34 = bArr[i24 + i30] & 255;
                                    i26 += i34;
                                    if (i34 < i32) {
                                        i32 = i34;
                                    }
                                    if (i34 > i31) {
                                        i31 = i34;
                                    }
                                    i30 = i33 + 1;
                                    i19 = 8;
                                }
                                if (i31 - i32 > 24) {
                                    while (true) {
                                        i25++;
                                        i24 += i10;
                                        if (i25 < 8) {
                                            int i35 = i21;
                                            for (int i36 = 8; i35 < i36; i36 = 8) {
                                                i26 += bArr[i24 + i35] & 255;
                                                i35++;
                                                i32 = i32;
                                            }
                                        }
                                    }
                                }
                                i25++;
                                i24 += i10;
                                i28 = i32;
                                a10 = bArr;
                                i20 = i29;
                                i19 = 8;
                                i27 = i31;
                            }
                            byte[] bArr2 = a10;
                            int i37 = i20;
                            int i38 = i26 >> 6;
                            int i39 = i28;
                            if (i27 - i39 <= 24) {
                                i38 = i39 / 2;
                                if (i18 > 0 && i12 > 0) {
                                    int[] iArr3 = iArr2[i18 - 1];
                                    int i40 = i12 - 1;
                                    int i41 = (((iArr2[i18][i40] * 2) + iArr3[i12]) + iArr3[i40]) / 4;
                                    if (i39 < i41) {
                                        i38 = i41;
                                    }
                                }
                            }
                            iArr2[i18][i12] = i38;
                            i12++;
                            i17 = i22;
                            a10 = bArr2;
                            i20 = i37;
                            i19 = 8;
                        }
                        i18++;
                        z3 = z10;
                        i12 = i21;
                    }
                    byte[] bArr3 = a10;
                    int i42 = i12;
                    int i43 = i17;
                    e7.b bVar2 = new e7.b(i10, i11);
                    int i44 = i42;
                    while (i44 < i14) {
                        int i45 = i44 << 3;
                        if (i45 > i15) {
                            i45 = i15;
                        }
                        int i46 = i14 - 3;
                        if (i44 < i43) {
                            min = 2;
                        } else {
                            min = Math.min(i44, i46);
                        }
                        int i47 = i42;
                        while (i47 < i13) {
                            int i48 = i47 << 3;
                            if (i48 > i16) {
                                i48 = i16;
                            }
                            int i49 = i13 - 3;
                            if (i47 < 2) {
                                min2 = 2;
                            } else {
                                min2 = Math.min(i47, i49);
                            }
                            int i50 = i13;
                            int i51 = -2;
                            int i52 = i42;
                            for (int i53 = 2; i51 <= i53; i53 = 2) {
                                int[] iArr4 = iArr2[min + i51];
                                i52 = iArr4[min2 - 2] + iArr4[min2 - 1] + iArr4[min2] + iArr4[min2 + 1] + iArr4[min2 + 2] + i52;
                                i51++;
                            }
                            int i54 = i52 / 25;
                            int i55 = (i45 * i10) + i48;
                            int i56 = i44;
                            int i57 = i42;
                            while (true) {
                                if (i57 < 8) {
                                    int i58 = i45;
                                    int i59 = i42;
                                    for (int i60 = 8; i59 < i60; i60 = 8) {
                                        int i61 = i59;
                                        if ((bArr3[i55 + i59] & 255) <= i54) {
                                            bVar2.h(i48 + i61, i58 + i57);
                                        }
                                        i59 = i61 + 1;
                                    }
                                    i57++;
                                    i55 += i10;
                                    i45 = i58;
                                }
                            }
                            i47++;
                            i44 = i56;
                            i13 = i50;
                        }
                        i43 = 2;
                        i44++;
                    }
                    fVar.f3091d = bVar2;
                } else {
                    e7.b bVar3 = new e7.b(i10, i11);
                    if (fVar.f3089b.length < i10) {
                        fVar.f3089b = new byte[i10];
                    }
                    for (int i62 = 0; i62 < 32; i62++) {
                        iArr[i62] = 0;
                    }
                    for (int i63 = 1; i63 < 5; i63++) {
                        byte[] b10 = hVar.b((i11 * i63) / 5, fVar.f3089b);
                        int i64 = (i10 * 4) / 5;
                        for (int i65 = i10 / 5; i65 < i64; i65++) {
                            int i66 = (b10[i65] & 255) >> 3;
                            iArr[i66] = iArr[i66] + 1;
                        }
                    }
                    int a11 = e7.f.a(iArr);
                    byte[] a12 = hVar.a();
                    for (int i67 = 0; i67 < i11; i67++) {
                        int i68 = i67 * i10;
                        for (int i69 = 0; i69 < i10; i69++) {
                            if ((a12[i68 + i69] & 255) < a11) {
                                bVar3.h(i69, i67);
                            }
                        }
                    }
                    fVar.f3091d = bVar3;
                }
                bVar = fVar.f3091d;
            }
            this.f139b = bVar;
        }
        return this.f139b;
    }

    public final e7.a b(e7.a aVar, int i10) {
        e7.f fVar = this.f138a;
        int[] iArr = fVar.f3090c;
        h hVar = fVar.f3088a;
        int i11 = hVar.f142a;
        if (aVar.Q < i11) {
            aVar = new e7.a(i11);
        } else {
            int length = aVar.P.length;
            for (int i12 = 0; i12 < length; i12++) {
                aVar.P[i12] = 0;
            }
        }
        if (fVar.f3089b.length < i11) {
            fVar.f3089b = new byte[i11];
        }
        for (int i13 = 0; i13 < 32; i13++) {
            iArr[i13] = 0;
        }
        byte[] b10 = hVar.b(i10, fVar.f3089b);
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = (b10[i14] & 255) >> 3;
            iArr[i15] = iArr[i15] + 1;
        }
        int a10 = e7.f.a(iArr);
        if (i11 < 3) {
            for (int i16 = 0; i16 < i11; i16++) {
                if ((b10[i16] & 255) < a10) {
                    aVar.j(i16);
                }
            }
        } else {
            int i17 = b10[0] & 255;
            int i18 = b10[1] & 255;
            int i19 = 1;
            while (i19 < i11 - 1) {
                int i20 = i19 + 1;
                int i21 = b10[i20] & 255;
                if ((((i18 * 4) - i17) - i21) / 2 < a10) {
                    aVar.j(i19);
                }
                i17 = i18;
                i19 = i20;
                i18 = i21;
            }
        }
        return aVar;
    }

    public final String toString() {
        try {
            return a().toString();
        } catch (j unused) {
            return BuildConfig.FLAVOR;
        }
    }
}
