package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y1 {
    public static final y1 P;
    public static final y1 Q;
    public static final y1 R;
    public static final /* synthetic */ y1[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.oxprobabillity.hardtack.y1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.oxprobabillity.hardtack.y1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.oxprobabillity.hardtack.y1] */
    static {
        ?? r02 = new Enum("waiting", 0);
        P = r02;
        ?? r12 = new Enum("carried", 1);
        Q = r12;
        ?? r22 = new Enum("delivered", 2);
        R = r22;
        y1[] y1VarArr = {r02, r12, r22};
        S = y1VarArr;
        f2.e.t(y1VarArr);
    }

    public static y1 valueOf(String str) {
        return (y1) Enum.valueOf(y1.class, str);
    }

    public static y1[] values() {
        return (y1[]) S.clone();
    }
}
