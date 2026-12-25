package la;

import ja.h;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a implements h, wa.a {

    /* renamed from: p, reason: collision with root package name */
    public static final long[] f6265p = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* renamed from: a, reason: collision with root package name */
    public final ja.b f6266a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f6267b;

    /* renamed from: c, reason: collision with root package name */
    public int f6268c;

    /* renamed from: d, reason: collision with root package name */
    public long f6269d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public long f6270f;

    /* renamed from: g, reason: collision with root package name */
    public long f6271g;

    /* renamed from: h, reason: collision with root package name */
    public long f6272h;

    /* renamed from: i, reason: collision with root package name */
    public long f6273i;

    /* renamed from: j, reason: collision with root package name */
    public long f6274j;

    /* renamed from: k, reason: collision with root package name */
    public long f6275k;

    /* renamed from: l, reason: collision with root package name */
    public long f6276l;

    /* renamed from: m, reason: collision with root package name */
    public long f6277m;

    /* renamed from: n, reason: collision with root package name */
    public final long[] f6278n;

    /* renamed from: o, reason: collision with root package name */
    public int f6279o;

    public a() {
        this.f6267b = new byte[8];
        this.f6278n = new long[80];
        this.f6266a = ja.b.P;
        this.f6268c = 0;
        reset();
    }

    public static long h(long j7, long j9, long j10) {
        return ((~j7) & j10) ^ (j9 & j7);
    }

    public static long i(long j7, long j9, long j10) {
        return ((j7 & j10) ^ (j7 & j9)) ^ (j9 & j10);
    }

    public static long j(long j7) {
        return ((j7 >>> 39) | (j7 << 25)) ^ (((j7 << 36) | (j7 >>> 28)) ^ ((j7 << 30) | (j7 >>> 34)));
    }

    public static long k(long j7) {
        return ((j7 >>> 41) | (j7 << 23)) ^ (((j7 << 50) | (j7 >>> 14)) ^ ((j7 << 46) | (j7 >>> 18)));
    }

    @Override // ja.h
    public final void f(byte b10) {
        int i10 = this.f6268c;
        int i11 = i10 + 1;
        this.f6268c = i11;
        byte[] bArr = this.f6267b;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            this.f6278n[this.f6279o] = (f2.h.F(4, bArr) & 4294967295L) | ((f2.h.F(0, bArr) & 4294967295L) << 32);
            int i12 = this.f6279o + 1;
            this.f6279o = i12;
            if (i12 == 16) {
                n();
            }
            this.f6268c = 0;
        }
        this.f6269d++;
    }

    @Override // ja.h
    public final int g() {
        return 128;
    }

    public final void l(a aVar) {
        byte[] bArr = aVar.f6267b;
        System.arraycopy(bArr, 0, this.f6267b, 0, bArr.length);
        this.f6268c = aVar.f6268c;
        this.f6269d = aVar.f6269d;
        this.e = aVar.e;
        this.f6270f = aVar.f6270f;
        this.f6271g = aVar.f6271g;
        this.f6272h = aVar.f6272h;
        this.f6273i = aVar.f6273i;
        this.f6274j = aVar.f6274j;
        this.f6275k = aVar.f6275k;
        this.f6276l = aVar.f6276l;
        this.f6277m = aVar.f6277m;
        long[] jArr = aVar.f6278n;
        System.arraycopy(jArr, 0, this.f6278n, 0, jArr.length);
        this.f6279o = aVar.f6279o;
    }

    public final void m() {
        long j7 = this.f6269d;
        if (j7 > 2305843009213693951L) {
            this.e += j7 >>> 61;
            this.f6269d = j7 & 2305843009213693951L;
        }
        long j9 = this.f6269d << 3;
        long j10 = this.e;
        byte b10 = Byte.MIN_VALUE;
        while (true) {
            f(b10);
            if (this.f6268c == 0) {
                break;
            } else {
                b10 = 0;
            }
        }
        if (this.f6279o > 14) {
            n();
        }
        long[] jArr = this.f6278n;
        jArr[14] = j10;
        jArr[15] = j9;
        n();
    }

    public final void n() {
        long[] jArr;
        long j7 = this.f6269d;
        if (j7 > 2305843009213693951L) {
            this.e += j7 >>> 61;
            this.f6269d = j7 & 2305843009213693951L;
        }
        int i10 = 16;
        while (true) {
            jArr = this.f6278n;
            if (i10 > 79) {
                break;
            }
            long j9 = jArr[i10 - 2];
            long j10 = ((j9 >>> 6) ^ (((j9 << 45) | (j9 >>> 19)) ^ ((j9 << 3) | (j9 >>> 61)))) + jArr[i10 - 7];
            long j11 = jArr[i10 - 15];
            jArr[i10] = j10 + ((((j11 >>> 8) | (j11 << 56)) ^ ((j11 << 63) | (j11 >>> 1))) ^ (j11 >>> 7)) + jArr[i10 - 16];
            i10++;
        }
        long j12 = this.f6270f;
        long j13 = this.f6271g;
        long j14 = this.f6272h;
        long j15 = this.f6273i;
        long j16 = this.f6274j;
        long j17 = this.f6275k;
        long j18 = this.f6276l;
        long j19 = j12;
        long j20 = j15;
        long j21 = j13;
        long j22 = j16;
        long j23 = j14;
        long j24 = j17;
        long j25 = this.f6277m;
        int i11 = 0;
        int i12 = 0;
        while (i11 < 10) {
            long k10 = k(j22);
            long h6 = h(j22, j24, j18);
            long j26 = j22;
            long j27 = j18;
            long j28 = j24;
            long[] jArr2 = f6265p;
            int i13 = i12 + 1;
            long j29 = k10 + h6 + jArr2[i12] + jArr[i12] + j25;
            long j30 = j20 + j29;
            long j31 = j21;
            long j32 = j23;
            long j33 = j(j19) + i(j19, j31, j32) + j29;
            long k11 = k(j30) + h(j30, j26, j28) + jArr2[i13];
            int i14 = i12 + 2;
            long j34 = k11 + jArr[i13] + j27;
            long j35 = j32 + j34;
            long j36 = j19;
            long j37 = j(j33) + i(j33, j36, j31) + j34;
            int i15 = i12 + 3;
            long k12 = k(j35) + h(j35, j30, j26) + jArr2[i14] + jArr[i14] + j28;
            long j38 = j31 + k12;
            long j39 = j(j37) + i(j37, j33, j36) + k12;
            int i16 = i12 + 4;
            long k13 = k(j38) + h(j38, j35, j30) + jArr2[i15] + jArr[i15] + j26;
            long j40 = j36 + k13;
            long j41 = j(j39) + i(j39, j37, j33) + k13;
            int i17 = i12 + 5;
            long k14 = k(j40) + h(j40, j38, j35) + jArr2[i16] + jArr[i16] + j30;
            long j42 = j33 + k14;
            long j43 = j(j41) + i(j41, j39, j37) + k14;
            int i18 = i12 + 6;
            long k15 = k(j42) + h(j42, j40, j38) + jArr2[i17] + jArr[i17] + j35;
            long j44 = j37 + k15;
            long j45 = j(j43) + i(j43, j41, j39) + k15;
            int i19 = i12 + 7;
            long k16 = k(j44) + h(j44, j42, j40) + jArr2[i18] + jArr[i18] + j38;
            long j46 = j39 + k16;
            long j47 = j(j45) + i(j45, j43, j41) + k16;
            i12 += 8;
            long k17 = k(j46) + h(j46, j44, j42) + jArr2[i19] + jArr[i19] + j40;
            long j48 = j41 + k17;
            long j49 = k17 + j(j47) + i(j47, j45, j43);
            i11++;
            j24 = j46;
            j23 = j45;
            j22 = j48;
            j25 = j42;
            j21 = j47;
            j20 = j43;
            j18 = j44;
            j19 = j49;
        }
        this.f6270f += j19;
        this.f6271g += j21;
        this.f6272h += j23;
        this.f6273i += j20;
        this.f6274j += j22;
        this.f6275k += j24;
        this.f6276l += j18;
        this.f6277m += j25;
        this.f6279o = 0;
        for (int i20 = 0; i20 < 16; i20++) {
            jArr[i20] = 0;
        }
    }

    @Override // ja.h
    public void reset() {
        this.f6269d = 0L;
        this.e = 0L;
        int i10 = 0;
        this.f6268c = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f6267b;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.f6279o = 0;
        while (true) {
            long[] jArr = this.f6278n;
            if (i10 != jArr.length) {
                jArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // ja.h
    public final void update(byte[] bArr, int i10, int i11) {
        while (this.f6268c != 0 && i11 > 0) {
            f(bArr[i10]);
            i10++;
            i11--;
        }
        while (true) {
            byte[] bArr2 = this.f6267b;
            if (i11 < bArr2.length) {
                break;
            }
            this.f6278n[this.f6279o] = (f2.h.F(i10 + 4, bArr) & 4294967295L) | ((f2.h.F(i10, bArr) & 4294967295L) << 32);
            int i12 = this.f6279o + 1;
            this.f6279o = i12;
            if (i12 == 16) {
                n();
            }
            i10 += bArr2.length;
            i11 -= bArr2.length;
            this.f6269d += bArr2.length;
        }
        while (i11 > 0) {
            f(bArr[i10]);
            i10++;
            i11--;
        }
    }

    public a(a aVar) {
        this.f6267b = new byte[8];
        this.f6278n = new long[80];
        this.f6266a = aVar.f6266a;
        l(aVar);
    }
}
