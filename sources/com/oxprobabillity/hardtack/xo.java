package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class xo {
    public static final xo P;
    public static final xo Q;
    public static final xo R;
    public static final xo S;
    public static final /* synthetic */ xo[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.oxprobabillity.hardtack.xo] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.oxprobabillity.hardtack.xo] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.oxprobabillity.hardtack.xo] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, com.oxprobabillity.hardtack.xo] */
    static {
        ?? r02 = new Enum("idle", 0);
        P = r02;
        ?? r12 = new Enum("loading", 1);
        Q = r12;
        ?? r22 = new Enum("permission", 2);
        R = r22;
        ?? r32 = new Enum("ready", 3);
        S = r32;
        xo[] xoVarArr = {r02, r12, r22, r32};
        T = xoVarArr;
        f2.e.t(xoVarArr);
    }

    public static xo valueOf(String str) {
        return (xo) Enum.valueOf(xo.class, str);
    }

    public static xo[] values() {
        return (xo[]) T.clone();
    }
}
