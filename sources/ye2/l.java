package ye2;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l f435162d = new l();

    public l() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        long jLongValue = ((Number) ((o32.g) ((oh5.n) a20.f118961b6).getValue()).p()).longValue();
        if (jLongValue < 0 || jLongValue > 100) {
            jLongValue = 30;
        }
        return Float.valueOf(jLongValue / 100.0f);
    }
}
