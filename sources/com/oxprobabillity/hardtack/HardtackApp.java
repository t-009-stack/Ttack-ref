package com.oxprobabillity.hardtack;

import android.app.Application;
import android.content.res.Configuration;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class HardtackApp extends Application {
    public static final /* synthetic */ int P = 0;

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        s8.j.f("c", configuration);
        super.onConfigurationChanged(configuration);
        jb.n(null, 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0041, code lost:
    
        r4 = r4.getApplicationLocales();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.List] */
    @Override // android.app.Application
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.HardtackApp.onCreate():void");
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        if (i10 >= 40) {
            HashMap hashMap = nb.f1952f;
            synchronized (hashMap) {
                Collection values = hashMap.values();
                s8.j.e("<get-values>(...)", values);
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    ((b8.y0) it.next()).u();
                }
            }
            k2.j1 j1Var = l8.f1892a;
            if (!l8.f1893b) {
                l8.i();
            }
        }
    }
}
