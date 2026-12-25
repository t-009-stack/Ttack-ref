package ab;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public RectF f285a;

    /* renamed from: b, reason: collision with root package name */
    public float f286b;

    /* renamed from: c, reason: collision with root package name */
    public float f287c;

    /* renamed from: d, reason: collision with root package name */
    public float f288d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f289f;

    /* renamed from: g, reason: collision with root package name */
    public float f290g;

    /* renamed from: h, reason: collision with root package name */
    public Paint f291h;

    /* renamed from: i, reason: collision with root package name */
    public Path f292i;

    /* renamed from: j, reason: collision with root package name */
    public Path f293j;

    public final void a(RectF rectF, Path path, float f10) {
        path.moveTo(rectF.left + f10, rectF.top + f10);
        path.lineTo(rectF.right - f10, rectF.top + f10);
        float f11 = rectF.right - f10;
        float f12 = rectF.bottom;
        float f13 = this.f287c;
        path.lineTo(f11, (f12 - f13) - f10);
        float f14 = rectF.left;
        float f15 = this.f286b;
        float f16 = this.f288d;
        float f17 = f10 / 2.0f;
        path.lineTo(((f14 + f15) + f16) - f17, (rectF.bottom - f13) - f10);
        path.lineTo((f15 / 2.0f) + rectF.left + f16, (rectF.bottom - f10) - f10);
        path.lineTo(rectF.left + f16 + f17, (rectF.bottom - f13) - f10);
        path.lineTo(rectF.left + f16 + f10, (rectF.bottom - f13) - f10);
        path.lineTo(rectF.left + f10, (rectF.bottom - f13) - f10);
        path.lineTo(rectF.left + f10, rectF.top + f10);
        path.close();
    }

    public final void b(RectF rectF, Path path, float f10) {
        float f11 = this.f286b;
        path.moveTo(rectF.left + f11 + f10, rectF.top + f10);
        path.lineTo(rectF.width() - f10, rectF.top + f10);
        path.lineTo(rectF.right - f10, rectF.bottom - f10);
        path.lineTo(rectF.left + f11 + f10, rectF.bottom - f10);
        float f12 = rectF.left + f11 + f10;
        float f13 = this.f287c;
        float f14 = this.f288d;
        float f15 = f10 / 2.0f;
        path.lineTo(f12, (f13 + f14) - f15);
        path.lineTo(rectF.left + f10 + f10, (f13 / 2.0f) + f14);
        path.lineTo(rectF.left + f11 + f10, f14 + f15);
        path.lineTo(rectF.left + f11 + f10, rectF.top + f10);
        path.close();
    }

    public final void c(b bVar, Path path, float f10) {
        float f11 = this.f288d;
        float f12 = this.f286b;
        float f13 = this.f287c;
        float f14 = this.e;
        RectF rectF = this.f285a;
        int i10 = bVar.f284a;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return;
                    }
                    if (f14 <= 0.0f) {
                        a(rectF, path, f10);
                        return;
                    }
                    if (f10 > 0.0f && f10 > f14) {
                        a(rectF, path, f10);
                        return;
                    }
                    path.moveTo(rectF.left + f14 + f10, rectF.top + f10);
                    path.lineTo((rectF.width() - f14) - f10, rectF.top + f10);
                    float f15 = rectF.right;
                    float f16 = rectF.top;
                    path.arcTo(new RectF(f15 - f14, f16 + f10, f15 - f10, f16 + f14), 270.0f, 90.0f);
                    path.lineTo(rectF.right - f10, ((rectF.bottom - f13) - f14) - f10);
                    float f17 = rectF.right;
                    float f18 = rectF.bottom;
                    path.arcTo(new RectF(f17 - f14, (f18 - f14) - f13, f17 - f10, (f18 - f13) - f10), 0.0f, 90.0f);
                    float f19 = f10 / 2.0f;
                    path.lineTo(((rectF.left + f12) + f11) - f19, (rectF.bottom - f13) - f10);
                    path.lineTo((f12 / 2.0f) + rectF.left + f11, (rectF.bottom - f10) - f10);
                    path.lineTo(rectF.left + f11 + f19, (rectF.bottom - f13) - f10);
                    path.lineTo(Math.min(f14, f11) + rectF.left + f10, (rectF.bottom - f13) - f10);
                    float f20 = rectF.left;
                    float f21 = rectF.bottom;
                    path.arcTo(new RectF(f20 + f10, (f21 - f14) - f13, f20 + f14, (f21 - f13) - f10), 90.0f, 90.0f);
                    path.lineTo(rectF.left + f10, rectF.top + f14 + f10);
                    float f22 = rectF.left;
                    float f23 = rectF.top;
                    path.arcTo(new RectF(f22 + f10, f10 + f23, f22 + f14, f14 + f23), 180.0f, 90.0f);
                    path.close();
                    return;
                }
                if (f14 <= 0.0f) {
                    e(rectF, path, f10);
                    return;
                }
                if (f10 > 0.0f && f10 > f14) {
                    e(rectF, path, f10);
                    return;
                }
                path.moveTo(Math.min(f11, f14) + rectF.left + f10, rectF.top + f13 + f10);
                float f24 = f10 / 2.0f;
                path.lineTo(rectF.left + f11 + f24, rectF.top + f13 + f10);
                path.lineTo((f12 / 2.0f) + rectF.left + f11, rectF.top + f10 + f10);
                path.lineTo(((rectF.left + f12) + f11) - f24, rectF.top + f13 + f10);
                path.lineTo((rectF.right - f14) - f10, rectF.top + f13 + f10);
                float f25 = rectF.right;
                float f26 = rectF.top;
                path.arcTo(new RectF(f25 - f14, f26 + f13 + f10, f25 - f10, f26 + f14 + f13), 270.0f, 90.0f);
                path.lineTo(rectF.right - f10, (rectF.bottom - f14) - f10);
                float f27 = rectF.right;
                float f28 = rectF.bottom;
                path.arcTo(new RectF(f27 - f14, f28 - f14, f27 - f10, f28 - f10), 0.0f, 90.0f);
                path.lineTo(rectF.left + f14 + f10, rectF.bottom - f10);
                float f29 = rectF.left;
                float f30 = rectF.bottom;
                path.arcTo(new RectF(f29 + f10, f30 - f14, f29 + f14, f30 - f10), 90.0f, 90.0f);
                path.lineTo(rectF.left + f10, rectF.top + f13 + f14 + f10);
                float f31 = rectF.left;
                float f32 = rectF.top;
                path.arcTo(new RectF(f31 + f10, f32 + f13 + f10, f31 + f14, f14 + f32 + f13), 180.0f, 90.0f);
                path.close();
                return;
            }
            if (f14 <= 0.0f) {
                d(rectF, path, f10);
                return;
            }
            if (f10 > 0.0f && f10 > f14) {
                d(rectF, path, f10);
                return;
            }
            path.moveTo(rectF.left + f14 + f10, rectF.top + f10);
            path.lineTo(((rectF.width() - f14) - f12) - f10, rectF.top + f10);
            float f33 = rectF.right;
            float f34 = rectF.top;
            path.arcTo(new RectF((f33 - f14) - f12, f34 + f10, (f33 - f12) - f10, f34 + f14), 270.0f, 90.0f);
            float f35 = f10 / 2.0f;
            path.lineTo((rectF.right - f12) - f10, f11 + f35);
            path.lineTo((rectF.right - f10) - f10, (f13 / 2.0f) + f11);
            path.lineTo((rectF.right - f12) - f10, (f11 + f13) - f35);
            path.lineTo((rectF.right - f12) - f10, (rectF.bottom - f14) - f10);
            float f36 = rectF.right;
            float f37 = rectF.bottom;
            path.arcTo(new RectF((f36 - f14) - f12, f37 - f14, (f36 - f12) - f10, f37 - f10), 0.0f, 90.0f);
            path.lineTo(rectF.left + f12 + f10, rectF.bottom - f10);
            float f38 = rectF.left;
            float f39 = rectF.bottom;
            path.arcTo(new RectF(f38 + f10, f39 - f14, f38 + f14, f39 - f10), 90.0f, 90.0f);
            float f40 = rectF.left;
            float f41 = rectF.top;
            path.arcTo(new RectF(f40 + f10, f10 + f41, f40 + f14, f14 + f41), 180.0f, 90.0f);
            path.close();
            return;
        }
        if (f14 <= 0.0f) {
            b(rectF, path, f10);
            return;
        }
        if (f10 > 0.0f && f10 > f14) {
            b(rectF, path, f10);
            return;
        }
        path.moveTo(rectF.left + f12 + f14 + f10, rectF.top + f10);
        path.lineTo((rectF.width() - f14) - f10, rectF.top + f10);
        float f42 = rectF.right;
        float f43 = rectF.top;
        path.arcTo(new RectF(f42 - f14, f43 + f10, f42 - f10, f43 + f14), 270.0f, 90.0f);
        path.lineTo(rectF.right - f10, (rectF.bottom - f14) - f10);
        float f44 = rectF.right;
        float f45 = rectF.bottom;
        path.arcTo(new RectF(f44 - f14, f45 - f14, f44 - f10, f45 - f10), 0.0f, 90.0f);
        path.lineTo(rectF.left + f12 + f14 + f10, rectF.bottom - f10);
        float f46 = rectF.left;
        float f47 = rectF.bottom;
        path.arcTo(new RectF(f46 + f12 + f10, f47 - f14, f46 + f14 + f12, f47 - f10), 90.0f, 90.0f);
        float f48 = f10 / 2.0f;
        path.lineTo(rectF.left + f12 + f10, (f13 + f11) - f48);
        path.lineTo(rectF.left + f10 + f10, (f13 / 2.0f) + f11);
        path.lineTo(rectF.left + f12 + f10, f11 + f48);
        path.lineTo(rectF.left + f12 + f10, rectF.top + f14 + f10);
        float f49 = rectF.left;
        float f50 = rectF.top;
        path.arcTo(new RectF(f49 + f12 + f10, f10 + f50, f49 + f14 + f12, f14 + f50), 180.0f, 90.0f);
        path.close();
    }

    public final void d(RectF rectF, Path path, float f10) {
        path.moveTo(rectF.left + f10, rectF.top + f10);
        float width = rectF.width();
        float f11 = this.f286b;
        path.lineTo((width - f11) - f10, rectF.top + f10);
        float f12 = (rectF.right - f11) - f10;
        float f13 = this.f288d;
        float f14 = f10 / 2.0f;
        path.lineTo(f12, f13 + f14);
        float f15 = (rectF.right - f10) - f10;
        float f16 = this.f287c;
        path.lineTo(f15, (f16 / 2.0f) + f13);
        path.lineTo((rectF.right - f11) - f10, (f13 + f16) - f14);
        path.lineTo((rectF.right - f11) - f10, rectF.bottom - f10);
        path.lineTo(rectF.left + f10, rectF.bottom - f10);
        path.lineTo(rectF.left + f10, rectF.top + f10);
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f290g > 0.0f) {
            canvas.drawPath(this.f292i, this.f291h);
        }
        canvas.drawPath(this.f293j, this.f289f);
    }

    public final void e(RectF rectF, Path path, float f10) {
        float f11 = rectF.left;
        float f12 = this.f288d;
        float f13 = rectF.top;
        float f14 = this.f287c;
        path.moveTo(f11 + f12 + f10, f13 + f14 + f10);
        float f15 = f10 / 2.0f;
        path.lineTo(rectF.left + f12 + f15, rectF.top + f14 + f10);
        float f16 = rectF.left;
        float f17 = this.f286b;
        path.lineTo((f17 / 2.0f) + f16 + f12, rectF.top + f10 + f10);
        path.lineTo(((rectF.left + f17) + f12) - f15, rectF.top + f14 + f10);
        path.lineTo(rectF.right - f10, rectF.top + f14 + f10);
        path.lineTo(rectF.right - f10, rectF.bottom - f10);
        path.lineTo(rectF.left + f10, rectF.bottom - f10);
        path.lineTo(rectF.left + f10, rectF.top + f14 + f10);
        path.lineTo(rectF.left + f12 + f10, rectF.top + f14 + f10);
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f285a.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) this.f285a.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f289f.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f289f.setColorFilter(colorFilter);
    }
}
