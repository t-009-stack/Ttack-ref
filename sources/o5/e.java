package o5;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends View {
    public final /* synthetic */ ViewGroup P;
    public final /* synthetic */ g Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Context context, ViewGroup viewGroup) {
        super(context);
        this.Q = gVar;
        this.P = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i10;
        Drawable background = this.P.getBackground();
        if (background instanceof ColorDrawable) {
            i10 = ((ColorDrawable) background).getColor();
        } else {
            i10 = 0;
        }
        g gVar = this.Q;
        if (gVar.e != i10) {
            gVar.e = i10;
            for (int size = gVar.f7068b.size() - 1; size >= 0; size--) {
                ((c) gVar.f7068b.get(size)).b(i10);
            }
        }
    }
}
