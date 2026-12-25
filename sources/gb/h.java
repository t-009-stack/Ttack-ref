package gb;

import android.util.Pair;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends Pair {
    @Override // android.util.Pair
    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (!((Integer) ((Pair) this).first).equals(((Pair) hVar).first) || !((Integer) ((Pair) this).second).equals(((Pair) hVar).second)) {
                if (((Integer) ((Pair) this).first).equals(((Pair) hVar).second) && ((Integer) ((Pair) this).second).equals(((Pair) hVar).first)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
