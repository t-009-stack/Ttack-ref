package p3;

import android.view.KeyEvent;
import y2.r;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c {
    public static final long a(int i10) {
        long j7 = (i10 << 32) | (0 & 4294967295L);
        int i11 = a.F;
        return j7;
    }

    public static final long b(KeyEvent keyEvent) {
        return a(keyEvent.getKeyCode());
    }

    public static final int c(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                return 1;
            }
            return 0;
        }
        return 2;
    }

    public static final r d(r rVar, r8.c cVar) {
        return rVar.e(new d(cVar, null));
    }

    public static final r e(r rVar, r8.c cVar) {
        return rVar.e(new d(null, cVar));
    }
}
