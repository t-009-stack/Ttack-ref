package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class rf extends s8.h implements r8.c {
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ String f2136a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf(d9.b1 b1Var, s8.t tVar, s8.t tVar2, String str, int i10) {
        super(1, s8.i.class, "step", "invokeSuspend$step(Lkotlinx/coroutines/Job;Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Ljava/lang/String;I)V", 0);
        this.W = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.X = b1Var;
                this.Y = tVar;
                this.Z = tVar2;
                this.f2136a0 = str;
                super(1, s8.i.class, "step", "invokeSuspend$step(Lkotlinx/coroutines/Job;Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Ljava/lang/String;I)V", 0);
                return;
            default:
                this.X = b1Var;
                this.Y = tVar;
                this.Z = tVar2;
                this.f2136a0 = str;
                return;
        }
    }

    @Override // r8.c
    public final Object g(Object obj) {
        String F1;
        int i10 = this.W;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        String str = this.f2136a0;
        switch (i10) {
            case 0:
                tf.r((d9.b1) obj4, (s8.t) obj3, (s8.t) obj2, str, ((Number) obj).intValue());
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                tf.r((d9.b1) obj4, (s8.t) obj3, (s8.t) obj2, str, ((Number) obj).intValue());
                return a0Var;
            default:
                String str2 = (String) obj;
                s8.j.f("p0", str2);
                k2.z0 z0Var = (k2.z0) obj4;
                k2.z0 z0Var2 = (k2.z0) obj3;
                r8.c cVar = (r8.c) obj2;
                if (!((Boolean) z0Var.getValue()).booleanValue()) {
                    byte[] bArr = a8.c.f159g;
                    a8.c e = ca.k.e(str2);
                    if (e == null) {
                        F1 = e9.F1("That isn't a Hardtack code", new Object[0], null, null, 28);
                    } else {
                        a8.g1 g1Var = e.f164f;
                        String str3 = g1Var.f203a;
                        h2 h2Var = h2.f1698a;
                        if (s8.j.b(str3, (String) h2.f1705i.getValue())) {
                            F1 = e9.F1("That's your own code", new Object[0], null, null, 28);
                        } else if (str != null && !s8.j.b(g1Var.f203a, str)) {
                            String F12 = e9.F1("Not the same person. This code belongs to someone else who may use the same name.", new Object[0], null, null, 28);
                            if (!s8.j.b((String) z0Var2.getValue(), F12)) {
                                ka.a(5);
                            }
                            z0Var2.setValue(F12);
                        } else {
                            String b10 = h2.b(e, true);
                            if (b10 != null) {
                                z0Var.setValue(Boolean.TRUE);
                                ka.a(1);
                                cVar.g(b10);
                            }
                        }
                    }
                    z0Var2.setValue(F1);
                }
                return a0Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf(String str, k2.z0 z0Var, k2.z0 z0Var2, r8.c cVar) {
        super(1, s8.i.class, "take", "ScanSheet$take(Ljava/lang/String;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", 0);
        this.W = 2;
        this.f2136a0 = str;
        this.X = z0Var;
        this.Y = z0Var2;
        this.Z = cVar;
    }
}
