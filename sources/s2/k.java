package s2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f8485a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f8486b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f8487c;

    public k(int i10, long[] jArr, Object[] objArr) {
        this.f8485a = i10;
        this.f8486b = jArr;
        this.f8487c = objArr;
    }

    public final int a(long j7) {
        int i10 = this.f8485a - 1;
        if (i10 != -1) {
            long[] jArr = this.f8486b;
            int i11 = 0;
            if (i10 != 0) {
                while (i11 <= i10) {
                    int i12 = (i11 + i10) >>> 1;
                    long j9 = jArr[i12] - j7;
                    if (j9 < 0) {
                        i11 = i12 + 1;
                    } else if (j9 > 0) {
                        i10 = i12 - 1;
                    } else {
                        return i12;
                    }
                }
                return -(i11 + 1);
            }
            long j10 = jArr[0];
            if (j10 == j7) {
                return 0;
            }
            if (j10 > j7) {
                return -2;
            }
        }
        return -1;
    }

    public final k b(long j7, Object obj) {
        long[] jArr;
        int i10;
        Object[] objArr = this.f8487c;
        int i11 = 0;
        int i12 = 0;
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                i12++;
            }
        }
        int i13 = i12 + 1;
        long[] jArr2 = new long[i13];
        Object[] objArr2 = new Object[i13];
        if (i13 > 1) {
            int i14 = 0;
            while (true) {
                jArr = this.f8486b;
                i10 = this.f8485a;
                if (i11 >= i13 || i14 >= i10) {
                    break;
                }
                long j9 = jArr[i14];
                Object obj3 = objArr[i14];
                if (j9 > j7) {
                    jArr2[i11] = j7;
                    objArr2[i11] = obj;
                    i11++;
                    break;
                }
                if (obj3 != null) {
                    jArr2[i11] = j9;
                    objArr2[i11] = obj3;
                    i11++;
                }
                i14++;
            }
            if (i14 == i10) {
                jArr2[i12] = j7;
                objArr2[i12] = obj;
            } else {
                while (i11 < i13) {
                    long j10 = jArr[i14];
                    Object obj4 = objArr[i14];
                    if (obj4 != null) {
                        jArr2[i11] = j10;
                        objArr2[i11] = obj4;
                        i11++;
                    }
                    i14++;
                }
            }
        } else {
            jArr2[0] = j7;
            objArr2[0] = obj;
        }
        return new k(i13, jArr2, objArr2);
    }
}
