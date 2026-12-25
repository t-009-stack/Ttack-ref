package j4;

import java.text.CharacterIterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements CharacterIterator {
    public final CharSequence P;
    public final int Q;
    public int R = 0;

    public b(CharSequence charSequence, int i10) {
        this.P = charSequence;
        this.Q = i10;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i10 = this.R;
        if (i10 == this.Q) {
            return (char) 65535;
        }
        return this.P.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.R = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.Q;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.R;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i10 = this.Q;
        if (i10 == 0) {
            this.R = i10;
            return (char) 65535;
        }
        int i11 = i10 - 1;
        this.R = i11;
        return this.P.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i10 = this.R + 1;
        this.R = i10;
        int i11 = this.Q;
        if (i10 >= i11) {
            this.R = i11;
            return (char) 65535;
        }
        return this.P.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i10 = this.R;
        if (i10 <= 0) {
            return (char) 65535;
        }
        int i11 = i10 - 1;
        this.R = i11;
        return this.P.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i10) {
        if (i10 <= this.Q && i10 >= 0) {
            this.R = i10;
            return current();
        }
        throw new IllegalArgumentException("invalid position");
    }
}
