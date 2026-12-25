package com.oxprobabillity.hardtack;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class gm implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1679a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hl f1680b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f1681c;

    public /* synthetic */ gm(hl hlVar, float f10, int i10) {
        this.f1679a = i10;
        this.f1680b = hlVar;
        this.f1681c = f10;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(r3.y yVar, h8.c cVar) {
        switch (this.f1679a) {
            case 0:
                Object e = f1.a3.e(yVar, null, null, new b1.p1(this.f1680b, this.f1681c, 1), cVar, 7);
                if (e != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return e;
            default:
                Object f10 = f1.b3.f(yVar, new hm(this.f1680b, this.f1681c, null), cVar);
                if (f10 != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return f10;
        }
    }
}
