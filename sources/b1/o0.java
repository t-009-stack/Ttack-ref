package b1;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 implements x {

    /* renamed from: a, reason: collision with root package name */
    public final n0 f649a;

    public o0(n0 n0Var) {
        this.f649a = n0Var;
    }

    @Override // b1.x, b1.m
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final i2 a(z1 z1Var) {
        int[] iArr;
        Object[] objArr;
        int[] iArr2;
        Object[] objArr2;
        int i10;
        n0 n0Var = this.f649a;
        y0.w wVar = n0Var.f645b;
        y0.v vVar = new y0.v(wVar.e + 2);
        y0.w wVar2 = new y0.w(wVar.e);
        int[] iArr3 = wVar.f9585b;
        Object[] objArr3 = wVar.f9586c;
        long[] jArr = wVar.f9584a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j7 = jArr[i11];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8;
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((255 & j7) < 128) {
                            int i15 = (i11 << 3) + i14;
                            int i16 = iArr3[i15];
                            m0 m0Var = (m0) objArr3[i15];
                            vVar.a(i16);
                            i10 = i12;
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            wVar2.i(i16, new h2((s) z1Var.f716a.g(m0Var.f642a), m0Var.f643b));
                        } else {
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            i10 = i12;
                        }
                        j7 >>= i10;
                        i14++;
                        i12 = i10;
                        iArr3 = iArr2;
                        objArr3 = objArr2;
                    }
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i13 != i12) {
                        break;
                    }
                } else {
                    iArr = iArr3;
                    objArr = objArr3;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                iArr3 = iArr;
                objArr3 = objArr;
            }
        }
        if (!wVar.a(0)) {
            int i17 = vVar.f9613b;
            if (i17 >= 0) {
                vVar.b(i17 + 1);
                int[] iArr4 = vVar.f9612a;
                int i18 = vVar.f9613b;
                if (i18 != 0) {
                    d8.l.S(1, 0, i18, iArr4, iArr4);
                }
                iArr4[0] = 0;
                vVar.f9613b++;
            } else {
                z0.a.d("Index must be between 0 and size");
                throw null;
            }
        }
        if (!wVar.a(n0Var.f644a)) {
            vVar.a(n0Var.f644a);
        }
        int i19 = vVar.f9613b;
        if (i19 != 0) {
            int[] iArr5 = vVar.f9612a;
            s8.j.f("<this>", iArr5);
            Arrays.sort(iArr5, 0, i19);
        }
        return new i2(vVar, wVar2, n0Var.f644a, a0.f562b);
    }
}
