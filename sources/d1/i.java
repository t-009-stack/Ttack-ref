package d1;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final u4.c f2507a;

    /* renamed from: b, reason: collision with root package name */
    public long f2508b = 9205357640488583168L;

    /* renamed from: c, reason: collision with root package name */
    public final k0 f2509c;

    /* renamed from: d, reason: collision with root package name */
    public final k2.j1 f2510d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2511f;

    /* renamed from: g, reason: collision with root package name */
    public long f2512g;

    /* renamed from: h, reason: collision with root package name */
    public long f2513h;

    /* renamed from: i, reason: collision with root package name */
    public final x3.k f2514i;

    public i(Context context, u4.c cVar, long j7, j1.j1 j1Var) {
        p0 p0Var;
        this.f2507a = cVar;
        k0 k0Var = new k0(context, f3.y.x(j7));
        this.f2509c = k0Var;
        this.f2510d = new k2.j1(c8.a0.f1343a, k2.f.S);
        this.e = true;
        this.f2512g = 0L;
        this.f2513h = -1L;
        r3.l0 a10 = r3.h0.a(new a2.d(1, this));
        if (Build.VERSION.SDK_INT >= 31) {
            p0Var = new p0(a10, this, k0Var);
        } else {
            p0Var = new p0(a10, this, k0Var, j1Var);
        }
        this.f2514i = p0Var;
    }

    public final void a() {
        boolean z3;
        k0 k0Var = this.f2509c;
        EdgeEffect edgeEffect = k0Var.f2532d;
        boolean z10 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z3 = !edgeEffect.isFinished();
        } else {
            z3 = false;
        }
        EdgeEffect edgeEffect2 = k0Var.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            if (edgeEffect2.isFinished() && !z3) {
                z3 = false;
            } else {
                z3 = true;
            }
        }
        EdgeEffect edgeEffect3 = k0Var.f2533f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            if (edgeEffect3.isFinished() && !z3) {
                z3 = false;
            } else {
                z3 = true;
            }
        }
        EdgeEffect edgeEffect4 = k0Var.f2534g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z3) {
                z10 = false;
            }
            z3 = z10;
        }
        if (z3) {
            d();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0138, code lost:
    
        if (r4 == r6) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r19, f1.p2 r21, j8.c r22) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.i.b(long, f1.p2, j8.c):java.lang.Object");
    }

    public final long c() {
        long j7 = this.f2508b;
        if ((9223372034707292159L & j7) == 9205357640488583168L) {
            j7 = u8.b.l(this.f2512g);
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32)) / Float.intBitsToFloat((int) (this.f2512g >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) / Float.intBitsToFloat((int) (this.f2512g & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public final void d() {
        if (this.e) {
            this.f2510d.setValue(c8.a0.f1343a);
        }
    }

    public final float e(long j7) {
        float f10;
        float intBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i10 = (int) (j7 & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f2512g & 4294967295L));
        EdgeEffect b10 = this.f2509c.b();
        float f11 = -intBitsToFloat2;
        float f12 = 1 - intBitsToFloat;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            f11 = l.c(b10, f11, f12);
        } else {
            b10.onPull(f11, f12);
        }
        float intBitsToFloat3 = Float.intBitsToFloat((int) (4294967295L & this.f2512g)) * (-f11);
        if (i11 >= 31) {
            f10 = l.b(b10);
        } else {
            f10 = 0.0f;
        }
        if (f10 == 0.0f) {
            return intBitsToFloat3;
        }
        return Float.intBitsToFloat(i10);
    }

    public final float f(long j7) {
        float f10;
        float intBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i10 = (int) (j7 >> 32);
        float intBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f2512g >> 32));
        EdgeEffect c10 = this.f2509c.c();
        float f11 = 1 - intBitsToFloat;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            intBitsToFloat2 = l.c(c10, intBitsToFloat2, f11);
        } else {
            c10.onPull(intBitsToFloat2, f11);
        }
        float intBitsToFloat3 = Float.intBitsToFloat((int) (this.f2512g >> 32)) * intBitsToFloat2;
        if (i11 >= 31) {
            f10 = l.b(c10);
        } else {
            f10 = 0.0f;
        }
        if (f10 == 0.0f) {
            return intBitsToFloat3;
        }
        return Float.intBitsToFloat(i10);
    }

    public final float g(long j7) {
        float f10;
        float intBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i10 = (int) (j7 >> 32);
        float intBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f2512g >> 32));
        EdgeEffect d10 = this.f2509c.d();
        float f11 = -intBitsToFloat2;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            f11 = l.c(d10, f11, intBitsToFloat);
        } else {
            d10.onPull(f11, intBitsToFloat);
        }
        float intBitsToFloat3 = Float.intBitsToFloat((int) (this.f2512g >> 32)) * (-f11);
        if (i11 >= 31) {
            f10 = l.b(d10);
        } else {
            f10 = 0.0f;
        }
        if (f10 == 0.0f) {
            return intBitsToFloat3;
        }
        return Float.intBitsToFloat(i10);
    }

    public final float h(long j7) {
        float f10;
        float intBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i10 = (int) (j7 & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f2512g & 4294967295L));
        EdgeEffect e = this.f2509c.e();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            intBitsToFloat2 = l.c(e, intBitsToFloat2, intBitsToFloat);
        } else {
            e.onPull(intBitsToFloat2, intBitsToFloat);
        }
        float intBitsToFloat3 = Float.intBitsToFloat((int) (this.f2512g & 4294967295L)) * intBitsToFloat2;
        if (i11 >= 31) {
            f10 = l.b(e);
        } else {
            f10 = 0.0f;
        }
        if (f10 == 0.0f) {
            return intBitsToFloat3;
        }
        return Float.intBitsToFloat(i10);
    }

    public final void i(long j7) {
        boolean a10 = e3.e.a(this.f2512g, 0L);
        boolean a11 = e3.e.a(j7, this.f2512g);
        this.f2512g = j7;
        if (!a11) {
            long I = (u8.b.I(Float.intBitsToFloat((int) (j7 & 4294967295L))) & 4294967295L) | (u8.b.I(Float.intBitsToFloat((int) (j7 >> 32))) << 32);
            k0 k0Var = this.f2509c;
            k0Var.f2531c = I;
            EdgeEffect edgeEffect = k0Var.f2532d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (I >> 32), (int) (I & 4294967295L));
            }
            EdgeEffect edgeEffect2 = k0Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (I >> 32), (int) (I & 4294967295L));
            }
            EdgeEffect edgeEffect3 = k0Var.f2533f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (I & 4294967295L), (int) (I >> 32));
            }
            EdgeEffect edgeEffect4 = k0Var.f2534g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (I & 4294967295L), (int) (I >> 32));
            }
            EdgeEffect edgeEffect5 = k0Var.f2535h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (I >> 32), (int) (I & 4294967295L));
            }
            EdgeEffect edgeEffect6 = k0Var.f2536i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (I >> 32), (int) (I & 4294967295L));
            }
            EdgeEffect edgeEffect7 = k0Var.f2537j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (I & 4294967295L), (int) (I >> 32));
            }
            EdgeEffect edgeEffect8 = k0Var.f2538k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & I), (int) (I >> 32));
            }
        }
        if (!a10 && !a11) {
            a();
        }
    }
}
