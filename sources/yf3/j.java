package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;

/* loaded from: classes.dex */
public class j implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddDescriptionUI f435654d;

    public j(AddDescriptionUI addDescriptionUI) {
        this.f435654d = addDescriptionUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        AddDescriptionUI addDescriptionUI = this.f435654d;
        g4Var.f(1, addDescriptionUI.getString(R.string.jo8));
        g4Var.f(2, addDescriptionUI.getString(R.string.igh));
    }
}
