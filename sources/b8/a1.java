package b8;

import java.io.IOException;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a1 extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(String str, Throwable th) {
        super(d1.b("The book file could not be read ({0}).", str), th);
        s8.j.f("what", str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(int i10) {
        super(d1.b("This file is not an offline book (.zim).", new String[0]), null);
        switch (i10) {
            case Logger.DEBUG /* 3 */:
                super(d1.b("The book file is incomplete. Download it again.", new String[0]), null);
                return;
            default:
                return;
        }
    }

    public a1(String str, Exception exc) {
        super(d1.b("The book file is damaged ({0}).", str), exc);
    }
}
