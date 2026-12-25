package n4;

import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class m implements InputConnection {

    /* renamed from: a, reason: collision with root package name */
    public final a1.h f6854a;

    /* renamed from: b, reason: collision with root package name */
    public b2.a0 f6855b;

    public m(b2.a0 a0Var, a1.h hVar) {
        this.f6854a = hVar;
        this.f6855b = a0Var;
    }

    public final void a(b2.a0 a0Var) {
        a0Var.closeConnection();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.beginBatchEdit();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i10) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.clearMetaKeyStates(i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            if (a0Var != null) {
                a(a0Var);
                this.f6855b = null;
            }
            this.f6854a.g(this);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.commitCompletion(completionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.commitContent(inputContentInfo, i10, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.commitCorrection(correctionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i10) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.commitText(charSequence, i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i10, int i11) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.deleteSurroundingText(i10, i11);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.deleteSurroundingTextInCodePoints(i10, i11);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.b();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.finishComposingText();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i10) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.getCursorCapsMode(i10);
        }
        return 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.getExtractedText(extractedTextRequest, i10);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i10) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.getSelectedText(i10);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i10, int i11) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.getTextAfterCursor(i10, i11);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i10, int i11) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.getTextBeforeCursor(i10, i11);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i10) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.performContextMenuAction(i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i10) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.performEditorAction(i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.performPrivateCommand(str, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z3) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i10) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.requestCursorUpdates(i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.sendKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i10, int i11) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.setComposingRegion(i10, i11);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i10) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.setComposingText(charSequence, i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i10, int i11) {
        b2.a0 a0Var = this.f6855b;
        if (a0Var != null) {
            return a0Var.setSelection(i10, i11);
        }
        return false;
    }
}
