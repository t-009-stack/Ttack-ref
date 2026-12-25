package g2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import b2.s;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends ViewGroup {
    public final int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final s S;
    public int T;

    public d(Context context) {
        super(context);
        this.P = 5;
        ArrayList arrayList = new ArrayList();
        this.Q = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.R = arrayList2;
        this.S = new s(18);
        setClipChildren(false);
        View view = new View(context);
        addView(view);
        arrayList.add(view);
        arrayList2.add(view);
        this.T = 1;
        setTag(2131296373, Boolean.TRUE);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i10, int i11, int i12, int i13) {
    }
}
