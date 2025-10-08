package yd;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes8.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f434804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar) {
        super(0);
        this.f434804d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new e4(Looper.getMainLooper(), (d4) new i(this.f434804d), false);
    }
}
