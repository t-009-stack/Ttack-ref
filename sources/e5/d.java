package e5;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import e0.g;
import i5.j;
import y0.s;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final g f3072a;

    /* renamed from: b, reason: collision with root package name */
    public static final s f3073b;

    /* renamed from: c, reason: collision with root package name */
    public static Paint f3074c;

    static {
        Trace.beginSection(f2.d.E("TypefaceCompat static init"));
        if (Build.VERSION.SDK_INT >= 31) {
            f3072a = new g();
        } else {
            f3072a = new g();
        }
        f3073b = new s(16);
        f3074c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, j[] jVarArr, int i10) {
        Trace.beginSection(f2.d.E("TypefaceCompat.createFromFontInfo"));
        try {
            g gVar = f3072a;
            gVar.getClass();
            Typeface typeface = null;
            try {
                FontFamily j7 = gVar.j(jVarArr, context.getContentResolver());
                if (j7 != null) {
                    typeface = new Typeface.CustomFallbackBuilder(j7).setStyle(g.h(j7, i10).getStyle()).build();
                }
            } catch (Exception e) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            }
            return typeface;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x02f0  */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object, i5.l, java.lang.Runnable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface b(android.content.Context r17, d5.e r18, android.content.res.Resources r19, int r20, java.lang.String r21, int r22, int r23, d5.b r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.d.b(android.content.Context, d5.e, android.content.res.Resources, int, java.lang.String, int, int, d5.b, boolean):android.graphics.Typeface");
    }

    public static Typeface c(Resources resources, int i10, String str, int i11, int i12) {
        Typeface typeface;
        f3072a.getClass();
        try {
            Font build = new Font.Builder(resources, i10).build();
            typeface = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            typeface = null;
        }
        if (typeface != null) {
            f3073b.b(d(resources, i10, str, i11, i12), typeface);
        }
        return typeface;
    }

    public static String d(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    public static Typeface e(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface create = Typeface.create(str, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create != null && !create.equals(create2)) {
                return create;
            }
        }
        return null;
    }

    public static Font f(Typeface typeface) {
        PositionedGlyphs shapeTextRun;
        int glyphCount;
        Font font;
        if (f3074c == null) {
            f3074c = new Paint();
        }
        f3074c.setTextSize(10.0f);
        f3074c.setTypeface(typeface);
        shapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f3074c);
        glyphCount = shapeTextRun.glyphCount();
        if (glyphCount != 0) {
            font = shapeTextRun.getFont(0);
            return font;
        }
        return null;
    }
}
