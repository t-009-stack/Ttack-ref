package com.oxprobabillity.hardtack;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ti extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data;
        s8.j.f("c", context);
        s8.j.f("i", intent);
        k2.j1 j1Var = ui.f2238a;
        String str = null;
        if (!s8.j.b(intent.getAction(), "android.intent.action.MEDIA_MOUNTED") && (data = intent.getData()) != null) {
            str = data.getLastPathSegment();
        }
        ui.p(str);
    }
}
