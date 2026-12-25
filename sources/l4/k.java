package l4;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6177a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6178b;

    public k(boolean z3, boolean z10) {
        this.f6177a = z3;
        this.f6178b = z10;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f6177a);
        textPaint.setStrikeThruText(this.f6178b);
    }
}
