package androidx.profileinstaller;

import a4.a;
import android.content.Context;
import android.view.Choreographer;
import d6.f;
import j6.b;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // j6.b
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // j6.b
    public final Object b(Context context) {
        Choreographer.getInstance().postFrameCallback(new f(this, context.getApplicationContext()));
        return new a(22);
    }
}
