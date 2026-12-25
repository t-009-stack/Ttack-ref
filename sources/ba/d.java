package ba;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final ha.f f1086a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1088c;

    /* renamed from: g, reason: collision with root package name */
    public int f1091g;

    /* renamed from: h, reason: collision with root package name */
    public int f1092h;

    /* renamed from: b, reason: collision with root package name */
    public int f1087b = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public int f1089d = 4096;
    public b[] e = new b[8];

    /* renamed from: f, reason: collision with root package name */
    public int f1090f = 7;

    public d(ha.f fVar) {
        this.f1086a = fVar;
    }

    public final void a(int i10) {
        int i11;
        if (i10 > 0) {
            int length = this.e.length - 1;
            int i12 = 0;
            while (true) {
                i11 = this.f1090f;
                if (length < i11 || i10 <= 0) {
                    break;
                }
                b bVar = this.e[length];
                s8.j.c(bVar);
                i10 -= bVar.f1077c;
                int i13 = this.f1092h;
                b bVar2 = this.e[length];
                s8.j.c(bVar2);
                this.f1092h = i13 - bVar2.f1077c;
                this.f1091g--;
                i12++;
                length--;
            }
            b[] bVarArr = this.e;
            int i14 = i11 + 1;
            System.arraycopy(bVarArr, i14, bVarArr, i14 + i12, this.f1091g);
            b[] bVarArr2 = this.e;
            int i15 = this.f1090f + 1;
            Arrays.fill(bVarArr2, i15, i15 + i12, (Object) null);
            this.f1090f += i12;
        }
    }

    public final void b(b bVar) {
        int i10 = bVar.f1077c;
        int i11 = this.f1089d;
        if (i10 > i11) {
            b[] bVarArr = this.e;
            d8.l.b0(bVarArr, 0, bVarArr.length);
            this.f1090f = this.e.length - 1;
            this.f1091g = 0;
            this.f1092h = 0;
            return;
        }
        a((this.f1092h + i10) - i11);
        int i12 = this.f1091g + 1;
        b[] bVarArr2 = this.e;
        if (i12 > bVarArr2.length) {
            b[] bVarArr3 = new b[bVarArr2.length * 2];
            System.arraycopy(bVarArr2, 0, bVarArr3, bVarArr2.length, bVarArr2.length);
            this.f1090f = this.e.length - 1;
            this.e = bVarArr3;
        }
        int i13 = this.f1090f;
        this.f1090f = i13 - 1;
        this.e[i13] = bVar;
        this.f1091g++;
        this.f1092h += i10;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [ha.f, java.lang.Object] */
    public final void c(ha.i iVar) {
        s8.j.f("data", iVar);
        int[] iArr = z.f1149a;
        int a10 = iVar.a();
        long j7 = 0;
        long j9 = 0;
        for (int i10 = 0; i10 < a10; i10++) {
            byte d10 = iVar.d(i10);
            byte[] bArr = v9.b.f9108a;
            j9 += z.f1150b[d10 & 255];
        }
        int i11 = (int) ((j9 + 7) >> 3);
        int a11 = iVar.a();
        ha.f fVar = this.f1086a;
        if (i11 < a11) {
            ?? obj = new Object();
            int[] iArr2 = z.f1149a;
            int a12 = iVar.a();
            int i12 = 0;
            for (int i13 = 0; i13 < a12; i13++) {
                byte d11 = iVar.d(i13);
                byte[] bArr2 = v9.b.f9108a;
                int i14 = d11 & 255;
                int i15 = z.f1149a[i14];
                byte b10 = z.f1150b[i14];
                j7 = (j7 << b10) | i15;
                i12 += b10;
                while (i12 >= 8) {
                    i12 -= 8;
                    obj.z((int) (j7 >> i12));
                }
            }
            if (i12 > 0) {
                obj.z((int) ((j7 << (8 - i12)) | (255 >>> i12)));
            }
            ha.i i16 = obj.i(obj.Q);
            e(i16.a(), 127, 128);
            fVar.v(i16);
            return;
        }
        e(iVar.a(), 127, 0);
        fVar.v(iVar);
    }

    public final void d(ArrayList arrayList) {
        int i10;
        int i11;
        if (this.f1088c) {
            int i12 = this.f1087b;
            if (i12 < this.f1089d) {
                e(i12, 31, 32);
            }
            this.f1088c = false;
            this.f1087b = Integer.MAX_VALUE;
            e(this.f1089d, 31, 32);
        }
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            b bVar = (b) arrayList.get(i13);
            ha.i g5 = bVar.f1075a.g();
            ha.i iVar = bVar.f1076b;
            Integer num = (Integer) e.f1094b.get(g5);
            if (num != null) {
                int intValue = num.intValue();
                i11 = intValue + 1;
                if (2 <= i11 && i11 < 8) {
                    b[] bVarArr = e.f1093a;
                    if (s8.j.b(bVarArr[intValue].f1076b, iVar)) {
                        i10 = i11;
                    } else if (s8.j.b(bVarArr[i11].f1076b, iVar)) {
                        i11 = intValue + 2;
                        i10 = i11;
                    }
                }
                i10 = i11;
                i11 = -1;
            } else {
                i10 = -1;
                i11 = -1;
            }
            if (i11 == -1) {
                int i14 = this.f1090f + 1;
                int length = this.e.length;
                while (true) {
                    if (i14 >= length) {
                        break;
                    }
                    b bVar2 = this.e[i14];
                    s8.j.c(bVar2);
                    if (s8.j.b(bVar2.f1075a, g5)) {
                        b bVar3 = this.e[i14];
                        s8.j.c(bVar3);
                        if (s8.j.b(bVar3.f1076b, iVar)) {
                            i11 = e.f1093a.length + (i14 - this.f1090f);
                            break;
                        } else if (i10 == -1) {
                            i10 = (i14 - this.f1090f) + e.f1093a.length;
                        }
                    }
                    i14++;
                }
            }
            if (i11 != -1) {
                e(i11, 127, 128);
            } else if (i10 == -1) {
                this.f1086a.z(64);
                c(g5);
                c(iVar);
                b(bVar);
            } else {
                ha.i iVar2 = b.f1070d;
                g5.getClass();
                s8.j.f("prefix", iVar2);
                if (g5.e(iVar2, iVar2.a()) && !s8.j.b(b.f1074i, g5)) {
                    e(i10, 15, 0);
                    c(iVar);
                } else {
                    e(i10, 63, 64);
                    c(iVar);
                    b(bVar);
                }
            }
        }
    }

    public final void e(int i10, int i11, int i12) {
        ha.f fVar = this.f1086a;
        if (i10 < i11) {
            fVar.z(i10 | i12);
            return;
        }
        fVar.z(i12 | i11);
        int i13 = i10 - i11;
        while (i13 >= 128) {
            fVar.z(128 | (i13 & 127));
            i13 >>>= 7;
        }
        fVar.z(i13);
    }
}
