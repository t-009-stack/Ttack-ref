package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n7 {
    public static final n7 P;
    public static final n7 Q;
    public static final n7 R;
    public static final n7 S;
    public static final n7 T;
    public static final /* synthetic */ n7[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.oxprobabillity.hardtack.n7] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.oxprobabillity.hardtack.n7] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.oxprobabillity.hardtack.n7] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, com.oxprobabillity.hardtack.n7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, com.oxprobabillity.hardtack.n7] */
    static {
        ?? r02 = new Enum("waiting", 0);
        P = r02;
        ?? r12 = new Enum("running", 1);
        Q = r12;
        ?? r22 = new Enum("paused", 2);
        R = r22;
        ?? r32 = new Enum("checking", 3);
        S = r32;
        ?? r4 = new Enum("failed", 4);
        T = r4;
        n7[] n7VarArr = {r02, r12, r22, r32, r4};
        U = n7VarArr;
        f2.e.t(n7VarArr);
    }

    public static n7 valueOf(String str) {
        return (n7) Enum.valueOf(n7.class, str);
    }

    public static n7[] values() {
        return (n7[]) U.clone();
    }
}
