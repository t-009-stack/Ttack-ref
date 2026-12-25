package y7;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m2 {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f10102a;

    /* renamed from: b, reason: collision with root package name */
    public static final a9.l f10103b;

    /* renamed from: c, reason: collision with root package name */
    public static final a9.l f10104c;

    static {
        ArrayList arrayList = new ArrayList(6);
        for (int i10 = 0; i10 < 6; i10++) {
            arrayList.add(Integer.valueOf("'’‘ʻʼ`".charAt(i10)));
        }
        f10102a = arrayList;
        f10103b = new a9.l("([+-]?[0-9]{1,2}(?:\\.[0-9]+)?)[\\s\\p{Z}]*°?[\\s\\p{Z}]*([NSns])?[\\s\\p{Z}]*[,; \\u00a0][\\s\\p{Z}]*([+-]?[0-9]{1,3}(?:\\.[0-9]+)?)[\\s\\p{Z}]*°?[\\s\\p{Z}]*([EWew])?");
        f10104c = new a9.l("([0-9]{1,3})[\\s\\p{Z}]*°[\\s\\p{Z}]*([0-9]{1,2}(?:\\.[0-9]+)?)[\\s\\p{Z}]*['′’][\\s\\p{Z}]*(?:([0-9]{1,2}(?:\\.[0-9]+)?)[\\s\\p{Z}]*(?:\"|″|”|''))?[\\s\\p{Z}]*([NSEWnsew])");
    }
}
