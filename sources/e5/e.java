package e5;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import e0.g;
import i5.j;
import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends g {
    @Override // e0.g
    public final Font k(j jVar) {
        String str;
        Font f10;
        Uri uri = jVar.f4842a;
        boolean equals = Objects.equals(uri.getScheme(), "systemfont");
        String str2 = jVar.e;
        if (equals) {
            str = uri.getAuthority();
        } else {
            str = null;
        }
        if (str != null) {
            Typeface create = Typeface.create(str, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create == null || create.equals(create2)) {
                create = null;
            }
            if (create != null && (f10 = d.f(create)) != null) {
                if (TextUtils.isEmpty(str2)) {
                    return f10;
                }
                try {
                    return new Font.Builder(f10).setFontVariationSettings(str2).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
        }
        return null;
    }
}
