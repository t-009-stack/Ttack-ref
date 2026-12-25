package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ProcessLifecycleInitializer implements j6.b {
    @Override // j6.b
    public final List a() {
        return d8.v.P;
    }

    @Override // j6.b
    public final Object b(Context context) {
        s8.j.f("context", context);
        j6.a c10 = j6.a.c(context);
        s8.j.e("getInstance(...)", c10);
        if (c10.f5493b.contains(ProcessLifecycleInitializer.class)) {
            if (!q.f487a.getAndSet(true)) {
                Context applicationContext = context.getApplicationContext();
                s8.j.d("null cannot be cast to non-null type android.app.Application", applicationContext);
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new p());
            }
            f0 f0Var = f0.W;
            f0Var.getClass();
            f0Var.T = new Handler();
            f0Var.U.d(n.ON_CREATE);
            Context applicationContext2 = context.getApplicationContext();
            s8.j.d("null cannot be cast to non-null type android.app.Application", applicationContext2);
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(new e0(f0Var));
            return f0Var;
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
    }
}
