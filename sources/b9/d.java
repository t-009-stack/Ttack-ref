package b9;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements Comparable, Serializable {
    public static final d R = new d(-31557014167219200L, 0);
    public static final d S = new d(31556889864403199L, 999999999);
    public final long P;
    public final int Q;

    public d(long j7, int i10) {
        this.P = j7;
        this.Q = i10;
        if (-31557014167219200L <= j7 && j7 < 31556889864403200L) {
        } else {
            throw new IllegalArgumentException("Instant exceeds minimum or maximum instant");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d dVar = (d) obj;
        s8.j.f("other", dVar);
        int h6 = s8.j.h(this.P, dVar.P);
        if (h6 != 0) {
            return h6;
        }
        return s8.j.g(this.Q, dVar.Q);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.P != dVar.P || this.Q != dVar.Q) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.Q * 51) + Long.hashCode(this.P);
    }

    public final String toString() {
        long j7;
        int[] iArr;
        StringBuilder sb2 = new StringBuilder();
        long j9 = this.P;
        long j10 = j9 / 86400;
        long j11 = 0;
        if ((j9 ^ 86400) < 0 && j10 * 86400 != j9) {
            j10--;
        }
        long j12 = j9 % 86400;
        int i10 = (int) (j12 + (86400 & (((j12 ^ 86400) & ((-j12) | j12)) >> 63)));
        long j13 = (j10 + 719528) - 60;
        if (j13 < 0) {
            long j14 = 146097;
            long j15 = ((j13 + 1) / j14) - 1;
            j7 = 0;
            j11 = 400 * j15;
            j13 += (-j15) * j14;
        } else {
            j7 = 0;
        }
        long j16 = 400;
        long j17 = ((j16 * j13) + 591) / 146097;
        long j18 = 365;
        long j19 = 4;
        long j20 = 100;
        long j21 = j13 - ((j17 / j16) + (((j17 / j19) + (j18 * j17)) - (j17 / j20)));
        if (j21 < j7) {
            j17--;
            j21 = j13 - ((j17 / j16) + (((j17 / j19) + (j18 * j17)) - (j17 / j20)));
        }
        int i11 = (int) j21;
        int i12 = ((i11 * 5) + 2) / 153;
        int i13 = ((i12 + 2) % 12) + 1;
        int i14 = (i11 - (((i12 * 306) + 5) / 10)) + 1;
        int i15 = (int) (j17 + j11 + (i12 / 10));
        int i16 = i10 / 3600;
        int i17 = i10 - (i16 * 3600);
        int i18 = i17 / 60;
        int i19 = i17 - (i18 * 60);
        int i20 = 0;
        if (Math.abs(i15) < 1000) {
            StringBuilder sb3 = new StringBuilder();
            if (i15 >= 0) {
                sb3.append(i15 + 10000);
                s8.j.e("deleteCharAt(...)", sb3.deleteCharAt(0));
            } else {
                sb3.append(i15 - 10000);
                s8.j.e("deleteCharAt(...)", sb3.deleteCharAt(1));
            }
            sb2.append((CharSequence) sb3);
        } else {
            if (i15 >= 10000) {
                sb2.append('+');
            }
            sb2.append(i15);
        }
        sb2.append('-');
        g.e(sb2, sb2, i13);
        sb2.append('-');
        g.e(sb2, sb2, i14);
        sb2.append('T');
        g.e(sb2, sb2, i16);
        sb2.append(':');
        g.e(sb2, sb2, i18);
        sb2.append(':');
        g.e(sb2, sb2, i19);
        int i21 = this.Q;
        if (i21 != 0) {
            sb2.append('.');
            while (true) {
                int i22 = i20 + 1;
                iArr = g.f1059a;
                if (i21 % iArr[i22] != 0) {
                    break;
                }
                i20 = i22;
            }
            int i23 = i20 - (i20 % 3);
            String valueOf = String.valueOf((i21 / iArr[i23]) + iArr[9 - i23]);
            s8.j.d("null cannot be cast to non-null type java.lang.String", valueOf);
            String substring = valueOf.substring(1);
            s8.j.e("substring(...)", substring);
            sb2.append(substring);
        }
        sb2.append('Z');
        return sb2.toString();
    }
}
