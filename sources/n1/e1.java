package n1;

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e1 {

    /* renamed from: a, reason: collision with root package name */
    public static final d1 f6738a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        d1 d1Var;
        String str = Build.FINGERPRINT;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            s8.j.e("toLowerCase(...)", lowerCase);
            if (lowerCase.equals("robolectric")) {
                d1Var = new Object();
                f6738a = d1Var;
            }
        }
        d1Var = null;
        f6738a = d1Var;
    }
}
