package org.maplibre.android.annotations;

import ab.b;
import ab.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import za.d;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@Deprecated
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class BubbleLayout extends LinearLayout {
    public final b P;
    public final float Q;
    public final float R;
    public final float S;
    public final float T;
    public c U;
    public final int V;
    public final float W;

    /* renamed from: a0, reason: collision with root package name */
    public final int f7146a0;

    public BubbleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.f10742a);
        int i10 = obtainStyledAttributes.getInt(0, 0);
        this.P = new b(i10);
        float dimension = obtainStyledAttributes.getDimension(3, (context.getResources().getDisplayMetrics().densityDpi / 160) * 8.0f);
        this.Q = dimension;
        float dimension2 = obtainStyledAttributes.getDimension(1, 8.0f * (context.getResources().getDisplayMetrics().densityDpi / 160));
        this.R = dimension2;
        this.S = obtainStyledAttributes.getDimension(2, 12.0f * (context.getResources().getDisplayMetrics().densityDpi / 160));
        this.T = obtainStyledAttributes.getDimension(5, 0.0f);
        this.V = obtainStyledAttributes.getColor(4, -1);
        float dimension3 = obtainStyledAttributes.getDimension(7, -1.0f);
        this.W = dimension3;
        this.f7146a0 = obtainStyledAttributes.getColor(6, -7829368);
        obtainStyledAttributes.recycle();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        paddingBottom = (int) (paddingBottom + dimension2);
                    }
                } else {
                    paddingTop = (int) (paddingTop + dimension2);
                }
            } else {
                paddingRight = (int) (paddingRight + dimension);
            }
        } else {
            paddingLeft = (int) (paddingLeft + dimension);
        }
        if (dimension3 > 0.0f) {
            paddingLeft = (int) (paddingLeft + dimension3);
            paddingRight = (int) (paddingRight + dimension3);
            paddingTop = (int) (paddingTop + dimension3);
            paddingBottom = (int) (paddingBottom + dimension3);
        }
        setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        c cVar = this.U;
        if (cVar != null) {
            cVar.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    public b getArrowDirection() {
        return this.P;
    }

    public float getArrowHeight() {
        return this.R;
    }

    public float getArrowPosition() {
        return this.S;
    }

    public float getArrowWidth() {
        return this.Q;
    }

    public int getBubbleColor() {
        return this.V;
    }

    public float getCornersRadius() {
        return this.T;
    }

    public int getStrokeColor() {
        return this.f7146a0;
    }

    public float getStrokeWidth() {
        return this.W;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [ab.c, android.graphics.drawable.Drawable] */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i10, int i11, int i12, int i13) {
        super.onLayout(z3, i10, i11, i12, i13);
        int width = getWidth();
        int height = getHeight();
        if (width >= 0 && height >= 0) {
            float f10 = 0;
            RectF rectF = new RectF(f10, f10, width, height);
            ?? drawable = new Drawable();
            Paint paint = new Paint(1);
            drawable.f289f = paint;
            Path path = new Path();
            drawable.f293j = path;
            drawable.f285a = rectF;
            drawable.f286b = this.Q;
            drawable.f287c = this.R;
            drawable.f288d = this.S;
            drawable.e = this.T;
            paint.setColor(this.V);
            float f11 = this.W;
            drawable.f290g = f11;
            b bVar = this.P;
            if (f11 > 0.0f) {
                Paint paint2 = new Paint(1);
                drawable.f291h = paint2;
                paint2.setColor(this.f7146a0);
                Path path2 = new Path();
                drawable.f292i = path2;
                drawable.c(bVar, path, f11);
                drawable.c(bVar, path2, 0.0f);
            } else {
                drawable.c(bVar, path, 0.0f);
            }
            this.U = drawable;
        }
    }
}
