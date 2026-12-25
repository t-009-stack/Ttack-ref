package h2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v5 {
    public static final v5 P;
    public static final v5 Q;
    public static final /* synthetic */ v5[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [h2.v5, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [h2.v5, java.lang.Enum] */
    static {
        ?? r02 = new Enum("THUMB", 0);
        P = r02;
        ?? r12 = new Enum("TRACK", 1);
        Q = r12;
        v5[] v5VarArr = {r02, r12};
        R = v5VarArr;
        f2.e.t(v5VarArr);
    }

    public static v5 valueOf(String str) {
        return (v5) Enum.valueOf(v5.class, str);
    }

    public static v5[] values() {
        return (v5[]) R.clone();
    }
}
