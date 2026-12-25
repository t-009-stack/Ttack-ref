package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ik extends j8.i implements r8.e {
    public int T;
    public final /* synthetic */ t3 U;
    public final /* synthetic */ np V;
    public final /* synthetic */ String W;
    public final /* synthetic */ long X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ long Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f1792a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f1793b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f1794c0;

    /* renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f1795d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik(t3 t3Var, np npVar, String str, long j7, long j9, long j10, k2.z0 z0Var, k2.z0 z0Var2, k2.z0 z0Var3, k2.z0 z0Var4, h8.c cVar) {
        super(2, cVar);
        this.U = t3Var;
        this.V = npVar;
        this.W = str;
        this.X = j7;
        this.Y = j9;
        this.Z = j10;
        this.f1792a0 = z0Var;
        this.f1793b0 = z0Var2;
        this.f1794c0 = z0Var3;
        this.f1795d0 = z0Var4;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((ik) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new ik(this.U, this.V, this.W, this.X, this.Y, this.Z, this.f1792a0, this.f1793b0, this.f1794c0, this.f1795d0, cVar);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        int i10 = this.T;
        if (i10 != 0) {
            if (i10 == 1) {
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            k9.e eVar = d9.j0.f2961a;
            hk hkVar = new hk(this.U, this.V, this.W, this.X, this.Y, this.Z, this.f1792a0, this.f1793b0, this.f1794c0, this.f1795d0, null);
            this.T = 1;
            if (d9.z.z(eVar, hkVar, this) == aVar) {
                return aVar;
            }
        }
        return c8.a0.f1343a;
    }
}
