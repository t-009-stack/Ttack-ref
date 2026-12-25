package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class v1 {

    /* renamed from: a, reason: collision with root package name */
    public static final y0.w f9070a;

    /* renamed from: b, reason: collision with root package name */
    public static final t1[] f9071b;

    static {
        y0.w wVar = new y0.w(8);
        t1.f9063a.getClass();
        u1 u1Var = s1.f9059g;
        wVar.i(1, u1Var);
        u1 u1Var2 = s1.f9058f;
        wVar.i(2, u1Var2);
        u1 u1Var3 = s1.f9055b;
        wVar.i(4, u1Var3);
        u1 u1Var4 = s1.f9057d;
        wVar.i(8, u1Var4);
        u1 u1Var5 = s1.f9060h;
        wVar.i(16, u1Var5);
        u1 u1Var6 = s1.e;
        wVar.i(32, u1Var6);
        u1 u1Var7 = s1.f9061i;
        wVar.i(64, u1Var7);
        u1 u1Var8 = s1.f9056c;
        wVar.i(128, u1Var8);
        f9070a = wVar;
        f9071b = new t1[]{u1Var, u1Var2, u1Var3, u1Var7, u1Var5, u1Var6, u1Var4, s1.f9062j, u1Var8};
    }

    public static final void a(x3.k0 k0Var, n nVar, long j7, int i10, int i11) {
        if (!x.g(j7, -1L)) {
            k0Var.a(nVar.b(), (int) ((j7 >>> 48) & 65535));
            k0Var.a(nVar.d(), (int) ((j7 >>> 32) & 65535));
            k0Var.a(nVar.c(), i10 - ((int) ((j7 >>> 16) & 65535)));
            k0Var.a(nVar.a(), i11 - ((int) (j7 & 65535)));
        }
    }
}
