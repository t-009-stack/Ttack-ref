package com.oxprobabillity.hardtack;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class dl {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f1572a = a(5.0d, f3.s.f3583c);

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f1573b = a(3.5d, f3.y.d(4292206335L));

    /* renamed from: c, reason: collision with root package name */
    public final RectF f1574c = new RectF();

    /* renamed from: d, reason: collision with root package name */
    public final Paint f1575d;
    public final List e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f1576f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f1577g;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f1578h;

    /* renamed from: i, reason: collision with root package name */
    public float[] f1579i;

    public dl() {
        Paint paint = new Paint(2);
        paint.setBlendMode(BlendMode.PLUS);
        this.f1575d = paint;
        this.e = z.c.K(new f3.s(f3.y.d(4290761727L)), new f3.s(f3.y.d(4294244095L)), new f3.s(f3.y.d(4294961604L)), new f3.s(f3.y.d(4294952330L)));
        ArrayList arrayList = new ArrayList(16);
        for (int i10 = 0; i10 < 16; i10++) {
            Paint paint2 = new Paint(1);
            paint2.setColor(f3.y.x(f3.s.b(((Number) z.c.K(Float.valueOf(1.0f), Float.valueOf(0.85f), Float.valueOf(0.65f), Float.valueOf(0.45f)).get(i10 % 4)).floatValue(), ((f3.s) this.e.get(i10 / 4)).f3588a)));
            arrayList.add(paint2);
        }
        this.f1576f = arrayList;
        Paint paint3 = new Paint(1);
        paint3.setStrokeWidth(1.1f);
        this.f1577g = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStrokeWidth(2.0f);
        paint4.setColor(f3.y.x(jm.f1859c));
        this.f1578h = paint4;
        this.f1579i = new float[4096];
    }

    public static Bitmap a(double d10, long j7) {
        Bitmap createBitmap = Bitmap.createBitmap(128, 128, Bitmap.Config.ARGB_8888);
        s8.j.e("createBitmap(...)", createBitmap);
        float[] fArr = new float[17];
        for (int i10 = 0; i10 < 17; i10++) {
            fArr[i10] = i10 / 16.0f;
        }
        double d11 = -d10;
        double exp = Math.exp(d11);
        Paint paint = new Paint(1);
        paint.setDither(true);
        int[] iArr = new int[17];
        for (int i11 = 0; i11 < 17; i11++) {
            double d12 = fArr[i11];
            iArr[i11] = f3.y.x(f3.s.b((float) ((Math.exp((d11 * d12) * d12) - exp) / (1 - exp)), j7));
        }
        paint.setShader(new RadialGradient(64.0f, 64.0f, 64.0f, iArr, fArr, Shader.TileMode.CLAMP));
        new Canvas(createBitmap).drawCircle(64.0f, 64.0f, 64.0f, paint);
        return createBitmap;
    }

    public final void b(Canvas canvas, Bitmap bitmap, float f10, float f11, float f12, double d10) {
        s8.j.f("c", canvas);
        s8.j.f("b", bitmap);
        int H = u8.b.H(d10 * 255);
        Paint paint = this.f1575d;
        paint.setAlpha(H);
        RectF rectF = this.f1574c;
        rectF.set(f10 - f12, f11 - f12, f10 + f12, f11 + f12);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
    }
}
