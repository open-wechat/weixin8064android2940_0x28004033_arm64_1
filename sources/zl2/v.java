package zl2;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w f446142d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar) {
        super(0);
        this.f446142d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f446142d.getActivity().findViewById(R.id.qyh);
    }
}
