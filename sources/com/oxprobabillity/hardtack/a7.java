package com.oxprobabillity.hardtack;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a7 implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1438a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f1439b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1440c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1441d;

    public a7(d9.x xVar, k2.z0 z0Var, b1.d dVar) {
        this.f1440c = xVar;
        this.f1439b = z0Var;
        this.f1441d = dVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(r3.y yVar, h8.c cVar) {
        switch (this.f1438a) {
            case 0:
                Object f10 = f1.b3.f(yVar, new z6(this.f1439b, (k2.h1) this.f1441d, (k2.z0) this.f1440c, null), cVar);
                if (f10 != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return f10;
            default:
                Object e = f1.a3.e(yVar, null, null, new b1.a(yVar, (d9.x) this.f1440c, this.f1439b, (b1.d) this.f1441d), cVar, 7);
                if (e != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return e;
        }
    }

    public a7(k2.z0 z0Var, k2.h1 h1Var, k2.z0 z0Var2) {
        this.f1439b = z0Var;
        this.f1441d = h1Var;
        this.f1440c = z0Var2;
    }
}
