package yy0;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f440444d;

    public n(o oVar, Activity activity) {
        this.f440444d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f440444d.finish();
    }
}
