package x4;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import x3.m1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends s8.k implements r8.a {
    public final /* synthetic */ Context Q;
    public final /* synthetic */ r8.c R;
    public final /* synthetic */ k2.p S;
    public final /* synthetic */ v2.g T;
    public final /* synthetic */ int U;
    public final /* synthetic */ View V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, r8.c cVar, k2.p pVar, v2.g gVar, int i10, View view) {
        super(0);
        this.Q = context;
        this.R = cVar;
        this.S = pVar;
        this.T = gVar;
        this.U = i10;
        this.V = view;
    }

    @Override // r8.a
    public final Object a() {
        KeyEvent.Callback callback = this.V;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.node.Owner", callback);
        return new w(this.Q, this.R, this.S, this.T, this.U, (m1) callback).getLayoutNode();
    }
}
