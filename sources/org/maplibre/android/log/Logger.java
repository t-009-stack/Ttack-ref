package org.maplibre.android.log;

import android.util.Log;
import e0.g;
import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class Logger {
    public static final int DEBUG = 3;
    private static final jb.a DEFAULT;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int NONE = 99;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    private static int logLevel;
    private static volatile jb.a logger;

    static {
        g gVar = new g(13);
        DEFAULT = gVar;
        logger = gVar;
    }

    public static void d(String str, String str2) {
        if (logLevel <= 3) {
            ((g) logger).getClass();
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (logLevel <= 6) {
            ((g) logger).getClass();
            Log.e(str, str2);
        }
    }

    public static void i(String str, String str2) {
        if (logLevel <= 4) {
            ((g) logger).getClass();
            Log.i(str, str2);
        }
    }

    public static void log(int i10, String str, String str2) {
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 != 4) {
                    if (i10 != 5) {
                        if (i10 == 6) {
                            e(str, str2);
                            return;
                        }
                        throw new UnsupportedOperationException();
                    }
                    w(str, str2);
                    return;
                }
                i(str, str2);
                return;
            }
            d(str, str2);
            return;
        }
        v(str, str2);
    }

    public static void setLoggerDefinition(jb.a aVar) {
        logger = aVar;
    }

    public static void setVerbosity(int i10) {
        logLevel = i10;
    }

    public static void v(String str, String str2) {
        if (logLevel <= 2) {
            ((g) logger).getClass();
            Log.v(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (logLevel <= 5) {
            ((g) logger).getClass();
            Log.w(str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (logLevel <= 3) {
            ((g) logger).getClass();
            Log.d(str, str2, th);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (logLevel <= 6) {
            ((g) logger).getClass();
            Log.e(str, str2, th);
        }
    }

    public static void i(String str, String str2, Throwable th) {
        if (logLevel <= 4) {
            ((g) logger).getClass();
            Log.i(str, str2, th);
        }
    }

    public static void v(String str, String str2, Throwable th) {
        if (logLevel <= 2) {
            ((g) logger).getClass();
            Log.v(str, str2, th);
        }
    }

    public static void w(String str, String str2, Throwable th) {
        if (logLevel <= 5) {
            ((g) logger).getClass();
            Log.w(str, str2, th);
        }
    }
}
