package m;

import android.content.Context;
import android.graphics.RectF;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public int f6449a = 0;

    /* renamed from: b, reason: collision with root package name */
    public float f6450b = -1.0f;

    /* renamed from: c, reason: collision with root package name */
    public float f6451c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f6452d = -1.0f;
    public int[] e = new int[0];

    /* renamed from: f, reason: collision with root package name */
    public boolean f6453f = false;

    /* renamed from: g, reason: collision with root package name */
    public final Context f6454g;

    static {
        new RectF();
        new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public v(TextView textView) {
        this.f6454g = textView.getContext();
    }

    public static int[] a(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr) {
                if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i11 = 0; i11 < size; i11++) {
                    iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }
}
