package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f2739a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f2740b;

    /* renamed from: c, reason: collision with root package name */
    public static final f4.z f2741c = new f4.z("SelectionHandleInfo");

    static {
        float f10 = 25;
        f2739a = f10;
        f2740b = f10;
    }

    public static final long a(long j7) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) - 1.0f;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }
}
