package l4;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends MetricAffectingSpan {
    public final /* synthetic */ int P;
    public final float Q;

    public /* synthetic */ a(float f10, int i10) {
        this.P = i10;
        this.Q = f10;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.P) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.Q);
                return;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.Q);
                return;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.P) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.Q);
                return;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.Q);
                return;
        }
    }
}
