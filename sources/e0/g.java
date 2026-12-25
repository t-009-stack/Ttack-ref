package e0;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import b.y;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.i1;
import h0.k;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import l.n;
import m4.d0;
import m4.z;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.maplibre.android.location.u;
import org.maplibre.android.style.layers.Layer;
import org.maplibre.android.style.layers.SymbolLayer;
import s.l;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class g implements p.a, jb.a, l5.j, n, d0 {
    public static g Q;
    public static g R;
    public final /* synthetic */ int P;

    public /* synthetic */ g(int i10) {
        this.P = i10;
    }

    public static final String b(byte[] bArr, byte[][] bArr2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        byte[] bArr3 = PublicSuffixDatabase.e;
        int length = bArr.length;
        int i14 = 0;
        while (i14 < length) {
            int i15 = (i14 + length) / 2;
            while (i15 > -1 && bArr[i15] != 10) {
                i15--;
            }
            int i16 = i15 + 1;
            int i17 = 1;
            while (true) {
                i11 = i16 + i17;
                if (bArr[i11] == 10) {
                    break;
                }
                i17++;
            }
            int i18 = i11 - i16;
            int i19 = i10;
            boolean z10 = false;
            int i20 = 0;
            int i21 = 0;
            while (true) {
                if (z10) {
                    i12 = 46;
                    z3 = false;
                } else {
                    byte b10 = bArr2[i19][i20];
                    byte[] bArr4 = v9.b.f9108a;
                    int i22 = b10 & 255;
                    z3 = z10;
                    i12 = i22;
                }
                byte b11 = bArr[i16 + i21];
                byte[] bArr5 = v9.b.f9108a;
                i13 = i12 - (b11 & 255);
                if (i13 != 0) {
                    break;
                }
                i21++;
                i20++;
                if (i21 == i18) {
                    break;
                }
                if (bArr2[i19].length == i20) {
                    if (i19 == bArr2.length - 1) {
                        break;
                    }
                    i19++;
                    i20 = -1;
                    z10 = true;
                } else {
                    z10 = z3;
                }
            }
            if (i13 >= 0) {
                if (i13 <= 0) {
                    int i23 = i18 - i21;
                    int length2 = bArr2[i19].length - i20;
                    int length3 = bArr2.length;
                    for (int i24 = i19 + 1; i24 < length3; i24++) {
                        length2 += bArr2[i24].length;
                    }
                    if (length2 >= i23) {
                        if (length2 <= i23) {
                            Charset charset = StandardCharsets.UTF_8;
                            s8.j.e("UTF_8", charset);
                            return new String(bArr, i16, i18, charset);
                        }
                    }
                }
                i14 = i11 + 1;
            }
            length = i15;
        }
        return null;
    }

    public static Typeface c(String str, z zVar, int i10) {
        Typeface create;
        if (i10 == 0 && s8.j.b(zVar, z.T) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        boolean z3 = false;
        if (str == null) {
            create = Typeface.DEFAULT;
        } else {
            create = Typeface.create(str, 0);
        }
        int i11 = zVar.P;
        if (i10 == 1) {
            z3 = true;
        }
        return Typeface.create(create, i11, z3);
    }

    public static ha.i f(String str) {
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) (ia.b.a(str.charAt(i11 + 1)) + (ia.b.a(str.charAt(i11)) << 4));
            }
            return new ha.i(bArr);
        }
        throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
    }

    public static ha.i g(String str) {
        s8.j.f("<this>", str);
        byte[] bytes = str.getBytes(a9.b.f263a);
        s8.j.e("this as java.lang.String).getBytes(charset)", bytes);
        ha.i iVar = new ha.i(bytes);
        iVar.R = str;
        return iVar;
    }

    public static Font h(FontFamily fontFamily, int i10) {
        int i11;
        int i12;
        if ((i10 & 1) != 0) {
            i11 = 700;
        } else {
            i11 = 400;
        }
        if ((i10 & 2) != 0) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        FontStyle fontStyle = new FontStyle(i11, i12);
        Font font = fontFamily.getFont(0);
        int l10 = l(fontStyle, font.getStyle());
        for (int i13 = 1; i13 < fontFamily.getSize(); i13++) {
            Font font2 = fontFamily.getFont(i13);
            int l11 = l(fontStyle, font2.getStyle());
            if (l11 < l10) {
                font = font2;
                l10 = l11;
            }
        }
        return font;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [org.maplibre.android.style.layers.Layer, org.maplibre.android.style.layers.SymbolLayer] */
    public static SymbolLayer i(String str) {
        ?? layer = new Layer();
        layer.initialize(str, "mapbox-location-source");
        Boolean bool = Boolean.TRUE;
        tb.c cVar = new tb.c("icon-allow-overlap", bool);
        tb.c cVar2 = new tb.c("icon-ignore-placement", bool);
        tb.c cVar3 = new tb.c("icon-rotation-alignment", "map");
        sb.b bVar = new sb.b(str);
        Float valueOf = Float.valueOf(0.0f);
        layer.d(cVar, cVar2, cVar3, new tb.c("icon-rotate", sb.e.d(bVar, new sb.b(valueOf), sb.e.e("mapbox-location-foreground-layer", sb.e.a("mapbox-property-gps-bearing")), sb.e.e("mapbox-location-background-layer", sb.e.a("mapbox-property-gps-bearing")), sb.e.e("mapbox-location-shadow-layer", sb.e.a("mapbox-property-gps-bearing")), sb.e.e("mapbox-location-bearing-layer", sb.e.a("mapbox-property-compass-bearing")))), new tb.c("icon-image", sb.e.d(new sb.b(str), new sb.b(BuildConfig.FLAVOR), sb.e.e("mapbox-location-foreground-layer", new sb.e("case", sb.e.a("mapbox-property-location-stale"), sb.e.a("mapbox-property-foreground-stale-icon"), sb.e.a("mapbox-property-foreground-icon"))), sb.e.e("mapbox-location-background-layer", new sb.e("case", sb.e.a("mapbox-property-location-stale"), sb.e.a("mapbox-property-background-stale-icon"), sb.e.a("mapbox-property-background-icon"))), sb.e.e("mapbox-location-shadow-layer", new sb.b("mapbox-location-shadow-icon")), sb.e.e("mapbox-location-bearing-layer", sb.e.a("mapbox-property-shadow-icon")))), new tb.c("icon-offset", sb.e.d(new sb.b(str), new sb.e("literal", new sb.b(new Float[]{valueOf, valueOf})), sb.e.e(new sb.b("mapbox-location-foreground-layer"), sb.e.a("mapbox-property-foreground-icon-offset")), sb.e.e(new sb.b("mapbox-location-shadow-layer"), sb.e.a("mapbox-property-shadow-icon-offset")))));
        return layer;
    }

    public static int l(FontStyle fontStyle, FontStyle fontStyle2) {
        int i10;
        int abs = Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100;
        if (fontStyle.getSlant() == fontStyle2.getSlant()) {
            i10 = 0;
        } else {
            i10 = 2;
        }
        return abs + i10;
    }

    @Override // l.n
    public boolean d(l.i iVar) {
        return false;
    }

    public Typeface e(Context context, List list, int i10) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily j7 = j((i5.j[]) list.get(0), contentResolver);
            if (j7 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(j7);
            for (int i11 = 1; i11 < list.size(); i11++) {
                FontFamily j9 = j((i5.j[]) list.get(i11), contentResolver);
                if (j9 != null) {
                    customFallbackBuilder.addCustomFallback(j9);
                }
            }
            return customFallbackBuilder.setStyle(h(j7, i10).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    public FontFamily j(i5.j[] jVarArr, ContentResolver contentResolver) {
        Font font;
        String str;
        ParcelFileDescriptor openFileDescriptor;
        FontFamily.Builder builder = null;
        for (i5.j jVar : jVarArr) {
            if (Objects.equals(jVar.f4842a.getScheme(), "systemfont")) {
                font = k(jVar);
            } else {
                try {
                    Uri uri = jVar.f4842a;
                    str = jVar.e;
                    openFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                } catch (IOException e) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                }
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    font = null;
                } else {
                    try {
                        Font.Builder ttcIndex = new Font.Builder(openFileDescriptor).setWeight(jVar.f4844c).setSlant(jVar.f4845d ? 1 : 0).setTtcIndex(jVar.f4843b);
                        if (!TextUtils.isEmpty(str)) {
                            ttcIndex.setFontVariationSettings(str);
                        }
                        font = ttcIndex.build();
                        openFileDescriptor.close();
                    } catch (Throwable th) {
                        try {
                            openFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                        break;
                    }
                }
            }
            if (font != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(font);
                } else {
                    builder.addFont(font);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public Font k(i5.j jVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    public synchronized void m(kb.a aVar) {
        aVar.Q = true;
        notifyAll();
    }

    public g(String str) {
        this.P = 17;
    }

    public g() {
        this.P = 2;
        new ConcurrentHashMap();
    }

    public g(l lVar, t.b bVar, i1 i1Var, k kVar, h0.e eVar) {
        this.P = 28;
        Integer num = (Integer) bVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num != null) {
            num.intValue();
        }
        new t6.e(i1Var);
        f2.b.v(new y(9, bVar));
    }

    public g(u uVar) {
        this.P = 23;
        new WeakReference(uVar);
    }

    @Override // p.a
    public Object apply(Object obj) {
        return obj;
    }

    @Override // l.n
    public void a(l.i iVar, boolean z3) {
    }

    @Override // l5.j
    public void onScrollLimit(int i10, int i11, int i12, boolean z3) {
    }

    @Override // l5.j
    public void onScrollProgress(int i10, int i11, int i12, int i13) {
    }
}
