package m;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f6448a;

    public u0(SearchView searchView) {
        this.f6448a = searchView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18;
        int i19;
        SearchView searchView = this.f6448a;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.f347h0;
        View view2 = searchView.f355p0;
        if (view2.getWidth() > 1) {
            Resources resources = searchView.getContext().getResources();
            int paddingLeft = searchView.f349j0.getPaddingLeft();
            Rect rect = new Rect();
            boolean a10 = q1.a(searchView);
            if (searchView.E0) {
                i18 = resources.getDimensionPixelSize(2131099690) + resources.getDimensionPixelSize(2131099689);
            } else {
                i18 = 0;
            }
            searchAutoComplete.getDropDownBackground().getPadding(rect);
            if (a10) {
                i19 = -rect.left;
            } else {
                i19 = paddingLeft - (rect.left + i18);
            }
            searchAutoComplete.setDropDownHorizontalOffset(i19);
            searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + i18) - paddingLeft);
        }
    }
}
