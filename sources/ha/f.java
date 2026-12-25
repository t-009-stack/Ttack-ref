package ha;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.u0;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements h, g, Cloneable, ByteChannel {
    public p P;
    public long Q;

    public final void A(long j7) {
        if (j7 == 0) {
            z(48);
            return;
        }
        long j9 = (j7 >>> 1) | j7;
        long j10 = j9 | (j9 >>> 2);
        long j11 = j10 | (j10 >>> 4);
        long j12 = j11 | (j11 >>> 8);
        long j13 = j12 | (j12 >>> 16);
        long j14 = j13 | (j13 >>> 32);
        long j15 = j14 - ((j14 >>> 1) & 6148914691236517205L);
        long j16 = ((j15 >>> 2) & 3689348814741910323L) + (j15 & 3689348814741910323L);
        long j17 = ((j16 >>> 4) + j16) & 1085102592571150095L;
        long j18 = j17 + (j17 >>> 8);
        long j19 = j18 + (j18 >>> 16);
        int i10 = (int) ((((j19 & 63) + ((j19 >>> 32) & 63)) + 3) / 4);
        p p5 = p(i10);
        byte[] bArr = p5.f4514a;
        int i11 = p5.f4516c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = ia.a.f4889a[(int) (15 & j7)];
            j7 >>>= 4;
        }
        p5.f4516c += i10;
        this.Q += i10;
    }

    @Override // ha.h
    public final void B(long j7) {
        if (this.Q >= j7) {
        } else {
            throw new EOFException();
        }
    }

    public final void C(int i10) {
        p p5 = p(4);
        byte[] bArr = p5.f4514a;
        int i11 = p5.f4516c;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        p5.f4516c = i11 + 4;
        this.Q += 4;
    }

    @Override // ha.g
    public final /* bridge */ /* synthetic */ g D(String str) {
        I(str);
        return this;
    }

    public final void E(int i10) {
        p p5 = p(2);
        byte[] bArr = p5.f4514a;
        int i11 = p5.f4516c;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
        p5.f4516c = i11 + 2;
        this.Q += 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2 A[EDGE_INSN: B:40:0x00a2->B:37:0x00a2 BREAK  A[LOOP:0: B:4:0x000c->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Type inference failed for: r15v3, types: [ha.f, java.lang.Object] */
    @Override // ha.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long F() {
        /*
            r15 = this;
            long r0 = r15.Q
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La9
            r0 = 0
            r1 = r0
            r6 = r1
            r4 = r2
        Lc:
            ha.p r7 = r15.P
            s8.j.c(r7)
            byte[] r8 = r7.f4514a
            int r9 = r7.f4515b
            int r10 = r7.f4516c
        L17:
            if (r9 >= r10) goto L8e
            r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L26
            r12 = 57
            if (r11 > r12) goto L26
            int r12 = r11 + (-48)
            goto L3b
        L26:
            r12 = 97
            if (r11 < r12) goto L31
            r12 = 102(0x66, float:1.43E-43)
            if (r11 > r12) goto L31
            int r12 = r11 + (-87)
            goto L3b
        L31:
            r12 = 65
            if (r11 < r12) goto L66
            r12 = 70
            if (r11 > r12) goto L66
            int r12 = r11 + (-55)
        L3b:
            r13 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r13 = r13 & r4
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 != 0) goto L4b
            r11 = 4
            long r4 = r4 << r11
            long r11 = (long) r12
            long r4 = r4 | r11
            int r9 = r9 + 1
            int r1 = r1 + 1
            goto L17
        L4b:
            ha.f r15 = new ha.f
            r15.<init>()
            r15.A(r4)
            r15.z(r11)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r15 = r15.n()
            java.lang.String r1 = "Number too large: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        L66:
            r6 = 1
            if (r1 == 0) goto L6a
            goto L8e
        L6a:
            java.lang.NumberFormatException r15 = new java.lang.NumberFormatException
            int r1 = r11 >> 4
            r1 = r1 & 15
            char[] r2 = ia.b.f4890a
            char r1 = r2[r1]
            r3 = r11 & 15
            char r2 = r2[r3]
            r3 = 2
            char[] r3 = new char[r3]
            r3[r0] = r1
            r3[r6] = r2
            java.lang.String r0 = new java.lang.String
            r0.<init>(r3)
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r1.concat(r0)
            r15.<init>(r0)
            throw r15
        L8e:
            if (r9 != r10) goto L9a
            ha.p r8 = r7.a()
            r15.P = r8
            ha.q.a(r7)
            goto L9c
        L9a:
            r7.f4515b = r9
        L9c:
            if (r6 != 0) goto La2
            ha.p r7 = r15.P
            if (r7 != 0) goto Lc
        La2:
            long r2 = r15.Q
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.Q = r2
            return r4
        La9:
            java.io.EOFException r15 = new java.io.EOFException
            r15.<init>()
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.f.F():long");
    }

    public final void G(int i10, int i11, String str) {
        char charAt;
        char c10;
        s8.j.f("string", str);
        if (i10 >= 0) {
            if (i11 >= i10) {
                if (i11 <= str.length()) {
                    while (i10 < i11) {
                        char charAt2 = str.charAt(i10);
                        if (charAt2 < 128) {
                            p p5 = p(1);
                            byte[] bArr = p5.f4514a;
                            int i12 = p5.f4516c - i10;
                            int min = Math.min(i11, 8192 - i12);
                            int i13 = i10 + 1;
                            bArr[i10 + i12] = (byte) charAt2;
                            while (true) {
                                i10 = i13;
                                if (i10 >= min || (charAt = str.charAt(i10)) >= 128) {
                                    break;
                                }
                                i13 = i10 + 1;
                                bArr[i10 + i12] = (byte) charAt;
                            }
                            int i14 = p5.f4516c;
                            int i15 = (i12 + i10) - i14;
                            p5.f4516c = i14 + i15;
                            this.Q += i15;
                        } else {
                            if (charAt2 < 2048) {
                                p p8 = p(2);
                                byte[] bArr2 = p8.f4514a;
                                int i16 = p8.f4516c;
                                bArr2[i16] = (byte) ((charAt2 >> 6) | 192);
                                bArr2[i16 + 1] = (byte) ((charAt2 & '?') | 128);
                                p8.f4516c = i16 + 2;
                                this.Q += 2;
                            } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                                int i17 = i10 + 1;
                                if (i17 < i11) {
                                    c10 = str.charAt(i17);
                                } else {
                                    c10 = 0;
                                }
                                if (charAt2 <= 56319 && 56320 <= c10 && c10 < 57344) {
                                    int i18 = (((charAt2 & 1023) << 10) | (c10 & 1023)) + 65536;
                                    p p10 = p(4);
                                    byte[] bArr3 = p10.f4514a;
                                    int i19 = p10.f4516c;
                                    bArr3[i19] = (byte) ((i18 >> 18) | 240);
                                    bArr3[i19 + 1] = (byte) (((i18 >> 12) & 63) | 128);
                                    bArr3[i19 + 2] = (byte) (((i18 >> 6) & 63) | 128);
                                    bArr3[i19 + 3] = (byte) ((i18 & 63) | 128);
                                    p10.f4516c = i19 + 4;
                                    this.Q += 4;
                                    i10 += 2;
                                } else {
                                    z(63);
                                    i10 = i17;
                                }
                            } else {
                                p p11 = p(3);
                                byte[] bArr4 = p11.f4514a;
                                int i20 = p11.f4516c;
                                bArr4[i20] = (byte) ((charAt2 >> '\f') | 224);
                                bArr4[i20 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                                bArr4[i20 + 2] = (byte) ((charAt2 & '?') | 128);
                                p11.f4516c = i20 + 3;
                                this.Q += 3;
                            }
                            i10++;
                        }
                    }
                    return;
                }
                StringBuilder l10 = e2.a.l(i11, "endIndex > string.length: ", " > ");
                l10.append(str.length());
                throw new IllegalArgumentException(l10.toString().toString());
            }
            throw new IllegalArgumentException(e2.a.g(i11, i10, "endIndex < beginIndex: ", " < ").toString());
        }
        throw new IllegalArgumentException(y.c(i10, "beginIndex < 0: ").toString());
    }

    @Override // ha.h
    public final InputStream H() {
        return new u0(this, 1);
    }

    public final void I(String str) {
        s8.j.f("string", str);
        G(0, str.length(), str);
    }

    public final void J(int i10) {
        String str;
        if (i10 < 128) {
            z(i10);
            return;
        }
        if (i10 < 2048) {
            p p5 = p(2);
            byte[] bArr = p5.f4514a;
            int i11 = p5.f4516c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            p5.f4516c = i11 + 2;
            this.Q += 2;
            return;
        }
        if (55296 <= i10 && i10 < 57344) {
            z(63);
            return;
        }
        if (i10 < 65536) {
            p p8 = p(3);
            byte[] bArr2 = p8.f4514a;
            int i12 = p8.f4516c;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            p8.f4516c = i12 + 3;
            this.Q += 3;
            return;
        }
        if (i10 <= 1114111) {
            p p10 = p(4);
            byte[] bArr3 = p10.f4514a;
            int i13 = p10.f4516c;
            bArr3[i13] = (byte) ((i10 >> 18) | 240);
            bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
            bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
            bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
            p10.f4516c = i13 + 4;
            this.Q += 4;
            return;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected code point: 0x");
        if (i10 != 0) {
            char[] cArr = ia.b.f4890a;
            int i14 = 0;
            char[] cArr2 = {cArr[(i10 >> 28) & 15], cArr[(i10 >> 24) & 15], cArr[(i10 >> 20) & 15], cArr[(i10 >> 16) & 15], cArr[(i10 >> 12) & 15], cArr[(i10 >> 8) & 15], cArr[(i10 >> 4) & 15], cArr[i10 & 15]};
            while (i14 < 8 && cArr2[i14] == '0') {
                i14++;
            }
            if (i14 >= 0) {
                if (i14 <= 8) {
                    str = new String(cArr2, i14, 8 - i14);
                } else {
                    throw new IllegalArgumentException(e2.a.h(i14, "startIndex: ", " > endIndex: 8"));
                }
            } else {
                throw new IndexOutOfBoundsException(e2.a.h(i14, "startIndex: ", ", endIndex: 8, size: 8"));
            }
        } else {
            str = "0";
        }
        sb2.append(str);
        throw new IllegalArgumentException(sb2.toString());
    }

    public final void c(f fVar, long j7, long j9) {
        s8.j.f("out", fVar);
        long j10 = j7;
        f2.g.o(this.Q, j10, j9);
        if (j9 != 0) {
            fVar.Q += j9;
            p pVar = this.P;
            while (true) {
                s8.j.c(pVar);
                long j11 = pVar.f4516c - pVar.f4515b;
                if (j10 < j11) {
                    break;
                }
                j10 -= j11;
                pVar = pVar.f4518f;
            }
            long j12 = j9;
            while (j12 > 0) {
                s8.j.c(pVar);
                p c10 = pVar.c();
                int i10 = c10.f4515b + ((int) j10);
                c10.f4515b = i10;
                c10.f4516c = Math.min(i10 + ((int) j12), c10.f4516c);
                p pVar2 = fVar.P;
                if (pVar2 == null) {
                    c10.f4519g = c10;
                    c10.f4518f = c10;
                    fVar.P = c10;
                } else {
                    p pVar3 = pVar2.f4519g;
                    s8.j.c(pVar3);
                    pVar3.b(c10);
                }
                j12 -= c10.f4516c - c10.f4515b;
                pVar = pVar.f4518f;
                j10 = 0;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ha.f, java.lang.Object] */
    public final Object clone() {
        ?? obj = new Object();
        if (this.Q == 0) {
            return obj;
        }
        p pVar = this.P;
        s8.j.c(pVar);
        p c10 = pVar.c();
        obj.P = c10;
        c10.f4519g = c10;
        c10.f4518f = c10;
        for (p pVar2 = pVar.f4518f; pVar2 != pVar; pVar2 = pVar2.f4518f) {
            p pVar3 = c10.f4519g;
            s8.j.c(pVar3);
            s8.j.c(pVar2);
            pVar3.b(pVar2.c());
        }
        obj.Q = this.Q;
        return obj;
    }

    @Override // ha.u
    public final w d() {
        return w.f4524d;
    }

    public final boolean e() {
        if (this.Q == 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        long j7 = this.Q;
        f fVar = (f) obj;
        if (j7 != fVar.Q) {
            return false;
        }
        if (j7 == 0) {
            return true;
        }
        p pVar = this.P;
        s8.j.c(pVar);
        p pVar2 = fVar.P;
        s8.j.c(pVar2);
        int i10 = pVar.f4515b;
        int i11 = pVar2.f4515b;
        long j9 = 0;
        while (j9 < this.Q) {
            long min = Math.min(pVar.f4516c - i10, pVar2.f4516c - i11);
            long j10 = 0;
            while (j10 < min) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (pVar.f4514a[i10] != pVar2.f4514a[i11]) {
                    return false;
                }
                j10++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == pVar.f4516c) {
                pVar = pVar.f4518f;
                s8.j.c(pVar);
                i10 = pVar.f4515b;
            }
            if (i11 == pVar2.f4516c) {
                pVar2 = pVar2.f4518f;
                s8.j.c(pVar2);
                i11 = pVar2.f4515b;
            }
            j9 += min;
        }
        return true;
    }

    public final byte g(long j7) {
        f2.g.o(this.Q, j7, 1L);
        p pVar = this.P;
        if (pVar != null) {
            long j9 = this.Q;
            if (j9 - j7 < j7) {
                while (j9 > j7) {
                    pVar = pVar.f4519g;
                    s8.j.c(pVar);
                    j9 -= pVar.f4516c - pVar.f4515b;
                }
                return pVar.f4514a[(int) ((pVar.f4515b + j7) - j9)];
            }
            long j10 = 0;
            while (true) {
                int i10 = pVar.f4516c;
                int i11 = pVar.f4515b;
                long j11 = (i10 - i11) + j10;
                if (j11 <= j7) {
                    pVar = pVar.f4518f;
                    s8.j.c(pVar);
                    j10 = j11;
                } else {
                    return pVar.f4514a[(int) ((i11 + j7) - j10)];
                }
            }
        } else {
            s8.j.c(null);
            throw null;
        }
    }

    @Override // ha.g
    public final /* bridge */ /* synthetic */ g h(long j7) {
        A(j7);
        return this;
    }

    public final int hashCode() {
        p pVar = this.P;
        if (pVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = pVar.f4516c;
            for (int i12 = pVar.f4515b; i12 < i11; i12++) {
                i10 = (i10 * 31) + pVar.f4514a[i12];
            }
            pVar = pVar.f4518f;
            s8.j.c(pVar);
        } while (pVar != this.P);
        return i10;
    }

    @Override // ha.h
    public final i i(long j7) {
        if (j7 >= 0 && j7 <= 2147483647L) {
            if (this.Q >= j7) {
                if (j7 >= 4096) {
                    i o10 = o((int) j7);
                    skip(j7);
                    return o10;
                }
                return new i(l(j7));
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j7).toString());
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final long j(byte b10, long j7, long j9) {
        p pVar;
        long j10 = 0;
        if (0 <= j7 && j7 <= j9) {
            long j11 = this.Q;
            if (j9 > j11) {
                j9 = j11;
            }
            if (j7 != j9 && (pVar = this.P) != null) {
                if (j11 - j7 < j7) {
                    while (j11 > j7) {
                        pVar = pVar.f4519g;
                        s8.j.c(pVar);
                        j11 -= pVar.f4516c - pVar.f4515b;
                    }
                    while (j11 < j9) {
                        byte[] bArr = pVar.f4514a;
                        int min = (int) Math.min(pVar.f4516c, (pVar.f4515b + j9) - j11);
                        for (int i10 = (int) ((pVar.f4515b + j7) - j11); i10 < min; i10++) {
                            if (bArr[i10] == b10) {
                                return (i10 - pVar.f4515b) + j11;
                            }
                        }
                        j11 += pVar.f4516c - pVar.f4515b;
                        pVar = pVar.f4518f;
                        s8.j.c(pVar);
                        j7 = j11;
                    }
                    return -1L;
                }
                while (true) {
                    long j12 = (pVar.f4516c - pVar.f4515b) + j10;
                    if (j12 > j7) {
                        break;
                    }
                    pVar = pVar.f4518f;
                    s8.j.c(pVar);
                    j10 = j12;
                }
                while (j10 < j9) {
                    byte[] bArr2 = pVar.f4514a;
                    int min2 = (int) Math.min(pVar.f4516c, (pVar.f4515b + j9) - j10);
                    for (int i11 = (int) ((pVar.f4515b + j7) - j10); i11 < min2; i11++) {
                        if (bArr2[i11] == b10) {
                            return (i11 - pVar.f4515b) + j10;
                        }
                    }
                    j10 += pVar.f4516c - pVar.f4515b;
                    pVar = pVar.f4518f;
                    s8.j.c(pVar);
                    j7 = j10;
                }
                return -1L;
            }
            return -1L;
        }
        throw new IllegalArgumentException(("size=" + this.Q + " fromIndex=" + j7 + " toIndex=" + j9).toString());
    }

    public final byte[] l(long j7) {
        if (j7 >= 0 && j7 <= 2147483647L) {
            if (this.Q >= j7) {
                int i10 = (int) j7;
                byte[] bArr = new byte[i10];
                int i11 = 0;
                while (i11 < i10) {
                    int read = read(bArr, i11, i10 - i11);
                    if (read != -1) {
                        i11 += read;
                    } else {
                        throw new EOFException();
                    }
                }
                return bArr;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j7).toString());
    }

    public final String m(long j7, Charset charset) {
        s8.j.f("charset", charset);
        if (j7 >= 0 && j7 <= 2147483647L) {
            if (this.Q >= j7) {
                if (j7 == 0) {
                    return BuildConfig.FLAVOR;
                }
                p pVar = this.P;
                s8.j.c(pVar);
                int i10 = pVar.f4515b;
                if (i10 + j7 > pVar.f4516c) {
                    return new String(l(j7), charset);
                }
                int i11 = (int) j7;
                String str = new String(pVar.f4514a, i10, i11, charset);
                int i12 = pVar.f4515b + i11;
                pVar.f4515b = i12;
                this.Q -= j7;
                if (i12 == pVar.f4516c) {
                    this.P = pVar.a();
                    q.a(pVar);
                }
                return str;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j7).toString());
    }

    public final String n() {
        return m(this.Q, a9.b.f263a);
    }

    public final i o(int i10) {
        if (i10 == 0) {
            return i.S;
        }
        f2.g.o(this.Q, 0L, i10);
        p pVar = this.P;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            s8.j.c(pVar);
            int i14 = pVar.f4516c;
            int i15 = pVar.f4515b;
            if (i14 != i15) {
                i12 += i14 - i15;
                i13++;
                pVar = pVar.f4518f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i13];
        int[] iArr = new int[i13 * 2];
        p pVar2 = this.P;
        int i16 = 0;
        while (i11 < i10) {
            s8.j.c(pVar2);
            bArr[i16] = pVar2.f4514a;
            i11 += pVar2.f4516c - pVar2.f4515b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = pVar2.f4515b;
            pVar2.f4517d = true;
            i16++;
            pVar2 = pVar2.f4518f;
        }
        return new r(bArr, iArr);
    }

    public final p p(int i10) {
        if (i10 >= 1 && i10 <= 8192) {
            p pVar = this.P;
            if (pVar == null) {
                p b10 = q.b();
                this.P = b10;
                b10.f4519g = b10;
                b10.f4518f = b10;
                return b10;
            }
            p pVar2 = pVar.f4519g;
            s8.j.c(pVar2);
            if (pVar2.f4516c + i10 <= 8192 && pVar2.e) {
                return pVar2;
            }
            p b11 = q.b();
            pVar2.b(b11);
            return b11;
        }
        throw new IllegalArgumentException("unexpected capacity");
    }

    @Override // ha.h
    public final String q() {
        return x(Long.MAX_VALUE);
    }

    @Override // ha.h
    public final byte[] r() {
        return l(this.Q);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        s8.j.f("sink", byteBuffer);
        p pVar = this.P;
        if (pVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), pVar.f4516c - pVar.f4515b);
        byteBuffer.put(pVar.f4514a, pVar.f4515b, min);
        int i10 = pVar.f4515b + min;
        pVar.f4515b = i10;
        this.Q -= min;
        if (i10 == pVar.f4516c) {
            this.P = pVar.a();
            q.a(pVar);
        }
        return min;
    }

    @Override // ha.h
    public final byte readByte() {
        if (this.Q != 0) {
            p pVar = this.P;
            s8.j.c(pVar);
            int i10 = pVar.f4515b;
            int i11 = pVar.f4516c;
            int i12 = i10 + 1;
            byte b10 = pVar.f4514a[i10];
            this.Q--;
            if (i12 == i11) {
                this.P = pVar.a();
                q.a(pVar);
                return b10;
            }
            pVar.f4515b = i12;
            return b10;
        }
        throw new EOFException();
    }

    @Override // ha.h
    public final int readInt() {
        if (this.Q >= 4) {
            p pVar = this.P;
            s8.j.c(pVar);
            int i10 = pVar.f4515b;
            int i11 = pVar.f4516c;
            if (i11 - i10 < 4) {
                return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
            }
            byte[] bArr = pVar.f4514a;
            int i12 = i10 + 3;
            int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
            int i14 = i10 + 4;
            int i15 = (bArr[i12] & 255) | i13;
            this.Q -= 4;
            if (i14 == i11) {
                this.P = pVar.a();
                q.a(pVar);
                return i15;
            }
            pVar.f4515b = i14;
            return i15;
        }
        throw new EOFException();
    }

    @Override // ha.h
    public final short readShort() {
        if (this.Q >= 2) {
            p pVar = this.P;
            s8.j.c(pVar);
            int i10 = pVar.f4515b;
            int i11 = pVar.f4516c;
            if (i11 - i10 < 2) {
                return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
            }
            byte[] bArr = pVar.f4514a;
            int i12 = i10 + 1;
            int i13 = (bArr[i10] & 255) << 8;
            int i14 = i10 + 2;
            int i15 = (bArr[i12] & 255) | i13;
            this.Q -= 2;
            if (i14 == i11) {
                this.P = pVar.a();
                q.a(pVar);
            } else {
                pVar.f4515b = i14;
            }
            return (short) i15;
        }
        throw new EOFException();
    }

    @Override // ha.u
    public final long s(f fVar, long j7) {
        s8.j.f("sink", fVar);
        if (j7 >= 0) {
            long j9 = this.Q;
            if (j9 == 0) {
                return -1L;
            }
            if (j7 > j9) {
                j7 = j9;
            }
            fVar.w(this, j7);
            return j7;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
    }

    @Override // ha.h
    public final void skip(long j7) {
        while (j7 > 0) {
            p pVar = this.P;
            if (pVar != null) {
                int min = (int) Math.min(j7, pVar.f4516c - pVar.f4515b);
                long j9 = min;
                this.Q -= j9;
                j7 -= j9;
                int i10 = pVar.f4515b + min;
                pVar.f4515b = i10;
                if (i10 == pVar.f4516c) {
                    this.P = pVar.a();
                    q.a(pVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // ha.g
    public final /* bridge */ /* synthetic */ g t(i iVar) {
        v(iVar);
        return this;
    }

    public final String toString() {
        long j7 = this.Q;
        if (j7 <= 2147483647L) {
            return o((int) j7).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.Q).toString());
    }

    public final void u(int i10, byte[] bArr) {
        s8.j.f("source", bArr);
        int i11 = 0;
        long j7 = i10;
        f2.g.o(bArr.length, 0, j7);
        while (i11 < i10) {
            p p5 = p(1);
            int min = Math.min(i10 - i11, 8192 - p5.f4516c);
            int i12 = i11 + min;
            d8.l.R(p5.f4516c, i11, i12, bArr, p5.f4514a);
            p5.f4516c += min;
            i11 = i12;
        }
        this.Q += j7;
    }

    public final void v(i iVar) {
        s8.j.f("byteString", iVar);
        iVar.i(this, iVar.a());
    }

    @Override // ha.s
    public final void w(f fVar, long j7) {
        p pVar;
        p b10;
        int i10;
        s8.j.f("source", fVar);
        if (fVar != this) {
            f2.g.o(fVar.Q, 0L, j7);
            while (j7 > 0) {
                p pVar2 = fVar.P;
                s8.j.c(pVar2);
                int i11 = pVar2.f4516c;
                p pVar3 = fVar.P;
                s8.j.c(pVar3);
                long j9 = i11 - pVar3.f4515b;
                int i12 = 0;
                if (j7 < j9) {
                    p pVar4 = this.P;
                    if (pVar4 != null) {
                        pVar = pVar4.f4519g;
                    } else {
                        pVar = null;
                    }
                    if (pVar != null && pVar.e) {
                        long j10 = pVar.f4516c + j7;
                        if (pVar.f4517d) {
                            i10 = 0;
                        } else {
                            i10 = pVar.f4515b;
                        }
                        if (j10 - i10 <= 8192) {
                            p pVar5 = fVar.P;
                            s8.j.c(pVar5);
                            pVar5.d(pVar, (int) j7);
                            fVar.Q -= j7;
                            this.Q += j7;
                            return;
                        }
                    }
                    p pVar6 = fVar.P;
                    s8.j.c(pVar6);
                    int i13 = (int) j7;
                    if (i13 > 0 && i13 <= pVar6.f4516c - pVar6.f4515b) {
                        if (i13 >= 1024) {
                            b10 = pVar6.c();
                        } else {
                            b10 = q.b();
                            byte[] bArr = pVar6.f4514a;
                            byte[] bArr2 = b10.f4514a;
                            int i14 = pVar6.f4515b;
                            d8.l.X(bArr, 0, i14, bArr2, i14 + i13, 2);
                        }
                        b10.f4516c = b10.f4515b + i13;
                        pVar6.f4515b += i13;
                        p pVar7 = pVar6.f4519g;
                        s8.j.c(pVar7);
                        pVar7.b(b10);
                        fVar.P = b10;
                    } else {
                        throw new IllegalArgumentException("byteCount out of range");
                    }
                }
                p pVar8 = fVar.P;
                s8.j.c(pVar8);
                long j11 = pVar8.f4516c - pVar8.f4515b;
                fVar.P = pVar8.a();
                p pVar9 = this.P;
                if (pVar9 == null) {
                    this.P = pVar8;
                    pVar8.f4519g = pVar8;
                    pVar8.f4518f = pVar8;
                } else {
                    p pVar10 = pVar9.f4519g;
                    s8.j.c(pVar10);
                    pVar10.b(pVar8);
                    p pVar11 = pVar8.f4519g;
                    if (pVar11 != pVar8) {
                        s8.j.c(pVar11);
                        if (pVar11.e) {
                            int i15 = pVar8.f4516c - pVar8.f4515b;
                            p pVar12 = pVar8.f4519g;
                            s8.j.c(pVar12);
                            int i16 = 8192 - pVar12.f4516c;
                            p pVar13 = pVar8.f4519g;
                            s8.j.c(pVar13);
                            if (!pVar13.f4517d) {
                                p pVar14 = pVar8.f4519g;
                                s8.j.c(pVar14);
                                i12 = pVar14.f4515b;
                            }
                            if (i15 <= i16 + i12) {
                                p pVar15 = pVar8.f4519g;
                                s8.j.c(pVar15);
                                pVar8.d(pVar15, i15);
                                pVar8.a();
                                q.a(pVar8);
                            }
                        }
                    } else {
                        throw new IllegalStateException("cannot compact");
                    }
                }
                fVar.Q -= j11;
                this.Q += j11;
                j7 -= j11;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        s8.j.f("source", byteBuffer);
        int remaining = byteBuffer.remaining();
        int i10 = remaining;
        while (i10 > 0) {
            p p5 = p(1);
            int min = Math.min(i10, 8192 - p5.f4516c);
            byteBuffer.get(p5.f4514a, p5.f4516c, min);
            i10 -= min;
            p5.f4516c += min;
        }
        this.Q += remaining;
        return remaining;
    }

    @Override // ha.g
    public final /* bridge */ /* synthetic */ g writeByte(int i10) {
        z(i10);
        return this;
    }

    @Override // ha.g
    public final /* bridge */ /* synthetic */ g writeInt(int i10) {
        C(i10);
        return this;
    }

    @Override // ha.g
    public final /* bridge */ /* synthetic */ g writeShort(int i10) {
        E(i10);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [ha.f, java.lang.Object] */
    @Override // ha.h
    public final String x(long j7) {
        if (j7 >= 0) {
            long j9 = Long.MAX_VALUE;
            if (j7 != Long.MAX_VALUE) {
                j9 = j7 + 1;
            }
            long j10 = j9;
            long j11 = j((byte) 10, 0L, j10);
            if (j11 != -1) {
                return ia.a.a(this, j11);
            }
            if (j10 < this.Q && g(j10 - 1) == 13 && g(j10) == 10) {
                return ia.a.a(this, j10);
            }
            ?? obj = new Object();
            c(obj, 0L, Math.min(32, this.Q));
            throw new EOFException("\\n not found: limit=" + Math.min(this.Q, j7) + " content=" + obj.i(obj.Q).b() + (char) 8230);
        }
        throw new IllegalArgumentException(("limit < 0: " + j7).toString());
    }

    public final void y(u uVar) {
        s8.j.f("source", uVar);
        do {
        } while (uVar.s(this, 8192L) != -1);
    }

    public final void z(int i10) {
        p p5 = p(1);
        byte[] bArr = p5.f4514a;
        int i11 = p5.f4516c;
        p5.f4516c = i11 + 1;
        bArr[i11] = (byte) i10;
        this.Q++;
    }

    @Override // ha.g
    public final g write(byte[] bArr) {
        u(bArr.length, bArr);
        return this;
    }

    public final int read(byte[] bArr, int i10, int i11) {
        f2.g.o(bArr.length, i10, i11);
        p pVar = this.P;
        if (pVar == null) {
            return -1;
        }
        int min = Math.min(i11, pVar.f4516c - pVar.f4515b);
        byte[] bArr2 = pVar.f4514a;
        int i12 = pVar.f4515b;
        d8.l.R(i10, i12, i12 + min, bArr2, bArr);
        int i13 = pVar.f4515b + min;
        pVar.f4515b = i13;
        this.Q -= min;
        if (i13 == pVar.f4516c) {
            this.P = pVar.a();
            q.a(pVar);
        }
        return min;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, ha.s
    public final void close() {
    }

    @Override // ha.g, ha.s, java.io.Flushable
    public final void flush() {
    }
}
