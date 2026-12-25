package com.oxprobabillity.hardtack;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k6 implements PointerInputEventHandler {

    /* renamed from: b, reason: collision with root package name */
    public static final k6 f1862b = new k6(0);

    /* renamed from: c, reason: collision with root package name */
    public static final k6 f1863c = new k6(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1864a;

    public /* synthetic */ k6(int i10) {
        this.f1864a = i10;
    }

    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object, s8.r] */
    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(r3.y yVar, h8.c cVar) {
        int i10 = this.f1864a;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                ?? obj = new Object();
                a8.m mVar = new a8.m(8, (Object) obj);
                a8.u uVar = new a8.u(17, obj, yVar);
                j6 j6Var = new j6(obj, 0);
                float f10 = f1.h0.f3364a;
                Object f11 = f1.b3.f(yVar, new f1.e0(mVar, j6Var, uVar, new f.c(1), (h8.c) null), cVar);
                i8.a aVar = i8.a.P;
                if (f11 != aVar) {
                    f11 = a0Var;
                }
                if (f11 == aVar) {
                    return f11;
                }
                return a0Var;
            default:
                Object e = f1.a3.e(yVar, null, null, new vc(11), cVar, 7);
                if (e == i8.a.P) {
                    return e;
                }
                return a0Var;
        }
    }
}
