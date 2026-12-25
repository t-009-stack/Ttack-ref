package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class xh {
    public static final lp S;
    public static final xh T;
    public static final /* synthetic */ xh[] U;
    public static final /* synthetic */ k8.b V;
    public final int P;
    public final String Q;
    public final String R;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, com.oxprobabillity.hardtack.lp] */
    static {
        xh xhVar = new xh(0, 12, "land", "Land", "Rivers, forests, fields and towns.");
        T = xhVar;
        xh[] xhVarArr = {xhVar, new xh(1, 14, "streets", "Streets", "Blocks, roads and big buildings."), new xh(2, 16, "houses", "Houses", "Single houses, yards and tracks.")};
        U = xhVarArr;
        V = f2.e.t(xhVarArr);
        S = new Object();
    }

    public xh(int i10, int i11, String str, String str2, String str3) {
        this.P = i11;
        this.Q = str2;
        this.R = str3;
    }

    public static xh valueOf(String str) {
        return (xh) Enum.valueOf(xh.class, str);
    }

    public static xh[] values() {
        return (xh[]) U.clone();
    }
}
