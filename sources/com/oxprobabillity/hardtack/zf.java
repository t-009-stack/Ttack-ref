package com.oxprobabillity.hardtack;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class zf implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f2441a;

    public zf(k2.z0 z0Var) {
        this.f2441a = z0Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        s8.j.f("e", sensorEvent);
        r8.c cVar = (r8.c) this.f2441a.getValue();
        float[] fArr = sensorEvent.values;
        s8.j.e("values", fArr);
        cVar.g(fArr);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
