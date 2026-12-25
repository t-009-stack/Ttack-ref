package y3;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.view.ViewParent;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l1 implements x3.l1 {
    public i3.b P;
    public final f3.w Q;
    public final t R;
    public r8.e S;
    public r8.a T;
    public long U;
    public boolean V;
    public float[] X;
    public boolean Y;

    /* renamed from: c0, reason: collision with root package name */
    public int f9757c0;

    /* renamed from: e0, reason: collision with root package name */
    public f3.y f9759e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f9760f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f9761g0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f9763i0;
    public final float[] W = f3.d0.a();
    public u4.c Z = f2.f.a();

    /* renamed from: a0, reason: collision with root package name */
    public u4.m f9755a0 = u4.m.P;

    /* renamed from: b0, reason: collision with root package name */
    public final h3.b f9756b0 = new h3.b();

    /* renamed from: d0, reason: collision with root package name */
    public long f9758d0 = f3.r0.f3579b;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f9762h0 = true;

    /* renamed from: j0, reason: collision with root package name */
    public final a1.h f9764j0 = new a1.h(26, this);

    public l1(i3.b bVar, f3.w wVar, t tVar, r8.e eVar, r8.a aVar) {
        this.P = bVar;
        this.Q = wVar;
        this.R = tVar;
        this.S = eVar;
        this.T = aVar;
        long j7 = Integer.MAX_VALUE;
        this.U = (j7 & 4294967295L) | (j7 << 32);
    }

    public final float[] a() {
        float[] fArr = this.X;
        if (fArr == null) {
            fArr = f3.d0.a();
            this.X = fArr;
        }
        if (!this.f9761g0) {
            if (Float.isNaN(fArr[0])) {
                return null;
            }
        } else {
            this.f9761g0 = false;
            float[] b10 = b();
            if (this.f9762h0) {
                return b10;
            }
            if (!f0.l(b10, fArr)) {
                fArr[0] = Float.NaN;
                return null;
            }
        }
        return fArr;
    }

    public final float[] b() {
        boolean z3 = this.f9760f0;
        float[] fArr = this.W;
        if (z3) {
            i3.b bVar = this.P;
            long j7 = bVar.f4660v;
            i3.c cVar = bVar.f4640a;
            if ((9223372034707292159L & j7) == 9205357640488583168L) {
                j7 = u8.b.l(f2.b.G(this.U));
            }
            float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L));
            float f10 = cVar.f4673l;
            float f11 = cVar.f4677p;
            float f12 = cVar.f4671j;
            float f13 = cVar.f4672k;
            double d10 = 0.0f * 0.017453292519943295d;
            float sin = (float) Math.sin(d10);
            float cos = (float) Math.cos(d10);
            float f14 = -sin;
            float f15 = 0.0f * cos;
            float f16 = 0.0f * sin;
            float f17 = f15 - f16;
            float f18 = f15 + f16;
            float sin2 = (float) Math.sin(d10);
            float cos2 = (float) Math.cos(d10);
            float f19 = -sin2;
            float f20 = sin * sin2;
            float f21 = sin * cos2;
            float f22 = cos * sin2;
            float f23 = cos * cos2;
            float f24 = (f18 * sin2) + (f10 * cos2);
            float f25 = (f18 * cos2) + ((-f10) * sin2);
            double d11 = f11 * 0.017453292519943295d;
            float sin3 = (float) Math.sin(d11);
            float cos3 = (float) Math.cos(d11);
            float f26 = -sin3;
            float f27 = (cos3 * f20) + (f26 * cos2);
            float f28 = (f20 * sin3) + (cos2 * cos3);
            float f29 = f28 * f12;
            float f30 = sin3 * cos * f12;
            float f31 = ((sin3 * f21) + (cos3 * f19)) * f12;
            float f32 = f27 * f13;
            float f33 = cos * cos3 * f13;
            float f34 = ((cos3 * f21) + (f26 * f19)) * f13;
            float f35 = f22 * 1.0f;
            float f36 = f14 * 1.0f;
            float f37 = f23 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f29;
                fArr[1] = f30;
                fArr[2] = f31;
                fArr[3] = 0.0f;
                fArr[4] = f32;
                fArr[5] = f33;
                fArr[6] = f34;
                fArr[7] = 0.0f;
                fArr[8] = f35;
                fArr[9] = f36;
                fArr[10] = f37;
                fArr[11] = 0.0f;
                float f38 = -intBitsToFloat;
                fArr[12] = ((f29 * f38) - (intBitsToFloat2 * f32)) + f24 + intBitsToFloat;
                fArr[13] = ((f30 * f38) - (intBitsToFloat2 * f33)) + f17 + intBitsToFloat2;
                fArr[14] = ((f38 * f31) - (intBitsToFloat2 * f34)) + f25;
                fArr[15] = 1.0f;
            }
            this.f9760f0 = false;
            this.f9762h0 = f3.y.q(fArr);
        }
        return fArr;
    }

    public final void c(e3.a aVar, boolean z3) {
        float[] b10;
        if (z3) {
            b10 = a();
        } else {
            b10 = b();
        }
        if (!this.f9762h0) {
            if (b10 == null) {
                aVar.f3038b = 0.0f;
                aVar.f3039c = 0.0f;
                aVar.f3040d = 0.0f;
                aVar.e = 0.0f;
                return;
            }
            f3.d0.c(b10, aVar);
        }
    }

    public final long d(long j7, boolean z3) {
        float[] b10;
        if (z3) {
            b10 = a();
            if (b10 == null) {
                return 9187343241974906880L;
            }
        } else {
            b10 = b();
        }
        if (this.f9762h0) {
            return j7;
        }
        return f3.d0.b(j7, b10);
    }

    public final void e(long j7) {
        t tVar = this.R;
        if (tVar.f9794d0) {
            tVar.J(-4.0f);
        }
        i3.b bVar = this.P;
        if (!u4.j.a(bVar.f4658t, j7)) {
            bVar.f4658t = j7;
            long j9 = bVar.f4659u;
            i3.c cVar = bVar.f4640a;
            int i10 = (int) (j7 >> 32);
            int i11 = (int) (j7 & 4294967295L);
            cVar.f4665c.setPosition(i10, i11, ((int) (j9 >> 32)) + i10, ((int) (4294967295L & j9)) + i11);
            cVar.f4666d = f2.b.G(j9);
        }
        ViewParent parent = tVar.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(tVar, tVar);
        }
    }

    public final void f(long j7) {
        if (!u4.l.a(j7, this.U)) {
            t tVar = this.R;
            if (tVar.f9794d0) {
                tVar.J(-4.0f);
            }
            this.U = j7;
            if (!this.Y && !this.V) {
                tVar.invalidate();
                if (true != this.Y) {
                    this.Y = true;
                    tVar.t(this, true);
                }
            }
        }
    }

    public final void g() {
        if (this.Y) {
            if (!f3.r0.a(this.f9758d0, f3.r0.f3579b) && !u4.l.a(this.P.f4659u, this.U)) {
                i3.b bVar = this.P;
                float b10 = f3.r0.b(this.f9758d0) * ((int) (this.U >> 32));
                float c10 = f3.r0.c(this.f9758d0) * ((int) (this.U & 4294967295L));
                long floatToRawIntBits = (Float.floatToRawIntBits(c10) & 4294967295L) | (Float.floatToRawIntBits(b10) << 32);
                if (!e3.b.c(bVar.f4660v, floatToRawIntBits)) {
                    bVar.f4660v = floatToRawIntBits;
                    RenderNode renderNode = bVar.f4640a.f4665c;
                    if ((9223372034707292159L & floatToRawIntBits) == 9205357640488583168L) {
                        renderNode.resetPivot();
                    } else {
                        renderNode.setPivotX(Float.intBitsToFloat((int) (floatToRawIntBits >> 32)));
                        renderNode.setPivotY(Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)));
                    }
                }
            }
            i3.b bVar2 = this.P;
            u4.c cVar = this.Z;
            u4.m mVar = this.f9755a0;
            long j7 = this.U;
            long j9 = bVar2.f4659u;
            i3.c cVar2 = bVar2.f4640a;
            if (!u4.l.a(j9, j7)) {
                bVar2.f4659u = j7;
                long j10 = bVar2.f4658t;
                int i10 = (int) (j10 >> 32);
                int i11 = (int) (j10 & 4294967295L);
                cVar2.f4665c.setPosition(i10, i11, ((int) (j7 >> 32)) + i10, ((int) (j7 & 4294967295L)) + i11);
                cVar2.f4666d = f2.b.G(j7);
                if (bVar2.f4647i == 9205357640488583168L) {
                    bVar2.f4645g = true;
                    bVar2.a();
                }
            }
            bVar2.f4641b = cVar;
            bVar2.f4642c = mVar;
            bVar2.f4643d = this.f9764j0;
            a1.h hVar = bVar2.e;
            h3.b bVar3 = cVar2.f4664b;
            RenderNode renderNode2 = cVar2.f4665c;
            RecordingCanvas beginRecording = renderNode2.beginRecording();
            try {
                a1.p1 p1Var = cVar2.f4663a;
                f3.a aVar = (f3.a) p1Var.Q;
                Canvas canvas = aVar.f3512a;
                aVar.f3512a = beginRecording;
                a8.u0 u0Var = bVar3.Q;
                u0Var.M(cVar);
                u0Var.N(mVar);
                u0Var.Q = bVar2;
                u0Var.O(cVar2.f4666d);
                u0Var.L(aVar);
                hVar.g(bVar3);
                ((f3.a) p1Var.Q).f3512a = canvas;
                renderNode2.endRecording();
                if (this.Y) {
                    this.Y = false;
                    this.R.t(this, false);
                }
            } catch (Throwable th) {
                renderNode2.endRecording();
                throw th;
            }
        }
    }

    @Override // x3.l1
    public final void invalidate() {
        if (!this.Y && !this.V) {
            t tVar = this.R;
            tVar.invalidate();
            if (true != this.Y) {
                this.Y = true;
                tVar.t(this, true);
            }
        }
    }
}
