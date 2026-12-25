package u5;

import a8.u0;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f8691j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static volatile h f8692k;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f8693a;

    /* renamed from: b, reason: collision with root package name */
    public final y0.f f8694b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f8695c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f8696d;
    public final e e;

    /* renamed from: f, reason: collision with root package name */
    public final g f8697f;

    /* renamed from: g, reason: collision with root package name */
    public final t6.e f8698g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8699h;

    /* renamed from: i, reason: collision with root package name */
    public final c f8700i;

    public h(q qVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f8693a = reentrantReadWriteLock;
        this.f8695c = 3;
        g gVar = qVar.f8714a;
        this.f8697f = gVar;
        int i10 = qVar.f8715b;
        this.f8699h = i10;
        this.f8700i = qVar.f8716c;
        this.f8696d = new Handler(Looper.getMainLooper());
        this.f8694b = new y0.f();
        this.f8698g = new t6.e(10);
        e eVar = new e(this);
        this.e = eVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i10 == 0) {
            try {
                this.f8695c = 0;
            } catch (Throwable th) {
                this.f8693a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (c() == 0) {
            try {
                gVar.a(new d(eVar));
            } catch (Throwable th2) {
                f(th2);
            }
        }
    }

    public static h a() {
        h hVar;
        boolean z3;
        synchronized (f8691j) {
            hVar = f8692k;
            if (hVar != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            f2.c.m("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", z3);
        }
        return hVar;
    }

    public static boolean d() {
        if (f8692k != null) {
            return true;
        }
        return false;
    }

    public final int b(CharSequence charSequence, int i10) {
        boolean z3 = true;
        if (c() != 1) {
            z3 = false;
        }
        f2.c.m("Not initialized yet", z3);
        f2.c.j("charSequence cannot be null", charSequence);
        u0 u0Var = this.e.f8689b;
        u0Var.getClass();
        if (i10 >= 0 && i10 < charSequence.length()) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                t[] tVarArr = (t[]) spanned.getSpans(i10, i10 + 1, t.class);
                if (tVarArr.length > 0) {
                    return spanned.getSpanStart(tVarArr[0]);
                }
            }
            return ((n) u0Var.E(charSequence, Math.max(0, i10 - 16), Math.min(charSequence.length(), i10 + 16), Integer.MAX_VALUE, true, new n(i10))).Q;
        }
        return -1;
    }

    public final int c() {
        this.f8693a.readLock().lock();
        try {
            return this.f8695c;
        } finally {
            this.f8693a.readLock().unlock();
        }
    }

    public final void e() {
        boolean z3;
        if (this.f8699h == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.m("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", z3);
        if (c() == 1) {
            return;
        }
        this.f8693a.writeLock().lock();
        try {
            if (this.f8695c == 0) {
                return;
            }
            this.f8695c = 0;
            this.f8693a.writeLock().unlock();
            e eVar = this.e;
            h hVar = eVar.f8688a;
            try {
                hVar.f8697f.a(new d(eVar));
            } catch (Throwable th) {
                hVar.f(th);
            }
        } finally {
            this.f8693a.writeLock().unlock();
        }
    }

    public final void f(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f8693a.writeLock().lock();
        try {
            this.f8695c = 2;
            arrayList.addAll(this.f8694b);
            this.f8694b.clear();
            this.f8693a.writeLock().unlock();
            this.f8696d.post(new i5.a(arrayList, this.f8695c, th));
        } catch (Throwable th2) {
            this.f8693a.writeLock().unlock();
            throw th2;
        }
    }

    public final void g(EditorInfo editorInfo) {
        int i10;
        if (c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        e eVar = this.e;
        eVar.getClass();
        Bundle bundle = editorInfo.extras;
        v5.b bVar = (v5.b) eVar.f8690c.P;
        int a10 = bVar.a(4);
        if (a10 != 0) {
            i10 = ((ByteBuffer) bVar.S).getInt(a10 + bVar.P);
        } else {
            i10 = 0;
        }
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", i10);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
