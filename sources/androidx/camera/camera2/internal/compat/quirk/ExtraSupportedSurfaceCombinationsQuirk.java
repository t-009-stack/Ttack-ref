package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import f0.k2;
import f0.l2;
import f0.n2;
import f0.o2;
import f0.v1;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements v1 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2 f394a;

    /* renamed from: b, reason: collision with root package name */
    public static final k2 f395b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashSet f396c;

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f397d;

    static {
        k2 k2Var = new k2();
        n2 n2Var = n2.Q;
        l2 l2Var = l2.R;
        k2Var.a(o2.a(n2Var, l2Var));
        n2 n2Var2 = n2.P;
        l2 l2Var2 = l2.U;
        k2Var.a(o2.a(n2Var2, l2Var2));
        l2 l2Var3 = l2.f3239b0;
        k2Var.a(o2.a(n2Var, l2Var3));
        f394a = k2Var;
        k2 k2Var2 = new k2();
        y.f(n2Var2, l2Var2, k2Var2, n2Var2, l2Var);
        k2Var2.a(o2.a(n2Var, l2Var3));
        f395b = k2Var2;
        f396c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO", "PIXEL 9", "PIXEL 9 PRO", "PIXEL 9 PRO XL", "PIXEL 9 PRO FOLD"));
        f397d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26", "SM-S931", "SM-S936", "SM-S937", "SM-S938", "SCG31", "SCG32", "SC-51F", "SC-52F"));
    }

    public static boolean b() {
        if ("samsung".equalsIgnoreCase(Build.BRAND)) {
            String upperCase = Build.MODEL.toUpperCase(Locale.US);
            Iterator it = f397d.iterator();
            while (it.hasNext()) {
                if (upperCase.startsWith((String) it.next())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
