package androidx.appcompat.view.menu;

import a8.u0;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import l.h;
import l.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ExpandedMenuView extends ListView implements h, AdapterView.OnItemClickListener {
    public static final int[] P = {R.attr.background, R.attr.divider};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        u0 D = u0.D(context, attributeSet, P, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) D.Q;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(D.q(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(D.q(1));
        }
        D.I();
    }

    @Override // l.h
    public final boolean a(j jVar) {
        throw null;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j7) {
        throw null;
    }
}
