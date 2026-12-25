package d8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class l extends u8.b {
    public static List M(Object[] objArr) {
        s8.j.f("<this>", objArr);
        List asList = Arrays.asList(objArr);
        s8.j.e("asList(...)", asList);
        return asList;
    }

    public static boolean N(int i10, int[] iArr) {
        int length = iArr.length;
        int i11 = 0;
        while (true) {
            if (i11 < length) {
                if (i10 == iArr[i11]) {
                    break;
                }
                i11++;
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 < 0) {
            return false;
        }
        return true;
    }

    public static boolean O(byte[] bArr, byte b10) {
        int length = bArr.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                if (b10 == bArr[i10]) {
                    break;
                }
                i10++;
            } else {
                i10 = -1;
                break;
            }
        }
        if (i10 < 0) {
            return false;
        }
        return true;
    }

    public static boolean P(char[] cArr, char c10) {
        s8.j.f("<this>", cArr);
        int length = cArr.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                if (c10 == cArr[i10]) {
                    break;
                }
                i10++;
            } else {
                i10 = -1;
                break;
            }
        }
        if (i10 < 0) {
            return false;
        }
        return true;
    }

    public static boolean Q(Object[] objArr, Object obj) {
        s8.j.f("<this>", objArr);
        if (j0(objArr, obj) >= 0) {
            return true;
        }
        return false;
    }

    public static void R(int i10, int i11, int i12, byte[] bArr, byte[] bArr2) {
        s8.j.f("<this>", bArr);
        s8.j.f("destination", bArr2);
        System.arraycopy(bArr, i11, bArr2, i10, i12 - i11);
    }

    public static void S(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        s8.j.f("<this>", iArr);
        s8.j.f("destination", iArr2);
        System.arraycopy(iArr, i11, iArr2, i10, i12 - i11);
    }

    public static void T(char[] cArr, char[] cArr2, int i10, int i11, int i12) {
        s8.j.f("<this>", cArr);
        System.arraycopy(cArr, i11, cArr2, i10, i12 - i11);
    }

    public static void U(long[] jArr, long[] jArr2, int i10, int i11, int i12) {
        s8.j.f("<this>", jArr);
        s8.j.f("destination", jArr2);
        System.arraycopy(jArr, i11, jArr2, i10, i12 - i11);
    }

    public static void V(Object[] objArr, Object[] objArr2, int i10, int i11, int i12) {
        s8.j.f("<this>", objArr);
        s8.j.f("destination", objArr2);
        System.arraycopy(objArr, i11, objArr2, i10, i12 - i11);
    }

    public static /* synthetic */ void W(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = iArr.length;
        }
        S(i10, 0, i11, iArr, iArr2);
    }

    public static /* synthetic */ void X(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = bArr.length;
        }
        R(i10, i11, i12, bArr, bArr2);
    }

    public static /* synthetic */ void Y(Object[] objArr, Object[] objArr2, int i10, int i11, int i12) {
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        V(objArr, objArr2, 0, i10, i11);
    }

    public static byte[] Z(byte[] bArr, int i10, int i11) {
        s8.j.f("<this>", bArr);
        u8.b.d(i11, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        s8.j.e("copyOfRange(...)", copyOfRange);
        return copyOfRange;
    }

    public static Object[] a0(Object[] objArr, int i10, int i11) {
        s8.j.f("<this>", objArr);
        u8.b.d(i11, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i10, i11);
        s8.j.e("copyOfRange(...)", copyOfRange);
        return copyOfRange;
    }

    public static void b0(Object[] objArr, int i10, int i11) {
        s8.j.f("<this>", objArr);
        Arrays.fill(objArr, i10, i11, (Object) null);
    }

    public static void c0(int i10, int[] iArr) {
        int length = iArr.length;
        s8.j.f("<this>", iArr);
        Arrays.fill(iArr, 0, length, i10);
    }

    public static void d0(long[] jArr, long j7) {
        int length = jArr.length;
        s8.j.f("<this>", jArr);
        Arrays.fill(jArr, 0, length, j7);
    }

    public static /* synthetic */ void e0(Object[] objArr) {
        b0(objArr, 0, objArr.length);
    }

    public static ArrayList f0(Object[] objArr) {
        s8.j.f("<this>", objArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Float g0(float[] fArr) {
        s8.j.f("<this>", fArr);
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[0]);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [x8.d, x8.b] */
    public static x8.d h0(int[] iArr) {
        return new x8.b(0, iArr.length - 1, 1);
    }

    public static int i0(long[] jArr) {
        s8.j.f("<this>", jArr);
        return jArr.length - 1;
    }

    public static int j0(Object[] objArr, Object obj) {
        s8.j.f("<this>", objArr);
        int i10 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i10 < length) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i10 < length2) {
            if (obj.equals(objArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static Float k0(float[] fArr) {
        s8.j.f("<this>", fArr);
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[fArr.length - 1]);
    }

    public static byte[] l0(byte[] bArr, byte[] bArr2) {
        s8.j.f("<this>", bArr);
        s8.j.f("elements", bArr2);
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] copyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, copyOf, length, length2);
        s8.j.c(copyOf);
        return copyOf;
    }

    public static char m0(char[] cArr) {
        s8.j.f("<this>", cArr);
        int length = cArr.length;
        if (length != 0) {
            if (length == 1) {
                return cArr[0];
            }
            throw new IllegalArgumentException("Array has more than one element.");
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static void n0(Object[] objArr, Comparator comparator) {
        s8.j.f("<this>", objArr);
        s8.j.f("comparator", comparator);
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    public static void o0(Object[] objArr, Comparator comparator, int i10, int i11) {
        s8.j.f("<this>", objArr);
        s8.j.f("comparator", comparator);
        Arrays.sort(objArr, i10, i11, comparator);
    }

    public static List p0(Object[] objArr) {
        s8.j.f("<this>", objArr);
        int length = objArr.length;
        if (length != 0) {
            if (length != 1) {
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                s8.j.e("copyOf(...)", copyOf);
                return M(copyOf);
            }
            return z.c.J(objArr[0]);
        }
        return v.P;
    }

    public static Set q0(Object[] objArr) {
        s8.j.f("<this>", objArr);
        int length = objArr.length;
        if (length != 0) {
            if (length != 1) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(c0.G(objArr.length));
                for (Object obj : objArr) {
                    linkedHashSet.add(obj);
                }
                return linkedHashSet;
            }
            return h0.E(objArr[0]);
        }
        return x.P;
    }
}
