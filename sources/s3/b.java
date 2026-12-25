package s3;

import d8.l;
import java.util.Arrays;
import org.maplibre.android.log.Logger;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8491a;

    /* renamed from: b, reason: collision with root package name */
    public long[] f8492b;

    /* renamed from: c, reason: collision with root package name */
    public int f8493c;

    public b(int i10) {
        this.f8491a = 1;
        this.f8492b = new long[i10];
    }

    public void a(long j7) {
        switch (this.f8491a) {
            case 0:
                if (!c(j7)) {
                    int i10 = this.f8493c;
                    long[] jArr = this.f8492b;
                    if (i10 >= jArr.length) {
                        jArr = Arrays.copyOf(jArr, Math.max(i10 + 1, jArr.length * 2));
                        j.e("copyOf(...)", jArr);
                        this.f8492b = jArr;
                    }
                    jArr[i10] = j7;
                    if (i10 >= this.f8493c) {
                        this.f8493c = i10 + 1;
                        return;
                    }
                    return;
                }
                return;
            default:
                int i11 = this.f8493c;
                long[] jArr2 = this.f8492b;
                if (i11 == jArr2.length) {
                    long[] copyOf = Arrays.copyOf(jArr2, i11 * 2);
                    j.e("copyOf(...)", copyOf);
                    this.f8492b = copyOf;
                }
                long[] jArr3 = this.f8492b;
                int i12 = this.f8493c;
                this.f8493c = i12 + 1;
                jArr3[i12] = j7;
                return;
        }
    }

    public boolean b(long j7) {
        int e = e(j7);
        long[] jArr = this.f8492b;
        if (jArr[e] == j7) {
            return false;
        }
        jArr[e] = j7;
        int i10 = this.f8493c + 1;
        this.f8493c = i10;
        if (i10 * 2 > jArr.length) {
            long[] jArr2 = new long[jArr.length * 2];
            l.d0(jArr2, -1L);
            this.f8492b = jArr2;
            for (long j9 : jArr) {
                if (j9 != -1) {
                    this.f8492b[e(j9)] = j9;
                }
            }
        }
        return true;
    }

    public boolean c(long j7) {
        int i10 = this.f8493c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f8492b[i11] == j7) {
                return true;
            }
        }
        return false;
    }

    public void d(long j7) {
        int i10 = this.f8493c;
        int i11 = 0;
        while (i11 < i10) {
            if (j7 == this.f8492b[i11]) {
                int i12 = this.f8493c - 1;
                while (i11 < i12) {
                    long[] jArr = this.f8492b;
                    int i13 = i11 + 1;
                    jArr[i11] = jArr[i13];
                    i11 = i13;
                }
                this.f8493c--;
                return;
            }
            i11++;
        }
    }

    public int e(long j7) {
        int i10;
        int length = this.f8492b.length - 1;
        int i11 = (int) (((-7046029254386353131L) * j7) >>> 40);
        while (true) {
            i10 = i11 & length;
            long j9 = this.f8492b[i10];
            if (j9 == -1 || j9 == j7) {
                break;
            }
            i11 = i10 + 1;
        }
        return i10;
    }

    public b(int i10, byte b10) {
        this.f8491a = i10;
        switch (i10) {
            case Logger.VERBOSE /* 2 */:
                long[] jArr = new long[1024];
                l.d0(jArr, -1L);
                this.f8492b = jArr;
                return;
            default:
                return;
        }
    }
}
