package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class nd {
    public static final nd P;
    public static final nd Q;
    public static final nd R;
    public static final /* synthetic */ nd[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.oxprobabillity.hardtack.nd] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.oxprobabillity.hardtack.nd] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.oxprobabillity.hardtack.nd] */
    static {
        ?? r02 = new Enum("off", 0);
        P = r02;
        ?? r12 = new Enum("position", 1);
        Q = r12;
        ?? r22 = new Enum("heading", 2);
        R = r22;
        nd[] ndVarArr = {r02, r12, r22};
        S = ndVarArr;
        f2.e.t(ndVarArr);
    }

    public static nd valueOf(String str) {
        return (nd) Enum.valueOf(nd.class, str);
    }

    public static nd[] values() {
        return (nd[]) S.clone();
    }
}
