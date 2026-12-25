package ya;

import java.io.ByteArrayInputStream;
import x3.j1;
import y7.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public byte[] G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public byte[] Y;

    /* renamed from: b, reason: collision with root package name */
    public int f10382b;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f10384d;

    /* renamed from: g, reason: collision with root package name */
    public int f10386g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10387h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10388i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10389j;

    /* renamed from: v, reason: collision with root package name */
    public int f10401v;

    /* renamed from: w, reason: collision with root package name */
    public int f10402w;

    /* renamed from: x, reason: collision with root package name */
    public int f10403x;

    /* renamed from: y, reason: collision with root package name */
    public byte[] f10404y;

    /* renamed from: z, reason: collision with root package name */
    public byte[] f10405z;

    /* renamed from: a, reason: collision with root package name */
    public int f10381a = 0;

    /* renamed from: c, reason: collision with root package name */
    public final a f10383c = new a();
    public final int[] e = new int[3240];

    /* renamed from: f, reason: collision with root package name */
    public final int[] f10385f = new int[3240];

    /* renamed from: k, reason: collision with root package name */
    public final m0 f10390k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public final m0 f10391l = new Object();

    /* renamed from: m, reason: collision with root package name */
    public final m0 f10392m = new Object();

    /* renamed from: n, reason: collision with root package name */
    public final int[] f10393n = new int[3];

    /* renamed from: o, reason: collision with root package name */
    public final int[] f10394o = new int[3];

    /* renamed from: p, reason: collision with root package name */
    public final int[] f10395p = new int[6];

    /* renamed from: q, reason: collision with root package name */
    public final int[] f10396q = {16, 15, 11, 4};

    /* renamed from: r, reason: collision with root package name */
    public int f10397r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f10398s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f10399t = 0;

    /* renamed from: u, reason: collision with root package name */
    public boolean f10400u = false;
    public int P = 0;
    public long Q = 0;
    public final byte[] R = new byte[0];
    public int S = 0;

    public static void a(f fVar, ByteArrayInputStream byteArrayInputStream) {
        int i10;
        int i11 = fVar.f10381a;
        a aVar = fVar.f10383c;
        if (i11 == 0) {
            if (aVar.f10358d == null) {
                j1 j1Var = aVar.f10357c;
                byte[] bArr = aVar.f10355a;
                int[] iArr = aVar.f10356b;
                j1Var.f9349a = bArr;
                j1Var.f9350b = iArr;
                aVar.f10358d = byteArrayInputStream;
                aVar.f10359f = 0L;
                aVar.f10360g = 64;
                aVar.f10361h = 1024;
                aVar.e = false;
                a.e(aVar);
                a.a(aVar, false);
                a.b(aVar);
                a.b(aVar);
                if (a.d(aVar, 1) == 0) {
                    i10 = 16;
                } else {
                    int d10 = a.d(aVar, 3);
                    i10 = 17;
                    if (d10 != 0) {
                        i10 = 17 + d10;
                    } else {
                        int d11 = a.d(aVar, 3);
                        if (d11 != 0) {
                            i10 = d11 + 8;
                        }
                    }
                }
                if (i10 != 9) {
                    int i12 = 1 << i10;
                    fVar.O = i12;
                    fVar.N = i12 - 16;
                    fVar.f10381a = 1;
                    return;
                }
                throw new RuntimeException("Invalid 'windowBits' code");
            }
            throw new IllegalStateException("Bit reader already has associated input stream");
        }
        throw new IllegalStateException("State MUST be uninitialized");
    }
}
