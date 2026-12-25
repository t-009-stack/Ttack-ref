package l2;

import k2.j2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 extends f2.c {

    /* renamed from: i, reason: collision with root package name */
    public int f6142i;

    /* renamed from: k, reason: collision with root package name */
    public int f6144k;

    /* renamed from: m, reason: collision with root package name */
    public int f6146m;

    /* renamed from: h, reason: collision with root package name */
    public j0[] f6141h = new j0[16];

    /* renamed from: j, reason: collision with root package name */
    public int[] f6143j = new int[16];

    /* renamed from: l, reason: collision with root package name */
    public Object[] f6145l = new Object[16];

    public final void V() {
        this.f6142i = 0;
        this.f6144k = 0;
        d8.l.b0(this.f6145l, 0, this.f6146m);
        this.f6146m = 0;
    }

    public final void W(k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var) {
        if (Y()) {
            dc.a aVar = new dc.a(this);
            l0 l0Var = (l0) aVar.e;
            while (true) {
                j0 j0Var = l0Var.f6141h[aVar.f2998b];
                k2.a b10 = j0Var.b(aVar);
                k2.c cVar2 = cVar;
                j2 j2Var2 = j2Var;
                s2.j jVar2 = jVar;
                k0 k0Var2 = k0Var;
                try {
                    j0Var.a(aVar, cVar2, j2Var2, jVar2, k0Var2);
                    int i10 = aVar.f2998b;
                    int i11 = l0Var.f6142i;
                    if (i10 < i11) {
                        j0 j0Var2 = l0Var.f6141h[i10];
                        aVar.f2999c += j0Var2.f6137a;
                        aVar.f3000d += j0Var2.f6138b;
                        int i12 = i10 + 1;
                        aVar.f2998b = i12;
                        if (i12 >= i11) {
                            break;
                        }
                        cVar = cVar2;
                        j2Var = j2Var2;
                        jVar = jVar2;
                        k0Var = k0Var2;
                    } else {
                        break;
                    }
                } finally {
                }
            }
        }
        V();
    }

    public final boolean X() {
        if (this.f6142i == 0) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        if (this.f6142i != 0) {
            return true;
        }
        return false;
    }

    public final void Z(j0 j0Var) {
        int i10;
        int i11;
        int i12 = this.f6142i;
        j0[] j0VarArr = this.f6141h;
        int i13 = 1024;
        if (i12 == j0VarArr.length) {
            if (i12 > 1024) {
                i11 = 1024;
            } else {
                i11 = i12;
            }
            j0[] j0VarArr2 = new j0[i11 + i12];
            System.arraycopy(j0VarArr, 0, j0VarArr2, 0, i12);
            this.f6141h = j0VarArr2;
        }
        int i14 = this.f6144k;
        int i15 = j0Var.f6137a;
        int i16 = j0Var.f6138b;
        int i17 = i14 + i15;
        int[] iArr = this.f6143j;
        int length = iArr.length;
        if (i17 > length) {
            if (length > 1024) {
                i10 = 1024;
            } else {
                i10 = length;
            }
            int i18 = i10 + length;
            if (i18 >= i17) {
                i17 = i18;
            }
            int[] iArr2 = new int[i17];
            d8.l.S(0, 0, length, iArr, iArr2);
            this.f6143j = iArr2;
        }
        int i19 = this.f6146m + i16;
        Object[] objArr = this.f6145l;
        int length2 = objArr.length;
        if (i19 > length2) {
            if (length2 <= 1024) {
                i13 = length2;
            }
            int i20 = i13 + length2;
            if (i20 >= i19) {
                i19 = i20;
            }
            Object[] objArr2 = new Object[i19];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f6145l = objArr2;
        }
        j0[] j0VarArr3 = this.f6141h;
        int i21 = this.f6142i;
        this.f6142i = i21 + 1;
        j0VarArr3[i21] = j0Var;
        this.f6144k += j0Var.f6137a;
        this.f6146m += i16;
    }
}
