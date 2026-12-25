package org.maplibre.android.style.layers;

import com.google.gson.JsonElement;
import f2.d;
import h.a;
import org.maplibre.android.style.types.Formatted;
import sb.e;
import tb.b;
import tb.c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class Layer {

    /* renamed from: a, reason: collision with root package name */
    public boolean f7505a;

    @a
    private boolean invalidated;

    @a
    private long nativePtr;

    static {
        za.a.a();
    }

    @a
    public Layer(long j7) {
        a();
        this.nativePtr = j7;
    }

    public static void a() {
        d.i("Mbgl-Layer");
    }

    @a
    private native JsonElement nativeGetVisibilityExpression();

    public final String b() {
        a();
        return nativeGetId();
    }

    public final long c() {
        return this.nativePtr;
    }

    public final void d(c... cVarArr) {
        if (!this.f7505a) {
            a();
            if (cVarArr.length != 0) {
                for (c cVar : cVarArr) {
                    Object obj = cVar.f8617b;
                    String str = cVar.f8616a;
                    if (obj instanceof e) {
                        obj = ((e) obj).f();
                    } else if (obj instanceof Formatted) {
                        obj = ((Formatted) obj).toArray();
                    }
                    if (cVar instanceof b) {
                        nativeSetPaintProperty(str, obj);
                    } else {
                        nativeSetLayoutProperty(str, obj);
                    }
                }
            }
        }
    }

    @a
    public native void finalize() throws Throwable;

    @a
    public native JsonElement nativeGetFilter();

    @a
    public native String nativeGetId();

    @a
    public native float nativeGetMaxZoom();

    @a
    public native float nativeGetMinZoom();

    @a
    public native String nativeGetSourceId();

    @a
    public native String nativeGetSourceLayer();

    @a
    public native Object nativeGetVisibility();

    @a
    public native void nativeSetFilter(Object[] objArr);

    @a
    public native void nativeSetLayoutProperty(String str, Object obj);

    @a
    public native void nativeSetMaxZoom(float f10);

    @a
    public native void nativeSetMinZoom(float f10);

    @a
    public native void nativeSetPaintProperty(String str, Object obj);

    @a
    public native void nativeSetSourceLayer(String str);

    public Layer() {
        a();
    }
}
