package yy0;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class q implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f440477d;

    public q(r rVar, Activity activity) {
        this.f440477d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f440477d.finish();
    }
}
