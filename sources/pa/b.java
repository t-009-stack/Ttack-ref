package pa;

import f2.h;
import h3.c;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f7612a;

    /* renamed from: b, reason: collision with root package name */
    public int f7613b;

    /* renamed from: c, reason: collision with root package name */
    public int f7614c;

    /* renamed from: d, reason: collision with root package name */
    public int f7615d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f7616f;

    /* renamed from: g, reason: collision with root package name */
    public int f7617g;

    /* renamed from: h, reason: collision with root package name */
    public int f7618h;

    /* renamed from: i, reason: collision with root package name */
    public int f7619i;

    /* renamed from: j, reason: collision with root package name */
    public int f7620j;

    /* renamed from: k, reason: collision with root package name */
    public int f7621k;

    /* renamed from: l, reason: collision with root package name */
    public int f7622l;

    /* renamed from: m, reason: collision with root package name */
    public int f7623m;

    /* renamed from: n, reason: collision with root package name */
    public final byte[] f7624n = new byte[16];

    /* renamed from: o, reason: collision with root package name */
    public int f7625o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f7626p;

    /* renamed from: q, reason: collision with root package name */
    public int f7627q;

    /* renamed from: r, reason: collision with root package name */
    public int f7628r;

    /* renamed from: s, reason: collision with root package name */
    public int f7629s;

    /* renamed from: t, reason: collision with root package name */
    public int f7630t;

    public static final long b(int i10, int i11) {
        return (i10 & 4294967295L) * i11;
    }

    public final void a(c cVar) {
        byte[] bArr = (byte[]) cVar.Q;
        if (bArr.length == 32) {
            int b02 = h.b0(0, bArr);
            int b03 = h.b0(4, bArr);
            int b04 = h.b0(8, bArr);
            int b05 = h.b0(12, bArr);
            this.f7612a = 67108863 & b02;
            int i10 = ((b02 >>> 26) | (b03 << 6)) & 67108611;
            this.f7613b = i10;
            int i11 = ((b03 >>> 20) | (b04 << 12)) & 67092735;
            this.f7614c = i11;
            int i12 = ((b04 >>> 14) | (b05 << 18)) & 66076671;
            this.f7615d = i12;
            int i13 = (b05 >>> 8) & 1048575;
            this.e = i13;
            this.f7616f = i10 * 5;
            this.f7617g = i11 * 5;
            this.f7618h = i12 * 5;
            this.f7619i = i13 * 5;
            this.f7620j = h.b0(16, bArr);
            this.f7621k = h.b0(20, bArr);
            this.f7622l = h.b0(24, bArr);
            this.f7623m = h.b0(28, bArr);
            this.f7625o = 0;
            this.f7630t = 0;
            this.f7629s = 0;
            this.f7628r = 0;
            this.f7627q = 0;
            this.f7626p = 0;
            return;
        }
        throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
    }

    public final void c() {
        int i10 = this.f7625o;
        byte[] bArr = this.f7624n;
        if (i10 < 16) {
            bArr[i10] = 1;
            for (int i11 = i10 + 1; i11 < 16; i11++) {
                bArr[i11] = 0;
            }
        }
        long b02 = h.b0(0, bArr);
        long j7 = b02 & 4294967295L;
        long b03 = h.b0(4, bArr) & 4294967295L;
        long b04 = h.b0(8, bArr) & 4294967295L;
        long b05 = 4294967295L & h.b0(12, bArr);
        int i12 = (int) (this.f7626p + (b02 & 67108863));
        this.f7626p = i12;
        this.f7627q = (int) (this.f7627q + ((((b03 << 32) | j7) >>> 26) & 67108863));
        this.f7628r = (int) (this.f7628r + ((((b04 << 32) | b03) >>> 20) & 67108863));
        this.f7629s = (int) (this.f7629s + ((((b05 << 32) | b04) >>> 14) & 67108863));
        int i13 = (int) (this.f7630t + (b05 >>> 8));
        this.f7630t = i13;
        if (this.f7625o == 16) {
            this.f7630t = i13 + 16777216;
        }
        long b10 = b(this.f7630t, this.f7616f) + b(this.f7629s, this.f7617g) + b(this.f7628r, this.f7618h) + b(this.f7627q, this.f7619i) + b(i12, this.f7612a);
        long b11 = b(this.f7630t, this.f7617g) + b(this.f7629s, this.f7618h) + b(this.f7628r, this.f7619i) + b(this.f7627q, this.f7612a) + b(this.f7626p, this.f7613b);
        long b12 = b(this.f7630t, this.f7618h) + b(this.f7629s, this.f7619i) + b(this.f7628r, this.f7612a) + b(this.f7627q, this.f7613b) + b(this.f7626p, this.f7614c);
        long b13 = b(this.f7630t, this.f7619i) + b(this.f7629s, this.f7612a) + b(this.f7628r, this.f7613b) + b(this.f7627q, this.f7614c) + b(this.f7626p, this.f7615d);
        long b14 = b(this.f7630t, this.f7612a) + b(this.f7629s, this.f7613b) + b(this.f7628r, this.f7614c) + b(this.f7627q, this.f7615d) + b(this.f7626p, this.e);
        long j9 = b11 + (b10 >>> 26);
        long j10 = b12 + (j9 >>> 26);
        this.f7628r = ((int) j10) & 67108863;
        long j11 = b13 + (j10 >>> 26);
        this.f7629s = ((int) j11) & 67108863;
        long j12 = b14 + (j11 >>> 26);
        this.f7630t = ((int) j12) & 67108863;
        int i14 = (((int) (j12 >>> 26)) * 5) + (((int) b10) & 67108863);
        this.f7627q = (((int) j9) & 67108863) + (i14 >>> 26);
        this.f7626p = i14 & 67108863;
    }

    public final void d(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (i11 > i12) {
            if (this.f7625o == 16) {
                c();
                this.f7625o = 0;
            }
            int min = Math.min(i11 - i12, 16 - this.f7625o);
            System.arraycopy(bArr, i12 + i10, this.f7624n, this.f7625o, min);
            i12 += min;
            this.f7625o += min;
        }
    }
}
