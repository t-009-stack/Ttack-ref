package n4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x {
    public static final x P;
    public static final x Q;
    public static final x R;
    public static final x S;
    public static final /* synthetic */ x[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [n4.x, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [n4.x, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [n4.x, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [n4.x, java.lang.Enum] */
    static {
        ?? r02 = new Enum("StartInput", 0);
        P = r02;
        ?? r12 = new Enum("StopInput", 1);
        Q = r12;
        ?? r22 = new Enum("ShowKeyboard", 2);
        R = r22;
        ?? r32 = new Enum("HideKeyboard", 3);
        S = r32;
        x[] xVarArr = {r02, r12, r22, r32};
        T = xVarArr;
        f2.e.t(xVarArr);
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) T.clone();
    }
}
