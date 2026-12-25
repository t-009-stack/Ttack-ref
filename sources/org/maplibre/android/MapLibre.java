package org.maplibre.android;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.AsyncTask;
import f2.d;
import fc.b;
import h.a;
import java.util.concurrent.locks.ReentrantLock;
import org.maplibre.android.storage.FileSource;
import org.maplibre.android.util.DefaultStyle;
import org.maplibre.android.util.TileServerOptions;
import za.c;
import za.e;
import za.f;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@SuppressLint({"StaticFieldLeak"})
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class MapLibre {
    private static MapLibre INSTANCE = null;
    private static final String TAG = "Mbgl-MapLibre";
    private static c moduleProvider;
    private String apiKey;
    private Context context;
    private TileServerOptions tileServerOptions;

    public MapLibre(Context context, String str) {
        this.context = context;
        this.apiKey = str;
    }

    public static String getApiKey() {
        validateMapLibre();
        return INSTANCE.apiKey;
    }

    public static Context getApplicationContext() {
        validateMapLibre();
        return INSTANCE.context;
    }

    private static AssetManager getAssetManager() {
        return getApplicationContext().getResources().getAssets();
    }

    public static synchronized MapLibre getInstance(Context context, String str, f fVar, e eVar) {
        MapLibre mapLibre;
        synchronized (MapLibre.class) {
            try {
                d.f3495g = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
                d.i(TAG);
                MapLibre mapLibre2 = INSTANCE;
                if (mapLibre2 == null) {
                    b.a(new fc.a[0]);
                    Context applicationContext = context.getApplicationContext();
                    if (eVar == null) {
                        eVar = RenderingEngine.getDefaultRenderingEngine(applicationContext);
                    }
                    RenderingEngine.setCurrentType(eVar);
                    ReentrantLock reentrantLock = FileSource.f7501a;
                    d.i("Mbgl-FileSource");
                    new AsyncTask().execute(applicationContext);
                    INSTANCE = new MapLibre(applicationContext, str);
                    org.maplibre.android.net.b.a(applicationContext);
                } else {
                    mapLibre2.apiKey = str;
                }
                TileServerOptions a10 = TileServerOptions.a(fVar);
                INSTANCE.tileServerOptions = a10;
                FileSource b10 = FileSource.b(context);
                b10.setTileServerOptions(a10);
                b10.setApiKey(str);
                mapLibre = INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mapLibre;
    }

    public static c getModuleProvider() {
        if (moduleProvider == null) {
            moduleProvider = new t6.e(21);
        }
        return moduleProvider;
    }

    public static DefaultStyle getPredefinedStyle(String str) {
        validateMapLibre();
        TileServerOptions tileServerOptions = INSTANCE.tileServerOptions;
        if (tileServerOptions != null) {
            for (DefaultStyle defaultStyle : tileServerOptions.b()) {
                if (defaultStyle.a().equalsIgnoreCase(str)) {
                    return defaultStyle;
                }
            }
            return null;
        }
        return null;
    }

    public static DefaultStyle[] getPredefinedStyles() {
        validateMapLibre();
        TileServerOptions tileServerOptions = INSTANCE.tileServerOptions;
        if (tileServerOptions != null) {
            return tileServerOptions.b();
        }
        return null;
    }

    public static TileServerOptions getTileServerOptions() {
        validateMapLibre();
        return INSTANCE.tileServerOptions;
    }

    public static boolean hasInstance() {
        if (INSTANCE != null) {
            return true;
        }
        return false;
    }

    public static boolean isApiKeyValid(String str) {
        if (str == null) {
            return false;
        }
        return !str.trim().toLowerCase(db.a.f2996a).isEmpty();
    }

    public static synchronized Boolean isConnected() {
        boolean b10;
        Boolean valueOf;
        synchronized (MapLibre.class) {
            validateMapLibre();
            org.maplibre.android.net.b a10 = org.maplibre.android.net.b.a(INSTANCE.context);
            Boolean bool = a10.f7496d;
            if (bool != null) {
                b10 = bool.booleanValue();
            } else {
                b10 = a10.b();
            }
            valueOf = Boolean.valueOf(b10);
        }
        return valueOf;
    }

    public static void setApiKey(String str) {
        validateMapLibre();
        throwIfApiKeyInvalid(str);
        INSTANCE.apiKey = str;
        FileSource.b(getApplicationContext()).setApiKey(str);
    }

    public static synchronized void setConnected(Boolean bool) {
        boolean b10;
        synchronized (MapLibre.class) {
            validateMapLibre();
            org.maplibre.android.net.b a10 = org.maplibre.android.net.b.a(INSTANCE.context);
            a10.f7496d = bool;
            if (bool != null) {
                b10 = bool.booleanValue();
            } else {
                b10 = a10.b();
            }
            a10.c(b10);
        }
    }

    public static void setModuleProvider(c cVar) {
        moduleProvider = cVar;
    }

    public static void throwIfApiKeyInvalid(String str) {
        if (isApiKeyValid(str)) {
        } else {
            throw new RuntimeException(a1.a.m("A valid API key is required, currently provided key is: ", str));
        }
    }

    private static void validateMapLibre() {
        if (INSTANCE != null) {
        } else {
            throw new c8.f();
        }
    }

    public MapLibre(Context context, String str, TileServerOptions tileServerOptions) {
        this.context = context;
        this.apiKey = str;
        this.tileServerOptions = tileServerOptions;
    }

    public static synchronized MapLibre getInstance(Context context) {
        MapLibre mapLibre;
        synchronized (MapLibre.class) {
            mapLibre = getInstance(context, null, f.MapLibre);
        }
        return mapLibre;
    }

    public static synchronized MapLibre getInstance(Context context, String str, f fVar) {
        MapLibre mapLibre;
        synchronized (MapLibre.class) {
            mapLibre = getInstance(context, str, fVar, null);
        }
        return mapLibre;
    }
}
