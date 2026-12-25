package a8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {
    public static final i Q;
    public static final i R;
    public static final i S;
    public static final /* synthetic */ i[] T;
    public static final /* synthetic */ k8.b U;
    public final int P;

    static {
        i iVar = new i("CARD", 0, 1);
        Q = iVar;
        i iVar2 = new i("ROOM", 1, 2);
        R = iVar2;
        i iVar3 = new i("SEALED", 2, 3);
        S = iVar3;
        i[] iVarArr = {iVar, iVar2, iVar3};
        T = iVarArr;
        U = f2.e.t(iVarArr);
    }

    public i(String str, int i10, int i11) {
        this.P = i11;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) T.clone();
    }
}
