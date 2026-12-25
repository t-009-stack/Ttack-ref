package com.oxprobabillity.hardtack;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class so implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f2199a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f2200b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f2201c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f2202d;
    public final /* synthetic */ k2.z0 e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f2203f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d9.x f2204g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b1.d f2205h;

    public so(float f10, float f11, k2.z0 z0Var, k2.z0 z0Var2, k2.z0 z0Var3, k2.z0 z0Var4, d9.x xVar, b1.d dVar) {
        this.f2199a = f10;
        this.f2200b = f11;
        this.f2201c = z0Var;
        this.f2202d = z0Var2;
        this.e = z0Var3;
        this.f2203f = z0Var4;
        this.f2204g = xVar;
        this.f2205h = dVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final r3.y yVar, h8.c cVar) {
        final float f10 = this.f2199a;
        final float f11 = this.f2200b;
        final k2.z0 z0Var = this.f2201c;
        final k2.z0 z0Var2 = this.f2202d;
        final k2.z0 z0Var3 = this.e;
        final k2.z0 z0Var4 = this.f2203f;
        final d9.x xVar = this.f2204g;
        final b1.d dVar = this.f2205h;
        Object f12 = f1.h0.f(yVar, null, new r8.e() { // from class: com.oxprobabillity.hardtack.ro
            @Override // r8.e
            public final Object e(Object obj, Object obj2) {
                r3.u uVar = (r3.u) obj;
                e3.b bVar = (e3.b) obj2;
                s8.j.f("c", uVar);
                uVar.a();
                float intBitsToFloat = Float.intBitsToFloat((int) (bVar.f3041a >> 32));
                r3.l0 l0Var = (r3.l0) r3.y.this;
                float b10 = intBitsToFloat / (l0Var.b() * f10);
                float intBitsToFloat2 = Float.intBitsToFloat((int) (bVar.f3041a & 4294967295L)) / (l0Var.b() * f11);
                k2.z0 z0Var5 = z0Var;
                long f13 = e3.b.f((Float.floatToRawIntBits(b10) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), ((e3.b) z0Var5.getValue()).f3041a);
                float k10 = f2.e.k(Float.intBitsToFloat((int) (f13 >> 32)), 0.1f, 0.9f);
                float k11 = f2.e.k(Float.intBitsToFloat((int) (f13 & 4294967295L)), 0.12f, 0.86f);
                z0Var5.setValue(new e3.b((Float.floatToRawIntBits(k10) << 32) | (Float.floatToRawIntBits(k11) & 4294967295L)));
                k2.z0 z0Var6 = z0Var2;
                if (!((Boolean) z0Var6.getValue()).booleanValue()) {
                    Boolean bool = Boolean.FALSE;
                    k2.z0 z0Var7 = z0Var3;
                    z0Var7.setValue(bool);
                    k2.z0 z0Var8 = z0Var4;
                    if (((Boolean) z0Var8.getValue()).booleanValue() && !nn.n(z0Var5).isEmpty()) {
                        nn.C(xVar, z0Var7, z0Var5, z0Var8, z0Var6, dVar);
                    }
                }
                return c8.a0.f1343a;
            }
        }, cVar, 7);
        if (f12 == i8.a.P) {
            return f12;
        }
        return c8.a0.f1343a;
    }
}
