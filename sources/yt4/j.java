package yt4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import tw4.u7;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Object f439645d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Object obj) {
        super(0);
        this.f439645d = obj;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = a3.f181960a;
        u7.makeText(context, context.getString(R.string.iw_, this.f439645d), 0).show();
        return oh5.f0.f319900a;
    }
}
