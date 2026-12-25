package m;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 implements TextWatcher {
    public final /* synthetic */ SearchView P;

    public r0(SearchView searchView) {
        this.P = searchView;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        SearchView searchView = this.P;
        Editable text = searchView.f347h0.getText();
        searchView.N0 = text;
        boolean isEmpty = TextUtils.isEmpty(text);
        searchView.s(!isEmpty);
        int i13 = 8;
        if (searchView.M0 && !searchView.F0 && isEmpty) {
            searchView.f352m0.setVisibility(8);
            i13 = 0;
        }
        searchView.f354o0.setVisibility(i13);
        searchView.o();
        searchView.r();
        charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
