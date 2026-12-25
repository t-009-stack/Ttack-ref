package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q {
    public static final q S;
    public static final q T;
    public static final /* synthetic */ q[] U;
    public static final /* synthetic */ k8.b V;
    public final String P;
    public final String Q;
    public final String R;

    static {
        q qVar = new q(0, "system", "Automatic", "Follows the phone", "circle.lefthalf.filled");
        q qVar2 = new q(1, "dark", "Dark", "Black background, saves battery", "moon.fill");
        S = qVar2;
        q qVar3 = new q(2, "day", "Daylight", "High contrast for full sun", "sun.max.fill");
        q qVar4 = new q(3, "night", "Night vision", "Red only, keeps your eyes used to the dark", "eye.fill");
        T = qVar4;
        q[] qVarArr = {qVar, qVar2, qVar3, qVar4};
        U = qVarArr;
        V = f2.e.t(qVarArr);
    }

    public q(int i10, String str, String str2, String str3, String str4) {
        this.P = str2;
        this.Q = str3;
        this.R = str4;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) U.clone();
    }
}
