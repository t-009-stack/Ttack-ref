package org.maplibre.android.utils;

import com.github.luben.zstd.BuildConfig;
import java.text.Normalizer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@h.a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
class StringUtils {
    @h.a
    public static String unaccent(String str) {
        return Normalizer.normalize(str, Normalizer.Form.NFD).replaceAll("(\\p{InCombiningDiacriticalMarks}|\\p{InCombiningDiacriticalMarksForSymbols}|\\p{InCombiningDiacriticalMarksSupplement})+", BuildConfig.FLAVOR);
    }
}
