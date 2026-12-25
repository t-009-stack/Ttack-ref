package qa;

import a7.q;
import com.github.luben.zstd.BuildConfig;
import f2.h;
import h3.c;
import ja.d;
import ja.f;
import java.util.Arrays;
import org.maplibre.android.log.Logger;
import pa.b;
import ra.g;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: l, reason: collision with root package name */
    public static final byte[] f7819l = new byte[15];

    /* renamed from: a, reason: collision with root package name */
    public final ma.a f7820a;

    /* renamed from: b, reason: collision with root package name */
    public final b f7821b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f7822c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f7823d;
    public final byte[] e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f7824f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f7825g;

    /* renamed from: h, reason: collision with root package name */
    public long f7826h;

    /* renamed from: i, reason: collision with root package name */
    public long f7827i;

    /* renamed from: j, reason: collision with root package name */
    public int f7828j;

    /* renamed from: k, reason: collision with root package name */
    public int f7829k;

    /* JADX WARN: Type inference failed for: r3v0, types: [ma.a, java.lang.Object] */
    public a() {
        b bVar = new b();
        this.f7822c = new byte[32];
        this.f7823d = new byte[12];
        this.e = new byte[80];
        this.f7824f = new byte[16];
        this.f7828j = 0;
        ?? obj = new Object();
        obj.f6664b = 0;
        obj.f6665c = new int[16];
        obj.f6666d = new int[16];
        obj.e = new byte[64];
        obj.f6667f = false;
        obj.f6663a = 20;
        this.f7820a = obj;
        this.f7821b = bVar;
    }

    public final int a(int i10, byte[] bArr) {
        a aVar;
        int i11;
        if (i10 >= 0) {
            int i12 = this.f7828j;
            b bVar = this.f7821b;
            byte[] bArr2 = f7819l;
            switch (i12) {
                case BuildConfig.VERSION_CODE /* 1 */:
                case Logger.VERBOSE /* 2 */:
                    int i13 = ((int) this.f7826h) & 15;
                    if (i13 != 0) {
                        bVar.d(bArr2, 0, 16 - i13);
                    }
                    this.f7828j = 3;
                    break;
                case Logger.DEBUG /* 3 */:
                case 7:
                    break;
                case Logger.INFO /* 4 */:
                    throw new IllegalStateException("ChaCha20Poly1305 cannot be reused for encryption");
                case 5:
                case 6:
                    int i14 = ((int) this.f7826h) & 15;
                    if (i14 != 0) {
                        bVar.d(bArr2, 0, 16 - i14);
                    }
                    this.f7828j = 7;
                    break;
                default:
                    throw new IllegalStateException();
            }
            byte[] bArr3 = this.f7824f;
            Arrays.fill(bArr3, (byte) 0);
            int i15 = this.f7828j;
            byte[] bArr4 = this.e;
            if (i15 != 3) {
                if (i15 == 7) {
                    int i16 = this.f7829k;
                    if (i16 >= 16) {
                        i11 = i16 - 16;
                        if (i10 <= bArr.length - i11) {
                            if (i11 > 0) {
                                bVar.d(bArr4, 0, i11);
                                g(0, i11, i10, bArr4, bArr);
                            }
                            b(8);
                            if (bArr3.length - 16 >= 0) {
                                if (i11 <= bArr4.length - 16) {
                                    int i17 = 0;
                                    for (int i18 = 0; i18 < 16; i18++) {
                                        i17 |= bArr3[i18] ^ bArr4[i11 + i18];
                                    }
                                    if (i17 == 0) {
                                        aVar = this;
                                    } else {
                                        throw new q("mac check in ChaCha20Poly1305 failed", 2);
                                    }
                                } else {
                                    throw new IndexOutOfBoundsException("'bOff' value invalid for specified length");
                                }
                            } else {
                                throw new IndexOutOfBoundsException("'aOff' value invalid for specified length");
                            }
                        } else {
                            throw new RuntimeException("Output buffer too short");
                        }
                    } else {
                        throw new q("data too short", 2);
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else {
                int i19 = this.f7829k;
                int i20 = i19 + 16;
                if (i10 <= bArr.length - i20) {
                    if (i19 > 0) {
                        aVar = this;
                        aVar.g(0, i19, i10, bArr4, bArr);
                        bVar.d(bArr, i10, aVar.f7829k);
                    } else {
                        aVar = this;
                    }
                    aVar.b(4);
                    System.arraycopy(bArr3, 0, bArr, aVar.f7829k + i10, 16);
                    i11 = i20;
                } else {
                    throw new RuntimeException("Output buffer too short");
                }
            }
            aVar.h(false, true);
            return i11;
        }
        throw new IllegalArgumentException("'outOff' cannot be negative");
    }

    public final void b(int i10) {
        int i11 = ((int) this.f7827i) & 15;
        b bVar = this.f7821b;
        if (i11 != 0) {
            bVar.d(f7819l, 0, 16 - i11);
        }
        byte[] bArr = new byte[16];
        h.e0(this.f7826h, 0, bArr);
        h.e0(this.f7827i, 8, bArr);
        bVar.d(bArr, 0, 16);
        byte[] bArr2 = this.f7824f;
        if (16 <= bArr2.length) {
            if (bVar.f7625o > 0) {
                bVar.c();
            }
            int i12 = bVar.f7627q;
            int i13 = bVar.f7626p;
            int i14 = i12 + (i13 >>> 26);
            int i15 = bVar.f7628r + (i14 >>> 26);
            int i16 = bVar.f7629s + (i15 >>> 26);
            int i17 = i15 & 67108863;
            int i18 = bVar.f7630t + (i16 >>> 26);
            int i19 = i16 & 67108863;
            int i20 = ((i18 >>> 26) * 5) + (i13 & 67108863);
            int i21 = i18 & 67108863;
            int i22 = (i14 & 67108863) + (i20 >>> 26);
            int i23 = i20 & 67108863;
            int i24 = i23 + 5;
            int i25 = (i24 >>> 26) + i22;
            int i26 = (i25 >>> 26) + i17;
            int i27 = (i26 >>> 26) + i19;
            int i28 = 67108863 & i27;
            int i29 = ((i27 >>> 26) + i21) - 67108864;
            int i30 = (i29 >>> 31) - 1;
            int i31 = ~i30;
            bVar.f7626p = (i23 & i31) | (i24 & 67108863 & i30);
            bVar.f7627q = (i22 & i31) | (i25 & 67108863 & i30);
            bVar.f7628r = (i17 & i31) | (i26 & 67108863 & i30);
            bVar.f7629s = (i28 & i30) | (i19 & i31);
            bVar.f7630t = (i21 & i31) | (i29 & i30);
            long j7 = (((r3 << 26) | r10) & 4294967295L) + (bVar.f7620j & 4294967295L);
            h.Z(bArr2, (int) j7, 0);
            long j9 = (((r3 >>> 6) | (r8 << 20)) & 4294967295L) + (bVar.f7621k & 4294967295L) + (j7 >>> 32);
            h.Z(bArr2, (int) j9, 4);
            long j10 = (((r8 >>> 12) | (r6 << 14)) & 4294967295L) + (bVar.f7622l & 4294967295L) + (j9 >>> 32);
            h.Z(bArr2, (int) j10, 8);
            h.Z(bArr2, (int) ((((r5 << 8) | (r6 >>> 18)) & 4294967295L) + (bVar.f7623m & 4294967295L) + (j10 >>> 32)), 12);
            bVar.f7625o = 0;
            bVar.f7630t = 0;
            bVar.f7629s = 0;
            bVar.f7628r = 0;
            bVar.f7627q = 0;
            bVar.f7626p = 0;
            this.f7828j = i10;
            return;
        }
        throw new RuntimeException("Output buffer is too short.");
    }

    public final int c(int i10) {
        int max = Math.max(0, i10) + this.f7829k;
        int i11 = this.f7828j;
        if (i11 != 1 && i11 != 2 && i11 != 3) {
            if (i11 != 5 && i11 != 6 && i11 != 7) {
                throw new IllegalStateException();
            }
            return Math.max(0, max - 16);
        }
        return max + 16;
    }

    public final void d(boolean z3, ja.a aVar) {
        g gVar;
        c cVar;
        byte[] bArr;
        int i10;
        if (aVar instanceof ra.a) {
            ra.a aVar2 = (ra.a) aVar;
            cVar = aVar2.R;
            bArr = f2.g.p(aVar2.Q);
            gVar = new g(cVar, bArr);
            this.f7825g = f2.g.p(aVar2.P);
        } else if (aVar instanceof g) {
            gVar = (g) aVar;
            cVar = gVar.Q;
            bArr = gVar.P;
            this.f7825g = null;
        } else {
            throw new IllegalArgumentException("invalid parameters passed to ChaCha20Poly1305");
        }
        byte[] bArr2 = (byte[]) cVar.Q;
        if (32 == bArr2.length) {
            if (12 == bArr.length) {
                int i11 = this.f7828j;
                byte[] bArr3 = this.f7822c;
                byte[] bArr4 = this.f7823d;
                if (i11 != 0 && z3 && Arrays.equals(bArr4, bArr) && Arrays.equals(bArr3, bArr2)) {
                    throw new IllegalArgumentException("cannot reuse nonce for ChaCha20Poly1305 encryption");
                }
                if (bArr2.length == 32) {
                    System.arraycopy(bArr2, 0, bArr3, 0, 32);
                    System.arraycopy(bArr, 0, bArr4, 0, 12);
                    ma.a aVar3 = this.f7820a;
                    aVar3.getClass();
                    byte[] bArr5 = gVar.P;
                    if (bArr5.length == 12) {
                        byte[] bArr6 = (byte[]) gVar.Q.Q;
                        int[] iArr = aVar3.f6665c;
                        if (bArr6 != null) {
                            if (bArr6.length == 32) {
                                int length = (bArr6.length - 16) / 4;
                                int[] iArr2 = ma.a.f6662j;
                                iArr[0] = iArr2[length];
                                iArr[1] = iArr2[length + 1];
                                iArr[2] = iArr2[length + 2];
                                iArr[3] = iArr2[length + 3];
                                h.c0(4, 8, bArr6, iArr);
                            } else {
                                throw new IllegalArgumentException("ChaCha7539 requires 256 bit key");
                            }
                        }
                        h.c0(13, 3, bArr5, iArr);
                        int length2 = bArr6.length;
                        ((d) f.f5500c.get()).getClass();
                        aVar3.f6664b = 0;
                        aVar3.f6668g = 0;
                        aVar3.f6669h = 0;
                        aVar3.f6670i = 0;
                        aVar3.f6665c[12] = 0;
                        aVar3.a(aVar3.e);
                        aVar3.f6667f = true;
                        if (z3) {
                            i10 = 1;
                        } else {
                            i10 = 5;
                        }
                        this.f7828j = i10;
                        h(true, false);
                        return;
                    }
                    throw new IllegalArgumentException("ChaCha7539 requires exactly 12 bytes of IV");
                }
                throw new IllegalArgumentException("len");
            }
            throw new IllegalArgumentException("Nonce must be 96 bits");
        }
        throw new IllegalArgumentException("Key must be 256 bits");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(int r9, byte[] r10) {
        /*
            r8 = this;
            if (r10 == 0) goto L60
            if (r9 < 0) goto L58
            int r0 = r10.length
            int r0 = r0 - r9
            if (r0 < 0) goto L50
            int r0 = r8.f7828j
            r1 = 1
            r2 = 2
            if (r0 == r1) goto L20
            if (r0 == r2) goto L2b
            r1 = 4
            if (r0 == r1) goto L23
            r1 = 5
            r2 = 6
            if (r0 == r1) goto L20
            if (r0 != r2) goto L1a
            goto L2b
        L1a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L20:
            r8.f7828j = r2
            goto L2b
        L23:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "ChaCha20Poly1305 cannot be reused for encryption"
            r8.<init>(r9)
            throw r8
        L2b:
            if (r9 <= 0) goto L4f
            long r0 = r8.f7826h
            r2 = -9223372036854775808
            long r2 = r2 + r0
            long r4 = (long) r9
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r6 = r6 - r4
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 > 0) goto L47
            long r0 = r0 + r4
            r8.f7826h = r0
            pa.b r8 = r8.f7821b
            r0 = 0
            r8.d(r10, r0, r9)
            return
        L47:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Limit exceeded"
            r8.<init>(r9)
            throw r8
        L4f:
            return
        L50:
            ja.g r8 = new ja.g
            java.lang.String r9 = "Input buffer too short"
            r8.<init>(r9)
            throw r8
        L58:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "'len' cannot be negative"
            r8.<init>(r9)
            throw r8
        L60:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "'in' cannot be null"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: qa.a.e(int, byte[]):void");
    }

    public final int f(byte[] bArr, byte[] bArr2, int i10) {
        byte[] bArr3;
        int i11;
        int i12;
        int i13 = i10;
        if (i13 >= 0) {
            if (bArr.length - i13 >= 0) {
                if (bArr == bArr2) {
                    int max = Math.max(0, i13) + this.f7829k;
                    int i14 = this.f7828j;
                    if (i14 != 1 && i14 != 2 && i14 != 3) {
                        if (i14 != 5 && i14 != 6 && i14 != 7) {
                            throw new IllegalStateException();
                        }
                        max = Math.max(0, max - 16);
                    }
                    int i15 = max - (max % 64);
                    if (i13 > 0 && i15 > 0 && i15 > 0 && i13 > 0) {
                        bArr = new byte[i13];
                        System.arraycopy(bArr2, 0, bArr, 0, i13);
                    }
                }
                int i16 = this.f7828j;
                b bVar = this.f7821b;
                byte[] bArr4 = f7819l;
                switch (i16) {
                    case BuildConfig.VERSION_CODE /* 1 */:
                    case Logger.VERBOSE /* 2 */:
                        int i17 = ((int) this.f7826h) & 15;
                        if (i17 != 0) {
                            bVar.d(bArr4, 0, 16 - i17);
                        }
                        this.f7828j = 3;
                        break;
                    case Logger.DEBUG /* 3 */:
                    case 7:
                        break;
                    case Logger.INFO /* 4 */:
                        throw new IllegalStateException("ChaCha20Poly1305 cannot be reused for encryption");
                    case 5:
                    case 6:
                        int i18 = ((int) this.f7826h) & 15;
                        if (i18 != 0) {
                            bVar.d(bArr4, 0, 16 - i18);
                        }
                        this.f7828j = 7;
                        break;
                    default:
                        throw new IllegalStateException();
                }
                int i19 = this.f7828j;
                byte[] bArr5 = this.e;
                if (i19 != 3) {
                    if (i19 == 7) {
                        int i20 = 0;
                        for (int i21 = 0; i21 < i13; i21++) {
                            int i22 = this.f7829k;
                            bArr5[i22] = bArr[i21];
                            int i23 = i22 + 1;
                            this.f7829k = i23;
                            if (i23 == bArr5.length) {
                                bVar.d(bArr5, 0, 64);
                                g(0, 64, i20, bArr5, bArr2);
                                System.arraycopy(bArr5, 64, bArr5, 0, 16);
                                this.f7829k = 16;
                                i20 += 64;
                            }
                        }
                        return i20;
                    }
                    throw new IllegalStateException();
                }
                if (this.f7829k != 0) {
                    i11 = 0;
                    while (true) {
                        if (i13 > 0) {
                            i13--;
                            int i24 = this.f7829k;
                            int i25 = i11 + 1;
                            bArr5[i24] = bArr[i11];
                            int i26 = i24 + 1;
                            this.f7829k = i26;
                            if (i26 == 64) {
                                g(0, 64, 0, bArr5, bArr2);
                                bArr3 = bArr5;
                                bVar.d(bArr2, 0, 64);
                                this.f7829k = 0;
                                i11 = i25;
                                i12 = 64;
                            } else {
                                i11 = i25;
                            }
                        } else {
                            bArr3 = bArr5;
                            i12 = 0;
                        }
                    }
                } else {
                    bArr3 = bArr5;
                    i11 = 0;
                    i12 = 0;
                }
                while (i13 >= 64) {
                    g(i11, 64, i12, bArr, bArr2);
                    bVar.d(bArr2, i12, 64);
                    i11 += 64;
                    i13 -= 64;
                    i12 += 64;
                }
                byte[] bArr6 = bArr;
                if (i13 > 0) {
                    System.arraycopy(bArr6, i11, bArr3, 0, i13);
                    this.f7829k = i13;
                }
                return i12;
            }
            throw new RuntimeException("Input buffer too short");
        }
        throw new IllegalArgumentException("'len' cannot be negative");
    }

    public final void g(int i10, int i11, int i12, byte[] bArr, byte[] bArr2) {
        if (i12 <= bArr2.length - i11) {
            this.f7820a.b(i10, i11, i12, bArr, bArr2);
            long j7 = this.f7827i;
            long j9 = i11;
            if (Long.MIN_VALUE + j7 <= (-9223371761976868928L) - j9) {
                this.f7827i = j7 + j9;
                return;
            }
            throw new IllegalStateException("Limit exceeded");
        }
        throw new RuntimeException("Output buffer too short");
    }

    public final void h(boolean z3, boolean z10) {
        Arrays.fill(this.e, (byte) 0);
        if (z3) {
            Arrays.fill(this.f7824f, (byte) 0);
        }
        this.f7826h = 0L;
        this.f7827i = 0L;
        this.f7829k = 0;
        switch (this.f7828j) {
            case BuildConfig.VERSION_CODE /* 1 */:
            case 5:
                break;
            case Logger.VERBOSE /* 2 */:
            case Logger.DEBUG /* 3 */:
            case Logger.INFO /* 4 */:
                this.f7828j = 4;
                return;
            case 6:
            case 7:
            case 8:
                this.f7828j = 5;
                break;
            default:
                throw new IllegalStateException();
        }
        if (z10) {
            ma.a aVar = this.f7820a;
            aVar.f6664b = 0;
            aVar.f6668g = 0;
            aVar.f6669h = 0;
            aVar.f6670i = 0;
            aVar.f6665c[12] = 0;
            aVar.a(aVar.e);
        }
        byte[] bArr = new byte[64];
        try {
            this.f7820a.b(0, 64, 0, bArr, bArr);
            this.f7821b.a(new c(bArr, 32));
            Arrays.fill(bArr, (byte) 0);
            byte[] bArr2 = this.f7825g;
            if (bArr2 != null) {
                e(bArr2.length, bArr2);
            }
        } catch (Throwable th) {
            Arrays.fill(bArr, (byte) 0);
            throw th;
        }
    }
}
