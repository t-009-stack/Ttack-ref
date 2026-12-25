package m;

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends l.m {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f6352l = 1;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i f6353m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Context context, l.i iVar2, View view) {
        super(context, iVar2, view, true, 2130903070, 0);
        this.f6353m = iVar;
        this.f5970f = 8388613;
        h3.c cVar = iVar.f6372k0;
        this.f5972h = cVar;
        l.k kVar = this.f5973i;
        if (kVar != null) {
            kVar.e(cVar);
        }
    }

    @Override // l.m
    public final void c() {
        switch (this.f6352l) {
            case 0:
                i iVar = this.f6353m;
                iVar.f6369h0 = null;
                iVar.getClass();
                super.c();
                return;
            default:
                i iVar2 = this.f6353m;
                l.i iVar3 = iVar2.R;
                if (iVar3 != null) {
                    iVar3.c(true);
                }
                iVar2.f6368g0 = null;
                super.c();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Context context, l.s sVar, View view) {
        super(context, sVar, view, false, 2130903070, 0);
        this.f6353m = iVar;
        if ((sVar.f5986x.f5963x & 32) != 32) {
            View view2 = iVar.W;
            this.e = view2 == null ? iVar.V : view2;
        }
        h3.c cVar = iVar.f6372k0;
        this.f5972h = cVar;
        l.k kVar = this.f5973i;
        if (kVar != null) {
            kVar.e(cVar);
        }
    }
}
