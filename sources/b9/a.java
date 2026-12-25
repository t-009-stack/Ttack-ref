package b9;

import a9.n;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements Comparable {
    public static final a4.a Q = new a4.a(18);
    public static final long R = g.d(4611686018427387903L);
    public static final long S = g.d(-4611686018427387903L);
    public static final long T = 9223372036854759646L;
    public final long P;

    public static final long a(long j7, long j9) {
        long j10 = 1000000;
        long j11 = j9 / j10;
        long a10 = g.a(j7, j11);
        if (-4611686018426L <= a10 && a10 < 4611686018427L) {
            long j12 = ((a10 * j10) + (j9 - (j11 * j10))) << 1;
            int i10 = b.f1058a;
            return j12;
        }
        return g.d(a10);
    }

    public static final void b(StringBuilder sb2, int i10, int i11, int i12, String str, boolean z3) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String k02 = n.k0(i12, String.valueOf(i11));
            int i13 = -1;
            int length = k02.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (k02.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (!z3 && i15 < 3) {
                sb2.append((CharSequence) k02, 0, i15);
            } else {
                sb2.append((CharSequence) k02, 0, ((i13 + 3) / 3) * 3);
            }
        }
        sb2.append(str);
    }

    public static final int c(long j7) {
        long j9;
        if (d(j7)) {
            return 0;
        }
        if ((((int) j7) & 1) == 1) {
            j9 = ((j7 >> 1) % 1000) * 1000000;
        } else {
            j9 = (j7 >> 1) % 1000000000;
        }
        return (int) j9;
    }

    public static final boolean d(long j7) {
        if (j7 != R && j7 != S) {
            return false;
        }
        return true;
    }

    public static final long e(long j7, long j9) {
        int i10 = ((int) j7) & 1;
        if (i10 == (((int) j9) & 1)) {
            if (i10 == 0) {
                long j10 = (j7 >> 1) + (j9 >> 1);
                if (-4611686018426999999L <= j10 && j10 < 4611686018427000000L) {
                    long j11 = j10 << 1;
                    int i11 = b.f1058a;
                    return j11;
                }
                return g.d(j10 / 1000000);
            }
            long a10 = g.a(j7 >> 1, j9 >> 1);
            if (a10 != 9223372036854759646L) {
                if (a10 != 4611686018427387903L && a10 != -4611686018427387903L) {
                    if (-4611686018426L <= a10 && a10 < 4611686018427L) {
                        long j12 = (a10 * 1000000) << 1;
                        int i12 = b.f1058a;
                        return j12;
                    }
                    return g.d(f2.e.m(a10, -4611686018427387903L, 4611686018427387903L));
                }
                return g.d(a10);
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (i10 == 1) {
            return a(j7 >> 1, j9 >> 1);
        }
        return a(j9 >> 1, j7 >> 1);
    }

    public static final long f(long j7, c cVar) {
        c cVar2;
        s8.j.f("unit", cVar);
        if (j7 == R) {
            return Long.MAX_VALUE;
        }
        if (j7 == S) {
            return Long.MIN_VALUE;
        }
        long j9 = j7 >> 1;
        if ((((int) j7) & 1) == 0) {
            cVar2 = c.Q;
        } else {
            cVar2 = c.R;
        }
        return g.b(j9, cVar2, cVar);
    }

    public static final long g(long j7) {
        long j9 = ((-(j7 >> 1)) << 1) + (((int) j7) & 1);
        int i10 = b.f1058a;
        return j9;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j7 = ((a) obj).P;
        long j9 = this.P;
        long j10 = j9 ^ j7;
        if (j10 >= 0 && (((int) j10) & 1) != 0) {
            int i10 = (((int) j9) & 1) - (((int) j7) & 1);
            if (j9 < 0) {
                return -i10;
            }
            return i10;
        }
        return s8.j.h(j9, j7);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (this.P != ((a) obj).P) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.P);
    }

    public final String toString() {
        boolean z3;
        int f10;
        long j7;
        int f11;
        int f12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        long j9 = this.P;
        if (j9 == 0) {
            return "0s";
        }
        if (j9 == R) {
            return "Infinity";
        }
        if (j9 == S) {
            return "-Infinity";
        }
        int i10 = 0;
        if (j9 < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        StringBuilder sb2 = new StringBuilder();
        if (z3) {
            sb2.append('-');
        }
        if (j9 < 0) {
            j9 = g(j9);
        }
        long f13 = f(j9, c.V);
        if (d(j9)) {
            f10 = 0;
        } else {
            f10 = (int) (f(j9, c.U) % 24);
        }
        if (d(j9)) {
            j7 = 0;
            f11 = 0;
        } else {
            j7 = 0;
            f11 = (int) (f(j9, c.T) % 60);
        }
        if (d(j9)) {
            f12 = 0;
        } else {
            f12 = (int) (f(j9, c.S) % 60);
        }
        int c10 = c(j9);
        if (f13 != j7) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (f10 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (f11 != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (f12 == 0 && c10 == 0) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z10) {
            sb2.append(f13);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(f10);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(f11);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (f12 == 0 && !z10 && !z11 && !z12) {
                if (c10 >= 1000000) {
                    b(sb2, c10 / 1000000, c10 % 1000000, 6, "ms", false);
                } else if (c10 >= 1000) {
                    b(sb2, c10 / 1000, c10 % 1000, 3, "us", false);
                } else {
                    sb2.append(c10);
                    sb2.append("ns");
                }
            } else {
                b(sb2, f12, c10, 9, "s", false);
            }
            i10 = i13;
        }
        if (z3 && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }
}
