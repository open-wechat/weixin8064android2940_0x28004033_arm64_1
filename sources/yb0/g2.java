package yb0;

import android.content.Intent;

/* loaded from: classes6.dex */
public final class g2 {

    /* renamed from: a, reason: collision with root package name */
    public final l2 f433520a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f433521b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f433522c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f433523d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f433524e;

    /* renamed from: f, reason: collision with root package name */
    public int f433525f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f433526g;

    public g2(l2 webViewOptions, boolean z16, boolean z17, boolean z18, boolean z19, int i16, boolean z26) {
        kotlin.jvm.internal.o.g(webViewOptions, "webViewOptions");
        this.f433520a = webViewOptions;
        this.f433521b = z16;
        this.f433522c = z17;
        this.f433523d = z18;
        this.f433524e = z19;
        this.f433525f = i16;
        this.f433526g = z26;
    }

    public /* synthetic */ g2(l2 l2Var, boolean z16, boolean z17, boolean z18, boolean z19, int i16, boolean z26, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? new l2(new Intent()) : l2Var, (i17 & 2) != 0 ? false : z16, (i17 & 4) != 0 ? true : z17, (i17 & 8) == 0 ? z18 : true, (i17 & 16) != 0 ? false : z19, (i17 & 32) != 0 ? 0 : i16, (i17 & 64) == 0 ? z26 : false);
    }
}
