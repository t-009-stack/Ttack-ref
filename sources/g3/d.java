package g3;

import b1.z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f3814a;

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f3815b;

    /* renamed from: c, reason: collision with root package name */
    public static final r f3816c;

    /* renamed from: d, reason: collision with root package name */
    public static final r f3817d;
    public static final q e;

    /* renamed from: f, reason: collision with root package name */
    public static final q f3818f;

    /* renamed from: g, reason: collision with root package name */
    public static final q f3819g;

    /* renamed from: h, reason: collision with root package name */
    public static final q f3820h;

    /* renamed from: i, reason: collision with root package name */
    public static final q f3821i;

    /* renamed from: j, reason: collision with root package name */
    public static final q f3822j;

    /* renamed from: k, reason: collision with root package name */
    public static final q f3823k;

    /* renamed from: l, reason: collision with root package name */
    public static final q f3824l;

    /* renamed from: m, reason: collision with root package name */
    public static final q f3825m;

    /* renamed from: n, reason: collision with root package name */
    public static final q f3826n;

    /* renamed from: o, reason: collision with root package name */
    public static final q f3827o;

    /* renamed from: p, reason: collision with root package name */
    public static final q f3828p;

    /* renamed from: q, reason: collision with root package name */
    public static final q f3829q;

    /* renamed from: r, reason: collision with root package name */
    public static final q f3830r;

    /* renamed from: s, reason: collision with root package name */
    public static final k f3831s;

    /* renamed from: t, reason: collision with root package name */
    public static final k f3832t;

    /* renamed from: u, reason: collision with root package name */
    public static final q f3833u;

    /* renamed from: v, reason: collision with root package name */
    public static final q f3834v;

    /* renamed from: w, reason: collision with root package name */
    public static final q f3835w;

    /* renamed from: x, reason: collision with root package name */
    public static final l f3836x;

    /* renamed from: y, reason: collision with root package name */
    public static final c[] f3837y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [g3.l, g3.c] */
    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f3814a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f3815b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        r rVar = new r(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        r rVar2 = new r(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        r rVar3 = new r(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        f3816c = rVar3;
        r rVar4 = new r(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        f3817d = rVar4;
        s sVar = j.f3848d;
        q qVar = new q("sRGB IEC61966-2.1", fArr, sVar, rVar, 0);
        e = qVar;
        q qVar2 = new q("sRGB IEC61966-2.1 (Linear)", fArr, sVar, 1.0d, 0.0f, 1.0f, 1);
        f3818f = qVar2;
        q qVar3 = new q("scRGB-nl IEC 61966-2-2:2003", fArr, sVar, null, new z(2), new z(3), -0.799f, 2.399f, rVar, 2);
        f3819g = qVar3;
        q qVar4 = new q("scRGB IEC 61966-2-2:2003", fArr, sVar, 1.0d, -0.5f, 7.499f, 3);
        f3820h = qVar4;
        q qVar5 = new q("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, sVar, new r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f3821i = qVar5;
        q qVar6 = new q("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, sVar, new r(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f3822j = qVar6;
        q qVar7 = new q("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new s(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f3823k = qVar7;
        q qVar8 = new q("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, sVar, rVar, 7);
        f3824l = qVar8;
        q qVar9 = new q("NTSC (1953)", fArr2, j.f3845a, new r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        f3825m = qVar9;
        q qVar10 = new q("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, sVar, new r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f3826n = qVar10;
        q qVar11 = new q("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, sVar, 2.2d, 0.0f, 1.0f, 10);
        f3827o = qVar11;
        q qVar12 = new q("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, j.f3846b, new r(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f3828p = qVar12;
        s sVar2 = j.f3847c;
        q qVar13 = new q("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, sVar2, 1.0d, -65504.0f, 65504.0f, 12);
        f3829q = qVar13;
        q qVar14 = new q("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, sVar2, 1.0d, -65504.0f, 65504.0f, 13);
        f3830r = qVar14;
        k kVar = new k(14, 1, b.f3808b, "Generic XYZ");
        f3831s = kVar;
        long j7 = b.f3809c;
        k kVar2 = new k(15, 0, j7, "Generic L*a*b*");
        f3832t = kVar2;
        q qVar15 = new q("None", fArr, sVar, rVar2, 16);
        f3833u = qVar15;
        q qVar16 = new q("Hybrid Log Gamma encoding", fArr3, sVar, null, new z(4), new z(5), 0.0f, 1.0f, rVar3, 17);
        f3834v = qVar16;
        q qVar17 = new q("Perceptual Quantizer encoding", fArr3, sVar, null, new z(6), new z(7), 0.0f, 1.0f, rVar4, 18);
        f3835w = qVar17;
        ?? cVar = new c(j7, 19, "Oklab");
        f3836x = cVar;
        f3837y = new c[]{qVar, qVar2, qVar3, qVar4, qVar5, qVar6, qVar7, qVar8, qVar9, qVar10, qVar11, qVar12, qVar13, qVar14, kVar, kVar2, qVar15, qVar16, qVar17, cVar};
    }

    public static double a(r rVar, double d10) {
        double d11;
        double exp;
        if (d10 < 0.0d) {
            d11 = -1.0d;
        } else {
            d11 = 1.0d;
        }
        double d12 = d10 * d11;
        double d13 = rVar.f3868b;
        double d14 = rVar.f3869c;
        double d15 = rVar.f3870d;
        double d16 = rVar.e;
        double d17 = rVar.f3871f;
        double d18 = rVar.f3872g + 1.0d;
        double d19 = d13 * d12;
        if (d19 <= 1.0d) {
            exp = Math.pow(d19, d14);
        } else {
            exp = Math.exp((d12 - d17) * d15) + d16;
        }
        return d18 * d11 * exp;
    }

    public static double b(r rVar, double d10) {
        double d11;
        double log;
        if (d10 < 0.0d) {
            d11 = -1.0d;
        } else {
            d11 = 1.0d;
        }
        double d12 = 1.0d / rVar.f3868b;
        double d13 = 1.0d / rVar.f3869c;
        double d14 = 1.0d / rVar.f3870d;
        double d15 = rVar.e;
        double d16 = rVar.f3871f;
        double d17 = (d10 * d11) / (rVar.f3872g + 1.0d);
        if (d17 <= 1.0d) {
            log = Math.pow(d17, d13) * d12;
        } else {
            log = (Math.log(d17 - d15) * d14) + d16;
        }
        return d11 * log;
    }

    public static double c(r rVar, double d10) {
        double d11;
        double d12 = 0.0d;
        if (d10 < 0.0d) {
            d11 = -1.0d;
        } else {
            d11 = 1.0d;
        }
        double d13 = d10 * d11;
        double d14 = rVar.f3868b;
        double d15 = rVar.f3870d;
        double pow = (Math.pow(d13, d15) * rVar.f3869c) + d14;
        if (pow >= 0.0d) {
            d12 = pow;
        }
        return Math.pow(d12 / ((Math.pow(d13, d15) * rVar.f3871f) + rVar.e), rVar.f3872g) * d11;
    }

    public static double d(r rVar, double d10) {
        double d11;
        if (d10 < 0.0d) {
            d11 = -1.0d;
        } else {
            d11 = 1.0d;
        }
        double d12 = d10 * d11;
        double d13 = -rVar.f3868b;
        double d14 = rVar.e;
        double d15 = 1.0d / rVar.f3872g;
        return Math.pow(Math.max((Math.pow(d12, d15) * d14) + d13, 0.0d) / ((Math.pow(d12, d15) * (-rVar.f3871f)) + rVar.f3869c), 1.0d / rVar.f3870d) * d11;
    }
}
