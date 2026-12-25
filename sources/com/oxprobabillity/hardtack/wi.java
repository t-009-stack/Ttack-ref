package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class wi {
    public static final lp T;
    public static final double[] U;
    public static final double[] V;
    public static final wi W;
    public static final wi X;
    public static final /* synthetic */ wi[] Y;
    public static final /* synthetic */ k8.b Z;
    public final String P;
    public final String Q;
    public final double[] R;
    public final double[] S;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, com.oxprobabillity.hardtack.lp] */
    static {
        wi wiVar = new wi("mercury", 0, "Mercury", "Planet, always low near the sun", new double[]{0.38709927d, 0.20563593d, 7.00497902d, 252.2503235d, 77.45779628d, 48.33076593d}, new double[]{3.7E-7d, 1.906E-5d, -0.00594749d, 149472.67411175d, 0.16047689d, -0.12534081d});
        wi wiVar2 = new wi("venus", 1, "Venus", "Planet, brighter than any star", new double[]{0.72333566d, 0.00677672d, 3.39467605d, 181.9790995d, 131.60246718d, 76.67984255d}, new double[]{3.9E-6d, -4.107E-5d, -7.889E-4d, 58517.81538729d, 0.00268329d, -0.27769418d});
        wi wiVar3 = new wi("mars", 2, "Mars", "Planet, reddish", new double[]{1.52371034d, 0.0933941d, 1.84969142d, -4.55343205d, -23.94362959d, 49.55953891d}, new double[]{1.847E-5d, 7.882E-5d, -0.00813131d, 19140.30268499d, 0.44441088d, -0.29257343d});
        W = wiVar3;
        wi wiVar4 = new wi("jupiter", 3, "Jupiter", "Planet, very bright and steady", new double[]{5.202887d, 0.04838624d, 1.30439695d, 34.39644051d, 14.72847983d, 100.47390909d}, new double[]{-1.1607E-4d, -1.3253E-4d, -0.00183714d, 3034.74612775d, 0.21252668d, 0.20469106d});
        wi wiVar5 = new wi("saturn", 4, "Saturn", "Planet, steady yellowish light", new double[]{9.53667594d, 0.05386179d, 2.48599187d, 49.95424423d, 92.59887831d, 113.66242448d}, new double[]{-0.0012506d, -5.0991E-4d, 0.00193609d, 1222.49362201d, -0.41897216d, -0.28867794d});
        X = wiVar5;
        wi[] wiVarArr = {wiVar, wiVar2, wiVar3, wiVar4, wiVar5};
        Y = wiVarArr;
        Z = f2.e.t(wiVarArr);
        T = new Object();
        U = new double[]{1.00000261d, 0.01671123d, -1.531E-5d, 100.46457166d, 102.93768193d, 0.0d};
        V = new double[]{5.62E-6d, -4.392E-5d, -0.01294668d, 35999.37244981d, 0.32327364d, 0.0d};
    }

    public wi(String str, int i10, String str2, String str3, double[] dArr, double[] dArr2) {
        this.P = str2;
        this.Q = str3;
        this.R = dArr;
        this.S = dArr2;
    }

    public static wi valueOf(String str) {
        return (wi) Enum.valueOf(wi.class, str);
    }

    public static wi[] values() {
        return (wi[]) Y.clone();
    }
}
