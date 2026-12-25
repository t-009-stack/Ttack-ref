package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final u f5011a = new u(4);

    /* renamed from: b, reason: collision with root package name */
    public static final u f5012b = new u(3);

    /* renamed from: c, reason: collision with root package name */
    public static final e f5013c = new e(1);

    /* renamed from: d, reason: collision with root package name */
    public static final e f5014d = new e(0);
    public static final f e = new f(0);

    /* renamed from: f, reason: collision with root package name */
    public static final f f5015f = new f(3);

    /* renamed from: g, reason: collision with root package name */
    public static final f f5016g = new f(2);

    static {
        new f(1);
    }

    public static void a(int i10, int[] iArr, int[] iArr2, boolean z3) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float f10 = (i10 - i12) / 2;
        if (!z3) {
            int length = iArr.length;
            int i14 = 0;
            while (i11 < length) {
                int i15 = iArr[i11];
                iArr2[i14] = Math.round(f10);
                f10 += i15;
                i11++;
                i14++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 < length2) {
                int i16 = iArr[length2];
                iArr2[length2] = Math.round(f10);
                f10 += i16;
            } else {
                return;
            }
        }
    }

    public static void b(int[] iArr, int[] iArr2, boolean z3) {
        int i10 = 0;
        if (!z3) {
            int length = iArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i10 < length) {
                int i13 = iArr[i10];
                iArr2[i11] = i12;
                i12 += i13;
                i10++;
                i11++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 < length2) {
                int i14 = iArr[length2];
                iArr2[length2] = i10;
                i10 += i14;
            } else {
                return;
            }
        }
    }

    public static void c(int i10, int[] iArr, int[] iArr2, boolean z3) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        int i14 = i10 - i12;
        if (!z3) {
            int length = iArr.length;
            int i15 = 0;
            while (i11 < length) {
                int i16 = iArr[i11];
                iArr2[i15] = i14;
                i14 += i16;
                i11++;
                i15++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 < length2) {
                int i17 = iArr[length2];
                iArr2[length2] = i14;
                i14 += i17;
            } else {
                return;
            }
        }
    }

    public static void d(int i10, int[] iArr, int[] iArr2, boolean z3) {
        float length;
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        if (iArr.length == 0) {
            length = 0.0f;
        } else {
            length = (i10 - i12) / iArr.length;
        }
        float f10 = length / 2;
        if (!z3) {
            int length2 = iArr.length;
            int i14 = 0;
            while (i11 < length2) {
                int i15 = iArr[i11];
                iArr2[i14] = Math.round(f10);
                f10 += i15 + length;
                i11++;
                i14++;
            }
            return;
        }
        int length3 = iArr.length;
        while (true) {
            length3--;
            if (-1 < length3) {
                int i16 = iArr[length3];
                iArr2[length3] = Math.round(f10);
                f10 += i16 + length;
            } else {
                return;
            }
        }
    }

    public static void e(int i10, int[] iArr, int[] iArr2, boolean z3) {
        float f10;
        if (iArr.length != 0) {
            int i11 = 0;
            int i12 = 0;
            for (int i13 : iArr) {
                i12 += i13;
            }
            float max = (i10 - i12) / Math.max(iArr.length - 1, 1);
            if (z3 && iArr.length == 1) {
                f10 = max;
            } else {
                f10 = 0.0f;
            }
            if (!z3) {
                int length = iArr.length;
                int i14 = 0;
                while (i11 < length) {
                    int i15 = iArr[i11];
                    iArr2[i14] = Math.round(f10);
                    f10 += i15 + max;
                    i11++;
                    i14++;
                }
                return;
            }
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i16 = iArr[length2];
                iArr2[length2] = Math.round(f10);
                f10 += i16 + max;
            }
        }
    }

    public static void f(int i10, int[] iArr, int[] iArr2, boolean z3) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = (i10 - i12) / (iArr.length + 1);
        if (!z3) {
            int length2 = iArr.length;
            float f10 = length;
            int i14 = 0;
            while (i11 < length2) {
                int i15 = iArr[i11];
                iArr2[i14] = Math.round(f10);
                f10 += i15 + length;
                i11++;
                i14++;
            }
            return;
        }
        float f11 = length;
        for (int length3 = iArr.length - 1; -1 < length3; length3--) {
            int i16 = iArr[length3];
            iArr2[length3] = Math.round(f11);
            f11 += i16 + length;
        }
    }

    public static h g(float f10) {
        return new h(f10, true, new i4.a0(16));
    }
}
