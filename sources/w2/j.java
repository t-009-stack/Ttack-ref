package w2;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import s.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j implements Iterable, t8.a {
    public static final j T = new j(0, 0, 0, null);
    public final long P;
    public final long Q;
    public final long R;
    public final long[] S;

    public j(long j7, long j9, long j10, long[] jArr) {
        this.P = j7;
        this.Q = j9;
        this.R = j10;
        this.S = jArr;
    }

    public final j a(j jVar) {
        long[] jArr;
        j jVar2 = this;
        j jVar3 = T;
        if (jVar == jVar3) {
            return jVar2;
        }
        if (jVar2 == jVar3) {
            return jVar3;
        }
        long j7 = jVar.R;
        long j9 = jVar.R;
        long[] jArr2 = jVar.S;
        long j10 = jVar.Q;
        long j11 = jVar.P;
        long j12 = jVar2.R;
        if (j7 == j12 && jArr2 == (jArr = jVar2.S)) {
            return new j(jVar2.P & (~j11), jVar2.Q & (~j10), j12, jArr);
        }
        if (jArr2 != null) {
            for (long j13 : jArr2) {
                jVar2 = jVar2.b(j13);
            }
        }
        if (j10 != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if (((1 << i10) & j10) != 0) {
                    jVar2 = jVar2.b(i10 + j9);
                }
            }
        }
        if (j11 != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                if (((1 << i11) & j11) != 0) {
                    jVar2 = jVar2.b(i11 + j9 + 64);
                }
            }
        }
        return jVar2;
    }

    public final j b(long j7) {
        long[] jArr;
        int c10;
        long[] jArr2;
        long j9 = j7 - this.R;
        long j10 = 0;
        if (s8.j.h(j9, j10) >= 0 && s8.j.h(j9, 64) < 0) {
            long j11 = 1 << ((int) j9);
            long j12 = this.Q;
            if ((j12 & j11) != 0) {
                return new j(this.P, j12 & (~j11), this.R, this.S);
            }
        } else if (s8.j.h(j9, 64) >= 0 && s8.j.h(j9, 128) < 0) {
            long j13 = 1 << (((int) j9) - 64);
            long j14 = this.P;
            if ((j14 & j13) != 0) {
                return new j(j14 & (~j13), this.Q, this.R, this.S);
            }
        } else if (s8.j.h(j9, j10) < 0 && (jArr = this.S) != null && (c10 = q.c(jArr, j7)) >= 0) {
            int length = jArr.length;
            int i10 = length - 1;
            if (i10 == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i10];
                if (c10 > 0) {
                    d8.l.U(jArr, jArr3, 0, 0, c10);
                }
                if (c10 < i10) {
                    d8.l.U(jArr, jArr3, c10, c10 + 1, length);
                }
                jArr2 = jArr3;
            }
            return new j(this.P, this.Q, this.R, jArr2);
        }
        return this;
    }

    public final boolean c(long j7) {
        long[] jArr;
        long j9 = j7 - this.R;
        long j10 = 0;
        if (s8.j.h(j9, j10) >= 0 && s8.j.h(j9, 64) < 0) {
            if (((1 << ((int) j9)) & this.Q) == 0) {
                return false;
            }
            return true;
        }
        if (s8.j.h(j9, 64) >= 0 && s8.j.h(j9, 128) < 0) {
            if (((1 << (((int) j9) - 64)) & this.P) == 0) {
                return false;
            }
            return true;
        }
        if (s8.j.h(j9, j10) > 0 || (jArr = this.S) == null || q.c(jArr, j7) < 0) {
            return false;
        }
        return true;
    }

    public final j d(j jVar) {
        j jVar2;
        long[] jArr;
        j jVar3 = this;
        j jVar4 = T;
        if (jVar == jVar4) {
            return jVar3;
        }
        if (jVar3 == jVar4) {
            return jVar;
        }
        long j7 = jVar.R;
        long j9 = jVar.R;
        long[] jArr2 = jVar.S;
        long j10 = jVar.Q;
        long j11 = jVar.P;
        long j12 = jVar3.R;
        long j13 = jVar3.Q;
        long j14 = jVar3.P;
        if (j7 == j12 && jArr2 == (jArr = jVar3.S)) {
            return new j(j14 | j11, j13 | j10, j12, jArr);
        }
        int i10 = 0;
        long[] jArr3 = jVar3.S;
        if (jArr3 == null) {
            if (jArr3 != null) {
                jVar2 = jVar;
                for (long j15 : jArr3) {
                    jVar2 = jVar2.e(j15);
                }
            } else {
                jVar2 = jVar;
            }
            long j16 = jVar3.R;
            if (j13 != 0) {
                for (int i11 = 0; i11 < 64; i11++) {
                    if (((1 << i11) & j13) != 0) {
                        jVar2 = jVar2.e(i11 + j16);
                    }
                }
            }
            if (j14 != 0) {
                while (i10 < 64) {
                    if (((1 << i10) & j14) != 0) {
                        jVar2 = jVar2.e(i10 + j16 + 64);
                    }
                    i10++;
                }
            }
            return jVar2;
        }
        if (jArr2 != null) {
            for (long j17 : jArr2) {
                jVar3 = jVar3.e(j17);
            }
        }
        if (j10 != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if (((1 << i12) & j10) != 0) {
                    jVar3 = jVar3.e(i12 + j9);
                }
            }
        }
        if (j11 != 0) {
            while (i10 < 64) {
                if (((1 << i10) & j11) != 0) {
                    jVar3 = jVar3.e(i10 + j9 + 64);
                }
                i10++;
            }
        }
        return jVar3;
    }

    public final j e(long j7) {
        long j9;
        long j10;
        long[] jArr;
        long[] jArr2;
        long j11 = this.R;
        long j12 = j7 - j11;
        long j13 = 0;
        int h6 = s8.j.h(j12, j13);
        long j14 = this.Q;
        if (h6 >= 0 && s8.j.h(j12, 64) < 0) {
            long j15 = 1 << ((int) j12);
            if ((j14 & j15) == 0) {
                return new j(this.P, j14 | j15, this.R, this.S);
            }
        } else {
            long j16 = 64;
            int h10 = s8.j.h(j12, j16);
            long j17 = this.P;
            if (h10 >= 0 && s8.j.h(j12, 128) < 0) {
                long j18 = 1 << (((int) j12) - 64);
                if ((j17 & j18) == 0) {
                    return new j(j17 | j18, this.Q, this.R, this.S);
                }
            } else {
                long j19 = 128;
                int h11 = s8.j.h(j12, j19);
                long[] jArr3 = this.S;
                if (h11 >= 0) {
                    if (!c(j7)) {
                        long j20 = 1;
                        long j21 = ((j7 + j20) / j16) * j16;
                        if (s8.j.h(j21, j13) < 0) {
                            j21 = (Long.MAX_VALUE - j19) + j20;
                        }
                        long j22 = j11;
                        long j23 = j17;
                        r0 r0Var = null;
                        while (true) {
                            if (s8.j.h(j22, j21) < 0) {
                                if (j14 != 0) {
                                    if (r0Var == null) {
                                        r0Var = new r0(jArr3);
                                    }
                                    for (int i10 = 0; i10 < 64; i10++) {
                                        if ((j14 & (1 << i10)) != 0) {
                                            ((y0.z) r0Var.Q).a(i10 + j22);
                                        }
                                    }
                                }
                                if (j23 == 0) {
                                    j9 = j21;
                                    j10 = 0;
                                    break;
                                }
                                j22 += j16;
                                j14 = j23;
                                j23 = 0;
                            } else {
                                j9 = j22;
                                j10 = j14;
                                break;
                            }
                        }
                        if (r0Var != null) {
                            y0.z zVar = (y0.z) r0Var.Q;
                            int i11 = zVar.f9625b;
                            if (i11 == 0) {
                                jArr2 = null;
                            } else {
                                long[] jArr4 = new long[i11];
                                long[] jArr5 = zVar.f9624a;
                                for (int i12 = 0; i12 < i11; i12++) {
                                    jArr4[i12] = jArr5[i12];
                                }
                                jArr2 = jArr4;
                            }
                            if (jArr2 != null) {
                                jArr = jArr2;
                                return new j(j23, j10, j9, jArr).e(j7);
                            }
                        }
                        jArr = jArr3;
                        return new j(j23, j10, j9, jArr).e(j7);
                    }
                } else {
                    if (jArr3 == null) {
                        return new j(this.P, this.Q, this.R, new long[]{j7});
                    }
                    int c10 = q.c(jArr3, j7);
                    if (c10 < 0) {
                        int i13 = -(c10 + 1);
                        int length = jArr3.length;
                        long[] jArr6 = new long[length + 1];
                        d8.l.U(jArr3, jArr6, 0, 0, i13);
                        d8.l.U(jArr3, jArr6, i13 + 1, i13, length);
                        jArr6[i13] = j7;
                        return new j(this.P, this.Q, this.R, jArr6);
                    }
                }
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return f2.b.x(new i(this, null));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(d8.p.T(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append((CharSequence) BuildConfig.FLAVOR);
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = arrayList.get(i11);
            boolean z3 = true;
            i10++;
            if (i10 > 1) {
                sb3.append((CharSequence) ", ");
            }
            if (obj != null) {
                z3 = obj instanceof CharSequence;
            }
            if (z3) {
                sb3.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb3.append(((Character) obj).charValue());
            } else {
                sb3.append((CharSequence) obj.toString());
            }
        }
        sb3.append((CharSequence) BuildConfig.FLAVOR);
        sb2.append(sb3.toString());
        sb2.append(']');
        return sb2.toString();
    }
}
