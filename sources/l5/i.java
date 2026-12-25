package l5;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements j {
    public final ScrollFeedbackProvider P;

    public i(NestedScrollView nestedScrollView) {
        this.P = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // l5.j
    public final void onScrollLimit(int i10, int i11, int i12, boolean z3) {
        this.P.onScrollLimit(i10, i11, i12, z3);
    }

    @Override // l5.j
    public final void onScrollProgress(int i10, int i11, int i12, int i13) {
        this.P.onScrollProgress(i10, i11, i12, i13);
    }
}
