package x4;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import v3.n0;
import v3.o0;
import v3.p0;
import x3.f0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f9451a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f9452b;

    public d(w wVar, f0 f0Var) {
        this.f9451a = wVar;
        this.f9452b = f0Var;
    }

    @Override // v3.n0
    public final int a(v3.p pVar, List list, int i10) {
        w wVar = this.f9451a;
        ViewGroup.LayoutParams layoutParams = wVar.getLayoutParams();
        s8.j.c(layoutParams);
        wVar.measure(h.k(wVar, 0, i10, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return wVar.getMeasuredHeight();
    }

    @Override // v3.n0
    public final o0 c(p0 p0Var, List list, long j7) {
        w wVar = this.f9451a;
        int childCount = wVar.getChildCount();
        d8.w wVar2 = d8.w.P;
        if (childCount == 0) {
            return p0Var.x0(u4.a.j(j7), u4.a.i(j7), wVar2, b.S);
        }
        if (u4.a.j(j7) != 0) {
            wVar.getChildAt(0).setMinimumWidth(u4.a.j(j7));
        }
        if (u4.a.i(j7) != 0) {
            wVar.getChildAt(0).setMinimumHeight(u4.a.i(j7));
        }
        int j9 = u4.a.j(j7);
        int h6 = u4.a.h(j7);
        ViewGroup.LayoutParams layoutParams = wVar.getLayoutParams();
        s8.j.c(layoutParams);
        int k10 = h.k(wVar, j9, h6, layoutParams.width);
        int i10 = u4.a.i(j7);
        int g5 = u4.a.g(j7);
        ViewGroup.LayoutParams layoutParams2 = wVar.getLayoutParams();
        s8.j.c(layoutParams2);
        wVar.measure(k10, h.k(wVar, i10, g5, layoutParams2.height));
        return p0Var.x0(wVar.getMeasuredWidth(), wVar.getMeasuredHeight(), wVar2, new c(wVar, this.f9452b, 1));
    }

    @Override // v3.n0
    public final int g(v3.p pVar, List list, int i10) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        w wVar = this.f9451a;
        ViewGroup.LayoutParams layoutParams = wVar.getLayoutParams();
        s8.j.c(layoutParams);
        wVar.measure(makeMeasureSpec, h.k(wVar, 0, i10, layoutParams.height));
        return wVar.getMeasuredWidth();
    }

    @Override // v3.n0
    public final int h(v3.p pVar, List list, int i10) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        w wVar = this.f9451a;
        ViewGroup.LayoutParams layoutParams = wVar.getLayoutParams();
        s8.j.c(layoutParams);
        wVar.measure(makeMeasureSpec, h.k(wVar, 0, i10, layoutParams.height));
        return wVar.getMeasuredWidth();
    }

    @Override // v3.n0
    public final int i(v3.p pVar, List list, int i10) {
        w wVar = this.f9451a;
        ViewGroup.LayoutParams layoutParams = wVar.getLayoutParams();
        s8.j.c(layoutParams);
        wVar.measure(h.k(wVar, 0, i10, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return wVar.getMeasuredHeight();
    }
}
