package org.maplibre.android.location;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.view.WindowManager;
import java.util.ArrayList;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v implements b, SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final WindowManager f7229a;

    /* renamed from: b, reason: collision with root package name */
    public final SensorManager f7230b;

    /* renamed from: d, reason: collision with root package name */
    public final Sensor f7232d;
    public final Sensor e;

    /* renamed from: f, reason: collision with root package name */
    public final Sensor f7233f;

    /* renamed from: i, reason: collision with root package name */
    public float[] f7236i;

    /* renamed from: j, reason: collision with root package name */
    public float f7237j;

    /* renamed from: k, reason: collision with root package name */
    public int f7238k;

    /* renamed from: l, reason: collision with root package name */
    public long f7239l;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f7231c = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final float[] f7234g = new float[4];

    /* renamed from: h, reason: collision with root package name */
    public final float[] f7235h = new float[9];

    /* renamed from: m, reason: collision with root package name */
    public float[] f7240m = new float[3];

    /* renamed from: n, reason: collision with root package name */
    public float[] f7241n = new float[3];

    public v(WindowManager windowManager, SensorManager sensorManager) {
        this.f7229a = windowManager;
        this.f7230b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(11);
        this.f7232d = defaultSensor;
        if (defaultSensor == null) {
            Logger.d("Mbgl-LocationComponentCompassEngine", "Rotation vector sensor not supported on device, falling back to accelerometer and magnetic field.");
            this.e = sensorManager.getDefaultSensor(1);
            this.f7233f = sensorManager.getDefaultSensor(2);
        }
    }

    @Override // org.maplibre.android.location.b
    public final float a() {
        return this.f7237j;
    }

    @Override // org.maplibre.android.location.b
    public final void b(s sVar) {
        ArrayList arrayList = this.f7231c;
        arrayList.remove(sVar);
        if (arrayList.isEmpty()) {
            SensorManager sensorManager = this.f7230b;
            Sensor sensor = this.f7232d;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
            } else {
                sensorManager.unregisterListener(this, this.e);
                sensorManager.unregisterListener(this, this.f7233f);
            }
        }
    }

    @Override // org.maplibre.android.location.b
    public final void c(s sVar) {
        ArrayList arrayList = this.f7231c;
        if (arrayList.isEmpty()) {
            SensorManager sensorManager = this.f7230b;
            Sensor sensor = this.f7232d;
            if (sensor != null) {
                sensorManager.registerListener(this, sensor, 100000);
            } else {
                sensorManager.registerListener(this, this.e, 100000);
                sensorManager.registerListener(this, this.f7233f, 100000);
            }
        }
        arrayList.add(sVar);
    }

    public final void d() {
        int i10;
        int i11;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime < this.f7239l) {
            return;
        }
        float[] fArr = this.f7236i;
        float[] fArr2 = this.f7235h;
        if (fArr != null) {
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        } else {
            SensorManager.getRotationMatrix(fArr2, null, this.f7240m, this.f7241n);
        }
        WindowManager windowManager = this.f7229a;
        int rotation = windowManager.getDefaultDisplay().getRotation();
        int i12 = 130;
        int i13 = 129;
        if (rotation != 1) {
            if (rotation != 2) {
                if (rotation != 3) {
                    i10 = 2;
                    i11 = 1;
                } else {
                    i11 = 130;
                    i10 = 1;
                }
            } else {
                i10 = 130;
                i11 = 129;
            }
        } else {
            i10 = 129;
            i11 = 2;
        }
        float[] fArr3 = new float[9];
        SensorManager.remapCoordinateSystem(fArr2, i11, i10, fArr3);
        float[] fArr4 = new float[3];
        SensorManager.getOrientation(fArr3, fArr4);
        double d10 = fArr4[1];
        if (d10 < -0.7853981633974483d) {
            int rotation2 = windowManager.getDefaultDisplay().getRotation();
            if (rotation2 != 1) {
                if (rotation2 != 2) {
                    if (rotation2 != 3) {
                        i13 = 3;
                        i12 = 1;
                    } else {
                        i13 = 1;
                        i12 = 131;
                    }
                } else {
                    i12 = 129;
                    i13 = 131;
                }
            } else {
                i12 = 3;
            }
        } else if (d10 > 0.7853981633974483d) {
            int rotation3 = windowManager.getDefaultDisplay().getRotation();
            if (rotation3 != 1) {
                if (rotation3 != 2) {
                    if (rotation3 != 3) {
                        i12 = 1;
                        i13 = 131;
                    } else {
                        i12 = 3;
                        i13 = 1;
                    }
                } else {
                    i12 = 129;
                    i13 = 3;
                }
            }
            i12 = 131;
        } else if (Math.abs(fArr4[2]) > 1.5707963267948966d) {
            int rotation4 = windowManager.getDefaultDisplay().getRotation();
            if (rotation4 != 1) {
                if (rotation4 != 2) {
                    if (rotation4 != 3) {
                        i13 = 130;
                        i12 = 1;
                    } else {
                        i12 = 2;
                        i13 = 1;
                    }
                } else {
                    i12 = 129;
                    i13 = 2;
                }
            }
        } else {
            i12 = i11;
            i13 = i10;
        }
        SensorManager.remapCoordinateSystem(fArr2, i12, i13, fArr3);
        SensorManager.getOrientation(fArr3, fArr4);
        int i14 = 0;
        float degrees = (float) Math.toDegrees(fArr4[0]);
        ArrayList arrayList = this.f7231c;
        int size = arrayList.size();
        while (i14 < size) {
            Object obj = arrayList.get(i14);
            i14++;
            ((s) obj).f7202a.h(degrees);
        }
        this.f7237j = degrees;
        this.f7239l = elapsedRealtime + 500;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
        if (this.f7238k != i10) {
            ArrayList arrayList = this.f7231c;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                ((s) obj).getClass();
            }
            this.f7238k = i10;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f7238k == 0) {
            Logger.d("Mbgl-LocationComponentCompassEngine", "Compass sensor is unreliable, device calibration is needed.");
        }
        int type = sensorEvent.sensor.getType();
        float[] fArr = this.f7234g;
        int i10 = 0;
        if (type == 11) {
            float[] fArr2 = sensorEvent.values;
            if (fArr2.length > 4) {
                System.arraycopy(fArr2, 0, fArr, 0, 4);
            } else {
                fArr = fArr2;
            }
            this.f7236i = fArr;
            d();
            return;
        }
        if (sensorEvent.sensor.getType() == 1) {
            float[] fArr3 = sensorEvent.values;
            if (fArr3.length > 4) {
                System.arraycopy(fArr3, 0, fArr, 0, 4);
            } else {
                fArr = fArr3;
            }
            float[] fArr4 = this.f7240m;
            if (fArr4 != null) {
                while (i10 < fArr.length) {
                    float f10 = fArr4[i10];
                    fArr4[i10] = a1.a.a(fArr[i10], f10, 0.45f, f10);
                    i10++;
                }
                fArr = fArr4;
            }
            this.f7240m = fArr;
            d();
            return;
        }
        if (sensorEvent.sensor.getType() == 2) {
            float[] fArr5 = sensorEvent.values;
            if (fArr5.length > 4) {
                System.arraycopy(fArr5, 0, fArr, 0, 4);
            } else {
                fArr = fArr5;
            }
            float[] fArr6 = this.f7241n;
            if (fArr6 != null) {
                while (i10 < fArr.length) {
                    float f11 = fArr6[i10];
                    fArr6[i10] = a1.a.a(fArr[i10], f11, 0.45f, f11);
                    i10++;
                }
                fArr = fArr6;
            }
            this.f7241n = fArr;
            d();
        }
    }
}
