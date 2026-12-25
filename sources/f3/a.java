package f3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements r {

    /* renamed from: a, reason: collision with root package name */
    public Canvas f3512a = b.f3516a;

    /* renamed from: b, reason: collision with root package name */
    public Rect f3513b;

    /* renamed from: c, reason: collision with root package name */
    public Rect f3514c;

    @Override // f3.r
    public final void a(float f10, float f11, float f12, float f13, float f14, float f15, g gVar) {
        this.f3512a.drawRoundRect(f10, f11, f12, f13, f14, f15, (Paint) gVar.f3530c);
    }

    @Override // f3.r
    public final void b(long j7, long j9, g gVar) {
        this.f3512a.drawLine(Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)), Float.intBitsToFloat((int) (j9 >> 32)), Float.intBitsToFloat((int) (j9 & 4294967295L)), (Paint) gVar.f3530c);
    }

    @Override // f3.r
    public final void c(float f10, float f11) {
        this.f3512a.scale(f10, f11);
    }

    @Override // f3.r
    public final void e(float f10) {
        this.f3512a.rotate(f10);
    }

    @Override // f3.r
    public final void f(f fVar, g gVar) {
        this.f3512a.drawBitmap(y.j(fVar), Float.intBitsToFloat((int) 0), Float.intBitsToFloat((int) 0), (Paint) gVar.f3530c);
    }

    @Override // f3.r
    public final void g(f fVar, long j7, long j9, long j10, g gVar) {
        if (this.f3513b == null) {
            this.f3513b = new Rect();
            this.f3514c = new Rect();
        }
        Canvas canvas = this.f3512a;
        Bitmap j11 = y.j(fVar);
        Rect rect = this.f3513b;
        s8.j.c(rect);
        int i10 = (int) (j7 >> 32);
        rect.left = i10;
        int i11 = (int) (j7 & 4294967295L);
        rect.top = i11;
        rect.right = i10 + ((int) (j9 >> 32));
        rect.bottom = i11 + ((int) (j9 & 4294967295L));
        Rect rect2 = this.f3514c;
        s8.j.c(rect2);
        int i12 = (int) 0;
        rect2.left = i12;
        int i13 = (int) 0;
        rect2.top = i13;
        rect2.right = i12 + ((int) (j10 >> 32));
        rect2.bottom = i13 + ((int) (j10 & 4294967295L));
        canvas.drawBitmap(j11, rect, rect2, (Paint) gVar.f3530c);
    }

    @Override // f3.r
    public final void h(float f10, float f11, float f12, float f13, int i10) {
        Region.Op op;
        Canvas canvas = this.f3512a;
        if (i10 == 0) {
            op = Region.Op.DIFFERENCE;
        } else {
            op = Region.Op.INTERSECT;
        }
        canvas.clipRect(f10, f11, f12, f13, op);
    }

    @Override // f3.r
    public final void i(float f10, float f11) {
        this.f3512a.translate(f10, f11);
    }

    @Override // f3.r
    public final void j() {
        this.f3512a.restore();
    }

    @Override // f3.r
    public final void k(i iVar, g gVar) {
        Canvas canvas = this.f3512a;
        if (iVar instanceof i) {
            canvas.drawPath(iVar.f3537a, (Paint) gVar.f3530c);
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // f3.r
    public final void l(i iVar) {
        Canvas canvas = this.f3512a;
        if (iVar instanceof i) {
            canvas.clipPath(iVar.f3537a, Region.Op.INTERSECT);
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // f3.r
    public final void m() {
        this.f3512a.save();
    }

    @Override // f3.r
    public final void n(float f10, long j7, g gVar) {
        this.f3512a.drawCircle(Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)), f10, (Paint) gVar.f3530c);
    }

    @Override // f3.r
    public final void o() {
        this.f3512a.disableZ();
    }

    @Override // f3.r
    public final void p(float f10, float f11, float f12, float f13, g gVar) {
        this.f3512a.drawRect(f10, f11, f12, f13, (Paint) gVar.f3530c);
    }

    @Override // f3.r
    public final void q(float[] fArr) {
        if (!y.q(fArr)) {
            Matrix matrix = new Matrix();
            y.s(matrix, fArr);
            this.f3512a.concat(matrix);
        }
    }

    @Override // f3.r
    public final void r() {
        this.f3512a.enableZ();
    }

    @Override // f3.r
    public final void s(e3.c cVar, g gVar) {
        this.f3512a.saveLayer(cVar.f3042a, cVar.f3043b, cVar.f3044c, cVar.f3045d, (Paint) gVar.f3530c, 31);
    }

    @Override // f3.r
    public final void t(float f10, float f11, float f12, float f13, float f14, float f15, g gVar) {
        this.f3512a.drawArc(f10, f11, f12, f13, f14, f15, false, (Paint) gVar.f3530c);
    }
}
