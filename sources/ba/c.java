package ba;

import b1.j2;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public final ha.o f1082c;

    /* renamed from: f, reason: collision with root package name */
    public int f1084f;

    /* renamed from: g, reason: collision with root package name */
    public int f1085g;

    /* renamed from: a, reason: collision with root package name */
    public int f1080a = 4096;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1081b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public b[] f1083d = new b[8];
    public int e = 7;

    public c(s sVar) {
        this.f1082c = new ha.o(sVar);
    }

    public final int a(int i10) {
        int i11;
        int i12 = 0;
        if (i10 > 0) {
            int length = this.f1083d.length;
            while (true) {
                length--;
                i11 = this.e;
                if (length < i11 || i10 <= 0) {
                    break;
                }
                b bVar = this.f1083d[length];
                s8.j.c(bVar);
                int i13 = bVar.f1077c;
                i10 -= i13;
                this.f1085g -= i13;
                this.f1084f--;
                i12++;
            }
            b[] bVarArr = this.f1083d;
            System.arraycopy(bVarArr, i11 + 1, bVarArr, i11 + 1 + i12, this.f1084f);
            this.e += i12;
        }
        return i12;
    }

    public final ha.i b(int i10) {
        if (i10 >= 0) {
            b[] bVarArr = e.f1093a;
            if (i10 <= bVarArr.length - 1) {
                return bVarArr[i10].f1075a;
            }
        }
        int length = this.e + 1 + (i10 - e.f1093a.length);
        if (length >= 0) {
            b[] bVarArr2 = this.f1083d;
            if (length < bVarArr2.length) {
                b bVar = bVarArr2[length];
                s8.j.c(bVar);
                return bVar.f1075a;
            }
        }
        throw new IOException("Header index too large " + (i10 + 1));
    }

    public final void c(b bVar) {
        this.f1081b.add(bVar);
        int i10 = bVar.f1077c;
        int i11 = this.f1080a;
        if (i10 > i11) {
            d8.l.b0(r7, 0, this.f1083d.length);
            this.e = this.f1083d.length - 1;
            this.f1084f = 0;
            this.f1085g = 0;
            return;
        }
        a((this.f1085g + i10) - i11);
        int i12 = this.f1084f + 1;
        b[] bVarArr = this.f1083d;
        if (i12 > bVarArr.length) {
            b[] bVarArr2 = new b[bVarArr.length * 2];
            System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
            this.e = this.f1083d.length - 1;
            this.f1083d = bVarArr2;
        }
        int i13 = this.e;
        this.e = i13 - 1;
        this.f1083d[i13] = bVar;
        this.f1084f++;
        this.f1085g += i10;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [ha.f, java.lang.Object] */
    public final ha.i d() {
        boolean z3;
        ha.o oVar = this.f1082c;
        byte readByte = oVar.readByte();
        byte[] bArr = v9.b.f9108a;
        int i10 = readByte & 255;
        int i11 = 0;
        if ((readByte & 128) == 128) {
            z3 = true;
        } else {
            z3 = false;
        }
        long e = e(i10, 127);
        if (z3) {
            ?? obj = new Object();
            int[] iArr = z.f1149a;
            s8.j.f("source", oVar);
            j2 j2Var = z.f1151c;
            j2 j2Var2 = j2Var;
            int i12 = 0;
            for (long j7 = 0; j7 < e; j7++) {
                byte readByte2 = oVar.readByte();
                byte[] bArr2 = v9.b.f9108a;
                i11 = (i11 << 8) | (readByte2 & 255);
                i12 += 8;
                while (i12 >= 8) {
                    j2[] j2VarArr = (j2[]) j2Var2.S;
                    s8.j.c(j2VarArr);
                    j2Var2 = j2VarArr[(i11 >>> (i12 - 8)) & 255];
                    s8.j.c(j2Var2);
                    if (((j2[]) j2Var2.S) == null) {
                        obj.z(j2Var2.Q);
                        i12 -= j2Var2.R;
                        j2Var2 = j2Var;
                    } else {
                        i12 -= 8;
                    }
                }
            }
            while (i12 > 0) {
                j2[] j2VarArr2 = (j2[]) j2Var2.S;
                s8.j.c(j2VarArr2);
                j2 j2Var3 = j2VarArr2[(i11 << (8 - i12)) & 255];
                s8.j.c(j2Var3);
                int i13 = j2Var3.R;
                if (((j2[]) j2Var3.S) != null || i13 > i12) {
                    break;
                }
                obj.z(j2Var3.Q);
                i12 -= i13;
                j2Var2 = j2Var;
            }
            return obj.i(obj.Q);
        }
        return oVar.i(e);
    }

    public final int e(int i10, int i11) {
        int i12 = i10 & i11;
        if (i12 < i11) {
            return i12;
        }
        int i13 = 0;
        while (true) {
            byte readByte = this.f1082c.readByte();
            byte[] bArr = v9.b.f9108a;
            int i14 = readByte & 255;
            if ((readByte & 128) != 0) {
                i11 += (readByte & Byte.MAX_VALUE) << i13;
                i13 += 7;
            } else {
                return i11 + (i14 << i13);
            }
        }
    }
}
