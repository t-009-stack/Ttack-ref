package m;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j1 implements l.o {
    public l.i P;
    public l.j Q;
    public final /* synthetic */ Toolbar R;

    public j1(Toolbar toolbar) {
        this.R = toolbar;
    }

    @Override // l.o
    public final void c() {
        if (this.Q != null) {
            l.i iVar = this.P;
            if (iVar != null) {
                int size = iVar.f5925f.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (this.P.getItem(i10) == this.Q) {
                        return;
                    }
                }
            }
            k(this.Q);
        }
    }

    @Override // l.o
    public final boolean f(l.j jVar) {
        Toolbar toolbar = this.R;
        toolbar.c();
        ViewParent parent = toolbar.W.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.W);
            }
            toolbar.addView(toolbar.W);
        }
        View view = jVar.f5965z;
        if (view == null) {
            view = null;
        }
        toolbar.f365a0 = view;
        this.Q = jVar;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f365a0);
            }
            k1 g5 = Toolbar.g();
            g5.f6379a = (toolbar.f370f0 & 112) | 8388611;
            g5.f6380b = 2;
            toolbar.f365a0.setLayoutParams(g5);
            toolbar.addView(toolbar.f365a0);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((k1) childAt.getLayoutParams()).f6380b != 2 && childAt != toolbar.P) {
                toolbar.removeViewAt(childCount);
                toolbar.f386w0.add(childAt);
            }
        }
        toolbar.requestLayout();
        jVar.B = true;
        jVar.f5953n.o(false);
        KeyEvent.Callback callback = toolbar.f365a0;
        if (callback instanceof k.a) {
            SearchView searchView = (SearchView) ((k.a) callback);
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f347h0;
            if (!searchView.O0) {
                searchView.O0 = true;
                int imeOptions = searchAutoComplete.getImeOptions();
                searchView.P0 = imeOptions;
                searchAutoComplete.setImeOptions(imeOptions | 33554432);
                searchAutoComplete.setText(BuildConfig.FLAVOR);
                searchView.setIconified(false);
            }
        }
        return true;
    }

    @Override // l.o
    public final void g(Context context, l.i iVar) {
        l.j jVar;
        l.i iVar2 = this.P;
        if (iVar2 != null && (jVar = this.Q) != null) {
            iVar2.d(jVar);
        }
        this.P = iVar;
    }

    @Override // l.o
    public final boolean h() {
        return false;
    }

    @Override // l.o
    public final boolean i(l.s sVar) {
        return false;
    }

    @Override // l.o
    public final boolean k(l.j jVar) {
        Toolbar toolbar = this.R;
        KeyEvent.Callback callback = toolbar.f365a0;
        if (callback instanceof k.a) {
            SearchView searchView = (SearchView) ((k.a) callback);
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f347h0;
            searchAutoComplete.setText(BuildConfig.FLAVOR);
            searchAutoComplete.setSelection(searchAutoComplete.length());
            searchView.N0 = BuildConfig.FLAVOR;
            searchView.clearFocus();
            searchView.t(true);
            searchAutoComplete.setImeOptions(searchView.P0);
            searchView.O0 = false;
        }
        toolbar.removeView(toolbar.f365a0);
        toolbar.removeView(toolbar.W);
        toolbar.f365a0 = null;
        ArrayList arrayList = toolbar.f386w0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.Q = null;
        toolbar.requestLayout();
        jVar.B = false;
        jVar.f5953n.o(false);
        return true;
    }

    @Override // l.o
    public final void a(l.i iVar, boolean z3) {
    }
}
