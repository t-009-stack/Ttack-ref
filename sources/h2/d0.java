package h2;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f4111a = new WeakHashMap();

    public static String a(int i10, Locale locale, int i11) {
        int i12;
        if ((i11 & 1) != 0) {
            i12 = 1;
        } else {
            i12 = 2;
        }
        if ((i11 & 8) != 0) {
            locale = null;
        }
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String str = i12 + ".40.false." + locale.toLanguageTag();
        WeakHashMap weakHashMap = f4111a;
        Object obj = weakHashMap.get(str);
        Object obj2 = obj;
        if (obj == null) {
            NumberFormat integerInstance = NumberFormat.getIntegerInstance(locale);
            integerInstance.setGroupingUsed(false);
            integerInstance.setMinimumIntegerDigits(i12);
            integerInstance.setMaximumIntegerDigits(40);
            weakHashMap.put(str, integerInstance);
            obj2 = integerInstance;
        }
        return ((NumberFormat) obj2).format(Integer.valueOf(i10));
    }
}
