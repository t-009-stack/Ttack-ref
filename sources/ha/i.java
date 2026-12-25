package ha;

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class i implements Serializable, Comparable {
    public static final i S = new i(new byte[0]);
    public final byte[] P;
    public transient int Q;
    public transient String R;

    public i(byte[] bArr) {
        s8.j.f("data", bArr);
        this.P = bArr;
    }

    public int a() {
        return this.P.length;
    }

    public String b() {
        byte[] bArr = this.P;
        char[] cArr = new char[bArr.length * 2];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            char[] cArr2 = ia.b.f4890a;
            cArr[i10] = cArr2[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    public byte[] c() {
        return this.P;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i iVar = (i) obj;
        s8.j.f("other", iVar);
        int a10 = a();
        int a11 = iVar.a();
        int min = Math.min(a10, a11);
        for (int i10 = 0; i10 < min; i10++) {
            int d10 = d(i10) & 255;
            int d11 = iVar.d(i10) & 255;
            if (d10 != d11) {
                if (d10 < d11) {
                    return -1;
                }
                return 1;
            }
        }
        if (a10 == a11) {
            return 0;
        }
        if (a10 < a11) {
            return -1;
        }
        return 1;
    }

    public byte d(int i10) {
        return this.P[i10];
    }

    public boolean e(i iVar, int i10) {
        s8.j.f("other", iVar);
        return iVar.f(this.P, 0, 0, i10);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof i) {
                i iVar = (i) obj;
                int a10 = iVar.a();
                byte[] bArr = this.P;
                if (a10 == bArr.length && iVar.f(bArr, 0, 0, bArr.length)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public boolean f(byte[] bArr, int i10, int i11, int i12) {
        s8.j.f("other", bArr);
        if (i10 >= 0) {
            byte[] bArr2 = this.P;
            if (i10 <= bArr2.length - i12 && i11 >= 0 && i11 <= bArr.length - i12 && f2.g.j(i10, i11, i12, bArr2, bArr)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public i g() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.P;
            if (i10 < bArr.length) {
                byte b10 = bArr[i10];
                if (b10 >= 65 && b10 <= 90) {
                    byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                    s8.j.e("copyOf(this, size)", copyOf);
                    copyOf[i10] = (byte) (b10 + 32);
                    for (int i11 = i10 + 1; i11 < copyOf.length; i11++) {
                        byte b11 = copyOf[i11];
                        if (b11 >= 65 && b11 <= 90) {
                            copyOf[i11] = (byte) (b11 + 32);
                        }
                    }
                    return new i(copyOf);
                }
                i10++;
            } else {
                return this;
            }
        }
    }

    public final String h() {
        String str = this.R;
        if (str == null) {
            byte[] c10 = c();
            s8.j.f("<this>", c10);
            String str2 = new String(c10, a9.b.f263a);
            this.R = str2;
            return str2;
        }
        return str;
    }

    public int hashCode() {
        int i10 = this.Q;
        if (i10 != 0) {
            return i10;
        }
        int hashCode = Arrays.hashCode(this.P);
        this.Q = hashCode;
        return hashCode;
    }

    public void i(f fVar, int i10) {
        fVar.u(i10, this.P);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x00f6, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0130, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0134, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x00d6, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0173, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x017a, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x016c, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x01aa, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x01ad, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01b0, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0140, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x01b3, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0096, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c4, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0085, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00fe, code lost:
    
        if (r6 == 64) goto L180;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.i.toString():java.lang.String");
    }
}
