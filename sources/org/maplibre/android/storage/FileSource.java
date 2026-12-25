package org.maplibre.android.storage;

import android.content.Context;
import h.a;
import java.util.concurrent.locks.ReentrantLock;
import org.maplibre.android.MapLibre;
import org.maplibre.android.util.TileServerOptions;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class FileSource {

    /* renamed from: a, reason: collision with root package name */
    public static final ReentrantLock f7501a = new ReentrantLock();

    /* renamed from: b, reason: collision with root package name */
    public static final ReentrantLock f7502b = new ReentrantLock();

    /* renamed from: c, reason: collision with root package name */
    public static String f7503c;

    /* renamed from: d, reason: collision with root package name */
    public static String f7504d;
    public static FileSource e;

    @a
    private long nativePtr;

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface ResourceTransformCallback {
        String onURL(int i10, String str);
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface ResourcesCachePathChangeCallback {
        void onError(String str);

        void onSuccess(String str);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r8) {
        /*
            java.lang.String r0 = "MapboxSharedPreferences"
            r1 = 0
            android.content.SharedPreferences r2 = r8.getSharedPreferences(r0, r1)
            java.lang.String r3 = "fileSourceResourcesCachePath"
            r4 = 0
            java.lang.String r2 = r2.getString(r3, r4)
            if (r2 == 0) goto L21
            boolean r5 = r2.isEmpty()
            if (r5 == 0) goto L17
            goto L21
        L17:
            java.io.File r5 = new java.io.File
            r5.<init>(r2)
            boolean r5 = r5.canWrite()
            goto L22
        L21:
            r5 = r1
        L22:
            if (r5 != 0) goto L98
            java.lang.String r2 = "Mbgl-FileSource"
            android.content.pm.PackageManager r5 = r8.getPackageManager()     // Catch: java.lang.Exception -> L3f android.content.pm.PackageManager.NameNotFoundException -> L41
            java.lang.String r6 = r8.getPackageName()     // Catch: java.lang.Exception -> L3f android.content.pm.PackageManager.NameNotFoundException -> L41
            r7 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo(r6, r7)     // Catch: java.lang.Exception -> L3f android.content.pm.PackageManager.NameNotFoundException -> L41
            android.os.Bundle r5 = r5.metaData     // Catch: java.lang.Exception -> L3f android.content.pm.PackageManager.NameNotFoundException -> L41
            if (r5 == 0) goto L54
            java.lang.String r6 = "com.mapbox.SetStorageExternal"
            boolean r5 = r5.getBoolean(r6, r1)     // Catch: java.lang.Exception -> L3f android.content.pm.PackageManager.NameNotFoundException -> L41
            goto L55
        L3f:
            r5 = move-exception
            goto L43
        L41:
            r5 = move-exception
            goto L4c
        L43:
            java.lang.String r6 = "Failed to read the storage key: "
            org.maplibre.android.log.Logger.e(r2, r6, r5)
            za.b.F(r5)
            goto L54
        L4c:
            java.lang.String r6 = "Failed to read the package metadata: "
            org.maplibre.android.log.Logger.e(r2, r6, r5)
            za.b.F(r5)
        L54:
            r5 = r1
        L55:
            if (r5 == 0) goto L81
            java.lang.String r5 = android.os.Environment.getExternalStorageState()
            java.lang.String r6 = "mounted"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L73
            java.lang.String r6 = "mounted_ro"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L6c
            goto L73
        L6c:
            java.lang.String r5 = "External storage was requested but it isn't readable. For API level < 18 make sure you've requested READ_EXTERNAL_STORAGE or WRITE_EXTERNAL_STORAGE permissions in your app Manifest (defaulting to internal storage)."
            org.maplibre.android.log.Logger.w(r2, r5)
            r2 = r1
            goto L74
        L73:
            r2 = 1
        L74:
            if (r2 == 0) goto L81
            java.io.File r2 = r8.getExternalFilesDir(r4)
            if (r2 == 0) goto L81
            java.lang.String r2 = r2.getAbsolutePath()
            goto L89
        L81:
            java.io.File r2 = r8.getFilesDir()
            java.lang.String r2 = r2.getAbsolutePath()
        L89:
            android.content.SharedPreferences r8 = r8.getSharedPreferences(r0, r1)
            android.content.SharedPreferences$Editor r8 = r8.edit()
            android.content.SharedPreferences$Editor r8 = r8.remove(r3)
            r8.apply()
        L98:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.maplibre.android.storage.FileSource.a(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [org.maplibre.android.storage.FileSource, java.lang.Object] */
    public static synchronized FileSource b(Context context) {
        FileSource fileSource;
        synchronized (FileSource.class) {
            try {
                if (e == null) {
                    String c10 = c(context);
                    ?? obj = new Object();
                    obj.initialize(MapLibre.getApiKey(), c10, MapLibre.getTileServerOptions());
                    e = obj;
                }
                fileSource = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileSource;
    }

    public static String c(Context context) {
        ReentrantLock reentrantLock = f7501a;
        reentrantLock.lock();
        try {
            if (f7503c == null) {
                f7503c = a(context);
            }
            String str = f7503c;
            reentrantLock.unlock();
            return str;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @a
    private native void initialize(String str, String str2, TileServerOptions tileServerOptions);

    @a
    private native void setResourceCachePath(String str, ResourcesCachePathChangeCallback resourcesCachePathChangeCallback);

    @a
    public native void activate();

    @a
    public native void deactivate();

    @a
    public native void finalize() throws Throwable;

    @a
    public native String getApiBaseUrl();

    @a
    public native String getApiKey();

    @a
    public native boolean isActivated();

    @a
    public native void setApiBaseUrl(String str);

    @a
    public native void setApiKey(String str);

    @a
    public native void setResourceTransform(ResourceTransformCallback resourceTransformCallback);

    @a
    public native void setTileServerOptions(TileServerOptions tileServerOptions);
}
