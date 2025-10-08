package y62;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f432377d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f432378e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f432379f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu(Context context, String str, int i16) {
        super(0);
        this.f432377d = context;
        this.f432378e = str;
        this.f432379f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        tw4.u7.f(this.f432377d, this.f432378e, new yu(this.f432379f));
        return oh5.f0.f319900a;
    }
}
