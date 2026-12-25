package androidx.camera.core.internal.compat.quirk;

import f0.u2;
import f0.v1;
import f0.w2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import z.e1;
import z.p1;
import z.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements v1 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f423a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    public static boolean b(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.size() == 3) {
            Iterator it = linkedHashSet.iterator();
            boolean z3 = false;
            boolean z10 = false;
            boolean z11 = false;
            while (it.hasNext()) {
                p1 p1Var = (p1) it.next();
                if (p1Var instanceof e1) {
                    z3 = true;
                } else if (p1Var instanceof r0) {
                    z11 = true;
                } else if (p1Var.f10525g.a(u2.D)) {
                    if (p1Var.f10525g.n() == w2.S) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            if (z3 && z10 && z11) {
                return true;
            }
        }
        return false;
    }
}
