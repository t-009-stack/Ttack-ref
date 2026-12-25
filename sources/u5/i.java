package u5;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.v;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements androidx.lifecycle.e {
    public final /* synthetic */ v P;

    public i(EmojiCompatInitializer emojiCompatInitializer, v vVar) {
        this.P = vVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.lang.Runnable] */
    @Override // androidx.lifecycle.e
    public final void onResume(androidx.lifecycle.t tVar) {
        b.a(Looper.getMainLooper()).postDelayed(new Object(), 500L);
        this.P.f(this);
    }
}
