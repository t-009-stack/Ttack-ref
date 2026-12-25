package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class mc extends s8.h implements r8.a {
    public final /* synthetic */ int W;
    public final /* synthetic */ d3.l X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc(d3.l lVar, dk dkVar, int i10) {
        super(0, s8.i.class, "look", "ReposView$look(Landroidx/compose/ui/focus/FocusManager;Lcom/oxprobabillity/hardtack/RepoState;)V", 0);
        this.W = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.X = lVar;
                this.Y = dkVar;
                super(0, s8.i.class, "look", "ReposView$look(Landroidx/compose/ui/focus/FocusManager;Lcom/oxprobabillity/hardtack/RepoState;)V", 0);
                return;
            default:
                this.X = lVar;
                this.Y = dkVar;
                return;
        }
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.W;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj = this.Y;
        d3.l lVar = this.X;
        switch (i10) {
            case 0:
                e9.W0(lVar, (dk) obj);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                e9.W0(lVar, (dk) obj);
                return a0Var;
            default:
                r rVar = r.f2083a;
                k2.z0 z0Var = (k2.z0) obj;
                String str = (String) z0Var.getValue();
                z0Var.setValue(BuildConfig.FLAVOR);
                d3.l.a(lVar);
                r.b(str);
                return a0Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc(d3.l lVar, k2.z0 z0Var) {
        super(0, s8.i.class, "send", "AskView$send(Landroidx/compose/ui/focus/FocusManager;Lcom/oxprobabillity/hardtack/AskModel;Landroidx/compose/runtime/MutableState;)V", 0);
        this.W = 2;
        r rVar = r.f2083a;
        this.X = lVar;
        this.Y = z0Var;
    }
}
