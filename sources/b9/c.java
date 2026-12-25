package b9;

import java.util.concurrent.TimeUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {
    public static final c Q;
    public static final c R;
    public static final c S;
    public static final c T;
    public static final c U;
    public static final c V;
    public static final /* synthetic */ c[] W;
    public final TimeUnit P;

    static {
        c cVar = new c("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        Q = cVar;
        c cVar2 = new c("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        c cVar3 = new c("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        R = cVar3;
        c cVar4 = new c("SECONDS", 3, TimeUnit.SECONDS);
        S = cVar4;
        c cVar5 = new c("MINUTES", 4, TimeUnit.MINUTES);
        T = cVar5;
        c cVar6 = new c("HOURS", 5, TimeUnit.HOURS);
        U = cVar6;
        c cVar7 = new c("DAYS", 6, TimeUnit.DAYS);
        V = cVar7;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
        W = cVarArr;
        f2.e.t(cVarArr);
    }

    public c(String str, int i10, TimeUnit timeUnit) {
        this.P = timeUnit;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) W.clone();
    }
}
