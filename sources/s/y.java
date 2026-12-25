package s;

import com.github.luben.zstd.BuildConfig;
import f0.k2;
import f0.l2;
import f0.n2;
import f0.o2;
import java.util.ArrayList;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract /* synthetic */ class y {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f8278a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14};

    public static k2 a(n2 n2Var, l2 l2Var, k2 k2Var, ArrayList arrayList, k2 k2Var2) {
        k2Var.a(o2.a(n2Var, l2Var));
        arrayList.add(k2Var2);
        return new k2();
    }

    public static k2 b(ArrayList arrayList, k2 k2Var) {
        arrayList.add(k2Var);
        return new k2();
    }

    public static String c(int i10, String str) {
        return str + i10;
    }

    public static String d(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static StringBuilder e(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    public static void f(n2 n2Var, l2 l2Var, k2 k2Var, n2 n2Var2, l2 l2Var2) {
        k2Var.a(o2.a(n2Var, l2Var));
        k2Var.a(o2.a(n2Var2, l2Var2));
    }

    public static /* synthetic */ String g(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return "RELEASED";
            case Logger.VERBOSE /* 2 */:
                return "RELEASING";
            case Logger.DEBUG /* 3 */:
                return "INITIALIZED";
            case Logger.INFO /* 4 */:
                return "PENDING_OPEN";
            case 5:
                return "OPENING_WITH_ERROR";
            case 6:
                return "CLOSING";
            case 7:
                return "REOPENING_QUIRK";
            case 8:
                return "REOPENING";
            case j1.d.f4947d /* 9 */:
                return "OPENING";
            case j1.d.f4948f /* 10 */:
                return "OPENED";
            case 11:
                return "CONFIGURED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int h(int i10) {
        if (i10 != 0) {
            return i10 - 1;
        }
        throw null;
    }

    public static /* synthetic */ String i(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return "RELEASED";
            case Logger.VERBOSE /* 2 */:
                return "RELEASING";
            case Logger.DEBUG /* 3 */:
                return "INITIALIZED";
            case Logger.INFO /* 4 */:
                return "PENDING_OPEN";
            case 5:
                return "OPENING_WITH_ERROR";
            case 6:
                return "CLOSING";
            case 7:
                return "REOPENING_QUIRK";
            case 8:
                return "REOPENING";
            case j1.d.f4947d /* 9 */:
                return "OPENING";
            case j1.d.f4948f /* 10 */:
                return "OPENED";
            case 11:
                return "CONFIGURED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String j(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return "UNINITIALIZED";
            case Logger.VERBOSE /* 2 */:
                return "RELEASED";
            case Logger.DEBUG /* 3 */:
                return "INITIALIZED";
            case Logger.INFO /* 4 */:
                return "GET_SURFACE";
            case 5:
                return "RELEASING";
            case 6:
                return "CLOSED";
            case 7:
                return "OPENING";
            case 8:
                return "OPENED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ int[] k(int i10) {
        int[] iArr = new int[i10];
        System.arraycopy(f8278a, 0, iArr, 0, i10);
        return iArr;
    }
}
