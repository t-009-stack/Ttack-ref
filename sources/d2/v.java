package d2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v {
    public static final v P;
    public static final v Q;
    public static final /* synthetic */ v[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, d2.v] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, d2.v] */
    static {
        ?? r02 = new Enum("EditableText", 0);
        P = r02;
        ?? r12 = new Enum("StaticText", 1);
        Q = r12;
        v[] vVarArr = {r02, r12};
        R = vVarArr;
        f2.e.t(vVarArr);
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) R.clone();
    }
}
