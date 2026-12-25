package f3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 {
    public static final h0 P;
    public static final /* synthetic */ h0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, f3.h0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, f3.h0] */
    static {
        ?? r02 = new Enum("CounterClockwise", 0);
        P = r02;
        h0[] h0VarArr = {r02, new Enum("Clockwise", 1)};
        Q = h0VarArr;
        f2.e.t(h0VarArr);
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) Q.clone();
    }
}
