package com.oxprobabillity.hardtack;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class fm implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f1652a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hl f1653b;

    public fm(hl hlVar) {
        wc wcVar = wc.f2330a;
        this.f1653b = hlVar;
        this.f1652a = new float[9];
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00b8  */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSensorChanged(android.hardware.SensorEvent r39) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.fm.onSensorChanged(android.hardware.SensorEvent):void");
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
