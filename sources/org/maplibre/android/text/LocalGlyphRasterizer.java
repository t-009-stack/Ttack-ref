package org.maplibre.android.text;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import h.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class LocalGlyphRasterizer {
    private static final float BASELINE_X = 10.0f;
    private static final int BITMAP_SIZE = 60;
    private static final int RASTER_BUFFER = 6;
    private static final int TEXTURE_SCALE = 2;
    private static final int TEXT_SIZE = 48;
    private static final float TOP_ADJUSTMENT = 26.5f;
    private final Bitmap bitmap;
    private final Canvas canvas;
    private float glyphTop;
    private final Paint paint;
    private final Rect textBounds;
    private final Map<String, Typeface> typefaceCache;

    public LocalGlyphRasterizer() {
        Bitmap createBitmap = Bitmap.createBitmap(BITMAP_SIZE, BITMAP_SIZE, Bitmap.Config.ARGB_8888);
        this.bitmap = createBitmap;
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        paint.setTextSize(48.0f);
        Canvas canvas = new Canvas();
        this.canvas = canvas;
        canvas.setBitmap(createBitmap);
        this.textBounds = new Rect();
        this.typefaceCache = new HashMap();
    }

    private int measureGlyphTop(String str) {
        this.paint.getTextBounds(str, 0, str.length(), this.textBounds);
        return Math.max(0, -this.textBounds.top);
    }

    private void setTypeface(String str, boolean z3) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (z3) {
            str2 = "bold:";
        } else {
            str2 = "regular:";
        }
        String p5 = a1.a.p(sb2, str2, str);
        Typeface typeface = this.typefaceCache.get(p5);
        if (typeface == null) {
            typeface = Typeface.create(str, z3 ? 1 : 0);
            this.typefaceCache.put(p5, typeface);
        }
        this.paint.setTypeface(typeface);
    }

    public Bitmap drawGlyphBitmap(String str, boolean z3, char c10) {
        setTypeface(str, z3);
        String valueOf = String.valueOf(c10);
        this.glyphTop = (measureGlyphTop(valueOf) / 2.0f) - TOP_ADJUSTMENT;
        this.canvas.drawColor(-1);
        this.canvas.drawText(valueOf, BASELINE_X, r4 + 6, this.paint);
        return this.bitmap;
    }

    public float getLastGlyphTop() {
        return this.glyphTop;
    }
}
