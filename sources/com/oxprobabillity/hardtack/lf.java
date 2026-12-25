package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class lf {
    public static final lf R;
    public static final lf S;
    public static final lf T;
    public static final lf U;
    public static final lf V;
    public static final /* synthetic */ lf[] W;
    public static final /* synthetic */ k8.b X;
    public final String P;
    public final String Q;

    static {
        lf lfVar = new lf(0, "book", "Library", "books.vertical.fill");
        R = lfVar;
        lf lfVar2 = new lf(1, "map", "Maps", "map.fill");
        S = lfVar2;
        lf lfVar3 = new lf(2, "model", "AI", "sparkles");
        T = lfVar3;
        lf lfVar4 = new lf(3, "code", "Code", "chevron.left.forwardslash.chevron.right");
        U = lfVar4;
        lf lfVar5 = new lf(4, "document", "Documents", "doc.text.fill");
        V = lfVar5;
        lf[] lfVarArr = {lfVar, lfVar2, lfVar3, lfVar4, lfVar5};
        W = lfVarArr;
        X = f2.e.t(lfVarArr);
    }

    public lf(int i10, String str, String str2, String str3) {
        this.P = str2;
        this.Q = str3;
    }

    public static k8.b b() {
        return X;
    }

    public static lf valueOf(String str) {
        return (lf) Enum.valueOf(lf.class, str);
    }

    public static lf[] values() {
        return (lf[]) W.clone();
    }

    public final long a() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            throw new RuntimeException();
                        }
                    } else {
                        return pn.b().f1937p;
                    }
                } else {
                    return pn.b().f1936o;
                }
            } else {
                return pn.b().f1935n;
            }
        }
        return pn.b().f1934m;
    }
}
