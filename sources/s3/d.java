package s3;

import f2.e;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8494a;

    /* renamed from: b, reason: collision with root package name */
    public final c f8495b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8496c;

    /* renamed from: d, reason: collision with root package name */
    public final a[] f8497d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f8498f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f8499g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f8500h;

    public d(boolean z3, c cVar) {
        int i10;
        this.f8494a = z3;
        this.f8495b = cVar;
        if (z3 && cVar.equals(c.P)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int ordinal = cVar.ordinal();
        if (ordinal == 0) {
            i10 = 3;
        } else {
            if (ordinal != 1) {
                throw new RuntimeException();
            }
            i10 = 2;
        }
        this.f8496c = i10;
        this.f8497d = new a[20];
        this.f8498f = new float[20];
        this.f8499g = new float[20];
        this.f8500h = new float[3];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [s3.a, java.lang.Object] */
    public final void a(float f10, long j7) {
        int i10 = (this.e + 1) % 20;
        this.e = i10;
        a[] aVarArr = this.f8497d;
        a aVar = aVarArr[i10];
        if (aVar == 0) {
            ?? obj = new Object();
            obj.f8489a = j7;
            obj.f8490b = f10;
            aVarArr[i10] = obj;
            return;
        }
        aVar.f8489a = j7;
        aVar.f8490b = f10;
    }

    public final float b(float f10) {
        c cVar;
        float[] fArr;
        float[] fArr2;
        float f11;
        boolean z3;
        int i10;
        float f12;
        float f13;
        float f14;
        int i11;
        float f15 = 0.0f;
        if (f10 <= 0.0f) {
            u3.a.b("maximumVelocity should be a positive value. You specified=" + f10);
        }
        int i12 = this.e;
        a[] aVarArr = this.f8497d;
        a aVar = aVarArr[i12];
        if (aVar == null) {
            f12 = 0.0f;
            f11 = 0.0f;
        } else {
            int i13 = 0;
            a aVar2 = aVar;
            while (true) {
                a aVar3 = aVarArr[i12];
                boolean z10 = this.f8494a;
                cVar = this.f8495b;
                fArr = this.f8498f;
                fArr2 = this.f8499g;
                if (aVar3 == null) {
                    f11 = f15;
                    z3 = z10;
                    i10 = 1;
                    break;
                }
                long j7 = aVar.f8489a;
                f11 = f15;
                int i14 = i12;
                long j9 = aVar3.f8489a;
                float f16 = (float) (j7 - j9);
                z3 = z10;
                i10 = 1;
                float abs = (float) Math.abs(j9 - aVar2.f8489a);
                if (cVar != c.P && !z3) {
                    aVar2 = aVar;
                } else {
                    aVar2 = aVar3;
                }
                if (f16 > 100.0f || abs > 40.0f) {
                    break;
                }
                fArr[i13] = aVar3.f8490b;
                fArr2[i13] = -f16;
                if (i14 == 0) {
                    i11 = 20;
                } else {
                    i11 = i14;
                }
                i12 = i11 - 1;
                i13++;
                if (i13 >= 20) {
                    break;
                }
                f15 = f11;
            }
            if (i13 >= this.f8496c) {
                int ordinal = cVar.ordinal();
                if (ordinal != 0) {
                    if (ordinal == i10) {
                        int i15 = i13 - i10;
                        float f17 = fArr2[i15];
                        int i16 = i15;
                        float f18 = f11;
                        while (i16 > 0) {
                            int i17 = i16 - 1;
                            float f19 = fArr2[i17];
                            if (f17 != f19) {
                                if (z3) {
                                    f14 = -fArr[i17];
                                } else {
                                    f14 = fArr[i16] - fArr[i17];
                                }
                                float f20 = f14 / (f17 - f19);
                                f18 += Math.abs(f20) * (f20 - (Math.signum(f18) * ((float) Math.sqrt(Math.abs(f18) * 2))));
                                if (i16 == i15) {
                                    f18 *= 0.5f;
                                }
                            }
                            i16--;
                            f17 = f19;
                        }
                        f13 = Math.signum(f18) * ((float) Math.sqrt(Math.abs(f18) * 2));
                    } else {
                        throw new RuntimeException();
                    }
                } else {
                    try {
                        float[] fArr3 = this.f8500h;
                        e.L(fArr2, fArr, i13, fArr3);
                        f13 = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        f13 = f11;
                    }
                }
                f12 = f13 * 1000;
            } else {
                f12 = f11;
            }
        }
        if (f12 == f11 || Float.isNaN(f12)) {
            return f11;
        }
        if (f12 > f11) {
            if (f12 > f10) {
                f12 = f10;
            }
        } else {
            float f21 = -f10;
            if (f12 < f21) {
                return f21;
            }
        }
        return f12;
    }

    public /* synthetic */ d() {
        this(false, c.P);
    }

    public d(int i10) {
        this(true, c.Q);
    }
}
