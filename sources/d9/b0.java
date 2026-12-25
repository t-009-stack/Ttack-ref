package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final e0 f2955a;

    static {
        String str;
        boolean z3;
        e0 e0Var;
        int i10 = i9.u.f4884a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            z3 = Boolean.parseBoolean(str);
        } else {
            z3 = false;
        }
        if (!z3) {
            e0Var = a0.Y;
        } else {
            k9.e eVar = j0.f2961a;
            e9.d dVar = i9.n.f4879a;
            e9.d dVar2 = dVar.U;
            e0Var = dVar;
            if (dVar == null) {
                e0Var = a0.Y;
            }
        }
        f2955a = e0Var;
    }
}
