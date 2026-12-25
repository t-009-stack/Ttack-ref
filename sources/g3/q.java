package g3;

import b1.z;
import f3.y;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q extends c {

    /* renamed from: r, reason: collision with root package name */
    public static final z f3853r = new z(8);

    /* renamed from: d, reason: collision with root package name */
    public final s f3854d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f3855f;

    /* renamed from: g, reason: collision with root package name */
    public final r f3856g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f3857h;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f3858i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f3859j;

    /* renamed from: k, reason: collision with root package name */
    public final i f3860k;

    /* renamed from: l, reason: collision with root package name */
    public final p f3861l;

    /* renamed from: m, reason: collision with root package name */
    public final m f3862m;

    /* renamed from: n, reason: collision with root package name */
    public final i f3863n;

    /* renamed from: o, reason: collision with root package name */
    public final p f3864o;

    /* renamed from: p, reason: collision with root package name */
    public final m f3865p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f3866q;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q(java.lang.String r16, float[] r17, g3.s r18, final g3.r r19, int r20) {
        /*
            r15 = this;
            r9 = r19
            double r0 = r9.f3867a
            r2 = -4609434218613702656(0xc008000000000000, double:-3.0)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Lc
            r4 = 1
            goto Ld
        Lc:
            r4 = 0
        Ld:
            double r5 = r9.f3872g
            double r7 = r9.f3871f
            r10 = -4611686018427387904(0xc000000000000000, double:-2.0)
            r12 = 0
            if (r4 == 0) goto L1e
            g3.o r4 = new g3.o
            r14 = 4
            r4.<init>()
            goto L3e
        L1e:
            int r4 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r4 != 0) goto L29
            g3.o r4 = new g3.o
            r14 = 5
            r4.<init>()
            goto L3e
        L29:
            int r4 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r4 != 0) goto L38
            int r4 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r4 != 0) goto L38
            g3.o r4 = new g3.o
            r14 = 6
            r4.<init>()
            goto L3e
        L38:
            g3.o r4 = new g3.o
            r14 = 7
            r4.<init>()
        L3e:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L4a
            g3.o r0 = new g3.o
            r1 = 0
            r0.<init>()
        L48:
            r6 = r0
            goto L6b
        L4a:
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r0 != 0) goto L55
            g3.o r0 = new g3.o
            r1 = 1
            r0.<init>()
            goto L48
        L55:
            int r0 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r0 != 0) goto L64
            int r0 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r0 != 0) goto L64
            g3.o r0 = new g3.o
            r1 = 2
            r0.<init>()
            goto L48
        L64:
            g3.o r0 = new g3.o
            r1 = 3
            r0.<init>()
            goto L48
        L6b:
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r5 = r4
            r4 = 0
            r0 = r15
            r1 = r16
            r2 = r17
            r3 = r18
            r10 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.q.<init>(java.lang.String, float[], g3.s, g3.r, int):void");
    }

    @Override // g3.c
    public final float a(int i10) {
        return this.f3855f;
    }

    @Override // g3.c
    public final float b(int i10) {
        return this.e;
    }

    @Override // g3.c
    public final boolean c() {
        return this.f3866q;
    }

    @Override // g3.c
    public final long d(float f10, float f11, float f12) {
        double d10 = f10;
        m mVar = this.f3865p;
        float c10 = (float) mVar.c(d10);
        float c11 = (float) mVar.c(f11);
        float c12 = (float) mVar.c(f12);
        float[] fArr = this.f3858i;
        if (fArr.length < 9) {
            return 0L;
        }
        float f13 = (fArr[6] * c12) + (fArr[3] * c11) + (fArr[0] * c10);
        float f14 = (fArr[7] * c12) + (fArr[4] * c11) + (fArr[1] * c10);
        return (Float.floatToRawIntBits(f13) << 32) | (4294967295L & Float.floatToRawIntBits(f14));
    }

    @Override // g3.c
    public final float e(float f10, float f11, float f12) {
        double d10 = f10;
        m mVar = this.f3865p;
        float c10 = (float) mVar.c(d10);
        float c11 = (float) mVar.c(f11);
        float c12 = (float) mVar.c(f12);
        float[] fArr = this.f3858i;
        return (fArr[8] * c12) + (fArr[5] * c11) + (fArr[2] * c10);
    }

    @Override // g3.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        q qVar = (q) obj;
        r rVar = qVar.f3856g;
        if (Float.compare(qVar.e, this.e) != 0 || Float.compare(qVar.f3855f, this.f3855f) != 0 || !s8.j.b(this.f3854d, qVar.f3854d) || !Arrays.equals(this.f3857h, qVar.f3857h)) {
            return false;
        }
        r rVar2 = this.f3856g;
        if (rVar2 != null) {
            return s8.j.b(rVar2, rVar);
        }
        if (rVar == null) {
            return true;
        }
        if (!s8.j.b(this.f3860k, qVar.f3860k)) {
            return false;
        }
        return s8.j.b(this.f3863n, qVar.f3863n);
    }

    @Override // g3.c
    public final long f(float f10, float f11, float f12, float f13, c cVar) {
        float[] fArr = this.f3859j;
        float f14 = (fArr[6] * f12) + (fArr[3] * f11) + (fArr[0] * f10);
        float f15 = (fArr[7] * f12) + (fArr[4] * f11) + (fArr[1] * f10);
        float f16 = (fArr[8] * f12) + (fArr[5] * f11) + (fArr[2] * f10);
        m mVar = this.f3862m;
        return y.b((float) mVar.c(f14), (float) mVar.c(f15), (float) mVar.c(f16), f13, cVar);
    }

    @Override // g3.c
    public final int hashCode() {
        int floatToIntBits;
        int floatToIntBits2;
        int hashCode = (Arrays.hashCode(this.f3857h) + ((this.f3854d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f10 = this.e;
        int i10 = 0;
        if (f10 == 0.0f) {
            floatToIntBits = 0;
        } else {
            floatToIntBits = Float.floatToIntBits(f10);
        }
        int i11 = (hashCode + floatToIntBits) * 31;
        float f11 = this.f3855f;
        if (f11 == 0.0f) {
            floatToIntBits2 = 0;
        } else {
            floatToIntBits2 = Float.floatToIntBits(f11);
        }
        int i12 = (i11 + floatToIntBits2) * 31;
        r rVar = this.f3856g;
        if (rVar != null) {
            i10 = rVar.hashCode();
        }
        int i13 = i12 + i10;
        if (rVar == null) {
            return this.f3863n.hashCode() + ((this.f3860k.hashCode() + (i13 * 31)) * 31);
        }
        return i13;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x01e2, code lost:
    
        if ((((r25 - r12) * r3) - ((r1 - r15) * r11)) >= 0.0f) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r41v1 */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q(java.lang.String r33, float[] r34, g3.s r35, float[] r36, g3.i r37, g3.i r38, float r39, float r40, g3.r r41, int r42) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.q.<init>(java.lang.String, float[], g3.s, float[], g3.i, g3.i, float, float, g3.r, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q(java.lang.String r18, float[] r19, g3.s r20, final double r21, float r23, float r24, int r25) {
        /*
            r17 = this;
            r1 = r21
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            b1.z r3 = g3.q.f3853r
            if (r0 != 0) goto Lc
            r11 = r3
            goto L13
        Lc:
            g3.n r4 = new g3.n
            r5 = 0
            r4.<init>()
            r11 = r4
        L13:
            if (r0 != 0) goto L17
        L15:
            r12 = r3
            goto L1e
        L17:
            g3.n r3 = new g3.n
            r0 = 1
            r3.<init>()
            goto L15
        L1e:
            g3.r r15 = new g3.r
            r7 = 0
            r9 = 0
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r5 = 0
            r0 = r15
            r0.<init>(r1, r3, r5, r7, r9)
            r10 = 0
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r13 = r23
            r14 = r24
            r16 = r25
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.q.<init>(java.lang.String, float[], g3.s, double, float, float, int):void");
    }
}
