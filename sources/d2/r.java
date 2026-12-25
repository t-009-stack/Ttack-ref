package d2;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends j8.i implements r8.e {
    public l9.c T;
    public s U;
    public CharSequence V;
    public long W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ CharSequence Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ long f2725a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ s f2726b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(long j7, s sVar, h8.c cVar, CharSequence charSequence) {
        super(2, cVar);
        this.Z = charSequence;
        this.f2725a0 = j7;
        this.f2726b0 = sVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((r) m((h8.c) obj2, (TextClassifier) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        r rVar = new r(this.f2725a0, this.f2726b0, cVar, this.Z);
        rVar.Y = obj;
        return rVar;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        long j7;
        TextClassification textClassification;
        TextSelection textSelection;
        s sVar;
        CharSequence charSequence;
        l9.c cVar;
        TextClassification textClassification2;
        i8.a aVar = i8.a.P;
        int i10 = this.X;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    j7 = this.W;
                    za.b.H(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                j7 = this.W;
                charSequence = this.V;
                sVar = this.U;
                cVar = this.T;
                textSelection = (TextSelection) this.Y;
                za.b.H(obj);
                try {
                    textClassification2 = textSelection.getTextClassification();
                    s8.j.c(textClassification2);
                    sVar.f2737g.setValue(new l1(charSequence, j7, textClassification2));
                } finally {
                    cVar.f(null);
                }
            }
        } else {
            za.b.H(obj);
            TextClassifier textClassifier = (TextClassifier) this.Y;
            long j9 = this.f2725a0;
            int f10 = i4.o0.f(j9);
            int e = i4.o0.e(j9);
            CharSequence charSequence2 = this.Z;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence2, f10, e);
            s sVar2 = this.f2726b0;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(sVar2.b());
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection suggestSelection = textClassifier.suggestSelection(defaultLocales.build());
            long b10 = i4.f0.b(suggestSelection.getSelectionStartIndex(), suggestSelection.getSelectionEndIndex());
            if (i11 >= 31) {
                textClassification = suggestSelection.getTextClassification();
                if (textClassification != null) {
                    l9.c cVar2 = sVar2.e;
                    this.Y = suggestSelection;
                    this.T = cVar2;
                    this.U = sVar2;
                    this.V = charSequence2;
                    this.W = b10;
                    this.X = 1;
                    if (cVar2.d(this) != aVar) {
                        textSelection = suggestSelection;
                        sVar = sVar2;
                        charSequence = charSequence2;
                        cVar = cVar2;
                        j7 = b10;
                        textClassification2 = textSelection.getTextClassification();
                        s8.j.c(textClassification2);
                        sVar.f2737g.setValue(new l1(charSequence, j7, textClassification2));
                    }
                    return aVar;
                }
            }
            this.W = b10;
            this.X = 2;
            if (s.a(sVar2, this.Z, b10, textClassifier, this) != aVar) {
                j7 = b10;
            }
            return aVar;
        }
        return new i4.o0(j7);
    }
}
