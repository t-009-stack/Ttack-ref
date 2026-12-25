package o5;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import b.y;
import java.util.ArrayList;
import java.util.WeakHashMap;
import l5.r;
import l5.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final e f7067a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f7068b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public e5.b f7069c;

    /* renamed from: d, reason: collision with root package name */
    public e5.b f7070d;
    public int e;

    public g(ViewGroup viewGroup) {
        int i10;
        e5.b bVar = e5.b.e;
        this.f7069c = bVar;
        this.f7070d = bVar;
        Drawable background = viewGroup.getBackground();
        if (background instanceof ColorDrawable) {
            i10 = ((ColorDrawable) background).getColor();
        } else {
            i10 = 0;
        }
        this.e = i10;
        e eVar = new e(this, viewGroup.getContext(), viewGroup);
        this.f7067a = eVar;
        eVar.setWillNotDraw(true);
        y yVar = new y(7, this);
        WeakHashMap weakHashMap = w.f6235a;
        r.f(eVar, yVar);
        w.c(eVar, new f(this));
        viewGroup.addView(eVar, 0);
    }
}
