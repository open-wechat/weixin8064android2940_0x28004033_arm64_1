package zk2;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class e6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j6 f445491d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(j6 j6Var) {
        super(0);
        this.f445491d = j6Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f445491d.f445592n.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            return (ViewGroup) activity.findViewById(R.id.fou);
        }
        return null;
    }
}
