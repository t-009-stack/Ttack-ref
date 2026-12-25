package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.t;
import androidx.lifecycle.v;
import j6.a;
import j6.b;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import u5.h;
import u5.i;
import u5.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // j6.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // j6.b
    public final Object b(Context context) {
        Object obj;
        q qVar = new q(new m4.b(context, 2));
        qVar.f8715b = 1;
        if (h.f8692k == null) {
            synchronized (h.f8691j) {
                try {
                    if (h.f8692k == null) {
                        h.f8692k = new h(qVar);
                    }
                } finally {
                }
            }
        }
        a c10 = a.c(context);
        c10.getClass();
        synchronized (a.e) {
            try {
                obj = c10.f5492a.get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = c10.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        v g5 = ((t) obj).g();
        g5.a(new i(this, g5));
        return Boolean.TRUE;
    }
}
