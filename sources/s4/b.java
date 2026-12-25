package s4;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import com.oxprobabillity.hardtack.jp;
import e3.e;
import f3.m0;
import k2.f0;
import k2.j1;
import k2.s;
import q4.i;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends CharacterStyle implements UpdateAppearance {
    public final m0 P;
    public final float Q;
    public final j1 R = s.x(new e(9205357640488583168L));
    public final f0 S = s.q(new jp(20, this));

    public b(m0 m0Var, float f10) {
        this.P = m0Var;
        this.Q = f10;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        i.c(textPaint, this.Q);
        textPaint.setShader((Shader) this.S.getValue());
    }
}
