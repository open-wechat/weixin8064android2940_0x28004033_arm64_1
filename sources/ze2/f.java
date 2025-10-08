package ze2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes2.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f444424d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar) {
        super(0);
        this.f444424d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(((Number) ((oh5.n) this.f444424d.f444442f).getValue()).intValue() - (a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.cn) * 2));
    }
}
