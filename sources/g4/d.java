package g4;

import d2.d0;
import f2.h;
import x3.c1;
import x3.f0;
import x3.i0;
import x3.l;
import x3.z0;
import y0.w;
import y3.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f3893a;

    /* renamed from: b, reason: collision with root package name */
    public final n1.d f3894b;

    /* renamed from: c, reason: collision with root package name */
    public final d0 f3895c;

    /* renamed from: d, reason: collision with root package name */
    public d f3896d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public long f3897f;

    /* renamed from: g, reason: collision with root package name */
    public long f3898g = Long.MIN_VALUE;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f3899h;

    public d(e eVar, int i10, n1.d dVar, d0 d0Var) {
        this.f3899h = eVar;
        this.f3893a = i10;
        this.f3894b = dVar;
        this.f3895c = d0Var;
    }

    public final void a(long j7, long j9, long j10, long j11, float[] fArr) {
        c cVar;
        c cVar2;
        long j12 = this.f3899h.f3904f;
        n1.d dVar = this.f3894b;
        c1 t3 = l.t(dVar, 2);
        f0 v10 = l.v(dVar);
        boolean I = v10.I();
        z0 z0Var = v10.v0;
        if (!I) {
            cVar2 = null;
        } else {
            if (z0Var.f9445d != t3) {
                long floatToRawIntBits = (Float.floatToRawIntBits((int) (j7 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j7 >> 32)) << 32);
                long j13 = t3.R;
                c1 c1Var = z0Var.f9445d;
                c1Var.getClass();
                cVar = new c(h.l0(c1Var.D(t3, floatToRawIntBits)), (4294967295L & (((int) (r3 & 4294967295L)) + ((int) (j13 & 4294967295L)))) | ((((int) (r3 >> 32)) + ((int) (j13 >> 32))) << 32), j10, j11, j12, fArr, dVar);
            } else {
                cVar = new c(j7, j9, j10, j11, j12, fArr, dVar);
            }
            cVar2 = cVar;
        }
        if (cVar2 == null) {
            return;
        }
        this.f3895c.g(cVar2);
    }

    public final void b() {
        d dVar;
        e eVar = this.f3899h;
        w wVar = eVar.f3900a;
        int i10 = this.f3893a;
        d dVar2 = (d) wVar.g(i10);
        if (dVar2 != null) {
            if (dVar2.equals(this)) {
                d dVar3 = this.f3896d;
                this.f3896d = null;
                if (dVar3 != null) {
                    int d10 = wVar.d(i10);
                    Object[] objArr = wVar.f9586c;
                    Object obj = objArr[d10];
                    wVar.f9585b[d10] = i10;
                    objArr[d10] = dVar3;
                    return;
                }
                f0 v10 = l.v(this.f3894b.P);
                if (v10.W) {
                    ((t) i0.a(v10)).getRectManager().f3878a.j(v10.Q, false);
                    return;
                }
                return;
            }
            int d11 = wVar.d(i10);
            Object[] objArr2 = wVar.f9586c;
            Object obj2 = objArr2[d11];
            wVar.f9585b[d11] = i10;
            objArr2[d11] = dVar2;
            while (true) {
                d dVar4 = dVar2.f3896d;
                if (dVar4 == null) {
                    break;
                }
                if (dVar4 == this) {
                    dVar2.f3896d = this.f3896d;
                    this.f3896d = null;
                    return;
                }
                dVar2 = dVar4;
            }
        }
        d dVar5 = eVar.f3901b;
        if (dVar5 == this) {
            eVar.f3901b = dVar5.f3896d;
            this.f3896d = null;
            return;
        }
        if (dVar5 != null) {
            dVar = dVar5.f3896d;
        } else {
            dVar = null;
        }
        while (true) {
            d dVar6 = dVar5;
            dVar5 = dVar;
            if (dVar5 != null) {
                if (dVar5 == this) {
                    if (dVar6 != null) {
                        dVar6.f3896d = dVar5.f3896d;
                    }
                    this.f3896d = null;
                    return;
                }
                dVar = dVar5.f3896d;
            } else {
                return;
            }
        }
    }
}
