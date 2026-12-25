package m5;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends ClickableSpan {
    public final int P;
    public final d Q;
    public final int R;

    public a(int i10, d dVar, int i11) {
        this.P = i10;
        this.Q = dVar;
        this.R = i11;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.P);
        this.Q.f6608a.performAction(this.R, bundle);
    }
}
