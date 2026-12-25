package v3;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9018a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f9019b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j0 f9020c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9021d;
    public final /* synthetic */ o0 e;

    public /* synthetic */ f0(o0 o0Var, j0 j0Var, int i10, o0 o0Var2, int i11) {
        this.f9018a = i11;
        this.f9020c = j0Var;
        this.f9021d = i10;
        this.e = o0Var2;
        this.f9019b = o0Var;
    }

    @Override // v3.o0
    public final int a() {
        switch (this.f9018a) {
            case 0:
                return this.f9019b.a();
            default:
                return this.f9019b.a();
        }
    }

    @Override // v3.o0
    public final int b() {
        switch (this.f9018a) {
            case 0:
                return this.f9019b.b();
            default:
                return this.f9019b.b();
        }
    }

    @Override // v3.o0
    public final Map d() {
        switch (this.f9018a) {
            case 0:
                return this.f9019b.d();
            default:
                return this.f9019b.d();
        }
    }

    @Override // v3.o0
    public final void e() {
        switch (this.f9018a) {
            case 0:
                int i10 = this.f9021d;
                j0 j0Var = this.f9020c;
                j0Var.T = i10;
                this.e.e();
                m2.e eVar = j0Var.f9034b0;
                y0.h0 h0Var = j0Var.f9033a0;
                long[] jArr = h0Var.f9570a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j7 = jArr[i11];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((255 & j7) < 128) {
                                    int i14 = (i11 << 3) + i13;
                                    Object obj = h0Var.f9571b[i14];
                                    k1 k1Var = (k1) h0Var.f9572c[i14];
                                    int i15 = eVar.i(obj);
                                    if (i15 < 0 || i15 >= j0Var.T) {
                                        if (i15 >= 0) {
                                            Object[] objArr = eVar.P;
                                            Object obj2 = objArr[i15];
                                            objArr[i15] = x.f9085b;
                                        }
                                        if (j0Var.Y.b(obj)) {
                                            k1Var.a();
                                        }
                                        h0Var.l(i14);
                                    }
                                }
                                j7 >>= 8;
                            }
                            if (i12 != 8) {
                            }
                        }
                        if (i11 != length) {
                            i11++;
                        }
                    }
                }
                j0Var.d(j0Var.S);
                return;
            default:
                int i16 = this.f9021d;
                j0 j0Var2 = this.f9020c;
                j0Var2.S = i16;
                this.e.e();
                if (j0Var2.P.X == null) {
                    j0Var2.d(j0Var2.S);
                    return;
                }
                return;
        }
    }

    @Override // v3.o0
    public final r8.c f() {
        switch (this.f9018a) {
            case 0:
                return this.f9019b.f();
            default:
                return this.f9019b.f();
        }
    }
}
