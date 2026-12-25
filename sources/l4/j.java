package l4;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final int f6173a;

    /* renamed from: b, reason: collision with root package name */
    public final float f6174b;

    /* renamed from: c, reason: collision with root package name */
    public final float f6175c;

    /* renamed from: d, reason: collision with root package name */
    public final float f6176d;

    public j(float f10, float f11, float f12, int i10) {
        this.f6173a = i10;
        this.f6174b = f10;
        this.f6175c = f11;
        this.f6176d = f12;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f6176d, this.f6174b, this.f6175c, this.f6173a);
    }
}
