package androidx.appcompat.widget;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements View.OnKeyListener {
    public final /* synthetic */ SearchView P;

    public b(SearchView searchView) {
        this.P = searchView;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        int length;
        SearchView searchView = this.P;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.f347h0;
        if (searchView.Q0 != null) {
            if (searchAutoComplete.isPopupShowing() && searchAutoComplete.getListSelection() != -1) {
                if (searchView.Q0 != null && searchView.G0 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
                    if (i10 != 66 && i10 != 84 && i10 != 61) {
                        if (i10 != 21 && i10 != 22) {
                            if (i10 == 19) {
                                searchAutoComplete.getListSelection();
                                return false;
                            }
                        } else {
                            if (i10 == 21) {
                                length = 0;
                            } else {
                                length = searchAutoComplete.length();
                            }
                            searchAutoComplete.setSelection(length);
                            searchAutoComplete.setListSelection(0);
                            searchAutoComplete.clearListSelection();
                            Method method = (Method) SearchView.V0.Q;
                            if (method != null) {
                                try {
                                    method.invoke(searchAutoComplete, Boolean.TRUE);
                                } catch (Exception unused) {
                                }
                            }
                            return true;
                        }
                    } else {
                        searchView.k(searchAutoComplete.getListSelection());
                        return true;
                    }
                }
            } else if (TextUtils.getTrimmedLength(searchAutoComplete.getText()) != 0 && keyEvent.hasNoModifiers() && keyEvent.getAction() == 1 && i10 == 66) {
                view.cancelLongPress();
                searchView.getContext().startActivity(searchView.h("android.intent.action.SEARCH", null, null, searchAutoComplete.getText().toString()));
                return true;
            }
        }
        return false;
    }
}
