package l4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends ReplacementSpan {
    public Paint.FontMetricsInt P;
    public int Q;
    public int R;
    public boolean S;

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.P;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        s8.j.k("fontMetrics");
        throw null;
    }

    public final int b() {
        if (!this.S) {
            o4.a.b("PlaceholderSpan is not laid out yet.");
        }
        return this.R;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        this.S = true;
        paint.getTextSize();
        this.P = paint.getFontMetricsInt();
        if (a().descent <= a().ascent) {
            o4.a.a("Invalid fontMetrics: line height can not be negative.");
        }
        this.Q = (int) Math.ceil(0.0f);
        this.R = (int) Math.ceil(0.0f);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            if (fontMetricsInt.ascent > (-b())) {
                fontMetricsInt.ascent = -b();
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        if (!this.S) {
            o4.a.b("PlaceholderSpan is not laid out yet.");
        }
        return this.Q;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
    }
}
