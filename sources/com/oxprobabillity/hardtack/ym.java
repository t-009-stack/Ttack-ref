package com.oxprobabillity.hardtack;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class ym {

    /* renamed from: a, reason: collision with root package name */
    public static final c8.o f2412a = z.c.I(new rj(26));

    /* renamed from: b, reason: collision with root package name */
    public static final c8.o f2413b = z.c.I(new rj(27));

    /* renamed from: c, reason: collision with root package name */
    public static final c8.o f2414c = z.c.I(new rj(28));

    /* renamed from: d, reason: collision with root package name */
    public static final c8.o f2415d = z.c.I(new rj(29));

    public static String a(String str) {
        s8.j.f("path", str);
        InputStream open = h7.g().getAssets().open(str);
        s8.j.e("open(...)", open);
        try {
            String str2 = new String(f2.c.O(open), a9.b.f263a);
            open.close();
            return str2;
        } finally {
        }
    }

    public static File b() {
        return (File) f2412a.getValue();
    }

    public static void c(String str, String str2) {
        File file = new File(b(), str.concat(".new"));
        try {
            Charset charset = a9.b.f263a;
            s8.j.f("charset", charset);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                o8.j.Y(fileOutputStream, str2, charset);
                fileOutputStream.close();
                if (!file.renameTo(new File(b(), str))) {
                    new File(b(), str).delete();
                    file.renameTo(new File(b(), str));
                }
            } finally {
            }
        } catch (Throwable th) {
            za.b.d(th);
        }
    }
}
