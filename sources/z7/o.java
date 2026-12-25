package z7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {
    public static final o P;
    public static final o Q;
    public static final o R;
    public static final o S;
    public static final o T;
    public static final o U;
    public static final /* synthetic */ o[] V;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, z7.o] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, z7.o] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, z7.o] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, z7.o] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, z7.o] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, z7.o] */
    static {
        ?? r02 = new Enum("UNKNOWN", 0);
        P = r02;
        ?? r12 = new Enum("ON", 1);
        Q = r12;
        ?? r22 = new Enum("OFF", 2);
        R = r22;
        ?? r32 = new Enum("DENIED", 3);
        S = r32;
        ?? r4 = new Enum("UNSUPPORTED", 4);
        T = r4;
        ?? r52 = new Enum("LOCATION_OFF", 5);
        U = r52;
        o[] oVarArr = {r02, r12, r22, r32, r4, r52};
        V = oVarArr;
        f2.e.t(oVarArr);
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) V.clone();
    }
}
