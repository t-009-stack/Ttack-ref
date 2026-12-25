package u0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public Size f8636a;

    /* renamed from: b, reason: collision with root package name */
    public Rect f8637b;

    /* renamed from: c, reason: collision with root package name */
    public int f8638c;

    /* renamed from: d, reason: collision with root package name */
    public Matrix f8639d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8640f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f8641g;

    /* renamed from: h, reason: collision with root package name */
    public h f8642h;

    public final void a(Size size, int i10, Rect rect) {
        Matrix matrix;
        if (!f()) {
            return;
        }
        Matrix matrix2 = new Matrix();
        if (!f()) {
            matrix = null;
        } else {
            Matrix matrix3 = new Matrix(this.f8639d);
            matrix3.postConcat(c(size, i10));
            matrix = matrix3;
        }
        matrix.invert(matrix2);
        Matrix matrix4 = new Matrix();
        matrix4.setRectToRect(new RectF(0.0f, 0.0f, rect.width(), rect.height()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix2.postConcat(matrix4);
    }

    public final Size b() {
        if (g0.f.c(this.f8638c)) {
            return new Size(this.f8637b.height(), this.f8637b.width());
        }
        return new Size(this.f8637b.width(), this.f8637b.height());
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Matrix c(android.util.Size r8, int r9) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.d.c(android.util.Size, int):android.graphics.Matrix");
    }

    public final Matrix d() {
        int i10;
        f2.c.m(null, f());
        RectF rectF = new RectF(0.0f, 0.0f, this.f8636a.getWidth(), this.f8636a.getHeight());
        if (!this.f8641g) {
            i10 = this.f8638c;
        } else {
            i10 = -f2.f.J(this.e);
        }
        return g0.f.a(rectF, rectF, i10, false);
    }

    public final RectF e(Size size, int i10) {
        f2.c.m(null, f());
        Matrix c10 = c(size, i10);
        RectF rectF = new RectF(0.0f, 0.0f, this.f8636a.getWidth(), this.f8636a.getHeight());
        c10.mapRect(rectF);
        return rectF;
    }

    public final boolean f() {
        boolean z3;
        if (this.f8641g && this.e == -1) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (this.f8637b != null && this.f8636a != null && z3) {
            return true;
        }
        return false;
    }
}
