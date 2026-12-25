package com.oxprobabillity.hardtack;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class kc implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1871a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k2.f1 f1872b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k2.f1 f1873c;

    public /* synthetic */ kc(k2.f1 f1Var, k2.f1 f1Var2, int i10) {
        this.f1871a = i10;
        this.f1872b = f1Var;
        this.f1873c = f1Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(r3.y yVar, h8.c cVar) {
        switch (this.f1871a) {
            case 0:
                Object e = f1.a3.e(yVar, new b1.k0(17, this.f1872b, this.f1873c), null, null, cVar, 14);
                if (e != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return e;
            default:
                Object f10 = f1.b3.f(yVar, new a8.d(this.f1872b, this.f1873c, null, 1), cVar);
                if (f10 != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return f10;
        }
    }
}
