package q4;

import android.graphics.Paint;
import android.text.TextPaint;
import f3.n0;
import f3.p;
import f3.s;
import f3.y;
import k2.f0;
import t4.l;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends TextPaint {

    /* renamed from: a, reason: collision with root package name */
    public f3.g f7669a;

    /* renamed from: b, reason: collision with root package name */
    public l f7670b;

    /* renamed from: c, reason: collision with root package name */
    public int f7671c;

    /* renamed from: d, reason: collision with root package name */
    public n0 f7672d;
    public s e;

    /* renamed from: f, reason: collision with root package name */
    public p f7673f;

    /* renamed from: g, reason: collision with root package name */
    public f0 f7674g;

    /* renamed from: h, reason: collision with root package name */
    public e3.e f7675h;

    /* renamed from: i, reason: collision with root package name */
    public h3.f f7676i;

    public final f3.g a() {
        f3.g gVar = this.f7669a;
        if (gVar != null) {
            return gVar;
        }
        f3.g gVar2 = new f3.g(this);
        this.f7669a = gVar2;
        return gVar2;
    }

    public final void b(int i10) {
        if (i10 == this.f7671c) {
            return;
        }
        a().A(i10);
        this.f7671c = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r1 == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(f3.p r6, long r7, float r9) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto Ld
            r5.f7674g = r0
            r5.f7673f = r0
            r5.f7675h = r0
            r5.setShader(r0)
            return
        Ld:
            boolean r1 = r6 instanceof f3.q0
            if (r1 == 0) goto L1d
            f3.q0 r6 = (f3.q0) r6
            long r6 = r6.f3578a
            long r6 = f2.b.y(r9, r6)
            r5.d(r6)
            return
        L1d:
            boolean r1 = r6 instanceof f3.m0
            if (r1 == 0) goto L72
            f3.p r1 = r5.f7673f
            boolean r1 = s8.j.b(r1, r6)
            r2 = 0
            if (r1 == 0) goto L38
            e3.e r1 = r5.f7675h
            if (r1 != 0) goto L30
            r1 = r2
            goto L36
        L30:
            long r3 = r1.f3053a
            boolean r1 = e3.e.a(r3, r7)
        L36:
            if (r1 != 0) goto L59
        L38:
            r3 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 == 0) goto L42
            r2 = 1
        L42:
            if (r2 == 0) goto L59
            r5.f7673f = r6
            e3.e r1 = new e3.e
            r1.<init>(r7)
            r5.f7675h = r1
            h2.p1 r1 = new h2.p1
            r2 = 1
            r1.<init>(r6, r7, r2)
            k2.f0 r6 = k2.s.q(r1)
            r5.f7674g = r6
        L59:
            f3.g r6 = r5.a()
            k2.f0 r7 = r5.f7674g
            if (r7 == 0) goto L68
            java.lang.Object r7 = r7.getValue()
            android.graphics.Shader r7 = (android.graphics.Shader) r7
            goto L69
        L68:
            r7 = r0
        L69:
            r6.F(r7)
            r5.e = r0
            q4.i.c(r5, r9)
            return
        L72:
            c8.f r5 = new c8.f
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: q4.d.c(f3.p, long, float):void");
    }

    public final void d(long j7) {
        boolean c10;
        s sVar = this.e;
        boolean z3 = false;
        if (sVar == null) {
            c10 = false;
        } else {
            c10 = s.c(sVar.f3588a, j7);
        }
        if (!c10) {
            if (j7 != 16) {
                z3 = true;
            }
            if (z3) {
                this.e = new s(j7);
                setColor(y.x(j7));
                this.f7674g = null;
                this.f7673f = null;
                this.f7675h = null;
                setShader(null);
            }
        }
    }

    public final void e(h3.f fVar) {
        if (fVar != null && !s8.j.b(this.f7676i, fVar)) {
            this.f7676i = fVar;
            if (fVar.equals(h3.h.f4495a)) {
                setStyle(Paint.Style.FILL);
                return;
            }
            if (fVar instanceof h3.i) {
                a().J(1);
                h3.i iVar = (h3.i) fVar;
                a().I(iVar.f4496a);
                f3.g a10 = a();
                ((Paint) a10.f3530c).setStrokeMiter(iVar.f4497b);
                a().H(iVar.f4499d);
                a().G(iVar.f4498c);
                a().E(iVar.e);
                return;
            }
            throw new RuntimeException();
        }
    }

    public final void f(n0 n0Var) {
        if (n0Var != null && !s8.j.b(this.f7672d, n0Var)) {
            this.f7672d = n0Var;
            if (n0Var.equals(n0.f3559d)) {
                clearShadowLayer();
                return;
            }
            n0 n0Var2 = this.f7672d;
            float f10 = n0Var2.f3562c;
            if (f10 == 0.0f) {
                f10 = Float.MIN_VALUE;
            }
            setShadowLayer(f10, Float.intBitsToFloat((int) (n0Var2.f3561b >> 32)), Float.intBitsToFloat((int) (this.f7672d.f3561b & 4294967295L)), y.x(this.f7672d.f3560a));
        }
    }

    public final void g(l lVar) {
        boolean z3;
        if (lVar != null && !s8.j.b(this.f7670b, lVar)) {
            this.f7670b = lVar;
            int i10 = lVar.f8582a;
            boolean z10 = false;
            if ((i10 | 1) == i10) {
                z3 = true;
            } else {
                z3 = false;
            }
            setUnderlineText(z3);
            int i11 = this.f7670b.f8582a;
            if ((i11 | 2) == i11) {
                z10 = true;
            }
            setStrikeThruText(z10);
        }
    }
}
