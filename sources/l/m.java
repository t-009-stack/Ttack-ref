package l;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
import l5.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final Context f5966a;

    /* renamed from: b, reason: collision with root package name */
    public final i f5967b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5968c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5969d;
    public View e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5971g;

    /* renamed from: h, reason: collision with root package name */
    public n f5972h;

    /* renamed from: i, reason: collision with root package name */
    public k f5973i;

    /* renamed from: j, reason: collision with root package name */
    public PopupWindow.OnDismissListener f5974j;

    /* renamed from: f, reason: collision with root package name */
    public int f5970f = 8388611;

    /* renamed from: k, reason: collision with root package name */
    public final l f5975k = new l(this);

    public m(Context context, i iVar, View view, boolean z3, int i10, int i11) {
        this.f5966a = context;
        this.f5967b = iVar;
        this.e = view;
        this.f5968c = z3;
        this.f5969d = i10;
    }

    public final k a() {
        k rVar;
        if (this.f5973i == null) {
            Context context = this.f5966a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(2131099670)) {
                rVar = new f(context, this.e, this.f5969d, this.f5968c);
            } else {
                rVar = new r(this.f5966a, this.f5967b, this.e, this.f5969d, this.f5968c);
            }
            rVar.l(this.f5967b);
            rVar.r(this.f5975k);
            rVar.n(this.e);
            rVar.e(this.f5972h);
            rVar.o(this.f5971g);
            rVar.p(this.f5970f);
            this.f5973i = rVar;
        }
        return this.f5973i;
    }

    public final boolean b() {
        k kVar = this.f5973i;
        if (kVar != null && kVar.j()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.f5973i = null;
        PopupWindow.OnDismissListener onDismissListener = this.f5974j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i10, int i11, boolean z3, boolean z10) {
        k a10 = a();
        a10.s(z10);
        if (z3) {
            int i12 = this.f5970f;
            View view = this.e;
            WeakHashMap weakHashMap = w.f6235a;
            if ((Gravity.getAbsoluteGravity(i12, view.getLayoutDirection()) & 7) == 5) {
                i10 -= this.e.getWidth();
            }
            a10.q(i10);
            a10.t(i11);
            int i13 = (int) ((this.f5966a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a10.P = new Rect(i10 - i13, i11 - i13, i10 + i13, i11 + i13);
        }
        a10.b();
    }
}
