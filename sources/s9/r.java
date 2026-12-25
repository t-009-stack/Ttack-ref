package s9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {
    public static final r R;
    public static final r S;
    public static final r T;
    public static final r U;
    public static final /* synthetic */ r[] V;
    public static final /* synthetic */ k8.b W;
    public final char P;
    public final char Q;

    static {
        r rVar = new r("OBJ", 0, '{', '}');
        R = rVar;
        r rVar2 = new r("LIST", 1, '[', ']');
        S = rVar2;
        r rVar3 = new r("MAP", 2, '{', '}');
        T = rVar3;
        r rVar4 = new r("POLY_OBJ", 3, '[', ']');
        U = rVar4;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4};
        V = rVarArr;
        W = f2.e.t(rVarArr);
    }

    public r(String str, int i10, char c10, char c11) {
        this.P = c10;
        this.Q = c11;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) V.clone();
    }
}
